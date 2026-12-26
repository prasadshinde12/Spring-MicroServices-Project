package restraurant.cataloge.model;

public class RestraurantInfoDto {
    private Integer restaurantId;
    private String name;
    private String cuisine;
    private String location;
    public RestraurantInfoDto() {
        // TODO Auto-generated constructor stub
    }
    public RestraurantInfoDto(Integer restaurantId, String name, String cuisine, String location) {
        super();
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
    }
    public Integer getRestaurantId() {
        return restaurantId;
    }
    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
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
        return "RestraurantInfoDto [restaurantId=" + restaurantId + ", name=" + name + ", cuisine=" + cuisine
                + ", location=" + location + "]";
    }

}