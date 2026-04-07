package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.model.Webinar;
import com.klu.service.WebinarService;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/webinars")
public class WebinarController {

    @Autowired
    private WebinarService service;

    @GetMapping
    public List<Webinar> getAll() {
        return service.getAll();
    }

    @PostMapping("/create")
    public Webinar create(@RequestBody Webinar w) {
        return service.create(w);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PutMapping("/{id}")
    public Webinar update(@PathVariable Long id, @RequestBody Webinar w) {
        return service.update(id, w);
    }
}