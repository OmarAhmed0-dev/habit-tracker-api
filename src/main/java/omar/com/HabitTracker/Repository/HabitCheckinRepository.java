package omar.com.HabitTracker.Repository;

import omar.com.HabitTracker.Entity.HabitCheckin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface HabitCheckinRepository extends JpaRepository<HabitCheckin,Long> {
    Optional<HabitCheckin> findByHabitIdAndDate(Long habitId, LocalDate date);
    List<HabitCheckin> findByHabitIdOrderByDateAsc(Long habitId);

}
