package com.javarush.task.jdk13.task07.task0705;

import java.sql.*;

/* 
task0705
*/

public class Solution {

    public static void main(String[] args) throws Exception {
        String sql = "SELECT MIN(age) FROM employee";
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String possword = "root";
        try (Connection connection = DriverManager.getConnection(url, user, possword);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

                while (resultSet.next()) {
                    int anInt = resultSet.getInt(1);
                    System.out.println(anInt);
                }

            }
        }
    }