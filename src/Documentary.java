public class Documentary extends Film {
    public Documentary(String title, int durationMinutes) {
        super(title, durationMinutes);
    }

    @Override
    public String toString() {
        return super.toString() + " (documentary)";
    }
}
