package com.javarush.task.jdk13.task07.task0706;

import java.sql.*;

/* 
task0706
*/

public class Solution {

    public static void main(String[] args) throws Exception {
        String sql = "SELECT * FROM employee LIMIT 1";
        String url = "jdbc:mysql://localhost:3306/test";
        String user = "root";
        String possword = "root";
        try (Connection connection = DriverManager.getConnection(url, user, possword);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            int count = 1;
            StringBuilder builder = new StringBuilder();
            while (count <= columnCount) {
                String columnTypeName = metaData.getColumnTypeName(count);
                String columnName = metaData.getColumnName(count);
                builder.append(columnName + "(" + columnTypeName + ")" + " ");
                count++;
            }
            System.out.println(builder.toString().trim());
        }
    }
}

