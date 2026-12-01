// Przygotowane z użyciem Microsoft Copilot.

import express from 'express';
import validator from 'validator';
import { v4 as uuidv4 } from 'uuid';

const app = express();

let users = new Map();

function validateUUID(req, res, next) {
    const {uuid} = req.params;
    if(!validator.isUUID(uuid, 4)) {
        res .status(400)
            .json({
                "message" : "Error on client."
            });
    }
    next();
}

class DataNotFoundError extends Error {
    constructor(uuid) {
        super(`User ${uuid} not found.`);
        this.name = 'UserNotFoundError';
        this.uuid = uuid;
    }
}

function getData(req, res) {
    if(!users.get(req.params.uuid)) {
        throw new DataNotFoundError(req.params.uuid);
    }
    res.json(users.get(req.params.uuid));
}

function noSuchData(err, req, res, next) {
    if(err instanceof DataNotFoundError) {
        res .status(404)
            .send();
    } else {
        next(err);
    }
}

app.use(express.json());

app.use((req, res, next) => {
    console.log(`Request Method: ${req.method} Path: ${req.path} Body: ${req.body}`);
    console.log("Body : " + JSON.stringify(req.body));
    next();
});

app.get('/personaldata', (req, res) => {
    res .status(200)
        .send(
            [ ...users.values() ]
        );
});

app.get('/personaldata/:uuid', validateUUID, getData, noSuchData);

app.post('/personaldata', (req, res) => {
    let user = { ...(req.body) };
    user.uuid = uuidv4();
    users.set(user.uuid, user);
    res .set('Location', `/personaldata/${user.uuid}`)
        .status(201)
        .send();
});

app.put('/personaldata/:uuid', validateUUID, (req, res) => {
    let user = { ...(req.body) };
    user.uuid = req.params.uuid;
    users.set(user.uuid, user);
    res .status(200)
        .json(user);
});

app.delete('/personaldata/:uuid', validateUUID, (req, res) => {
    users.delete(req.params.uuid);
    res .status(204)
        .send();
});

app.use((err, req, res, next) => {

    if (
        err instanceof SyntaxError &&
        err.status === 400
    ) {
        return res.status(400).json({
            error: "Client error."
        });
    }

    res .status(500)
        .json({
            "message" : "Error on server."
        });
})

export default app;