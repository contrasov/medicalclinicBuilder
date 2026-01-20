package com.thevelopers.model.user;

import com.thevelopers.model.user.role.Patient;
import com.thevelopers.model.user.role.UserRole;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class User {

  @NotBlank(message = "O nome é obrigatório.")
  private String name;

  @NotBlank(message = "O login é obrigatório.")
  private String login;

  @NotBlank(message = "A senha é obrigatória.")
  private String password;

  @NotNull(message = "O cargo não pode ser nulo.")
  private UserRole role;

  private User(String name, String login, String password, UserRole role) {
    this.name = name;
    this.login = login;
    this.password = password;
    this.role = role;
  }

  public static Builder builder() {
    return new Builder();
  }

  public static class Builder {
    private String name;
    private String login;
    private String password;
    private UserRole role = new Patient(); 

    public Builder name(String name) {
      this.name = name;
      return this;
    }

    public Builder login(String login) {
      this.login = login;
      return this;
    }

    public Builder password(String password) {
      this.password = password;
      return this;
    }

    public Builder role(UserRole role) {
      this.role = role;
      return this;
    }

    public User build() {
      return new User(name, login, password, role);
    }
  }
}
