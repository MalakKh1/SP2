package bibliotek;

public abstract class Title {
    private String title;
    private String literatureType;
    public static final double RATE = 0.067574;

    public Title(String title, String literatureType) {
        this.title = title;
        this.literatureType = literatureType;
    }

    // Beregner bibliotekspenge for denne titel
    public double calculateRoyalty() {
        return calculatePoints() * RATE;
    }

    // Abstract metode - skal implementeres i subklasser
    public abstract double calculatePoints();

    // Konverterer litteraturtype til talværdi
    public double convertLiteratureType() {
        switch (literatureType.toUpperCase()) {
            case "BI":
                return 3.0;
            case "TE":
                return 3.0;
            case "LYRIK":
                return 6.0;
            case "SKØN":
                return 1.7;
            case "FAG":
                return 1.0;
            default:
                return 1.0; // Standard værdi
        }
    }

    public String getTitle() {
        return title;
    }

    public String getLiteratureType() {
        return literatureType;
    }
}