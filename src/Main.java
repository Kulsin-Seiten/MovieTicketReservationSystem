import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Film film1 = new Film("Interstellar", "Sci-Fi", 169, 8.7);
        Film film2 = new Film("Avatar", "Fantasy", 162, 7.9);
        Film film3 = new Film("The Martian", "Sci-Fi", 144, 8.0);

        Viewer viewer1 = new Viewer("Alex", 20, "alex@example.com");
        Viewer viewer2 = new Viewer("Sam", 21, "sam@example.com");

        Cinema cinema1 = new Cinema("Chaplin Cinema", "Astana", 5);
        Cinema cinema2 = new Cinema("Kinopark", "Astana", 7);

        System.out.println("=== FILMS ===");
        film1.displayInfo();
        System.out.println();
        film2.displayInfo();

        System.out.println("\n=== VIEWERS ===");
        viewer1.displayInfo();
        System.out.println();
        viewer2.displayInfo();

        System.out.println("\n=== CINEMAS ===");
        cinema1.displayInfo();
        System.out.println();
        cinema2.displayInfo();

        System.out.println("\n=== POLYMORPHISM ===");
        Person person = viewer1;
        person.displayInfo();

        MovieCatalog catalog = new MovieCatalog();

        catalog.addFilm(film1);
        catalog.addFilm(film2);
        catalog.addFilm(film3);

        System.out.println("\n=== SEARCHING ===");
        Film foundFilm = catalog.searchByTitle("Avatar");

        if (foundFilm != null) {
            System.out.println(foundFilm);
        } else {
            System.out.println("Film not found.");
        }

        System.out.println("\n=== FILTERING ===");
        ArrayList<Film> filteredFilms =
                catalog.filterByGenre("Sci-Fi");

        for (Film film : filteredFilms) {
            System.out.println(film);
        }

        System.out.println("\n=== SORTING BY RATING ===");
        ArrayList<Film> sortedFilms =
                catalog.sortByRating();

        for (Film film : sortedFilms) {
            System.out.println(film);
        }

        System.out.println("\n=== OBJECT COMPARISON ===");
        System.out.println("Are films equal: " + film1.equals(film2));
        System.out.println("Film hash code: " + film1.hashCode());

        film1.setRating(9.0);
        System.out.println("\nUpdated rating: " + film1.getRating());
    }
}