package com.example.SpringBootRestful.exemple2;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

// Through this annotation, Spring framework will create a bean
// for this class. Spring framework will be tasked with creating
// instances of this class and those instances can be injected in other classes.
@Component
public class PersoanaDaoService
{
    private static List<Persoana> persoane = new ArrayList<>();
    static
    {
        persoane.add(new Persoana(1, "ABC1", 20));
        persoane.add(new Persoana(2, "ABC2", 21));
        persoane.add(new Persoana(3, "ABC3", 22));
    }

    public List<Persoana> find_all()
    {
        return persoane;
    }

    public Persoana find_by_id(int id)
    {
        Optional<Persoana> optional_persoana = persoane.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
        return optional_persoana.orElse(null);
    }

    public void save(Persoana persoana)
    {
        persoane.add(persoana);
    }

    public boolean delete_by_id(int id)
    {
        return persoane.removeIf(p -> p.getId() == id);
    }
}
