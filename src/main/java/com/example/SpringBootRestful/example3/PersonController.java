package com.example.SpringBootRestful.example3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController
{
    @Autowired
    PersonRepository repository;

    @GetMapping("jpa/persoane")
    public List<Person> find_all()
    {
        return repository.findAll();
    }

    @GetMapping("jpa/persoane/{id}")
    public Person findById(@PathVariable int id)
    {
        Optional<Person> optionalPersoana = repository.findById(id);
        if(optionalPersoana.isPresent())
            return optionalPersoana.get();
        else
            throw new PersonNotFoundException("Persoana cu id-ul " + id + " nu a fost gasita");
    }

    @PostMapping("jpa/persoane")
    public void savePerson(@RequestBody Person person)
    {
        repository.save(person);
    }

    @DeleteMapping("jpa/persoane/{id}")
    public void deleteById(@PathVariable int id)
    {
        repository.deleteById(id);
    }
}
