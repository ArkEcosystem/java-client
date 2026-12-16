package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Rounds extends AbstractResource implements SupportsParams<Rounds> {
    public Rounds(Client client) {
        super(client);
    }

    @Override
    public Rounds param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> delegates(int id) throws IOException {
        return get("rounds/" + id + "/delegates");
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("rounds");
    }

    public Map<String, Object> show(int roundId) throws IOException {
        return get("rounds/" + roundId);
    }
}
