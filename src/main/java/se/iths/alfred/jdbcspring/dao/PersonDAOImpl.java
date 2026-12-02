package se.iths.alfred.jdbcspring.dao;

import se.iths.alfred.dbconnection.DatabaseManager;
import se.iths.alfred.jdbcspring.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class PersonDAOImpl implements PersonDAO {

    @Override
    public Person findById(Integer id) throws SQLException {
        String sql = "SELECT * FROM person WHERE person_id = ?";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);) {

            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    String firstName = rs.getString("first_name");
                    String lastName = rs.getString("last_name");
                    Double income = rs.getDouble("income");
                    Integer personId = rs.getObject("person_id", Integer.class); //Bättre än getId annars 0
                    LocalDate date = rs.getDate("dob").toLocalDate();

                    return new Person(personId, firstName, lastName, date, income);
                }
            }

        }
        return null;
    }
}
