package main;

import com.formdev.flatlaf.FlatLightLaf;
import ui.LoginFrame;
import websocket.RealtimeServer;

import javax.swing.*;

public class MainApp {

    private static final int WS_PORT = 8887;

    public static void main(String[] args) {

        if (isPortAvailable(WS_PORT)) {
            new Thread(() -> {
                RealtimeServer server = new RealtimeServer();
                server.start();
            }).start();
        }

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(LoginFrame::new);
    }

    private static boolean isPortAvailable(int port) {
        try (java.net.ServerSocket socket = new java.net.ServerSocket(port)) {
            socket.setReuseAddress(true);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}