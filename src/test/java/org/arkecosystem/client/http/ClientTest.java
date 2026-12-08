package org.arkecosystem.client.http;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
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
    }

    @AfterEach
    void tearDown() {
        server.close();
    }

    private void enqueueSuccess() {
        server.enqueue(new MockResponse.Builder().code(200).body("{\"success\":true}").build());
    }

    @Test
    void getAppendsPathToHostWithoutTrailingSlash() throws Exception {
        enqueueSuccess();
        Client client = new Client(server.url("/api").toString());

        Map<String, Object> actual = client.get("blocks");

        assertTrue((boolean) actual.get("success"));
        assertEquals("/api/blocks", server.takeRequest().getUrl().encodedPath());
    }

    @Test
    void getAppendsPathToHostWithTrailingSlash() throws Exception {
        enqueueSuccess();
        Client client = new Client(server.url("/api/").toString());

        client.get("blocks");

        assertEquals("/api/blocks", server.takeRequest().getUrl().encodedPath());
    }

    @Test
    void getSendsParamsAsQueryString() throws Exception {
        enqueueSuccess();
        Client client = new Client(server.url("/api").toString());

        Map<String, Object> params = new HashMap<>();
        params.put("page", 1);
        params.put("missing", null);
        client.get("blocks", params);

        RecordedRequest request = server.takeRequest();
        assertEquals("1", request.getUrl().queryParameter("page"));
        assertEquals(1, request.getUrl().querySize());
    }

    @Test
    void postSendsJsonPayload() throws Exception {
        enqueueSuccess();
        Client client = new Client(server.url("/api").toString());

        Map<String, Object> payload = new HashMap<>();
        payload.put("transactions", "dummy");
        Map<String, Object> actual = client.post("transactions", payload);

        RecordedRequest request = server.takeRequest();
        assertTrue((boolean) actual.get("success"));
        assertEquals("POST", request.getMethod());
        assertEquals("{\"transactions\":\"dummy\"}", request.getBody().utf8());
    }

    @Test
    void withApiUsesHostForOneRequestOnly() throws Exception {
        enqueueSuccess();
        enqueueSuccess();

        Map<String, String> hosts = new HashMap<>();
        hosts.put("api", server.url("/api").toString());
        hosts.put("transactions", server.url("/tx").toString());
        Client client = new Client(hosts);

        client.withApi("transactions").get("configuration");
        client.get("configuration");

        assertEquals("/tx/configuration", server.takeRequest().getUrl().encodedPath());
        assertEquals("/api/configuration", server.takeRequest().getUrl().encodedPath());
    }

    @Test
    void setClientReplacesHttpClient() {
        Client client = new Client("https://dummy.com/api");
        OkHttpClient httpClient = new OkHttpClient();

        client.setClient(httpClient);

        assertSame(httpClient, client.getClient());
    }

    @Test
    void setHostAcceptsTransactionsAndEvmTypes() {
        Client client = new Client("https://dummy.com/api");

        client.setHost("https://dummy.com/tx", "transactions");
        client.setHost("https://dummy.com/evm", "evm");

        assertEquals("https://dummy.com/tx", client.getHosts().get("transactions"));
        assertEquals("https://dummy.com/evm", client.getHosts().get("evm"));
    }

    @Test
    void doesNotAcceptHostsWithInvalidType() {
        Map<String, String> hosts = new HashMap<>();
        hosts.put("api", "https://dummy.com/api");
        hosts.put("other", "https://dummy.com/other");

        assertThrows(IllegalArgumentException.class, () -> new Client(hosts));
    }

    @Test
    void doesNotAcceptHostsOfInvalidFormat() {
        assertThrows(IllegalArgumentException.class, () -> new Client(123));
    }
}
