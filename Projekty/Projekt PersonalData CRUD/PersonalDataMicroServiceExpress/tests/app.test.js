// Przygotowane z użyciem Microsoft Copilot.

import request from "supertest";
import app from "../app";

describe("POST /personaldata", () => {

    test("should create personal data", async () => {

        const response = await request(app)
            .post("/personaldata")
            .send({
                firstName: "Jan",
                lastName: "Kowalski",
                hobbies: ["a", "b"]
            });

        expect(response.status).toBe(201);
        expect(response.headers["location"]).toMatch(/\/personaldata\/.+/);
        expect(response.body).toEqual({});

    });

});

describe("POST /personaldata", () => {

    test("should return 400 - client error", async () => {

        const response = await request(app)
            .post("/personaldata")
            .set("Content-Type", "application/json")
            .send('{');

        expect(response.status).toBe(400);

    });

});

describe("PUT /personaldata/25436100-2a01-4c23-836e-0e92a093a7ff", () => {

    test("should update personal data", async () => {

        const response = await request(app)
            .put("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ff")
            .send({
                firstName: "Jan",
                lastName: "Kowalski",
                hobbies: ["a", "b"]
            });

        expect(response.status).toBe(200);
        expect(response.headers["content-type"]).toMatch(/application\/json/);
        expect(response.body).toEqual({
            firstName: "Jan",
            lastName: "Kowalski",
            hobbies: ["a", "b"],
            uuid : "25436100-2a01-4c23-836e-0e92a093a7ff"
        });
        expect(response.body.firstName).toEqual("Jan");
        expect(response.body.lastName).toEqual("Kowalski");
        expect(response.body.hobbies).toEqual(["a", "b"]);

    });

});

describe("PUT /personaldata/25436100-2a01-4c23-836e-0e92a093a7ff", () => {

    test("should return 400 - client error", async () => {

        const response = await request(app)
            .put("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ff")
            .set("Content-Type", "application/json")
            .send('{');

        expect(response.status).toBe(400);

    });

});

describe("GET /personaldata/25436100-2a01-4c23-836e-0e92a093a7ff", () => {

    test("should get personal data", async () => {

        let response = await request(app)
            .put("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ff")
            .send({
                firstName: "Jan",
                lastName: "Kowalski",
                hobbies: ["a", "b"]
            });

        response = await request(app)
            .get("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ff")
            .send();

        expect(response.status).toBe(200);
        expect(response.headers["content-type"]).toMatch(/application\/json/);
        expect(response.body).toEqual({
            firstName: "Jan",
            lastName: "Kowalski",
            hobbies: ["a", "b"],
            uuid : "25436100-2a01-4c23-836e-0e92a093a7ff"
        });
        expect(response.body.firstName).toEqual("Jan");
        expect(response.body.lastName).toEqual("Kowalski");
        expect(response.body.hobbies).toEqual(["a", "b"]);

    });

});

describe("GET /personaldata/25436100-2a01-4c23-836e-0e92a093a7gg", () => {

    test("should return 400 - invalid uuid", async () => {

        const response = await request(app)
            .get("/personaldata/25436100-2a01-4c23-836e-0e92a093a7gg")
            .send();

        expect(response.status).toBe(400);

    });

});

describe("GET /personaldata/25436100-2a01-4c23-836e-0e92a093a7ee", () => {

    test("should return 404 - no such user", async () => {

        const response = await request(app)
            .get("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ee")
            .send();

        expect(response.status).toBe(404);

    });

});

describe("DELETE /personaldata/25436100-2a01-4c23-836e-0e92a093a7ff", () => {

    test("should remove personal data", async () => {

        const response = await request(app)
            .delete("/personaldata/25436100-2a01-4c23-836e-0e92a093a7ff")
            .send();

        expect(response.status).toBe(204);
        expect(response.body).toEqual({});

    });

});
