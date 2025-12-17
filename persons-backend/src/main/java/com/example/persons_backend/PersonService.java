package com.example.persons_backend;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    private final PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public List<Person> getAll() {
        return repo.findAll();
    }

    public Optional<Person> getById(Long id) {
        return repo.findById(id);
    }

    public Person create(Person person) {
        return repo.save(person);
    }

    public Optional<Person> update(Long id, Person data) {
        return repo.findById(id).map(existing -> {
            existing.setFirstName(data.getFirstName());
            existing.setFamilyName(data.getFamilyName());
            existing.setAge(data.getAge());
            existing.setCity(data.getCity());
            existing.setStreet(data.getStreet());
            existing.setPostCode(data.getPostCode());
            return repo.save(existing);
        });
    }

    public boolean delete(Long id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }
}
