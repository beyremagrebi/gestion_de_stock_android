package com.rahma.stock_management.data;

import com.rahma.stock_management.R;
import com.rahma.stock_management.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserData {

    private static UserData instance;
    private final List<User> userList;

    private UserData() {
        userList = new ArrayList<>();


        userList.add(new User(1, "Rahma Guesmi", "rahma@guesmi.com" , R.drawable.people));
        userList.add(new User(2, "Rahma 2", "rahma2@gmail.com",R.drawable.people));
        userList.add(new User(3, "Minyar ghraidi", "minyar@ghraidi.com",R.drawable.people));
    }

    public static UserData getInstance() {
        if (instance == null) {
            instance = new UserData();
        }
        return instance;
    }

    public List<User> getUsers() {
        return userList;
    }

    public void addUser(User user) {
        userList.add(user);
    }

    public void updateUser(int position, User user) {
        if (position >= 0 && position < userList.size()) {
            userList.set(position, user);
        }
    }

    public void deleteUser(int position) {
        if (position >= 0 && position < userList.size()) {
            userList.remove(position);
        }
    }
}
