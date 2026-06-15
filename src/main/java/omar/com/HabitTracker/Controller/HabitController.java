package omar.com.HabitTracker.Controller;

import omar.com.HabitTracker.Entity.Habit;
import omar.com.HabitTracker.Repository.HabitRepository;
import omar.com.HabitTracker.Service.TrackerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HabitController {

    private final TrackerService trackerService;
    @Autowired
    public HabitController(TrackerService trackerService) {
        this.trackerService = trackerService;
    }

    @GetMapping("/hello")
    public String sayHello (){
        return "Hello World!";
    }


    @GetMapping("/habits")
    public List<Habit> getHabits(){
        return trackerService.getAllHabits();
    }

    @GetMapping("/habits/{id}")
    public Habit getHabitById(@PathVariable Long id){
        return trackerService.getHabitById(id);
    }

    @PutMapping("/habits")
    public void saveHabit(@RequestBody Habit habit){
        trackerService.saveHabit(habit);
    }

    @DeleteMapping("/habit/{id}")
    public void deletHabit(@PathVariable Long id){
        trackerService.deleteHabit(id);
    }


    @PutMapping("/habits/{id}/checkin")
    public String checkIn(@PathVariable Long id){
        trackerService.checkInHabit(id);
        return "Checked In Habit with id " + id ;
    }

    @GetMapping("habits/{id}/checkInStreak")
    public String checkInStreak(@PathVariable Long id){
        int streak = trackerService.calculateStreak(id);
        return "You a doing this habit for " + streak +" days streak , Good Job";
    }


}
