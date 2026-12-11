//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {

    public static void main(String[] args) {

        Film film1 = new Film("Interstellar", "Sci-Fi", 169, 8.7);
        Film film2 = new Film("Avatar", "Fantasy", 162, 7.9);

        Viewer viewer1 = new Viewer("Kulsin", 17, "kulsin@gmail.com");
        Viewer viewer2 = new Viewer("Alex", 20, "alex@gmail.com");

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

        System.out.println("\n=== COMPARISON ===");

        if (film1.getRating() > film2.getRating()) {
            System.out.println(film1.getTitle() + " has a higher rating.");
        } else {
            System.out.println(film2.getTitle() + " has a higher rating.");
        }

        film1.setRating(9.0);

        System.out.println("\nUpdated rating: " + film1.getRating());
    }
}
