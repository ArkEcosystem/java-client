package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Blocks extends AbstractResource implements SupportsParams<Blocks> {
    public Blocks(Client client) {
        super(client);
    }

    @Override
    public Blocks param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("blocks");
    }

    public Map<String, Object> first() throws IOException {
        return get("blocks/first");
    }

    public Map<String, Object> last() throws IOException {
        return get("blocks/last");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("blocks/" + id);
    }

    public Map<String, Object> transactions(String id) throws IOException {
        return getWithParams("blocks/" + id + "/transactions");
    }
}
