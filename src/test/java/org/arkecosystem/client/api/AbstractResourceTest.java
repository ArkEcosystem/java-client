package org.arkecosystem.client.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;
import mockwebserver3.RecordedRequest;
import org.arkecosystem.client.http.Client;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AbstractResourceTest {
    private MockWebServer server;
    private Client client;

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();
        for (int i = 0; i < 2; i++) {
            server.enqueue(new MockResponse.Builder().code(200).body("{\"success\":true}").build());
        }

        Map<String, String> hosts = new HashMap<>();
        hosts.put("api", server.url("/api").toString());
        hosts.put("transactions", server.url("/tx").toString());
        client = new Client(hosts);
    }

    @AfterEach
    void tearDown() {
        server.close();
    }

    @Test
    void paramsOnlyApplyToTheNextRequest() throws Exception {
        Wallets wallets = new Wallets(client);

        wallets.param("page", 2).all();
        wallets.top();

        RecordedRequest first = server.takeRequest();
        RecordedRequest second = server.takeRequest();
        assertEquals("2", first.getUrl().queryParameter("page"));
        assertEquals("/api/wallets/top", second.getUrl().encodedPath());
        assertEquals(0, second.getUrl().querySize());
    }

    @Test
    void requestWithoutParamsDiscardsQueuedParams() throws Exception {
        Wallets wallets = new Wallets(client);

        wallets.param("page", 2).show("dummy");
        wallets.all();

        RecordedRequest first = server.takeRequest();
        RecordedRequest second = server.takeRequest();
        assertEquals(0, first.getUrl().querySize());
        assertEquals(0, second.getUrl().querySize());
    }

    @Test
    void postDiscardsQueuedParams() throws Exception {
        Transactions transactions = new Transactions(client);

        transactions.param("page", 2).create(Collections.singletonList("dummy"));
        transactions.all();

        RecordedRequest first = server.takeRequest();
        RecordedRequest second = server.takeRequest();
        assertEquals("/tx/transactions", first.getUrl().encodedPath());
        assertEquals("{\"transactions\":[\"dummy\"]}", first.getBody().utf8());
        assertEquals("/api/transactions", second.getUrl().encodedPath());
        assertEquals(0, second.getUrl().querySize());
    }
}
