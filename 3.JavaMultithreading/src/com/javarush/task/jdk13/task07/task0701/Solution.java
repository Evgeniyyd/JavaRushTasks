package com.javarush.task.jdk13.task07.task0701;

import java.sql.*;

/* 
task0701
*/

public class Solution {

    public static void main(String[] args) throws Exception {
        String url = "jdbc:mysql://localhost:3306/test";
        String user =  "root";
        String possword =  "root";
        Connection connection = DriverManager.getConnection(url, user, possword);
          connection.close();
    }
}
