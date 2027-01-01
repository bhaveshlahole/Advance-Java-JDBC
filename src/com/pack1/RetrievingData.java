package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import static java.lang.Class.forName;
/*
Write a jdbc program to retrieve employee data from database

Table Structure
SQL> DESC EMPJDBC;
 Name                                      Null?    Type
 ----------------------------------------- -------- -------------
 EMPID                                     NOT NULL NUMBER(4)
 EFNAME                                             VARCHAR2(10)
 ELNAME                                             VARCHAR2(10)

* */

public class RetrievingData {
    String driver = "oracle.jdbc.OracleDriver";
    String dburl = "jdbc:oracle:thin:@localhost:1521:xe";
    String uname = "bahvesh";
    String pwd = "*****";

    void connect()
    {
        System.out.println("Creating the Connection ......");
        try{
            // Loading the driver
            forName(driver);
            // Creating Connection
            Connection con = DriverManager.getConnection(dburl,uname,pwd);
            System.out.println("Connection Created ");
            // Creating Statement through connection object
            Statement stm = con.createStatement();
            // executeQuery is used to return value in ResultSet object
            ResultSet rs =  stm.executeQuery("SELECT * FROM EMPJDBC");
            // Cursor is positioned before the line and result set reference is printing the data
            while(rs.next())
            {
                System.out.println(rs.getInt(1)+ " " + rs.getString(2) + " "+ rs.getString(3));
            }
            System.out.println("Data Retried Successfully .....");
            rs.close();
            stm.close();
            con.close();
        }
        catch(Exception e ){
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        RetrievingData obj = new RetrievingData();
        obj.connect();
    }
}
