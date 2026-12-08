
package bizvoyage;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class HotelList extends JFrame {

    private JTable hotelTable;
    private DefaultTableModel tableModel;

    private JTextField nameField;
    private JTextField cityField;
    private JTextField countryField;
    private JTextField priceField;
    private JTextField starsField;

    private JCheckBox meetingRoomBox;
    private JCheckBox coworkingBox;

    public HotelList() {

        setTitle("BizVoyage - Hotel Management - ESEN LAZARYAN - 2444450 - Group 1364");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        createMenu();

        String[] columns = {
            "Hotel ID", "Hotel Name", "City", "Country",
            "Price Per Night", "Star Rating",
            "Meeting Room", "Coworking"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        hotelTable = new JTable(tableModel);
        add(new JScrollPane(hotelTable), BorderLayout.CENTER);

        JPanel inputPanel = new JPanel(new GridLayout(5, 4, 5, 5));

        nameField = new JTextField();
        cityField = new JTextField();
        countryField = new JTextField();
        priceField = new JTextField();
        starsField = new JTextField();

        meetingRoomBox = new JCheckBox("Meeting Room");
        coworkingBox = new JCheckBox("Coworking");

        inputPanel.add(new JLabel("Hotel Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("City:"));
        inputPanel.add(cityField);

        inputPanel.add(new JLabel("Country:"));
        inputPanel.add(countryField);
        inputPanel.add(new JLabel("Price Per Night:"));
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Star Rating:"));
        inputPanel.add(starsField);
        inputPanel.add(meetingRoomBox);
        inputPanel.add(coworkingBox);

        JButton addButton = new JButton("Add Hotel");
        JButton updateButton = new JButton("Update Hotel");
        JButton deleteButton = new JButton("Delete Hotel");

        inputPanel.add(addButton);
        inputPanel.add(updateButton);
        inputPanel.add(deleteButton);

        addButton.addActionListener(e -> addHotel());
        updateButton.addActionListener(e -> updateHotel());
        deleteButton.addActionListener(e -> deleteHotel());

        hotelTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelectedHotel();
            }
        });

        add(inputPanel, BorderLayout.SOUTH);

        loadHotels();

        setVisible(true);
    }

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu hotelMenu = new JMenu("Hotel");
        JMenu helpMenu = new JMenu("Help");

        JMenuItem listItem = new JMenuItem("Hotel List");
        JMenuItem addItem = new JMenuItem("Add Hotel");
        JMenuItem refreshItem = new JMenuItem("Refresh");
        JMenuItem exitItem = new JMenuItem("Exit");
        JMenuItem aboutItem = new JMenuItem("About BizVoyage");

        listItem.addActionListener(e -> {
            loadHotels();
            JOptionPane.showMessageDialog(
                this, "Hotel list displayed."
            );
        });

        addItem.addActionListener(e -> {
            nameField.requestFocusInWindow();
        });

        refreshItem.addActionListener(e -> loadHotels());

        exitItem.addActionListener(e -> {
            int answer = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit",
                JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        aboutItem.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this,
                "BizVoyage Hotel Management System\nJava Swing and SQL Server"
            )
        );

        hotelMenu.add(listItem);
        hotelMenu.add(addItem);
        hotelMenu.add(refreshItem);
        hotelMenu.addSeparator();
        hotelMenu.add(exitItem);

        helpMenu.add(aboutItem);

        menuBar.add(hotelMenu);
        menuBar.add(helpMenu);

        setJMenuBar(menuBar);
    }

    private void loadHotels() {

        String sql = "SELECT HotelID, HotelName, City, Country, "
                   + "PricePerNight, StarRating, HasMeetingRoom, "
                   + "HasCoworking FROM dbo.Hotels ORDER BY HotelID";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()
        ) {

            tableModel.setRowCount(0);

            while (resultSet.next()) {

                Object[] row = {
                    resultSet.getInt("HotelID"),
                    resultSet.getString("HotelName"),
                    resultSet.getString("City"),
                    resultSet.getString("Country"),
                    resultSet.getBigDecimal("PricePerNight"),
                    resultSet.getInt("StarRating"),
                    resultSet.getBoolean("HasMeetingRoom"),
                    resultSet.getBoolean("HasCoworking")
                };

                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void showSelectedHotel() {

        int selectedRow = hotelTable.getSelectedRow();

        if (selectedRow == -1) {
            return;
        }

        nameField.setText(tableModel.getValueAt(selectedRow, 1).toString());
        cityField.setText(tableModel.getValueAt(selectedRow, 2).toString());
        countryField.setText(tableModel.getValueAt(selectedRow, 3).toString());
        priceField.setText(tableModel.getValueAt(selectedRow, 4).toString());
        starsField.setText(tableModel.getValueAt(selectedRow, 5).toString());

        meetingRoomBox.setSelected(
            Boolean.parseBoolean(tableModel.getValueAt(selectedRow, 6).toString())
        );

        coworkingBox.setSelected(
            Boolean.parseBoolean(tableModel.getValueAt(selectedRow, 7).toString())
        );
    }

    private boolean validateFields() {

        if (nameField.getText().trim().isEmpty()
                || cityField.getText().trim().isEmpty()
                || countryField.getText().trim().isEmpty()
                || priceField.getText().trim().isEmpty()
                || starsField.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all fields."
            );
            return false;
        }

        try {
            java.math.BigDecimal price =
                new java.math.BigDecimal(priceField.getText().trim());

            int stars = Integer.parseInt(starsField.getText().trim());

            if (price.signum() < 0 || stars < 1 || stars > 5) {
                JOptionPane.showMessageDialog(
                    this, "Price must be non-negative and stars must be between 1 and 5."
                );
                return false;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid price and star rating."
            );
            return false;
        }

        return true;
    }

    private void addHotel() {

        if (!validateFields()) {
            return;
        }

        String sql = "INSERT INTO dbo.Hotels "
                   + "(HotelName, City, Country, PricePerNight, "
                   + "StarRating, HasMeetingRoom, HasCoworking) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, nameField.getText().trim());
            statement.setString(2, cityField.getText().trim());
            statement.setString(3, countryField.getText().trim());
            statement.setBigDecimal(
                4, new java.math.BigDecimal(priceField.getText().trim())
            );
            statement.setInt(5, Integer.parseInt(starsField.getText().trim()));
            statement.setBoolean(6, meetingRoomBox.isSelected());
            statement.setBoolean(7, coworkingBox.isSelected());

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Hotel added successfully!");

            clearFields();
            loadHotels();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this, "Could not add hotel: " + e.getMessage()
            );
        }
    }

    private void updateHotel() {

        int selectedRow = hotelTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a hotel to update."
            );
            return;
        }

        if (!validateFields()) {
            return;
        }

        int hotelId = (int) tableModel.getValueAt(selectedRow, 0);

        String sql = "UPDATE dbo.Hotels SET "
                   + "HotelName = ?, City = ?, Country = ?, "
                   + "PricePerNight = ?, StarRating = ?, "
                   + "HasMeetingRoom = ?, HasCoworking = ? "
                   + "WHERE HotelID = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setString(1, nameField.getText().trim());
            statement.setString(2, cityField.getText().trim());
            statement.setString(3, countryField.getText().trim());
            statement.setBigDecimal(
                4, new java.math.BigDecimal(priceField.getText().trim())
            );
            statement.setInt(5, Integer.parseInt(starsField.getText().trim()));
            statement.setBoolean(6, meetingRoomBox.isSelected());
            statement.setBoolean(7, coworkingBox.isSelected());
            statement.setInt(8, hotelId);

            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Hotel updated successfully!");

            clearFields();
            loadHotels();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this, "Could not update hotel: " + e.getMessage()
            );
        }
    }

    private void deleteHotel() {

        int selectedRow = hotelTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a hotel from the table."
            );
            return;
        }

        int hotelId = (int) tableModel.getValueAt(selectedRow, 0);

        int answer = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this hotel?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (answer != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM dbo.Hotels WHERE HotelID = ?";

        try (
            Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)
        ) {

            statement.setInt(1, hotelId);
            statement.executeUpdate();

            JOptionPane.showMessageDialog(this, "Hotel deleted successfully!");

            clearFields();
            loadHotels();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                this, "Could not delete hotel: " + e.getMessage()
            );
        }
    }

    private void clearFields() {

        nameField.setText("");
        cityField.setText("");
        countryField.setText("");
        priceField.setText("");
        starsField.setText("");

        meetingRoomBox.setSelected(false);
        coworkingBox.setSelected(false);

        hotelTable.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HotelList());
    }
}
