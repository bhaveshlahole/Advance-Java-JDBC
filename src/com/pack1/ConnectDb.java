package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

import static java.lang.Class.forName;

/*
 * Write a program to create database connection
 * */
public class ConnectDb {

    String driver = "oracle.jdbc.OracleDriver";
    String dbUrl = "jdbc:oracle:thin:@localhost:1521:xe";
    String uName = "bahvesh";
    String pwd = "tiger";

    void connect() {

        System.out.println("Connecting to data base");
        try {
            // Loading the driver into java class
            Class.forName(driver);
            // Creating the connection to the database through DriverManager Class
            Connection con = DriverManager.getConnection(dbUrl, uName, pwd);
            System.out.println("Connection created");
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        ConnectDb obj = new ConnectDb();
        obj.connect();
    }

}
