package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Votes extends AbstractResource implements SupportsParams<Votes> {
    public Votes(Client client) {
        super(client);
    }

    @Override
    public Votes param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("votes");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("votes/" + id);
    }
}
