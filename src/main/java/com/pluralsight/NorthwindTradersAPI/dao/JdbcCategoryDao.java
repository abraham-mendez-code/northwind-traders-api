package com.pluralsight.NorthwindTradersAPI.dao;

import com.pluralsight.NorthwindTradersAPI.model.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCategoryDao implements CategoryDao {

    // This is the DataSource that we will use to connect to the database.
    // The DataSource is created in our DbConfiguration class.
    private final DataSource dataSource;

    // This is a constructor.
    // Spring will automatically call this constructor and pass in the DataSource.
    // The @Autowired annotation tells Spring to "inject" the DataSource Bean here.
    @Autowired
    public JdbcCategoryDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    // This method will add a category to the DB
    // It is required because we are implementing the CategoryDao interface
    @Override
    public Category add(Category category) {

        // This is a SQL INSERT statement we will run.
        String sql = """
                INSERT INTO
                	Categories(CategoryName)
                VALUES(?);
                """;

        // This is a "try-with-resources" block.
        // It ensures that the Connection and PreparedStatement are closed automatically after we are done.
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
        ) {

            // Set the first parameter (?) to the category's name.
            preparedStatement.setString(1, category.getCategoryName());

            // Execute the INSERT statement — this will add the row to the database.
            preparedStatement.executeUpdate();

            try (ResultSet keys = preparedStatement.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);
                    category.setCategoryID(newId);
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR: Unable to add category to the database " + e);
        }

        return category;

    }

    @Override
    public List<Category> getAll() {
        // Create an empty list to hold the Category objects we will retrieve.
        List<Category> categories = new ArrayList<>();

        // This is the SQL SELECT statement we will run.
        String sql = """
                SELECT
                    CategoryID,
                    CategoryName
                FROM
                    Categories
                """;

        // This is a "try-with-resources" block.
        // It ensures that the Connection, Statement, and ResultSet are closed automatically after we are done.
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                ResultSet results = preparedStatement.executeQuery()
        ) {

            // Loop through each row in the ResultSet
            while (results.next()) {
                // Create a Category object
                Category category = new Category();

                // Set the category's ID from the "CategoryID" column.
                category.setCategoryID(results.getInt("CategoryID"));

                // Set the category's name from the "CategoryName" column.
                category.setCategoryName(results.getString("CategoryName"));

                // Add the Category object to the list
                categories.add(category);
            }
        } catch (SQLException e) {
            // If something goes wrong (SQL error), print a message and the stack trace to help debug.
            System.out.println("ERROR: Unable to retrieve categories list from DB " + e);
        }

        // Return the list of Category objects
        return categories;
    }

    // This method will return a Category from the DB based on ID
    // It is required because we are implementing the CategoryDao interface
    @Override
    public Category findById(int categoryID) {

        // Create a category object
        Category category = new Category();

        // This is the SQL SELECT statement we will run.
        String sql = """
                SELECT
                    CategoryID,
                    CategoryName
                FROM
                    Categories
                WHERE
                    CategoryID = ?
                """;

        // This is a "try-with-resources" block.
        // It ensures that the Connection, Statement, and ResultSet are closed automatically after we are done.
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            // Set the first parameter (?) to the category's id.
            preparedStatement.setInt(1, categoryID);

            // Execute the SELECT statement — this will retrieve matching the row from the database.
            try (ResultSet results = preparedStatement.executeQuery()) {

                if (results.next()) {
                    // Set the category's ID from the "CategoryID" column.
                    category.setCategoryID(results.getInt("CategoryID"));

                    // Set the category's name from the "CategoryName" column.
                    category.setCategoryName(results.getString("CategoryName"));

                } else {
                    throw new ResponseStatusException(HttpStatus.NOT_FOUND);
                }

            }

        } catch (SQLException e) {
            // If something goes wrong (SQL error), print a message and the stack trace to help debug.
            System.out.println("ERROR: Unable to retrieve categories list from DB " + e);
        }

        // Return the Category object
        return category;

    }

    // This method will return a Category from the DB based on name
    // It is required because we are implementing the CategoryDao interface
    @Override
    public List<Category> findByName(String categoryName) {

        // Create an empty list to hold the Category objects we will retrieve.
        List<Category> categories = new ArrayList<>();

        // This is the SQL SELECT statement we will run.
        String sql = """
                SELECT
                    CategoryID,
                    CategoryName
                FROM
                    Categories
                WHERE
                    CategoryName LIKE ?
                """;

        // This is a "try-with-resources" block.
        // It ensures that the Connection, Statement, and ResultSet are closed automatically after we are done.
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            // Set the first parameter (?) to the category's id.
            preparedStatement.setString(1, "%" + categoryName + "%");

            // Execute the SELECT statement — this will retrieve matching the row from the database.
            try (ResultSet results = preparedStatement.executeQuery()) {

                // Loop through each row in the ResultSet
                while (results.next()) {
                    // Create a Category object
                    Category category = new Category();

                    // Set the category's ID from the "CategoryID" column.
                    category.setCategoryID(results.getInt("CategoryID"));

                    // Set the category's name from the "CategoryName" column.
                    category.setCategoryName(results.getString("CategoryName"));

                    // Add the Category object to the list
                    categories.add(category);
                }

            }

        } catch (SQLException e) {
            // If something goes wrong (SQL error), print a message and the stack trace to help debug.
            System.out.println("ERROR: Unable to retrieve categories list from DB " + e);
        }

        // Return the list of Category objects
        return categories;
    }

    // This method will update a category from the DB based on ID
    // It is required because we are implementing the CategoryDao interface
    @Override
    public Category updateById(int categoryId, Category category) {

        // This is the SQL UPDATE statement we will run.
        String sql = """
                UPDATE
                    Categories
                SET
                    CategoryName = COALESCE(?, CategoryName)
                WHERE
                    CategoryID = ?
                """;

        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            // Set the first parameter (?) to the category's name.
            // If null COALESCE will use prior value
            preparedStatement.setString(1, category.getCategoryName());

            // Set the second parameter (?) to the category's id.
            preparedStatement.setInt(2, categoryId);

            // Execute the UPDATE statement — this will update the row in the database.
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println("ERROR: Unable to update category " + e);
        }

        return findById(categoryId);

    }

    // This method will delete a category from the DB based on ID
    // It is required because we are implementing the CategoryDao interface
    @Override
    public void deleteById(int categoryId) {

        // This is the SQL UPDATE statement we will run.
        String sql = """
                DELETE FROM
                    Categories
                WHERE
                    CategoryID = ?
                """;

        // This is a "try-with-resources" block.
        // It ensures that the Connection, Statement, and ResultSet are closed automatically after we are done.
        try (
                Connection connection = dataSource.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)
        ) {

            // Set the first parameter (?) to the category's id.
            preparedStatement.setInt(1, categoryId);

            // Execute the DELETE statement — this will delete the row from the database.
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERROR: Unable to remove category from the db " + e);
        }

    }

}
