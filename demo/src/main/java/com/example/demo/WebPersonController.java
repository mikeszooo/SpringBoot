package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/people")
public class WebPersonController {

    private final PersonService personService;

    public WebPersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    public String listPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people-list";
    }

    @GetMapping("/{index}")
    public String showPerson(@PathVariable int index, Model model) {
        Person person = personService.getPerson(index);
        if (person == null) {
            return "person-not-found";
        }
        model.addAttribute("person", person);
        model.addAttribute("index", index);
        return "person-detail";
    }
    // GET /people/add - pokazuje formularz dodawania nowej osoby
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    // POST /people/add - obsluga wyslanego formularza
    @PostMapping("/add")
    public String handleAddPerson(@ModelAttribute("person") Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }

}
