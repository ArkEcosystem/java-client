package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class ApiNodes extends AbstractResource implements SupportsParams<ApiNodes> {
    public ApiNodes(Client client) {
        super(client);
    }

    @Override
    public ApiNodes param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("api-nodes");
    }
}
