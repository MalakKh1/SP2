package bibliotek;

public class AudioBook extends Title {
    private int durationInMinutes;
    private int copies;

    public AudioBook(String title, String literatureType, int copies, int durationInMinutes) {
        super(title, literatureType);
        this.copies = copies;
        this.durationInMinutes = durationInMinutes;
    }

    @Override
    public double calculatePoints() {
        // Formel: (varighed i minutter × 0.5) × litteraturtype × eksemplarer
        return (durationInMinutes * 0.5) * convertLiteratureType() * copies;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public int getCopies() {
        return copies;
    }
}