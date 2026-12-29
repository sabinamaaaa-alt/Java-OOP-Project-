public class Film {
    private String title = "";
    private int durationMinutes;

    public Film() {
    }

    public Film(String title, int durationMinutes) {
        setTitle(title);
        setDurationMinutes(durationMinutes);
    }

    public String getTitle() {
        return title;
    }

    public final void setTitle(String title) {
        if (title != null) {
            this.title = title;
        }
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public final void setDurationMinutes(int durationMinutes) {
        if (durationMinutes > 0) {
            this.durationMinutes = durationMinutes;
        }
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Film: " + title + ", " + durationMinutes + " minutes";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Film other = (Film) obj;
        return title.equals(other.title) && durationMinutes == other.durationMinutes;
    }

    @Override
    public int hashCode() {
        return 31 * title.hashCode() + durationMinutes;
    }
}
