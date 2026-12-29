public class Cinema {
    private String name = "";
    private String city = "";
    private Film[] films = new Film[0];

    public Cinema() {
    }

    public Cinema(String name, String city) {
        setName(name);
        setCity(city);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name != null) {
            this.name = name;
        }
    }

    public String getCity() {
        return city;
    }

    public final void setCity(String city) {
        if (city != null) {
            this.city = city;
        }
    }

    public void setFilms(Film[] films) {
        if (films == null) {
            return;
        }
        for (Film film : films) {
            if (film == null) {
                return;
            }
        }
        this.films = films.clone();
    }

    public Film[] getFilms() {
        return films.clone();
    }

    public Film findFilmByTitle(String title) {
        for (Film film : films) {
            if (film.getTitle().equals(title)) {
                return film;
            }
        }
        return null;
    }

    public Film[] filterByDuration(int maxMinutes) {
        int count = 0;
        for (Film film : films) {
            if (film.getDurationMinutes() <= maxMinutes) {
                count++;
            }
        }

        Film[] result = new Film[count];
        int index = 0;
        for (Film film : films) {
            if (film.getDurationMinutes() <= maxMinutes) {
                result[index] = film;
                index++;
            }
        }
        return result;
    }

    public void sortByDuration() {
        for (int i = 0; i < films.length - 1; i++) {
            for (int j = 0; j < films.length - 1 - i; j++) {
                if (films[j].getDurationMinutes() > films[j + 1].getDurationMinutes()) {
                    Film temp = films[j];
                    films[j] = films[j + 1];
                    films[j + 1] = temp;
                }
            }
        }
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Cinema: " + name + ", " + city;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Cinema other = (Cinema) obj;
        return name.equals(other.name) && city.equals(other.city);
    }

    @Override
    public int hashCode() {
        return 31 * name.hashCode() + city.hashCode();
    }
}
