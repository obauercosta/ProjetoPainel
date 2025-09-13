package com.escola.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe responsável pela conexão com o banco de dados
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/escola";
    private static final String USER = "root";
    private static final String PASSWORD = "root"; // Altere para sua senha do MySQL

    public static Connection getConnection() throws SQLException {
        try {
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            createTables(connection);
            return connection;
        } catch (SQLException e) {
            System.out.println("Erro ao conectar ao banco de dados: " + e.getMessage());
            throw e;
        }
    }

    private static void createTables(Connection connection) throws SQLException {
        try (Statement stmt = connection.createStatement()) {
            // Criar tabela de cursos
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS cursos (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "nome VARCHAR(100) NOT NULL, " +
                            "descricao TEXT, " +
                            "carga_horaria INT" +
                            ")");

            // Criar tabela de alunos
            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS alunos (" +
                            "id INT AUTO_INCREMENT PRIMARY KEY, " +
                            "nome VARCHAR(100) NOT NULL, " +
                            "cpf VARCHAR(14) NOT NULL UNIQUE, " +
                            "email VARCHAR(100), " +
                            "matricula VARCHAR(20) NOT NULL UNIQUE, " +
                            "curso_id INT, " +
                            "FOREIGN KEY (curso_id) REFERENCES cursos(id)" +
                            ")");
        }
    }
}