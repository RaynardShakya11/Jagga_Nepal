package controller;

import model.User;
import java.util.ArrayList;

/**
 * AuthController - Handles user authentication and registration
 * @author Your Name
 */
public class AuthController {
    
    private ArrayList<User> userList;
    private User currentUser;
    
    /**
     * Constructor - Initializes user list with default admin
     */
    public AuthController() {
        this.userList = new ArrayList<>();
        loadDefaultUsers();
    }
    
    /**
     * Loads default users for testing
     */
    private void loadDefaultUsers() {
        // Default admin user
        userList.add(new User("U001", "admin", "admin123", "Admin User", 
                "admin@jagganepal.com", "9801234567", "Admin"));
        
        // Sample owner
        userList.add(new User("U002", "owner1", "owner123", "Ram Sharma", 
                "ram@gmail.com", "9841234567", "Owner"));
        
        // Sample buyer
        userList.add(new User("U003", "buyer1", "buyer123", "Sita Rai", 
                "sita@gmail.com", "9851234568", "Buyer"));
    }
    
    /**
     * LOGIN - Authenticates a user
     * @param username The username
     * @param password The password
     * @return User object if successful, null otherwise
     */
    public User login(String username, String password) {
        // Validation: Check for empty fields
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty!");
        }
        
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty!");
        }
        
        // Search for user with matching credentials
        for (User user : userList) {
            if (user.getUsername().equals(username.trim()) && 
                user.getPassword().equals(password)) {
                currentUser = user;
                return user;
            }
        }
        
        // Invalid credentials
        return null;
    }
    
    /**
     * REGISTER - Creates a new user account
     * @param username The desired username
     * @param password The password
     * @param fullName The user's full name
     * @param email The user's email
     * @param phoneNumber The user's phone number
     * @param userType The type of user (Owner/Buyer)
     * @return true if registration successful, false if username exists
     */
    public boolean register(String username, String password, String fullName, 
                           String email, String phoneNumber, String userType) {
        
        // Validation: Check for empty fields
        if (username == null || username.trim().isEmpty()) {
            throw new IllegalArgumentException("Username cannot be empty!");
        }
        
        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty!");
        }
        
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be empty!");
        }
        
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty!");
        }
        
        // Validation: Check email format
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new IllegalArgumentException("Invalid email format!");
        }
        
        // Validation: Check phone number (Nepali format)
        if (phoneNumber == null || !phoneNumber.matches("^98[0-9]{8}$")) {
            throw new IllegalArgumentException("Phone number must be in format: 98XXXXXXXX");
        }
        
        // Validation: Check password length
        if (password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters!");
        }
        
        // Check if username already exists
        for (User user : userList) {
            if (user.getUsername().equalsIgnoreCase(username.trim())) {
                return false; // Username already exists
            }
        }
        
        // Generate new user ID
        String userId = "U" + String.format("%03d", userList.size() + 1);
        
        // Create and add new user
        User newUser = new User(userId, username.trim(), password, fullName.trim(), 
                               email.trim(), phoneNumber, userType);
        userList.add(newUser);
        
        return true;
    }
    
    /**
     * LOGOUT - Clears current user session
     */
    public void logout() {
        currentUser = null;
    }
    
    /**
     * Gets the currently logged-in user
     * @return Current user object
     */
    public User getCurrentUser() {
        return currentUser;
    }
    
    /**
     * Checks if a user is currently logged in
     * @return true if user is logged in
     */
    public boolean isLoggedIn() {
        return currentUser != null;
    }
    
    /**
     * Gets all registered users (Admin only)
     * @return List of all users
     */
    public ArrayList<User> getAllUsers() {
        return new ArrayList<>(userList);
    }
    
    /**
     * Updates user profile
     * @param user The updated user object
     * @return true if updated successfully
     */
    public boolean updateUser(User user) {
        if (user == null || user.getUserId() == null) {
            throw new IllegalArgumentException("Invalid user data!");
        }
        
        for (int i = 0; i < userList.size(); i++) {
            if (userList.get(i).getUserId().equals(user.getUserId())) {
                userList.set(i, user);
                
                // Update current user if it's the same user
                if (currentUser != null && currentUser.getUserId().equals(user.getUserId())) {
                    currentUser = user;
                }
                
                return true;
            }
        }
        
        return false;
    }
}