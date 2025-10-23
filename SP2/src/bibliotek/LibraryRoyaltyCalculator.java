package bibliotek;

public class LibraryRoyaltyCalculator {

    public static void main(String[] args) {
        // Opret forfatter: Olga Ravn
        Author olgaRavn = new Author("Olga Ravn");

        // Tilføj printet bog: Celestine
        // 166 sider, SKØN (1.7), 140 eksemplarer
        PrintedBook celestinePrint = new PrintedBook(
                "Celestine (Print)",
                "SKØN",
                140,
                166
        );
        olgaRavn.addTitle(celestinePrint);

        // Tilføj lydbog: Celestine
        // 3 timer og 12 minutter = 192 minutter, SKØN (1.7), 140 eksemplarer
        AudioBook celestineAudio = new AudioBook(
                "Celestine (Lydbog)",
                "SKØN",
                140,
                192
        );
        olgaRavn.addTitle(celestineAudio);

        // Tilføj en ekstra bog for at opfylde kravet om mindst 3 bøger
        PrintedBook extraBook = new PrintedBook(
                "De ansatte",
                "SKØN",
                200,
                136
        );
        olgaRavn.addTitle(extraBook);

        // Beregn og udskriv bibliotekspenge
        double royalties = olgaRavn.calculateRoyalties();
        System.out.println(olgaRavn.getName() + ": " + royalties + "kr");

        // Lav yderligere test med en anden forfatter
        System.out.println("\nEkstra test");

        Author testAuthor = new Author("Test Forfatter");

        // Billedbog
        PrintedBook billedbog = new PrintedBook("Min billedbog", "BI", 50, 30);
        testAuthor.addTitle(billedbog);

        // Fagbog
        PrintedBook fagbog = new PrintedBook("Java Grundbog", "FAG", 100, 400);
        testAuthor.addTitle(fagbog);

        // Lyriksamling som lydbog
        AudioBook lyrikAudio = new AudioBook("Digte", "LYRIK", 75, 120);
        testAuthor.addTitle(lyrikAudio);

        System.out.println(testAuthor.getName() + ": " + testAuthor.calculateRoyalties() + "kr");

        // Debug information - vis point for hver titel
        System.out.println("\nDetaljeret beregning for Olga Ravn");
        for (Title title : olgaRavn.getTitles()) {
            double points = title.calculatePoints();
            double royalty = title.calculateRoyalty();
            System.out.printf("%s: %.0f point = %.2fkr%n",
                    title.getTitle(), points, royalty);
        }
    }
}