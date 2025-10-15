package com;

import java.sql.*;
import java.util.Scanner;

public class DBCarService {

    private final Scanner scanner = new Scanner(System.in);

    // 1. Показать все автомобили
    public void showAllCars(Connection con) throws SQLException {

        String sql = "SELECT * FROM Cars";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("Все автомобили:");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %.1f | %d | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("manufacturer"),
                        rs.getString("model"),
                        rs.getDouble("engine_volume"),
                        rs.getInt("year"),
                        rs.getString("color"),
                        rs.getString("body_type"));
            }
        }
    }

    // 2. Показать всех производителей
    public void showManufacturers(Connection con) throws SQLException {
        String sql = "SELECT DISTINCT manufacturer FROM Cars";

        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            System.out.println("Производители:");
            while (rs.next()) {
                System.out.println(rs.getString("manufacturer"));
            }
        }

    }

    // 3. Показать производителей и количество автомобилей
    public void showManufacturersWithCount(Connection conn) throws SQLException {
        String sql = """
                SELECT manufacturer, COUNT(*) AS total
                FROM cars
                GROUP BY manufacturer
                """;
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("Производители и количество авто:");
            while (rs.next()) {
                System.out.printf("%s — %d%n",
                        rs.getString("manufacturer"),
                        rs.getInt("total"));
            }
        }
    }

    // Задание 3 — производитель с наибольшим числом автомобилей
    public void showTopManufacturer(Connection con) throws SQLException {
        String sql = """
                SELECT manufacturer, COUNT(*) AS total
                FROM cars
                GROUP BY manufacturer
                ORDER BY total DESC
                LIMIT 1
                """;
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                System.out.printf("Больше всего автомобилей у: %s (%d шт.)%n",
                        rs.getString("manufacturer"), rs.getInt("total"));
            }
        }
    }

    // Задание 4 — все авто конкретного производителя
    public void showCarsByManufacturer(Connection con) throws SQLException {
        System.out.print("Введите производителя: ");
        String manufacturer = scanner.nextLine();

        String sql = "SELECT * FROM cars WHERE manufacturer = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, manufacturer);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.printf("Автомобили производителя %s:%n", manufacturer);
                while (rs.next()) {
                    System.out.printf("%s | %.1f | %d | %s | %s%n",
                            rs.getString("model"),
                            rs.getDouble("engine_volume"),
                            rs.getInt("year"),
                            rs.getString("color"),
                            rs.getString("body_type"));
                }
            }
        }
    }

    // Задание 5 — добавление новой строки
    public void addCar(Connection con) throws SQLException {
        System.out.println("Добавление автомобиля:");
        System.out.print("Производитель: ");
        String manufacturer = scanner.nextLine();
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        System.out.print("Объем двигателя: ");
        double engine = Double.parseDouble(scanner.nextLine());
        System.out.print("Год выпуска: ");
        int year = Integer.parseInt(scanner.nextLine());
        System.out.print("Цвет: ");
        String color = scanner.nextLine();
        System.out.print("Тип кузова (седан/хэтчбек/универсал): ");
        String body = scanner.nextLine();

        String sql = """
                INSERT INTO cars (manufacturer, model, engine_volume, year, color, body_type)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, manufacturer);
            ps.setString(2, model);
            ps.setDouble(3, engine);
            ps.setInt(4, year);
            ps.setString(5, color);
            ps.setString(6, body);
            ps.executeUpdate();
            System.out.println("✅ Автомобиль добавлен.");
        }
    }

}


