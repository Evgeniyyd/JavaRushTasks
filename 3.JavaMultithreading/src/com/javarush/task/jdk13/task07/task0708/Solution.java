package com.javarush.task.jdk13.task07.task0708;

import java.sql.*;
import java.time.LocalDateTime;


/* 
Получение даты
*/

public class Solution {

    public static void main(String[] args) throws Exception {
       String sql ="SELECT name,created FROM employee";
       String url = "jdbc:mysql://localhost:3306/test";
       String user = "root";
       String password = "root";
        Connection connection = DriverManager.getConnection(url, user, password);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(sql);
        StringBuilder builder = new StringBuilder();
        while (resultSet.next()){
            Timestamp created = resultSet.getTimestamp("created");
            String name = resultSet.getString("name");
            LocalDateTime localDateTime = null;
            if (created != null){
                localDateTime = created.toLocalDateTime();
            }
            builder.append(name+" "+ localDateTime+" ");
        }
        System.out.println(builder.toString().trim());
    }
}
