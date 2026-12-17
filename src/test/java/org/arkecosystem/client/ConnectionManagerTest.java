package org.arkecosystem.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.HashMap;
import org.arkecosystem.client.api.Api;
import org.junit.jupiter.api.Test;

public class ConnectionManagerTest {
    @Test
    public void connect() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        manager.connect(map);
        assertEquals(1, manager.getConnections().size());
    }

    @Test
    public void disconnect() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        manager.connect(map);
        assertEquals(1, manager.getConnections().size());
        manager.disconnect();
        assertEquals(0, manager.getConnections().size());
    }

    @Test
    public void connection() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        manager.connect(map);
        Connection connection = manager.connection("main");
        assertNotNull(connection);
        assertEquals(Api.class, connection.api().getClass());
    }

    @Test
    public void shouldThrowIfConnectionAlreadyExists() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        manager.connect(map);

        assertThrows(IllegalArgumentException.class, () -> manager.connect(map));
    }

    @Test
    public void shouldThrowIfConnectionDoesNotExist() {
        ConnectionManager manager = new ConnectionManager();

        assertThrows(IllegalArgumentException.class, () -> manager.connection("missing"));
    }

    @Test
    public void connectionUsesDefaultConnection() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        Connection connection = manager.connect(map, "dummy");
        manager.setDefaultConnection("dummy");

        assertSame(connection, manager.connection());
        assertSame(connection, manager.connection(""));
    }

    @Test
    public void disconnectUsesDefaultConnectionWhenNameIsEmpty() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        ConnectionManager manager = new ConnectionManager();
        manager.connect(map);
        manager.disconnect("");

        assertEquals(0, manager.getConnections().size());
    }

    @Test
    public void getDefaultConnection() {
        ConnectionManager manager = new ConnectionManager();
        String actual = manager.getDefaultConnection();
        assertEquals("main", actual);
    }

    @Test
    public void setDefaultConnection() {
        ConnectionManager manager = new ConnectionManager();
        assertEquals("main", manager.getDefaultConnection());
        manager.setDefaultConnection("dummy");
        assertEquals("dummy", manager.getDefaultConnection());
    }

    @Test
    public void getConnections() {
        ConnectionManager manager = new ConnectionManager();

        HashMap<String, Object> map = new HashMap<>();
        map.put("host", "dummy");

        Connection connection1 = manager.connect(map);
        assertNotNull(connection1);

        map = new HashMap<>();
        map.put("host", "dummy");

        Connection connection2 = manager.connect(map, "backup");
        assertNotNull(connection2);

        assertEquals(2, manager.getConnections().size());
        manager.disconnect();
        manager.disconnect("backup");
        assertEquals(0, manager.getConnections().size());
    }
}
