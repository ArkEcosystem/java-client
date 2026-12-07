package org.arkecosystem.client;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.HashMap;
import mockwebserver3.MockResponse;
import mockwebserver3.MockWebServer;

public class MockHelper {
    public static Connection connection() {
        MockWebServer mockServer = new MockWebServer();

        try {
            mockServer.start();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }

        HashMap<String, Object> map = new HashMap<>();
        map.put("host", mockServer.url("/").toString());
        Connection connection = new Connection(map);

        MockResponse mockedResponse =
                new MockResponse.Builder().code(200).body("{\"success\":true}").build();

        mockServer.enqueue(mockedResponse);

        return connection;
    }
}
