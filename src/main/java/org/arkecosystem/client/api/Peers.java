package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Peers extends AbstractResource implements SupportsParams<Peers> {
    public Peers(Client client) {
        super(client);
    }

    @Override
    public Peers param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("peers");
    }

    public Map<String, Object> show(String ip) throws IOException {
        return get("peers/" + ip);
    }
}
