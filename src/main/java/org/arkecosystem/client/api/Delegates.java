package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Delegates extends AbstractResource implements SupportsParams<Delegates> {
    public Delegates(Client client) {
        super(client);
    }

    @Override
    public Delegates param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("delegates");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("delegates/" + id);
    }

    public Map<String, Object> blocks(String id) throws IOException {
        return getWithParams("delegates/" + id + "/blocks");
    }

    public Map<String, Object> voters(String id) throws IOException {
        return getWithParams("delegates/" + id + "/voters");
    }
}
