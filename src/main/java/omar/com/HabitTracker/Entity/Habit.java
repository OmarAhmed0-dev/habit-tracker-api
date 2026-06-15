package omar.com.HabitTracker.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "habit")
public class Habit {


    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "title")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "created_at")
    private LocalDate createdAt = LocalDate.now();

    @OneToMany(mappedBy = "habit" ,cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HabitCheckin> checkinList = new ArrayList<>();


    public Habit() {}

    public Habit(String name, String description) {
        this.name = name;
        this.description = description;
        this.createdAt = LocalDate.now();
    }

    public String getName() {
        return name;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//
//    public List<HabitCheckin> getCheckinList() {
//        return checkinList;
//    }
//
//    public void setCheckinList(List<HabitCheckin> checkinList) {
//        this.checkinList = checkinList;
//    }

    @Override
    public String toString() {
        return "Habit{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
