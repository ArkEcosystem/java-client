package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Transactions extends AbstractResource implements SupportsParams<Transactions> {
    public Transactions(Client client) {
        super(client);
    }

    @Override
    public Transactions param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("transactions");
    }

    public Map<String, Object> create(List<String> transactions) throws IOException {
        Map<String, Object> params = new HashMap<>();
        params.put("transactions", transactions);
        this.client.withApi("transactions");
        return post("transactions", params);
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("transactions/" + id);
    }

    public Map<String, Object> allUnconfirmed() throws IOException {
        return getWithParams("transactions/unconfirmed");
    }

    public Map<String, Object> showUnconfirmed(String id) throws IOException {
        return get("transactions/unconfirmed/" + id);
    }

    public Map<String, Object> types() throws IOException {
        return get("transactions/types");
    }

    public Map<String, Object> schemas() throws IOException {
        return get("transactions/schemas");
    }

    public Map<String, Object> fees() throws IOException {
        return get("transactions/fees");
    }
}
