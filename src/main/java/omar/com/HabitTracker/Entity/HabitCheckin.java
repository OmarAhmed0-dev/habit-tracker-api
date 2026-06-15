package omar.com.HabitTracker.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

import static jakarta.persistence.CascadeType.ALL;

@Entity
//@Table(name = "habit_checkins" , uniqueConstraints =@UniqueConstraint(columnNames ={"habit_id" ,"date"} ))
@Table(name = "habit_checkin")
public class HabitCheckin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne  //One habit Can have Multible checkins
    @JoinColumn(name = "habit_id")
    private Habit habit;

    @Column(name = "checkin_date")
    private LocalDate date;

    public HabitCheckin() {}

    public HabitCheckin(Habit habit, LocalDate date) {
        this.date = date;
        this.habit = habit;
    }

    public Habit getHabit() {
        return habit;
    }

    public void setHabit(Habit habit) {
        this.habit = habit;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
