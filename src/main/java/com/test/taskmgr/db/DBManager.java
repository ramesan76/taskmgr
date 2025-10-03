package com.test.taskmgr.db;

import java.sql.Connection;
import java.sql.Statement;

public class DBManager {

	public static final String DB_URL = String.format("jdbc:sqlite:%s", System.getProperty("db.file", "taskmgr.db"));
	
	/** Establishes and returns a connection to the SQLite database.
	 * 
	 * @return Connection object to the SQLite database
	 */
	public static Connection getConnection() {
		try {
			Class.forName("org.sqlite.JDBC");
			return java.sql.DriverManager.getConnection(DB_URL);
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}
	
	/** Initializes the database by creating the necessary tables if they do not exist.
	 * 
	 */
	public static void intializeDB() {
		System.out.println("Initializing database...");
		try (Connection conn = getConnection();
				Statement stmt = conn.createStatement()) {
			String sql = "CREATE TABLE IF NOT EXISTS tasks (" +
					"id INTEGER PRIMARY KEY AUTOINCREMENT," +
					"title TEXT NOT NULL," +
					"description TEXT," +
					"status TEXT NOT NULL CHECK( status in ('pending', 'completed'))" +
					");";
			stmt.execute(sql);
			System.out.println("Database initialized successfully.");
		}	catch(Exception e) {
			e.printStackTrace();
			throw new RuntimeException(e);
		}
	}
}
