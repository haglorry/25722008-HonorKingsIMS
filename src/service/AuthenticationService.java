package service;

import model.Admin;
import model.Person;
import model.Player;
import model.Role;

public class AuthenticationService {
    private GameDataManager manager;
    private Person currentUser;

    public AuthenticationService() {
        this(new GameDataManager());
    }

    public AuthenticationService(GameDataManager manager) {
        this.manager = manager;
    }

    public Person login(String username, String password) {
        currentUser = null;

        if (manager == null || isEmpty(username) || password == null) {
            return null;
        }

        String trimmedUsername = username.trim();
        Admin admin = findAdmin(trimmedUsername, password);

        if (admin != null) {
            currentUser = admin;
            return currentUser;
        }

        Player player = findPlayer(trimmedUsername, password);

        if (player != null) {
            currentUser = player;
            return currentUser;
        }

        return null;
    }

    public void logout() {
        currentUser = null;
    }

    public Person getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null
                && currentUser instanceof Admin
                && currentUser.getRole() == Role.ADMIN;
    }

    public boolean isPlayer() {
        return currentUser != null
                && currentUser instanceof Player
                && currentUser.getRole() == Role.PLAYER;
    }

    private Admin findAdmin(String username, String password) {
        if (manager == null || manager.getAdmins() == null) {
            return null;
        }

        for (Admin admin : manager.getAdmins()) {
            if (isValidAccount(admin, username, password)) {
                return admin;
            }
        }

        return null;
    }

    private Player findPlayer(String username, String password) {
        if (manager == null || manager.getPlayers() == null) {
            return null;
        }

        for (Player player : manager.getPlayers()) {
            if (isValidAccount(player, username, password)) {
                return player;
            }
        }

        return null;
    }

    private boolean isValidAccount(Person person, String username, String password) {
        if (person == null) {
            return false;
        }

        return isSameText(person.getUsername(), username)
                && isSamePassword(person.getPassword(), password);
    }

    private boolean isSameText(String firstText, String secondText) {
        if (firstText == null || secondText == null) {
            return false;
        }

        return firstText.equalsIgnoreCase(secondText);
    }

    private boolean isSamePassword(String firstPassword, String secondPassword) {
        if (firstPassword == null || secondPassword == null) {
            return false;
        }

        return firstPassword.equals(secondPassword);
    }

    private boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}
