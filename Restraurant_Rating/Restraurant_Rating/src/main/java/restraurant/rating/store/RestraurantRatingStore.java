package restraurant.rating.store;

import restraurant.rating.model.RestraurantRating;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.List;

public class RestraurantRatingStore {

    private static List<RestraurantRating> allRatings;

    static {
       RestraurantRating r1 = new RestraurantRating(102, 4.15f);
        RestraurantRating r2 = new RestraurantRating(104, 4.76f);
        RestraurantRating r3 = new RestraurantRating(105, 4.52f);
        allRatings = new ArrayList<>();
        allRatings.add(r1);
        allRatings.add(r2);
        allRatings.add(r3);




    }

    public static List<RestraurantRating> getAllRatings(){

        return allRatings;
    }
}
