package com.joysistvi.s20.discussion;

import java.sql.*;

public class Main {

    static String url = "jdbc:mysql://localhost:3306/studio_db";
    static String username = "root";
    static String password = "";

    public static void main(String[] args) {
        viewAllAlbums();
        viewAllSongs();
        viewAllArchivedAlbums();
        viewAllArchivedSongs();

        // Examples: replace IDs with values from your own database.
        // Uncomment ONE at a time, run, then comment it again.
        // searchAlbum("Cut");
        // searchSong("Bawat");
        // archiveAlbum(5);
        // restoreAlbum(5);
        // archiveSong(4);
        // restoreSong(4);
        // createAlbum("Test Album", 2026, 1);
        // updateAlbum(6, "Updated Album", 2026, 1);
        // createSong("Test Song", "Pop", "3:45", 6);
        // updateSong(6, "Updated Song", "Pop", "3:50", 6);
        // deleteSong(6);
        // deleteAlbum(6);
        viewAlbumById(1);
        // viewSongById(1);
    }

    static Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    static void viewAllArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String name = res.getString("name");

                System.out.printf("%-4d %-20s%n", id, name);
            }

            if (!found) {
                System.out.println("No active artists found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Artists: " + e.getMessage());
        }
    }

    static void createArtist(String name) {
        String query = "INSERT INTO artists (name) VALUES (?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist " + name + " added successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Artist Error: " + e.getMessage());
        }
    }

    static void updateArtist(int id, String newName) {
        String query = "UPDATE artists SET name = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, newName);
            prep.setInt(2, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " updated to " + newName + " successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Update Artist Error: " + e.getMessage());
        }
    }

    static void deleteArtist(int id) {
        String query = "DELETE FROM artists WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " deleted successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Delete Artist Error: " + e.getMessage());
        }
    }

    static void archiveArtist(int id) {
        String query = "UPDATE artists SET is_archived = 1 WHERE id = ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " archived successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo active artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Archive Artist Error: " + e.getMessage());
        }
    }

    static void viewAllArchivedArtists() {
        String query = "SELECT * FROM artists WHERE is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Artists -----");
            System.out.printf("%-4s %-20s%n", "ID", "Name");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String name = res.getString("name");

                System.out.printf("%-4d %-20s%n", id, name);
            }

            if (!found) {
                System.out.println("No archived artists found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Artists Error: " + e.getMessage());
        }
    }

    static void restoreArtist(int id) {
        String query = "UPDATE artists SET is_archived = 0 WHERE id = ? AND is_archived = 1";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nArtist ID " + id + " restored successfully!");
                viewAllArtists();
            } else {
                System.out.println("\nNo archived artist found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Restore Artist Error: " + e.getMessage());
        }
    }

    static void searchArtists(String artistNameKeyword) {
        String query = "SELECT * FROM artists WHERE name LIKE ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + artistNameKeyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Search Results for '" + artistNameKeyword + "' -----");
                System.out.printf("%-4s %-20s%n", "ID", "Name");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String name = res.getString("name");

                    System.out.printf("%-4d %-20s%n", id, name);
                }

                if (!found) {
                    System.out.println("No active artists matched your search.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Artist Error: " + e.getMessage());
        }
    }

    // Albums
    static void viewAllAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Albums -----");
            System.out.printf("%-4s %-22s %-6s %-20s%n", "ID", "Album", "Year", "Artist");

            boolean found = false;

            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String albumName = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-4d %-22s %-6d %-20s%n", id, albumName, year, artistName);
            }

            if (!found) {
                System.out.println("No active albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Albums Error: " + e.getMessage());
        }
    }

    static void createAlbum(String name, int year, int artistId) {
        String query = "INSERT INTO albums (name, year, artist_id) VALUES (?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum " + name + " added successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Album Error: " + e.getMessage());
        }
    }

    static void updateAlbum(int id, String name, int year, int artistId) {
        String query = "UPDATE albums SET name = ?, year = ?, artist_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, name);
            prep.setInt(2, year);
            prep.setInt(3, artistId);
            prep.setInt(4, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " updated successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Update Album Error: " + e.getMessage());
        }
    }

    static void deleteAlbum(int id) {
        String query = "DELETE FROM albums WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " deleted successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Delete Album Error: " + e.getMessage());
        }
    }

    static void searchAlbum(String keyword) {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.name LIKE ? AND albums.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {
            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Search Results for '" + keyword + "' -----");
                System.out.printf("%-4s %-22s %-6s %-20s%n", "ID", "Album", "Year", "Artist");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String albumName = res.getString("name");
                    int year = res.getInt("year");
                    String artistName = res.getString("artist_name");

                    System.out.printf("%-4d %-22s %-6d %-20s%n", id, albumName, year, artistName);
                }

                if (!found) {
                    System.out.println("No active albums matched your search.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Albums Error: " + e.getMessage());
        }
    }


    static void viewAllArchivedAlbums() {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Albums -----");
            System.out.printf("%-4s %-22s %-6s %-20s%n", "ID", "Album", "Year", "Artist");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String albumName = res.getString("name");
                int year = res.getInt("year");
                String artistName = res.getString("artist_name");

                System.out.printf("%-4d %-22s %-6d %-20s%n", id, albumName, year, artistName);
            }

            if (!found) {
                System.out.println("No archived albums found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Albums Error: " + e.getMessage());
        }
    }

    static void archiveAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 1 WHERE id = ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " archived successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo active album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Archive Album Error: " + e.getMessage());
        }
    }

    static void restoreAlbum(int id) {
        String query = "UPDATE albums SET is_archived = 0 WHERE id = ? AND is_archived = 1";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nAlbum ID " + id + " restored successfully!");
                viewAllAlbums();
            } else {
                System.out.println("\nNo archived album found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Restore Album Error: " + e.getMessage());
        }
    }

    static void viewAllSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 0";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Songs -----");
            System.out.printf("%-4s %-25s %-20s %-8s %-9s %-22s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name");

                System.out.printf("%-4d %-25s %-20s %-8s %-9d %-22s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!found) {
                System.out.println("No active songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Songs Error: " + e.getMessage());
        }
    }

    static void createSong(String title, String genre, String length, int albumId) {
        String query = "INSERT INTO songs (title, genre, length, album_id) VALUES (?, ?, ?, ?)";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong " + title + " added successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song was inserted.");
            }

        } catch (SQLException e) {
            System.out.println("Create Song Error: " + e.getMessage());
        }
    }

    static void updateSong(int id, String title, String genre, String length, int albumId) {
        String query = "UPDATE songs SET title = ?, genre = ?, length = ?, album_id = ? WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, title);
            prep.setString(2, genre);
            prep.setString(3, length);
            prep.setInt(4, albumId);
            prep.setInt(5, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " updated successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Update Song Error: " + e.getMessage());
        }
    }

    static void deleteSong(int id) {
        String query = "DELETE FROM songs WHERE id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " deleted successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo song found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Delete Song Error: " + e.getMessage());
        }
    }

    static void searchSong(String keyword) {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.title LIKE ? AND songs.is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setString(1, "%" + keyword + "%");

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Search Results for '" + keyword + "' -----");
                System.out.printf("%-4s %-25s %-20s %-8s %-9s %-22s%n",
                        "ID", "Title", "Genre", "Length", "Archived", "Album");

                boolean found = false;
                while (res.next()) {
                    found = true;
                    int id = res.getInt("id");
                    String title = res.getString("title");
                    String genre = res.getString("genre");
                    String length = res.getString("length");
                    int isArchived = res.getInt("is_archived");
                    String albumName = res.getString("album_name");

                    System.out.printf("%-4d %-25s %-20s %-8s %-9d %-22s%n",
                            id, title, genre, length, isArchived, albumName);
                }

                if (!found) {
                    System.out.println("No active songs matched your search.");
                }
            }

        } catch (SQLException e) {
            System.out.println("Search Songs Error: " + e.getMessage());
        }
    }

    // haba naman neto sir
    static void viewAllArchivedSongs() {
        String query = "SELECT songs.id, songs.title, songs.genre, songs.length, " +
                "songs.is_archived, albums.name AS album_name " +
                "FROM songs " +
                "JOIN albums ON songs.album_id = albums.id " +
                "WHERE songs.is_archived = 1";

        try (Connection conn = connect();
             Statement stmnt = conn.createStatement();
             ResultSet res = stmnt.executeQuery(query)) {

            System.out.println("\n----- Archived Songs -----");
            System.out.printf("%-4s %-25s %-20s %-8s %-9s %-22s%n",
                    "ID", "Title", "Genre", "Length", "Archived", "Album");

            boolean found = false;
            while (res.next()) {
                found = true;
                int id = res.getInt("id");
                String title = res.getString("title");
                String genre = res.getString("genre");
                String length = res.getString("length");
                int isArchived = res.getInt("is_archived");
                String albumName = res.getString("album_name");

                System.out.printf("%-4d %-25s %-20s %-8s %-9d %-22s%n",
                        id, title, genre, length, isArchived, albumName);
            }

            if (!found) {
                System.out.println("No archived songs found.");
            }

        } catch (SQLException e) {
            System.out.println("Read Archived Songs Error: " + e.getMessage());
        }
    }

    static void archiveSong(int id) {
        String query = "UPDATE songs SET is_archived = 1 WHERE id = ? AND is_archived = 0";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " archived successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo active song found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Archive Song Error: " + e.getMessage());
        }
    }

    // apakahabaaaaa
    static void restoreSong(int id) {
        String query = "UPDATE songs SET is_archived = 0 WHERE id = ? AND is_archived = 1";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            int rowsAffected = prep.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("\nSong ID " + id + " restored successfully!");
                viewAllSongs();
            } else {
                System.out.println("\nNo archived song found with ID " + id + ".");
            }

        } catch (SQLException e) {
            System.out.println("Restore Song Error: " + e.getMessage());
        }
    }

    static void viewAlbumById(int id) {
        String query = "SELECT albums.id, albums.name, albums.year, artists.name AS artist_name " +
                "FROM albums " +
                "JOIN artists ON albums.artist_id = artists.id " +
                "WHERE albums.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Album Details for ID '" + id + "' -----");
                System.out.printf("%-4s %-22s %-6s %-20s%n", "ID", "Album", "Year", "Artist");

                if (res.next()) {
                    System.out.printf("%-4d %-22s %-6d %-20s%n",
                            res.getInt("id"),
                            res.getString("name"),
                            res.getInt("year"),
                            res.getString("artist_name"));
                } else {
                    System.out.println("No album found with ID " + id + ".");
                }
            }

        } catch (SQLException e) {
            System.out.println("View Album By ID Error: " + e.getMessage());
        }
    }

    static void viewSongById(int id) {
        String query = "SELECT songs.id, songs.title, songs.genre " +
                "FROM songs " +
                "WHERE songs.id = ?";

        try (Connection conn = connect();
             PreparedStatement prep = conn.prepareStatement(query)) {

            prep.setInt(1, id);

            try (ResultSet res = prep.executeQuery()) {
                System.out.println("\n----- Song Details for ID '" + id + "' -----");
                System.out.printf("%-4s %-25s %-20s%n", "ID", "Title", "Genre");

                if (res.next()) {
                    System.out.printf("%-4d %-25s %-20s%n",
                            res.getInt("id"),
                            res.getString("title"),
                            res.getString("genre"));
                } else {
                    System.out.println("No song found with ID " + id + ".");
                }
            }

        } catch (SQLException e) {
            System.out.println("View Song By ID Error: " + e.getMessage());
        }
    }

    //tapos na sir

    /*
- DML (Data Manipulation Language): INSERT, UPDATE, DELETE (adds, modifies, or removes data).
            Typically uses PreparedStatement (specially with '?' parameters to prevent SQL injection)
            and executeUpdate(). which returns the number of affected rows (int)
- DQL (Data Query Language): SELECT (reads/fetches data from the database).
            Uses executeQuery, which returns a ResultSet.
            Typically uses Statement when there are no parameters.
            Note: Even for SELECT queries, we still use PreparedStatement whenever there are '?' filters (e.g., WHERE name LIKE ? or WHERE id = ?).
     */

}