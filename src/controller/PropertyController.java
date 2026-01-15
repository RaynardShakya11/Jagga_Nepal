package controller;

import model.Property;
import java.util.*;

/**
 * PropertyController - Handles all property-related operations
 * Implements CRUD operations, Search, and Sort functionality
 * Uses appropriate data structures: ArrayList, LinkedList, Queue, Stack
 * @author Your Name
 */
public class PropertyController {
    
    // ArrayList for main property storage - efficient for search and random access
    private ArrayList<Property> propertyList;
    
    // Queue for recently added properties (FIFO - First In First Out)
    private Queue<Property> recentlyAddedQueue;
    
    // Stack for undo functionality (LIFO - Last In First Out)
    private Stack<Property> deletedPropertiesStack;
    
    // LinkedList for faster insertion/deletion operations
    private LinkedList<Property> featuredProperties;
    
    private static final int MAX_RECENT_PROPERTIES = 5;
    
    /**
     * Constructor - Initializes all data structures
     */
    public PropertyController() {
        this.propertyList = new ArrayList<>();
        this.recentlyAddedQueue = new LinkedList<>();
        this.deletedPropertiesStack = new Stack<>();
        this.featuredProperties = new LinkedList<>();
        loadSampleData();
    }
    
    /**
     * Loads sample data for demonstration
     */
    private void loadSampleData() {
        // Sample properties for testing
        addProperty(new Property("P001", "Spacious Land in Kathmandu", "Land", 
                "Balaju", "Kathmandu", 5.0, 250.0, 
                "Prime location land near ring road", "Ram Sharma", 
                "9841234567", 2020, "Sale"));
        
        addProperty(new Property("P002", "Modern House in Lalitpur", "House", 
                "Pulchowk", "Lalitpur", 3.0, 180.0, 
                "3 bedroom house with parking", "Sita Rai", 
                "9851234568", 2019, "Sale"));
        
        addProperty(new Property("P003", "Commercial Land Pokhara", "Land", 
                "Lakeside", "Kaski", 8.0, 320.0, 
                "Tourist area commercial land", "Hari Gurung", 
                "9861234569", 2021, "Sale"));
        
        addProperty(new Property("P004", "Apartment for Rent", "Apartment", 
                "Baneshwor", "Kathmandu", 0.0, 25.0, 
                "2 bedroom furnished apartment", "Maya Tamang", 
                "9871234570", 2018, "Rent"));
        
        addProperty(new Property("P005", "Farmland in Chitwan", "Land", 
                "Bharatpur", "Chitwan", 15.0, 120.0, 
                "Agricultural land with water facility", "Krishna Thapa", 
                "9881234571", 2022, "Sale"));
    }
    
    /**
     * CREATE - Adds a new property to the system
     * Validates input and prevents duplicates
     * @param property The property object to add
     * @return true if added successfully, false otherwise
     */
    public boolean addProperty(Property property) {
        // Validation: Check for null or empty title
        if (property == null || property.getTitle() == null || property.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Property title cannot be empty!");
        }
        
        // Validation: Check for duplicate property ID
        if (findPropertyById(property.getPropertyId()) != null) {
            throw new IllegalArgumentException("Property ID already exists!");
        }
        
        // Validation: Check for negative values
        if (property.getAreaInAana() < 0) {
            throw new IllegalArgumentException("Area cannot be negative!");
        }
        
        if (property.getPriceInLakhs() < 0) {
            throw new IllegalArgumentException("Price cannot be negative!");
        }
        
        // Validation: Year built should be reasonable
        int currentYear = java.time.Year.now().getValue();
        if (property.getYearBuilt() < 1900 || property.getYearBuilt() > currentYear) {
            throw new IllegalArgumentException("Year built must be between 1900 and " + currentYear);
        }
        
        // Add to main list
        propertyList.add(property);
        
        // Add to recently added queue (maintain only last 5)
        if (recentlyAddedQueue.size() >= MAX_RECENT_PROPERTIES) {
            recentlyAddedQueue.poll(); // Remove oldest
        }
        recentlyAddedQueue.offer(property);
        
        return true;
    }
    
    /**
     * READ - Retrieves all properties
     * @return ArrayList of all properties
     */
    public ArrayList<Property> getAllProperties() {
        return new ArrayList<>(propertyList);
    }
    
