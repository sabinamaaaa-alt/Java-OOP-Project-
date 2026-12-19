public class Film {
    private String title;
    private int durationMinutes;

    public Film() {
    }

    public Film(String title, int durationMinutes) {
        this.title = title;
        this.durationMinutes = durationMinutes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public void printInfo() {
        System.out.println("Film: " + title + ", " + durationMinutes + " minutes");
    }
}
