package app.model;

import java.util.List;

public class Admin {
    public String viewUsers(List<User> users) {
        StringBuilder sb = new StringBuilder("Registered Users:\n");
        for (User u : users) {
            sb.append("Username: ").append(u.username)
                    .append(" | Health Info: ").append(u.healthInfo)
                    .append("\n");
        }
        return sb.toString();
    }
}
