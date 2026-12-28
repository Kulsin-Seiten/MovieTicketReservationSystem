import java.util.ArrayList;
import java.util.Comparator;

public class MovieCatalog {

    private ArrayList<Film> films;

    public MovieCatalog() {
        films = new ArrayList<>();
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public Film searchByTitle(String title) {
        for (Film film : films) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }

    public ArrayList<Film> filterByGenre(String genre) {
        ArrayList<Film> result = new ArrayList<>();

        for (Film film : films) {
            if (film.getGenre().equalsIgnoreCase(genre)) {
                result.add(film);
            }
        }

        return result;
    }

    public ArrayList<Film> sortByRating() {
        ArrayList<Film> sortedFilms = new ArrayList<>(films);

        sortedFilms.sort(
                Comparator.comparingDouble(Film::getRating).reversed()
        );

        return sortedFilms;
    }
}