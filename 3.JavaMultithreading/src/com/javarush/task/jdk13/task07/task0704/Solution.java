package com.javarush.task.jdk13.task07.task0704;

import java.sql.*;

/* 
task0704
*/

public class Solution {

    public static void main(String[] args) throws Exception {
        String sql ="SELECT * FROM employee";
        String url = "jdbc:mysql://localhost:3306/test";
        String user =  "root";
        String possword = "root";
        Connection connection = DriverManager.getConnection(url, user, possword);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        while (resultSet.next()){
            String string = resultSet.getString(4);

            System.out.println(string);
        }
        System.out.println();
    }
}
