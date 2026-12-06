package com.javarush.task.jdk13.task07.task0707;

import java.sql.*;

/* 
Метод wasNull
*/

public class Solution {

    public static void main(String[] args) throws Exception {
        String sql = "SELEC name,weight FROM employee";
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String possword = "root";
        Connection connection = DriverManager.getConnection(url, user, possword);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        StringBuilder builder = new StringBuilder();
        while (resultSet.next()) {
            String name = resultSet.getString("name");
            String weight = resultSet.getString("weight");
            builder.append(name + " " + weight+" ");
        }
        System.out.print(builder.toString().trim());
    }
}
