package restraurant.info.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import restraurant.info.model.RestraurantInfo;
import restraurant.info.store.RestraurantStore;

import java.util.Collection;

@RestController
@RequestMapping("/info")
public class RestraurantInfoController {
    @GetMapping
    public Collection<RestraurantInfo> retrieveAll(){
        return RestraurantStore.retrieveAll();
    }

    @GetMapping("/{ID}")
    public RestraurantInfo retrieveOne(@PathVariable("ID") Integer ID){
        return RestraurantStore.retrieveOne(ID);
    }
}
