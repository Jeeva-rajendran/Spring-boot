package com.jeeva.cruddemo.dao;

import com.jeeva.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Repository
public class StudentDAOImpl implements  StudentDAO{
    // Define field for entity manager
    private EntityManager entityManager;

    // inject entity manager using constructor injection
    // Using constructor injection spring will creates object.
    @Autowired
    public StudentDAOImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    // implement save method
    @Override
    @Transactional
    public void save(Student theStudent) {
    entityManager.persist(theStudent);
    }


    // Read the object
    @Override
    public Student findById(Integer id) {
        return entityManager.find(Student.class, id);
    }

    @Override
    public List<Student> findAll() {

        // Create query
        TypedQuery<Student> theQuery = entityManager.createQuery("From Student",Student.class);

        // return query results
        return theQuery.getResultList();

    }

    @Override
    public List<Student> findByLastName(String theLastName) {
        // create query
        TypedQuery<Student> theQuery = entityManager.createQuery("From Student where lastName =: theData", Student.class);

        // set query parameter
        theQuery.setParameter("theData",theLastName);

        // return the query results
        return theQuery.getResultList();


    }

    @Override
    @Transactional
    public void update(Student theStudent) {
        entityManager.merge(theStudent);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        // retrieve the student
        Student theStudent = entityManager.find(Student.class, id);
        // delete the student
        entityManager.remove(theStudent);
    }

    @Override
    @Transactional
    public int deleteAll() {
        int numRowsDeleted = entityManager.createQuery("delete from Student").executeUpdate();
        return numRowsDeleted;
    }


}
