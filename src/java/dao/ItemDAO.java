package dao;

import model.Item;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {

    private static final String INSERT_ITEM_SQL = 
            "INSERT INTO items (title, description, location, status, image_path, user_id) VALUES (?, ?, ?, ?, ?, ?)";
    private static final String SELECT_ALL_ITEMS_SQL = 
            "SELECT item_id, title, description, location, status, image_path, upload_date, user_id FROM items ORDER BY upload_date DESC";

    public boolean uploadItem(Item item) {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_ITEM_SQL)) {

            preparedStatement.setString(1, item.getTitle());
            preparedStatement.setString(2, item.getDescription());
            preparedStatement.setString(3, item.getLocation());
            preparedStatement.setString(4, item.getStatus());
            preparedStatement.setString(5, item.getImagePath());
            preparedStatement.setInt(6, item.getUserId());

            return preparedStatement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Item> getAllItems() {
        List<Item> items = new ArrayList<>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SELECT_ALL_ITEMS_SQL);
             ResultSet rs = preparedStatement.executeQuery()) {

            while (rs.next()) {
                Item item = new Item();
                item.setItemId(rs.getInt("item_id"));
                item.setTitle(rs.getString("title"));
                item.setDescription(rs.getString("description"));
                item.setLocation(rs.getString("location"));
                item.setStatus(rs.getString("status"));
                item.setImagePath(rs.getString("image_path"));
                item.setUploadDate(rs.getTimestamp("upload_date"));
                item.setUserId(rs.getInt("user_id"));
                items.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return items;
    }
}