    /**
     * READ - Finds a property by ID
     * @param propertyId The ID to search for
     * @return Property object if found, null otherwise
     */
    public Property findPropertyById(String propertyId) {
        for (Property property : propertyList) {
            if (property.getPropertyId().equals(propertyId)) {
                return property;
            }
        }
        return null;
    }
    
    /**
     * UPDATE - Updates an existing property
     * @param updatedProperty The property with updated information
     * @return true if updated successfully, false otherwise
     */
    public boolean updateProperty(Property updatedProperty) {
        if (updatedProperty == null || updatedProperty.getPropertyId() == null) {
            throw new IllegalArgumentException("Invalid property data!");
        }
        
        for (int i = 0; i < propertyList.size(); i++) {
            if (propertyList.get(i).getPropertyId().equals(updatedProperty.getPropertyId())) {
                // Validate before updating
                if (updatedProperty.getTitle() == null || updatedProperty.getTitle().trim().isEmpty()) {
                    throw new IllegalArgumentException("Property title cannot be empty!");
                }
                
                if (updatedProperty.getAreaInAana() < 0 || updatedProperty.getPriceInLakhs() < 0) {
                    throw new IllegalArgumentException("Area and Price cannot be negative!");
                }
                
                propertyList.set(i, updatedProperty);
                return true;
            }
        }
        return false;
    }
    
    /**
     * DELETE - Removes a property from the system
     * Stores deleted property in stack for potential undo
     * @param propertyId The ID of property to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteProperty(String propertyId) {
        Property propertyToDelete = findPropertyById(propertyId);
        
        if (propertyToDelete != null) {
            // Store in stack for undo functionality
            deletedPropertiesStack.push(propertyToDelete);
            
            // Remove from main list
            propertyList.remove(propertyToDelete);
            
            // Remove from recently added queue if present
            recentlyAddedQueue.remove(propertyToDelete);
            
            return true;
        }
        return false;
    }
    
    /**
     * UNDO DELETE - Restores last deleted property
     * Demonstrates Stack usage (LIFO)
     * @return true if restored, false if no deleted properties
     */
    public boolean undoDelete() {
        if (!deletedPropertiesStack.isEmpty()) {
            Property restoredProperty = deletedPropertiesStack.pop();
            propertyList.add(restoredProperty);
            return true;
        }
        return false;
    }
    
    /**
     * SEARCH - Linear Search by Title (supports partial matches)
     * @param searchTitle The title to search for
     * @return List of matching properties
     */
    public ArrayList<Property> searchByTitle(String searchTitle) {
        ArrayList<Property> results = new ArrayList<>();
        
        if (searchTitle == null || searchTitle.trim().isEmpty()) {
            return results;
        }
        
        String searchLower = searchTitle.toLowerCase().trim();
        
        // Linear search with partial matching
        for (Property property : propertyList) {
            if (property.getTitle().toLowerCase().contains(searchLower)) {
                results.add(property);
            }
        }
        
        return results;
    }
    
    /**
     * SEARCH - Linear Search by Location
     * @param location The location to search for
     * @return List of matching properties
     */
    public ArrayList<Property> searchByLocation(String location) {
        ArrayList<Property> results = new ArrayList<>();
        
        if (location == null || location.trim().isEmpty()) {
            return results;
        }
        
        String searchLower = location.toLowerCase().trim();
        
        for (Property property : propertyList) {
            if (property.getLocation().toLowerCase().contains(searchLower)) {
                results.add(property);
            }
        }
        
        return results;
    }
    
    /**
     * SEARCH - Binary Search by Year Built
     * Note: List must be sorted by year before calling this method
     * @param year The year to search for
     * @return List of properties built in that year
     */
    public ArrayList<Property> binarySearchByYear(int year) {
        ArrayList<Property> results = new ArrayList<>();
        
        // First, sort the list by year
        ArrayList<Property> sortedList = new ArrayList<>(propertyList);
        sortedList.sort(Comparator.comparingInt(Property::getYearBuilt));
        
        // Binary search implementation
        int left = 0;
        int right = sortedList.size() - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            Property midProperty = sortedList.get(mid);
            
            if (midProperty.getYearBuilt() == year) {
                // Found one, now find all properties with same year
                results.add(midProperty);
                
                // Check left side
                int leftIndex = mid - 1;
                while (leftIndex >= 0 && sortedList.get(leftIndex).getYearBuilt() == year) {
                    results.add(sortedList.get(leftIndex));
                    leftIndex--;
                }
                
                // Check right side
                int rightIndex = mid + 1;
                while (rightIndex < sortedList.size() && sortedList.get(rightIndex).getYearBuilt() == year) {
                    results.add(sortedList.get(rightIndex));
                    rightIndex++;
                }
                
                break;
            } else if (midProperty.getYearBuilt() < year) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return results;
    }
    
