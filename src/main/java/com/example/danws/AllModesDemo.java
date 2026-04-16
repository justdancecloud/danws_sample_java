package com.example.danws;

import com.danws.api.DanWebSocketServer;
import com.danws.api.DanWebSocketServer.Mode;

/**
 * Opens one server per mode on consecutive ports and exercises the basic
 * per-mode API, verifying that a consumer can instantiate all four modes
 * using the released dan-websocket artifact from Maven Central.
 */
public class AllModesDemo {
    public static void main(String[] args) throws Exception {
        int basePort = Integer.parseInt(System.getProperty("basePort", "19200"));
        Mode[] modes = {
                Mode.BROADCAST,
                Mode.PRINCIPAL,
                Mode.SESSION_TOPIC,
                Mode.SESSION_PRINCIPAL_TOPIC
        };

        DanWebSocketServer[] servers = new DanWebSocketServer[modes.length];

        for (int i = 0; i < modes.length; i++) {
            int port = basePort + i;
            Mode m = modes[i];
            System.out.printf("[start] %-28s ws://localhost:%d/%n", m, port);
            DanWebSocketServer s = new DanWebSocketServer(port, "/", m, 60_000);
            servers[i] = s;
            exerciseMode(s, m);
            System.out.printf("[ ok  ] %-28s running%n", m);
        }

        System.out.println();
        System.out.println("All 4 modes started. Press Ctrl+C to stop.");

        if (Boolean.getBoolean("exitAfterStart")) {
            for (DanWebSocketServer s : servers) s.close();
            System.out.println("Servers closed (exitAfterStart=true).");
            return;
        }

        Thread.currentThread().join();
    }

    private static void exerciseMode(DanWebSocketServer s, Mode m) {
        switch (m) {
            case BROADCAST -> {
                s.set("welcome", "hello broadcast");
                s.set("tick", 0);
            }
            case PRINCIPAL -> {
                s.principal("alice").set("welcome", "hi alice");
                s.principal("bob").set("score", 42);
            }
            case SESSION_TOPIC -> {
                s.topic().onSubscribe((sess, t) ->
                        System.out.printf("  (session_topic) subscribe %s from %s%n", t.name(), sess.id()));
            }
            case SESSION_PRINCIPAL_TOPIC -> {
                s.enableAuthorization(true);
                s.topic().onSubscribe((sess, t) ->
                        System.out.printf("  (spt) subscribe %s by principal=%s%n", t.name(), sess.principal()));
            }
        }
    }
}
