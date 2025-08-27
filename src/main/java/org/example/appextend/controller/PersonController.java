package org.example.appextend.controller;

import org.example.appextend.model.Person;
import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PersonController {
    private static final String FILE_PATH = "personas.txt";

    public boolean registerPerson(String username, String password) {
        if (personExists(username)) {
            return false; // Usuario ya existe
        }

        Person person = new Person(username, password);
        if (!isValidPerson(person)) {
            return false;
        }

        return savePerson(person);
    }

    public boolean loginPerson(String username, String password) {
        List<Person> persons = getAllPersons();
        return persons.stream().anyMatch(p ->
                p.getUsername().equals(username) && p.getPassword().equals(password));
    }

    public List<Person> getAllPersons() {
        List<Person> persons = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains(" - ")) {
                    String personData = line.substring(line.indexOf(" - ") + 3);
                    String[] parts = personData.split(", ");
                    if (parts.length >= 2) {
                        String username = parts[0].replace("Username: ", "");
                        String password = parts[1].replace("Password: ", "");
                        persons.add(new Person(username, password));
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer archivo: " + e.getMessage());
        }
        return persons;
    }

    private boolean personExists(String username) {
        return getAllPersons().stream().anyMatch(p -> p.getUsername().equals(username));
    }

    private boolean isValidPerson(Person person) {
        return person.getUsername() != null && !person.getUsername().trim().isEmpty() &&
                person.getPassword() != null && !person.getPassword().trim().isEmpty() &&
                person.getUsername().length() >= 3 && person.getPassword().length() >= 4;
    }

    private boolean savePerson(Person person) {
        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {
            writer.write(LocalDateTime.now() + " - " + person.toString() + "\n");
            return true;
        } catch (IOException e) {
            System.err.println("Error al guardar: " + e.getMessage());
            return false;
        }
    }
}