package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import org.arkecosystem.client.http.Client;

/** Base for API resources whose params only apply to the next request. */
abstract class AbstractResource {
    private final Client client;

    private final Map<String, Object> params = new LinkedHashMap<>();

    AbstractResource(Client client) {
        this.client = client;
    }

    void addParam(String name, Object value) {
        this.params.put(name, value);
    }

    Map<String, Object> get(String path) throws IOException {
        this.params.clear();
        return this.client.get(path);
    }

    Map<String, Object> getWithParams(String path) throws IOException {
        return this.client.get(path, takeParams());
    }

    Map<String, Object> post(String path, Map<String, Object> payload) throws IOException {
        this.params.clear();
        return this.client.post(path, payload);
    }

    Map<String, Object> postWithParams(String path) throws IOException {
        return this.client.post(path, takeParams());
    }

    private Map<String, Object> takeParams() {
        Map<String, Object> taken = new LinkedHashMap<>(this.params);
        this.params.clear();
        return taken;
    }
}
