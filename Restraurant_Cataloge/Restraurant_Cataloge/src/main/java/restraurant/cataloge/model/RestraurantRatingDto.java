package restraurant.cataloge.model;

import java.net.Inet4Address;

public class RestraurantRatingDto {
    private Integer restaurantId;
    private float overallRating;

    public RestraurantRatingDto(){


    }

    public RestraurantRatingDto(Integer restaurantId, float overallRating) {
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
        return "RestraurantRatingDto{" +
                "restaurantId=" + restaurantId +
                ", overallRating=" + overallRating +
                '}';
    }
}
