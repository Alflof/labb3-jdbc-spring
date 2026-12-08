package se.iths.alfred.jdbcspring.model;

import java.time.LocalDate;
import java.util.List;

public class Person {

    private Integer id;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private Double income;
    private List<Task> taskList;

    public Person(Integer id, String firstName, String lastName, LocalDate dob, Double income) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.income = income;
    }

    public Integer getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public Double getIncome() {
        return income;
    }

    @Override
    public String toString() {
        return "id: " + id
                + " | firstName: " + firstName
                + " | lastName: " + lastName
                + " | income: " + income
                + " | dob: " + dob;
    }
}
