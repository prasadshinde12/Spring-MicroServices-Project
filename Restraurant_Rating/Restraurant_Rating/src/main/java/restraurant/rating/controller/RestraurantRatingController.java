package restraurant.rating.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import restraurant.rating.model.RestraurantRating;
import restraurant.rating.store.RestraurantRatingStore;

import java.util.List;

@RestController
@RequestMapping("/rating")
public class RestraurantRatingController {
    @GetMapping
    public List<RestraurantRating> retrieveAll(){

        return RestraurantRatingStore.getAllRatings();
    }
}
