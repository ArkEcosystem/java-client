package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Locks extends AbstractResource implements SupportsParams<Locks> {
    public Locks(Client client) {
        super(client);
    }

    @Override
    public Locks param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("locks");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("locks/" + id);
    }

    public Map<String, Object> searchUnlocked() throws IOException {
        return postWithParams("locks/unlocked");
    }

    public Map<String, Object> searchUnlocked(Map<String, Object> parameters) throws IOException {
        return post("locks/unlocked", parameters);
    }
}
