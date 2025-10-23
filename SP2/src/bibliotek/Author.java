package bibliotek;

import java.util.ArrayList;

public class Author {
    private String name;
    private ArrayList<Title> titles;

    public Author(String name) {
        this.name = name;
        this.titles = new ArrayList<>();
    }

    // Tilføj en titel til forfatteren
    public void addTitle(Title title) {
        titles.add(title);
    }

    // Beregner samlede bibliotekspenge for alle titler
    public double calculateRoyalties() {
        double totalRoyalties = 0.0;

        for (Title title : titles) {
            totalRoyalties += title.calculateRoyalty();
        }

        // Rund af til 2 decimaler
        return Math.round(totalRoyalties * 100.0) / 100.0;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Title> getTitles() {
        return titles;
    }
}