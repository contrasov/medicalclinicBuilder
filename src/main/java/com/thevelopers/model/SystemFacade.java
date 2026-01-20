package com.thevelopers.model;

import com.thevelopers.model.user.User;
import com.thevelopers.model.user.role.Doctor;
import com.thevelopers.observer.Observer;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Getter
@Setter
public class SystemFacade {

  private final Map<String, User> users = new ConcurrentHashMap<>();
  private final Map<String, List<User>> patientsPerDoctor = new ConcurrentHashMap<>();

  private final List<Observer> observers = new ArrayList<>();

  private User currentUser;

  public SystemFacade() {

    User alvaro = User.builder()
    .name("Álvaro Santos")
    .login("alvaro")
    .password("123")
    .role(new Doctor("Cardiologista"))
    .build();

    users.put(alvaro.getLogin(), alvaro);

    User taroba = User.builder()
    .name("Taroba Santos")
    .login("taroba")
    .password("321")
    .build();

    users.put(taroba.getLogin(), taroba);

  }


  public Optional<User> getUser(String login) {
    User user = users.get(login);
    if (user != null) return Optional.of(user);

    return Optional.empty();
  }

  public boolean hasUser(String login) {
    return this.users.containsKey(login);
  }

  public boolean hasUser(User user) {
    return hasUser(user.getLogin());
  }

  public void addUser(User user) {
    if (hasUser(user.getLogin())) return;

    this.users.put(user.getLogin(), user);
    notifyObservers();
  }

  public void authenticateUser(User user) {
    setCurrentUser(user);
    notifyObservers();
  }

  public void deauthenticateUser() {
    setCurrentUser(null);
    notifyObservers();
  }

  public void assignPatient(User doctor, User patient) {
    this.patientsPerDoctor
      .computeIfAbsent(doctor.getLogin(), _ -> new ArrayList<>())
      .add(patient);
  }

  public List<User> getPatientsByDoctor(String doctorLogin) {
    return this.patientsPerDoctor.getOrDefault(doctorLogin, new ArrayList<>());
  }

  public void attachObserver(Observer observer) {
    if (observer == null) return;
    this.observers.add(observer);
  }

  public void detachObserver(Observer observer) {
    if (observer == null) return;
    this.observers.remove(observer);
  }

  public void notifyObservers() {
    observers.forEach(Observer::update);
  }
}