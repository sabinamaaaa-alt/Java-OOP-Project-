public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Arman", "Almaty");
        Viewer viewer = new Viewer("Dana", 18);
        Film firstFilm = new Film("Interstellar", 169);
        Film secondFilm = new Film();
        secondFilm.setTitle("Inception");
        secondFilm.setDurationMinutes(148);

        cinema.printInfo();
        viewer.printInfo();
        firstFilm.printInfo();
        secondFilm.printInfo();

        if (firstFilm.getDurationMinutes() > secondFilm.getDurationMinutes()) {
            System.out.println(firstFilm.getTitle() + " is longer than " + secondFilm.getTitle());
        } else if (firstFilm.getDurationMinutes() < secondFilm.getDurationMinutes()) {
            System.out.println(secondFilm.getTitle() + " is longer than " + firstFilm.getTitle());
        } else {
            System.out.println("Both films have the same duration.");
        }
    }
}
