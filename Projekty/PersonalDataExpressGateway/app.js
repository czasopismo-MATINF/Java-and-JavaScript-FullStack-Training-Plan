// Przygotowane z użyciem Microsoft Copilot i GitHub Copilot.

import express from "express";
import cors from "cors";
import morgan from "morgan";
import { createProxyMiddleware } from "http-proxy-middleware";

const app = express();

app.use(morgan("combined"));

app.use(
  cors({
    origin: [
      "http://localhost:3000",
      "http://localhost:5173"
    ],
    credentials: false,
    methods: ["GET", "POST", "PUT", "DELETE", "OPTIONS"],
    allowedHeaders: ["Content-Type", "Authorization"]
  })
);

//app.use(express.json());

app.use(
  "/personaldata",
  createProxyMiddleware({
    target: "http://personaldata-service:3000",
    changeOrigin: true,
    pathRewrite: (path) => {
      const queryIndex = path.indexOf("?");
      const pathname = queryIndex === -1 ? path : path.slice(0, queryIndex);
      const query = queryIndex === -1 ? "" : path.slice(queryIndex);

      return `/personaldata${pathname === "/" ? "" : pathname}${query}`;
    }
  })
);

export default app;