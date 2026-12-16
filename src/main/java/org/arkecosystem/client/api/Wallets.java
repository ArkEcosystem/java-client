package org.arkecosystem.client.api;

import java.io.IOException;
import java.util.Map;
import org.arkecosystem.client.http.Client;

public class Wallets extends AbstractResource implements SupportsParams<Wallets> {
    public Wallets(Client client) {
        super(client);
    }

    @Override
    public Wallets param(String name, Object value) {
        addParam(name, value);
        return this;
    }

    public Map<String, Object> all() throws IOException {
        return getWithParams("wallets");
    }

    public Map<String, Object> top() throws IOException {
        return getWithParams("wallets/top");
    }

    public Map<String, Object> show(String id) throws IOException {
        return get("wallets/" + id);
    }

    public Map<String, Object> transactions(String id) throws IOException {
        return getWithParams("wallets/" + id + "/transactions");
    }

    public Map<String, Object> sentTransactions(String id) throws IOException {
        return getWithParams("wallets/" + id + "/transactions/sent");
    }

    public Map<String, Object> receivedTransactions(String id) throws IOException {
        return getWithParams("wallets/" + id + "/transactions/received");
    }

    public Map<String, Object> votes(String id) throws IOException {
        return getWithParams("wallets/" + id + "/votes");
    }

    public Map<String, Object> locks(String id) throws IOException {
        return get("wallets/" + id + "/locks");
    }
}
