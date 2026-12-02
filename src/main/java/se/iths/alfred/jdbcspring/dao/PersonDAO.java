package se.iths.alfred.jdbcspring.dao;

import se.iths.alfred.jdbcspring.model.Person;

import java.sql.SQLException;

public interface PersonDAO {

    //CRUD-metoderna
    Person findById(Integer id) throws SQLException;
}
