package org.example;

import java.sql.Connection;

public class Main {

    public static void main(String[] args) {
        ConnectionUtil dbUtil = new ConnectionUtil();

        Connection conn = dbUtil.getConnection("postgres", "postgres", "harentsoa");

        if (conn != null) {
            System.out.println("Connexion établie dans Main !");
        } else {
            System.out.println("Échec de la connexion dans Main !");
        }
    }
}
