package org.arkecosystem.client;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import java.util.Map;
import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;

public class MockHelper {
    public static ArkClient client() {
        MockWebServer mockServer = new MockWebServer();

        try {
            mockServer.start();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        Map<String, String> hosts = new HashMap<>();
        hosts.put("api", mockServer.url("/api").toString());
        hosts.put("transactions", mockServer.url("/transactions").toString());
        hosts.put("evm", mockServer.url("/evm").toString());

        ArkClient client = new ArkClient(hosts);

        MockResponse mockedResponse =
                new MockResponse.Builder().code(200).body("{\"success\":true}").build();

        mockServer.enqueue(mockedResponse);

        return client;
    }
}
