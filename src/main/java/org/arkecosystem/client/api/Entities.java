package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Entities extends AbstractResource implements SupportsParams<Entities> {
    public Entities(Client client) {
        super(client);
    }

    @Override
    public Entities param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("entities");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("entities/" + id);
    }
}
