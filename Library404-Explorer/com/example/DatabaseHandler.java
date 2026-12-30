package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class DatabaseHandler {
    private static final String url = "jdbc:mysql://localhost:3306/404booksnotfoundlibrary"; 

    private static final String username = "root"; 

    private static final String password = "password";


    @SuppressWarnings("exports")
    public static Connection getDatabaseConnection() throws SQLException {
        return DriverManager.getConnection(url,username,password);
    } 

    public static ObservableList<Book> fetchBooks() throws SQLException {

        ObservableList<Book> books = FXCollections.observableArrayList();

        String query = "SELECT * FROM book";

        Connection libraryConnection = getDatabaseConnection();

        Statement queryStatement = libraryConnection.createStatement();

        ResultSet booksResultSet = queryStatement.executeQuery(query);

        while (booksResultSet.next()) {
            int id = booksResultSet.getInt("id");
            String title = booksResultSet.getString("title");
            String author = booksResultSet.getString("author");
            int publicationYear = booksResultSet.getInt("publication_year");
            String genre = booksResultSet.getString("genre");
        
            Book book = new Book(id, title, author, publicationYear, genre);
        
            books.add(book);
        }
        
        return books; 

    } 
}
