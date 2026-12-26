package restraurant.cataloge.Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import restraurant.cataloge.model.RestraurantCataloge;
import restraurant.cataloge.model.RestraurantInfoDto;
import restraurant.cataloge.model.RestraurantRatingDto;

@RestController
@RequestMapping("/catalog")
public class RestuarantCatalogController {

    @Autowired
    private RestClient restClient;

    @GetMapping
    public Collection<RestraurantCataloge> retrieveAll() {
        Collection<RestraurantCataloge> allCatalogs = new ArrayList<>();
        String ratingServiceUrl = "http://localhost:8000/rating";

        RestraurantRatingDto[] allRatings = restClient.get()
                .uri(ratingServiceUrl)
                .retrieve()
                .body(RestraurantRatingDto[].class);
//System.out.println(allRatings[0]);
        Collection<RestraurantRatingDto> allRatingDtos =
                Arrays.asList(allRatings);
        String infoServiceUrl = "http://localhost:7000/info/{ID}";
        allRatingDtos.stream().forEach(eachRatingDto -> {

            Integer currentId = eachRatingDto.getRestaurantId();
            float currentRating = eachRatingDto.getOverallRating();
           RestraurantInfoDto eachInfoDto = restClient.get().uri(infoServiceUrl , currentId).retrieve().body(RestraurantInfoDto.class);
            if (eachInfoDto == null) {
                return;
            }
            String currentName = eachInfoDto.getName();
            String currentCuisine = eachInfoDto.getCuisine();
            String currentLocation = eachInfoDto.getLocation();

            RestraurantCataloge cataloge = new RestraurantCataloge(currentName,currentCuisine,currentLocation,currentRating);
            allCatalogs.add(cataloge);
        });
        return allCatalogs;

    }}
