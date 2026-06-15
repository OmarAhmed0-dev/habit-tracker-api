package omar.com.HabitTracker.Service;

import omar.com.HabitTracker.Entity.Habit;
import omar.com.HabitTracker.Entity.HabitCheckin;
import omar.com.HabitTracker.Exception.HabitNotFound;
import omar.com.HabitTracker.Repository.HabitCheckinRepository;
import omar.com.HabitTracker.Repository.HabitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TrackerService {

    private final HabitCheckinRepository habitCheckinRepository;
    private final HabitRepository habitRepository;

    public TrackerService(HabitCheckinRepository habitCheckinRepository, HabitRepository habitRepository) {
        this.habitCheckinRepository = habitCheckinRepository;
        this.habitRepository = habitRepository;
    }

    public int calculateStreak(Long habitId) {
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(()->new HabitNotFound("There is no Habit with id " + habitId));
        List<HabitCheckin> checkins = habitCheckinRepository.findByHabitIdOrderByDateAsc(habitId);

        if(checkins.isEmpty()){
            return 0;
        }
        int streak = 1;
        for(int i =1 ; i<checkins.size();i++){
            LocalDate prev = checkins.get(i-1).getDate();
            LocalDate curr = checkins.get(i).getDate();
            if(curr.minusDays(1).equals(prev)){
                streak++;
            } else {
                streak = 1;
            }
        }
        return streak;
    }

    public List<Habit> getAllHabits(){
        return habitRepository.findAll();
    }

    public Habit getHabitById(Long habitId){
        return habitRepository.findById(habitId)
                .orElseThrow(()->new HabitNotFound("There is no Habit with id " + habitId));
    }

    public void saveHabit(Habit habit){
        habitRepository.save(habit);
    }

    public void deleteHabit(Long habitId){
        habitRepository.deleteById(habitId);
    }

    public void checkInHabit(Long habitId){
        Habit habit = habitRepository.findById(habitId)
                .orElseThrow(()-> new HabitNotFound("There is no Habit with the id " + habitId));
        LocalDate today = LocalDate.now();
        habitCheckinRepository.findByHabitIdAndDate(habitId, today)
                .ifPresent(h -> {throw new IllegalArgumentException("Already checked in today"); });

        HabitCheckin checkin = new HabitCheckin(habit , today);
        habitCheckinRepository.save(checkin);

    }

















}
