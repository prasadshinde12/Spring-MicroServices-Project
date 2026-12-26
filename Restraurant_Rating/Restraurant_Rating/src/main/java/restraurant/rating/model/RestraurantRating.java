package restraurant.rating.model;

public class RestraurantRating {
    private Integer restaurantId;
    private float overallRating;
    public RestraurantRating() {
        // TODO Auto-generated constructor stub
    }
    public RestraurantRating(Integer restaurantId, float overallRating) {
        super();
        this.restaurantId = restaurantId;
        this.overallRating = overallRating;
    }
    public Integer getRestaurantId() {
        return restaurantId;
    }
    public void setRestaurantId(Integer restaurantId) {
        this.restaurantId = restaurantId;
    }
    public float getOverallRating() {
        return overallRating;
    }
    public void setOverallRating(float overallRating) {
        this.overallRating = overallRating;
    }
    @Override
    public String toString() {
        return "RestaurantRating [restaurantId=" + restaurantId + ", overallRating=" + overallRating + "]";
    }

}