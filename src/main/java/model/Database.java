package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static final String URL = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://localhost:3306/railway_db?useSSL=false&allowPublicKeyRetrieval=true"
                    + "&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("DB_PASSWORD", "root");

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL Driver not found", e);
        }
    }

    private static Connection getConnection() throws SQLException {
        Connection c = DriverManager.getConnection(URL, USER, PASSWORD);
        c.setAutoCommit(false);   // отключаем автоматическую фиксацию
        return c;
    }

    // ==================== USER METHODS ====================

    public static User getUserByLogin(String login) throws SQLException {
        String sql = "SELECT * FROM users WHERE login = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, login);
            r = s.executeQuery();
            User result = null;
            if (r.next()) {
                result = extractUser(r);
            }
            c.commit();
            return result;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static List<User> getAllUsers() throws SQLException {
        String sql = "SELECT * FROM users ORDER BY id";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            List<User> users = new ArrayList<>();
            while (r.next()) {
                users.add(extractUser(r));
            }
            c.commit();
            return users;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void createUser(User user) throws SQLException {
        String sql = "INSERT INTO users (login, password, full_name, role) VALUES (?, ?, ?, ?)";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            s.setString(1, user.getLogin());
            s.setString(2, user.getPassword());
            s.setString(3, user.getFullName());
            s.setString(4, user.getRole());
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void updateUser(User user) throws SQLException {
        String sql = "UPDATE users SET login = ?, full_name = ?, role = ? WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, user.getLogin());
            s.setString(2, user.getFullName());
            s.setString(3, user.getRole());
            s.setInt(4, user.getId());
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void updateUserPassword(int userId, String password) throws SQLException {
        String sql = "UPDATE users SET password = ? WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setString(1, password);
            s.setInt(2, userId);
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    // ==================== WAGON METHODS ====================

    public static List<Wagon> getAllWagons() throws SQLException {
        String sql = "SELECT * FROM wagons ORDER BY number";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            List<Wagon> wagons = new ArrayList<>();
            while (r.next()) {
                wagons.add(extractWagon(r));
            }
            c.commit();
            return wagons;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static Wagon getWagonById(int id) throws SQLException {
        String sql = "SELECT * FROM wagons WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            r = s.executeQuery();
            Wagon result = null;
            if (r.next()) {
                result = extractWagon(r);
            }
            c.commit();
            return result;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static Wagon getWagonByNumber(int number) throws SQLException {
        String sql = "SELECT * FROM wagons WHERE number = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, number);
            r = s.executeQuery();
            Wagon result = null;
            if (r.next()) {
                result = extractWagon(r);
            }
            c.commit();
            return result;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void createWagon(Wagon wagon) throws SQLException {
        String sql = "INSERT INTO wagons (number, type, seats, free_seats, conductor_name, is_non_smoking, base_price, total_revenue) VALUES (?, ?, ?, ?, ?, ?, ?, 0)";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            s.setInt(1, wagon.getNumber());
            s.setString(2, wagon.getType());
            s.setInt(3, wagon.getSeats());
            s.setInt(4, wagon.getFreeSeats());
            s.setString(5, wagon.getConductorName());
            s.setBoolean(6, wagon.isNonSmoking());
            s.setDouble(7, wagon.getBasePrice());
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void updateWagon(Wagon wagon) throws SQLException {
        String sql = "UPDATE wagons SET number = ?, type = ?, seats = ?, free_seats = ?, conductor_name = ?, is_non_smoking = ?, base_price = ? WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, wagon.getNumber());
            s.setString(2, wagon.getType());
            s.setInt(3, wagon.getSeats());
            s.setInt(4, wagon.getFreeSeats());
            s.setString(5, wagon.getConductorName());
            s.setBoolean(6, wagon.isNonSmoking());
            s.setDouble(7, wagon.getBasePrice());
            s.setInt(8, wagon.getId());
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void deleteWagon(int id) throws SQLException {
        String sql = "DELETE FROM wagons WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    // ==================== TICKET METHODS ====================

    public static List<Ticket> getTicketsByWagon(int wagonId) throws SQLException {
        String sql = "SELECT t.*, w.number as wagon_number, u.full_name as purchased_by_name " +
                "FROM tickets t " +
                "JOIN wagons w ON t.wagon_id = w.id " +
                "LEFT JOIN users u ON t.purchased_by = u.id " +
                "WHERE t.wagon_id = ? " +
                "ORDER BY t.seat_number";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, wagonId);
            r = s.executeQuery();
            List<Ticket> tickets = new ArrayList<>();
            while (r.next()) {
                tickets.add(extractTicket(r));
            }
            c.commit();
            return tickets;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static List<Ticket> getAllTickets() throws SQLException {
        String sql = "SELECT t.*, w.number as wagon_number, u.full_name as purchased_by_name " +
                "FROM tickets t " +
                "JOIN wagons w ON t.wagon_id = w.id " +
                "LEFT JOIN users u ON t.purchased_by = u.id " +
                "ORDER BY t.id DESC";
        Connection c = null;
        Statement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.createStatement();
            r = s.executeQuery(sql);
            List<Ticket> tickets = new ArrayList<>();
            while (r.next()) {
                tickets.add(extractTicket(r));
            }
            c.commit();
            return tickets;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static Ticket getTicketById(int id) throws SQLException {
        String sql = "SELECT t.*, w.number as wagon_number, u.full_name as purchased_by_name " +
                "FROM tickets t " +
                "JOIN wagons w ON t.wagon_id = w.id " +
                "LEFT JOIN users u ON t.purchased_by = u.id " +
                "WHERE t.id = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            r = s.executeQuery();
            Ticket result = null;
            if (r.next()) {
                result = extractTicket(r);
            }
            c.commit();
            return result;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static boolean isSeatAvailable(int wagonId, int seatNumber) throws SQLException {
        String sql = "SELECT COUNT(*) FROM tickets WHERE wagon_id = ? AND seat_number = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, wagonId);
            s.setInt(2, seatNumber);
            r = s.executeQuery();
            r.next();
            boolean available = r.getInt(1) == 0;
            c.commit();
            return available;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void createTicket(Ticket ticket) throws SQLException {
        String sql = "INSERT INTO tickets (wagon_id, seat_number, is_child, includes_luggage, final_price, passenger_name, purchased_by) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet keys = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            s.setInt(1, ticket.getWagonId());
            s.setInt(2, ticket.getSeatNumber());
            s.setBoolean(3, ticket.isChild());
            s.setBoolean(4, ticket.isIncludesLuggage());
            s.setDouble(5, ticket.getFinalPrice());
            s.setString(6, ticket.getPassengerName());
            s.setInt(7, ticket.getPurchasedBy());
            s.executeUpdate();

            keys = s.getGeneratedKeys();
            if (keys.next()) {
                ticket.setId(keys.getInt(1));
            }
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { keys.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void updateTicket(Ticket ticket) throws SQLException {
        String sql = "UPDATE tickets SET seat_number = ?, is_child = ?, includes_luggage = ?, final_price = ?, passenger_name = ? WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, ticket.getSeatNumber());
            s.setBoolean(2, ticket.isChild());
            s.setBoolean(3, ticket.isIncludesLuggage());
            s.setDouble(4, ticket.getFinalPrice());
            s.setString(5, ticket.getPassengerName());
            s.setInt(6, ticket.getId());
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static void deleteTicket(int id) throws SQLException {
        String sql = "DELETE FROM tickets WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, id);
            s.executeUpdate();
            c.commit();
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    public static int getAvailableSeatsCount(int wagonId) throws SQLException {
        String sql = "SELECT free_seats FROM wagons WHERE id = ?";
        Connection c = null;
        PreparedStatement s = null;
        ResultSet r = null;
        try {
            c = getConnection();
            s = c.prepareStatement(sql);
            s.setInt(1, wagonId);
            r = s.executeQuery();
            r.next();
            int count = r.getInt(1);
            c.commit();
            return count;
        } catch (SQLException e) {
            try { c.rollback(); } catch (NullPointerException | SQLException e1) {}
            throw e;
        } finally {
            try { r.close(); } catch (NullPointerException | SQLException e) {}
            try { s.close(); } catch (NullPointerException | SQLException e) {}
            try { c.close(); } catch (NullPointerException | SQLException e) {}
        }
    }

    // ==================== HELPER METHODS ====================

    private static User extractUser(ResultSet r) throws SQLException {
        return new User(
                r.getInt("id"),
                r.getString("login"),
                r.getString("password"),
                r.getString("full_name"),
                r.getString("role"),
                r.getString("created_at")
        );
    }

    private static Wagon extractWagon(ResultSet r) throws SQLException {
        Wagon w = new Wagon();
        w.setId(r.getInt("id"));
        w.setNumber(r.getInt("number"));
        w.setType(r.getString("type"));
        w.setSeats(r.getInt("seats"));
        w.setFreeSeats(r.getInt("free_seats"));
        w.setConductorName(r.getString("conductor_name"));
        w.setNonSmoking(r.getBoolean("is_non_smoking"));
        w.setBasePrice(r.getDouble("base_price"));
        w.setTotalRevenue(r.getDouble("total_revenue"));
        return w;
    }

    private static Ticket extractTicket(ResultSet r) throws SQLException {
        Ticket t = new Ticket();
        t.setId(r.getInt("id"));
        t.setWagonId(r.getInt("wagon_id"));
        t.setWagonNumber(r.getInt("wagon_number"));
        t.setSeatNumber(r.getInt("seat_number"));
        t.setChild(r.getBoolean("is_child"));
        t.setIncludesLuggage(r.getBoolean("includes_luggage"));
        t.setFinalPrice(r.getDouble("final_price"));
        t.setPassengerName(r.getString("passenger_name"));
        t.setPurchasedAt(r.getString("purchased_at"));
        t.setPurchasedBy(r.getInt("purchased_by"));
        t.setPurchasedByName(r.getString("purchased_by_name"));
        return t;
    }
}
