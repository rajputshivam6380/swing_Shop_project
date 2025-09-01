package com.CONTROLLER;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        try {
            MyProject app = new MyProject();
            app.setVisible(true); // ✅ Show the UI
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
