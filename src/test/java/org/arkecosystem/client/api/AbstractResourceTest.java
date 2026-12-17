package org.arkecosystem.client.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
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
        client = new Client(server.url("/").toString());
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
        assertEquals("/wallets/top", second.getUrl().encodedPath());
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
    void paramsOnlyApplyToTheNextPostBody() throws Exception {
        Locks locks = new Locks(client);

        locks.param("ids", "dummy").searchUnlocked();
        locks.searchUnlocked();

        assertEquals("{\"ids\":\"dummy\"}", server.takeRequest().getBody().utf8());
        assertEquals("{}", server.takeRequest().getBody().utf8());
    }

    @Test
    void postWithPayloadDiscardsQueuedParams() throws Exception {
        Locks locks = new Locks(client);

        Map<String, Object> payload = new HashMap<>();
        payload.put("ids", "dummy");
        locks.param("page", 2).searchUnlocked(payload);
        locks.all();

        assertEquals("{\"ids\":\"dummy\"}", server.takeRequest().getBody().utf8());
        assertEquals(0, server.takeRequest().getUrl().querySize());
    }
}
