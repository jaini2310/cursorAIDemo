package com.example.demo.xml;
import com.example.demo.Entity.User;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.ArrayList;
import java.util.List;

@XmlRootElement(name = "users")
public class UserListWrapper {
    private List<User> users ;

    public UserListWrapper() {
        this.users=new ArrayList<>();
    }

    public UserListWrapper(List<User> users) {
        this.users = users;
    }

    @XmlElement(name = "user")
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }
}
