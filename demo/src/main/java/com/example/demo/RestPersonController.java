package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/people")
public class RestPersonController {

    private final PersonService personService;

    public RestPersonController(PersonService personService) {
        this.personService = personService;
    }

    // GET /api/people - lista
    @GetMapping
    public List<Person> getPeople() {
        return personService.getPeople();
    }

    // GET /api/people/{index} - pojedyncza osoba
    @GetMapping("/{index}")
    public Person getPerson(@PathVariable int index) {
        Person p = personService.getPerson(index);
        if (p == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");
        }
        return p;
    }

    // POST /api/people - dodawanie
    @PostMapping
    public ResponseEntity<Person> addPerson(@RequestBody Person person) {
        Person added = personService.addPerson(person);
        return new ResponseEntity<>(added, HttpStatus.CREATED);
    }

    // PUT /api/people/{index} - aktualizacja
    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        Person updated = personService.setPerson(index, person);
        if (updated == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");
        }
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/people/{index} - usuwanie
    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index) {
        boolean removed = personService.removePerson(index);
        if (!removed) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Person not found");
        }
        return ResponseEntity.noContent().build();
    }
}
