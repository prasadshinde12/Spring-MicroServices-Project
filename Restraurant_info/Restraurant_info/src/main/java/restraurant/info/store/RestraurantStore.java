package restraurant.info.store;

import restraurant.info.model.RestraurantInfo;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class RestraurantStore {

    private static Map<Integer, RestraurantInfo> allRestraurants;

    static {
        allRestraurants = new HashMap<>();

        RestraurantInfo r1 = new RestraurantInfo(101, "McDonalds", "US", "Nashik");
        RestraurantInfo r2 = new RestraurantInfo(102, "Thai Express", "Thai", "Mumbai");
        RestraurantInfo r3 = new RestraurantInfo(103, "Mainland China", "Chinese", "Pune");
        RestraurantInfo r4 = new RestraurantInfo(104, "Vitthal Kamat", "Indian", "Pune");

        allRestraurants.put(r1.getRestaurantID(), r1);
        allRestraurants.put(r2.getRestaurantID(), r2);
        allRestraurants.put(r3.getRestaurantID(), r3);
        allRestraurants.put(r4.getRestaurantID(), r4);
    }

    public static Collection<RestraurantInfo> retrieveAll() {
        return allRestraurants.values();
    }

    public static RestraurantInfo retrieveOne(Integer restaurantId) {
        return allRestraurants.get(restaurantId);
    }
}