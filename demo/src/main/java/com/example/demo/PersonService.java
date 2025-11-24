package com.example.demo;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.ArrayList;
import java.util.List;

@Service
@SessionScope
public class PersonService {

    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Anna", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int index) {
        if (index < 0 || index >= people.size()) return null;
        return people.get(index);
    }

    public Person addPerson(Person person) {
        people.add(person);
        return person;
    }

    public Person setPerson(int index, Person person) {
        if (index < 0 || index >= people.size()) return null;
        people.set(index, person);
        return person;
    }

    public boolean removePerson(int index) {
        if (index < 0 || index >= people.size()) return false;
        people.remove(index);
        return true;
    }
}
