package com.example.exercise12q1.Controller;


import com.example.exercise12q1.Api.ApiResponse;
import com.example.exercise12q1.Model.Tracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tracker")
public class TrackerController {

    ArrayList<Tracker> trackerArrrayList = new ArrayList<>();


    // get
    @GetMapping("/get")
    public ArrayList<Tracker> getTracker(){
        return trackerArrrayList;
    }


    // post
    @PostMapping("/add")
    public ApiResponse addTracker(@RequestBody Tracker tracker){
        trackerArrrayList.add(tracker);
        return new ApiResponse("Tracker added successfully ");
    }


    // put , Update
    @PutMapping("/update/{index}")
    public ApiResponse updateTracker(@PathVariable int index,@RequestBody Tracker tracker){
        trackerArrrayList.set(index, tracker);
        return new ApiResponse("Tracker update successfully");
    }


    // delete
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTracker(@PathVariable int index){
        trackerArrrayList.remove(index);
        return new ApiResponse("Tracker deleted successfully");
    }

    // update status
    @PutMapping("/update/status/{index}/{status}")
    public ApiResponse updateTrackerStatus(@PathVariable int index,@PathVariable boolean status){
        trackerArrrayList.get(index).setStatus(status);
        return new ApiResponse("Tracker Status update successfully");
    }

    // search by title
    @GetMapping("/search/title/{title}")
    public Tracker searchTrackerTitle(@PathVariable String title){
        for(Tracker tracker:trackerArrrayList){
            if(tracker.getTitle().equalsIgnoreCase(title)){
                return tracker;
            }
        }
        return null;
    }



}
