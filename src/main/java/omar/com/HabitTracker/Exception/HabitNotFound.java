package omar.com.HabitTracker.Exception;

public class HabitNotFound extends RuntimeException {
    public HabitNotFound(String message) {
        super(message);
    }
}
