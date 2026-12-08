package org.arkecosystem.client.http;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;
import mockwebserver3.RecordedRequest;
import okhttp3.OkHttpClient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ClientTest {
    private MockWebServer server;

    @BeforeEach
    void setUp() throws IOException {
        server = new MockWebServer();
        server.start();
        server.enqueue(new MockResponse.Builder().code(200).body("{\"success\":true}").build());
    }

    @AfterEach
    void tearDown() {
        server.close();
    }

    @Test
    void getSendsParamsAsQueryString() throws Exception {
        Client client = new Client(server.url("/").toString());

        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("missing", null);
        Map<String, Object> actual = client.get("blocks", params);

        RecordedRequest request = server.takeRequest();
        assertTrue((boolean) actual.get("success"));
        assertEquals("/blocks", request.getUrl().encodedPath());
        assertEquals("1", request.getUrl().queryParameter("page"));
        assertEquals(1, request.getUrl().querySize());
    }

    @Test
    void postSendsJsonPayload() throws Exception {
        Client client = new Client(server.url("/").toString());

        Map<String, Object> payload = new HashMap<>();
        payload.put("transactions", "dummy");
        Map<String, Object> actual = client.post("transactions", payload);

        RecordedRequest request = server.takeRequest();
        assertTrue((boolean) actual.get("success"));
        assertEquals("POST", request.getMethod());
        assertEquals("{\"transactions\":\"dummy\"}", request.getBody().utf8());
    }

    @Test
    void setClientReplacesHttpClient() {
        Client client = new Client("https://dummy.com/api/");
        OkHttpClient httpClient = new OkHttpClient();

        client.setClient(httpClient);

        assertSame(httpClient, client.getClient());
    }
}
