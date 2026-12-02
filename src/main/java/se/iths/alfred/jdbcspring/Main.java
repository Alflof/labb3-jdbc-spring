package se.iths.alfred.jdbcspring;

import se.iths.alfred.dbconnection.DatabaseManager;
import se.iths.alfred.jdbcspring.dao.PersonDAO;
import se.iths.alfred.jdbcspring.dao.PersonDAOImpl;
import se.iths.alfred.jdbcspring.model.Person;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    static void main() {
        //Nedan är Håkans exempel code along med PersonDAO och PersonDAOImpl
        PersonDAO personDAO = new PersonDAOImpl();
        try {
            Person person = personDAO.findById(2);
            if (person == null) {
                IO.println("Ingen person hittad");
            } else {
                IO.println("Person hittad: " + person.getFirstName() + " " + person.getLastName());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //Ovan är Håkans exempel code along

        //        runMenu();
    }

    private static void runMenu() {
        IO.println("Hej!");
        while (true) {
            String choice =
                    IO.readln("\nMeny:\n"
                            + "1. Lägg till person\n"
                            + "2. Visa alla sparade personer\n"
                            + "3. Uppdatera en person\n"
                            + "4. Avsluta\n\n"
                            + "Skriv en siffra och tryck Enter: ");

            switch (choice) {
                case "1" -> {
                    IO.println("\n1. Lägg till person\n");
                    String firstName = IO.readln("Mata in förnamn: ");
                    String lastName = IO.readln("Mata in efternamn: ");
                    Double income = Double.valueOf(IO.readln("Mata in lön t.ex. 40000: "));
                    LocalDate dob = LocalDate.parse(IO.readln(
                            "Mata in födelsedatum t.ex. 1965-11-22 (åååå-mm-dd): "));
                    savePerson(firstName, lastName, income, dob);
                }
                case "2" -> {
                    IO.println("\n2. Visa alla sparade personer:");
                    printPersons();
                }
                case "3" -> {
                    IO.println("\n3. Uppdatera en person\n");
                    printPersons();
                    Integer id = Integer.valueOf(IO.readln("\nSkriv id för personen du vill uppdatera (t.ex 1): "));
                    String firstName = IO.readln("Mata in förnamn: ");
                    String lastName = IO.readln("Mata in efternamn: ");
                    Double income = Double.valueOf(IO.readln("Mata in lön t.ex. 40000: "));
                    LocalDate dob = LocalDate.parse(IO.readln(
                            "Mata in födelsedatum t.ex. 1965-11-22 (åååå-mm-dd): "));
                    updatePerson(id, firstName, lastName, dob, income);

                }
                case "4" -> {
                    IO.println("\n4. Avsluta. Hejdå!");
                    return;
                }
                default -> IO.println("Ogiltigt val, försök igen.");
            }
        }
    }

    private static void printPersons() {
        for (Person person : getAllPersons()) {
            IO.println(person.toString());
        }
    }

    private static List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();

        String sql = "SELECT * FROM person";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();

            Person person;

            while (rs.next()) {
                Integer id = rs.getObject("person_id", Integer.class);
                String firstName = rs.getString("first_name");
                String lastName = rs.getString("last_name");
                LocalDate dob = rs.getDate("dob").toLocalDate();
                Double income = rs.getObject("income", Double.class);
                person = new Person(id, firstName, lastName, dob, income);
                persons.add(person);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return persons;
    }

    private static void savePerson(
            String firstName, String lastName,
            Double income, LocalDate dob) {
        String sql = "INSERT INTO person "
                + "(first_name, last_name, dob, income) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setDate(3, java.sql.Date.valueOf(dob));
            stmt.setDouble(4, income);
            stmt.executeUpdate();

            IO.println("Lagt till: " + firstName + " " + lastName);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updatePerson(int id, String firstName, String lastName, LocalDate dob, Double income) {
        String sql = "UPDATE person SET first_name = ?, last_name = ? " +
                ", dob = ?, income = ? WHERE person_id = ?";

        try (Connection connection = DatabaseManager.getInstance().getConnection();
             PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            stmt.setDate(3, java.sql.Date.valueOf(dob));
            stmt.setDouble(4, income);
            stmt.setInt(5, id);
            stmt.executeUpdate();

            IO.println("\nUppdaterat id " + id + ": " + firstName + " " + lastName);


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


}
