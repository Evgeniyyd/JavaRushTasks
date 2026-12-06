package com.javarush.task.jdk13.task07.task0703;

import java.sql.*;

/* 
task0703
*/

public class Solution {
    public static void main(String[] args) throws Exception {
        String request = "SELECT * FROM employee";
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String possword = "root";
        Connection connection = DriverManager.getConnection(url, user, possword);
        Statement statement = connection.createStatement();
        ResultSet resultSet = statement.executeQuery(request);
        ResultSetMetaData metaData = resultSet.getMetaData();
        int columnCount = metaData.getColumnCount();

        while (resultSet.next()) {
            int count =1;
            while (count <= columnCount){
                System.out.print(resultSet.getString(count)+" ");
                count++;
            }
            System.out.println();
        }
        connection.close();
        statement.close();
    }
}
