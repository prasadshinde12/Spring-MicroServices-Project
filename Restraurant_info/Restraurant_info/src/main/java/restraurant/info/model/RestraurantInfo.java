package restraurant.info.model;

public class RestraurantInfo {

    private Integer restaurantID;
    private String name;
    private String cuisine;
    private String location;
    public RestraurantInfo()
    {

    }
    public RestraurantInfo(Integer restaurantID, String name, String cuisine, String location) {
        super();
        this.restaurantID = restaurantID;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
    }
    public Integer getRestaurantID() {
        return restaurantID;
    }
    public void setRestaurantID(Integer restaurantID) {
        this.restaurantID = restaurantID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCuisine() {
        return cuisine;
    }
    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    @Override
    public String toString() {
        return "RestaurantInfo [restaurantID=" + restaurantID + ", name=" + name + ", cuisine=" + cuisine + ", location="
                + location + "]";
    }

}