package com;

import java.sql.*;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {
        try (Connection conn = DBConnect.connect()) {
            System.out.println("Подключено к базе данных.");

            DBCarService service = new DBCarService();
            service.showAllCars(conn);
            System.out.println();
            service.showManufacturers(conn);
            System.out.println();
            service.showManufacturersWithCount(conn);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}


