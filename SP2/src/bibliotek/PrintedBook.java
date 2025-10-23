package bibliotek;

public class PrintedBook extends Title {
    private int pages;
    private int copies;

    public PrintedBook(String title, String literatureType, int copies, int pages) {
        super(title, literatureType);
        this.copies = copies;
        this.pages = pages;
    }

    @Override
    public double calculatePoints() {
        // Formel: sider × litteraturtype × eksemplarer
        return pages * convertLiteratureType() * copies;
    }

    public int getPages() {
        return pages;
    }

    public int getCopies() {
        return copies;
    }
}