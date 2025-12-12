package com.example.SpringBootRestful.exemple2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PersoanaController
{
    // inject the bean
    @Autowired
    PersoanaDaoService service;

    @GetMapping("persoane")
    public List<Persoana> find_all()
    {
        return service.find_all();
    }

    @GetMapping("persoane/{id}")
    public Persoana find_by_id(@PathVariable int id)
    {
        Persoana persoana = service.find_by_id(id);
        if(persoana == null)
            throw new PersoanaNotFoundException("Pers. cu id-ul " + id + " nu a fost gasita");
        return persoana;
    }

    @PostMapping("persoane")
    public void save_persoana(@RequestBody Persoana persoana)
    {
        service.save(persoana);
    }

    @DeleteMapping("persoane/{id}")
    public void delete_by_id(@PathVariable int id)
    {
        boolean is_deleted = service.delete_by_id(id);
        if(!is_deleted)
            throw new PersoanaNotFoundException("Pers. cu id-ul " + id + " nu a fost gasita");
    }
}
