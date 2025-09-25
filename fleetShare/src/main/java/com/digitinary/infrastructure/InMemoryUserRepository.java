package com.digitinary.infrastructure;

import com.digitinary.domain.user.User;

import java.util.*;

/**
 * in memory repository for sorting and retrieving user objects.
 */
public class InMemoryUserRepository {

    //store users in a map (key=userId , value =user object)
    //we use the map here because we want fast look up by user id (0(1) time complexity with hashmap)
    private final Map<String, User> users = new HashMap<>();

    /**
     * save a user into the repository
     * if a user with the same id already exist it will be replaced.
     * @param user the {@link User} object to save
     */
    public void save(User user) {
        users.put(user.getId(), user);
    }

    /**
     * find the user by their id
     * @param id the unique id for the user
     * @return an optional containing the user if found , or empty if not found
     */
    public Optional<User> findById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    /**
     * get all users currently stored in the repository
     * @return a collection of all user object
     */
    public Collection<User> findAll() {
        return users.values();
    }

}
