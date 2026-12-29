public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Arman", "Almaty");
        Viewer viewer = new Viewer("Dana", 18);
        Film firstFilm = new Film("Interstellar", 169);
        Film secondFilm = new Film();
        secondFilm.setTitle("Inception");
        secondFilm.setDurationMinutes(148);
        Film documentary = new Documentary("Free Solo", 100);

        Film[] films = {firstFilm, secondFilm, documentary};
        cinema.setFilms(films);

        cinema.printInfo();
        viewer.printInfo();

        System.out.println("Films by duration:");
        cinema.sortByDuration();
        for (Film film : cinema.getFilms()) {
            film.printInfo();
        }

        if (firstFilm.getDurationMinutes() > secondFilm.getDurationMinutes()) {
            System.out.println(firstFilm.getTitle() + " is longer than " + secondFilm.getTitle());
        } else if (firstFilm.getDurationMinutes() < secondFilm.getDurationMinutes()) {
            System.out.println(secondFilm.getTitle() + " is longer than " + firstFilm.getTitle());
        } else {
            System.out.println("Both films have the same duration.");
        }

        System.out.println("Films up to 150 minutes:");
        for (Film film : cinema.filterByDuration(150)) {
            film.printInfo();
        }

        Film foundFilm = cinema.findFilmByTitle("Inception");
        if (foundFilm != null) {
            System.out.println("Found: " + foundFilm);
        } else {
            System.out.println("Film not found.");
        }

        Film copy = new Film("Inception", 148);
        System.out.println("Equal films: " + secondFilm.equals(copy));
        System.out.println("Same hash code: " + (secondFilm.hashCode() == copy.hashCode()));
    }
}
