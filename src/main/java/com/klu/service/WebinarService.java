package com.klu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Webinar;
import com.klu.repository.WebinarRepository;

import java.util.List;

@Service
public class WebinarService {

    @Autowired
    private WebinarRepository repo;

    public List<Webinar> getAll() {
        return repo.findAll();
    }

    public Webinar create(Webinar webinar) {
        return repo.save(webinar);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Webinar update(Long id, Webinar updated) {
        Webinar w = repo.findById(id).orElseThrow();

        w.setTitle(updated.getTitle());
        w.setDescription(updated.getDescription());
        w.setDate(updated.getDate());
        w.setTime(updated.getTime());
        w.setLink(updated.getLink());

        return repo.save(w);
    }
}