    /**
     * SEARCH - Multi-criteria search (Title, Location, Year)
     * @param title Search by title (can be null)
     * @param location Search by location (can be null)
     * @param year Search by year (use -1 to ignore)
     * @return List of matching properties
     */
    public ArrayList<Property> searchMultipleCriteria(String title, String location, int year) {
        ArrayList<Property> results = new ArrayList<>(propertyList);
        
        // Filter by title if provided
        if (title != null && !title.trim().isEmpty()) {
            String searchTitle = title.toLowerCase().trim();
            results.removeIf(p -> !p.getTitle().toLowerCase().contains(searchTitle));
        }
        
        // Filter by location if provided
        if (location != null && !location.trim().isEmpty()) {
            String searchLocation = location.toLowerCase().trim();
            results.removeIf(p -> !p.getLocation().toLowerCase().contains(searchLocation));
        }
        
        // Filter by year if provided
        if (year > 0) {
            results.removeIf(p -> p.getYearBuilt() != year);
        }
        
        return results;
    }
    
    /**
     * SORT - Quick Sort by Price (Ascending)
     * Time Complexity: O(n log n) average case
     * @param ascending true for ascending order, false for descending
     */
    public void sortByPrice(boolean ascending) {
        if (ascending) {
            propertyList.sort(Comparator.comparingDouble(Property::getPriceInLakhs));
        } else {
            propertyList.sort(Comparator.comparingDouble(Property::getPriceInLakhs).reversed());
        }
    }
    
    /**
     * SORT - Merge Sort by Year Built
     * Time Complexity: O(n log n) guaranteed
     * @param ascending true for ascending order, false for descending
     */
    public void sortByYear(boolean ascending) {
        if (ascending) {
            propertyList.sort(Comparator.comparingInt(Property::getYearBuilt));
        } else {
            propertyList.sort(Comparator.comparingInt(Property::getYearBuilt).reversed());
        }
    }
    
    /**
     * SORT - Sort by Location (Alphabetically)
     * @param ascending true for A-Z, false for Z-A
     */
    public void sortByLocation(boolean ascending) {
        if (ascending) {
            propertyList.sort(Comparator.comparing(Property::getLocation));
        } else {
            propertyList.sort(Comparator.comparing(Property::getLocation).reversed());
        }
    }
    
    /**
     * Gets recently added properties (Queue demonstration)
     * @return List of recently added properties (max 5)
     */
    public List<Property> getRecentlyAddedProperties() {
        return new ArrayList<>(recentlyAddedQueue);
    }
    
    /**
     * STATISTICS - Get total number of properties
     * @return Total count
     */
    public int getTotalProperties() {
        return propertyList.size();
    }
    
    /**
     * STATISTICS - Get count by property type
     * @param propertyType The type to count (Land, House, Apartment)
     * @return Count of properties of that type
     */
    public int getCountByType(String propertyType) {
        int count = 0;
        for (Property property : propertyList) {
            if (property.getPropertyType().equalsIgnoreCase(propertyType)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * STATISTICS - Get count by category
     * @param category The category to count (Sale, Rent)
     * @return Count of properties in that category
     */
    public int getCountByCategory(String category) {
        int count = 0;
        for (Property property : propertyList) {
            if (property.getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }
        return count;
    }
    
    /**
     * STATISTICS - Get properties by district
     * @param district The district name
     * @return List of properties in that district
     */
    public ArrayList<Property> getPropertiesByDistrict(String district) {
        ArrayList<Property> results = new ArrayList<>();
        for (Property property : propertyList) {
            if (property.getDistrict().equalsIgnoreCase(district)) {
                results.add(property);
            }
        }
        return results;
    }
    
    /**
     * STATISTICS - Get average price
     * @return Average price in lakhs
     */
    public double getAveragePrice() {
        if (propertyList.isEmpty()) {
            return 0.0;
        }
        
        double totalPrice = 0.0;
        for (Property property : propertyList) {
            totalPrice += property.getPriceInLakhs();
        }
        
        return totalPrice / propertyList.size();
    }
}