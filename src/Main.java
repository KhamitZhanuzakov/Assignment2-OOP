public class Main {
    public static void main(String[] args) {
        System.out.println("=== ARTISTS AND SONGS ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2009);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println(aru.getName() + " active in 2015: " + aru.isActiveIn(2015));
        System.out.println(aru.getName() + " active in 2020: " + aru.isActiveIn(2020));

        Song khamit = new Song("Khamit", aru, 185);
        Song nightCity = new Song("Night City", aru, 214);
        Song longRoad = new Song("Long Road", steppe, 247);
        Song wind = new Song("Wind", steppe, 59);
        System.out.println("Same artist object in two songs: "
                + (khamit.getArtist() == nightCity.getArtist()));
        System.out.println();

        System.out.println("=== INVALID INPUT ===");
        System.out.println("Invalid artist -> " + new Artist("  ", null, 1500));
        System.out.println("Invalid song   -> " + new Song("", null, -20));
        System.out.println();

        System.out.println("=== TWO PLAYLISTS, ONE SHARED SONG ===");
        Playlist morning = new Playlist("Morning", 5);
        morning.add(khamit);
        morning.add(nightCity);
        morning.add(longRoad);

        Playlist evening = new Playlist("Evening", 3);
        evening.add(wind);
        evening.add(khamit);
        System.out.println("Add the same song again: " + evening.add(khamit));

        morning.playAll();
        morning.playAll();
        evening.playAll();

        khamit.like();
        khamit.like();
        longRoad.like();
        wind.like();
        System.out.println("Second like after one play: " + wind.like());
        System.out.printf("Like rate of %s: %.2f%n", khamit.getTitle(), khamit.likeRate());
        System.out.println();

        morning.printReport();
        evening.printReport();
        System.out.println();

        System.out.println("Plays of the shared song in Morning: " + morning.get(0).getPlays());
        System.out.println("Plays of the shared song in Evening: " + evening.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == evening.get(1)));
        System.out.println();

        System.out.println("=== MOST PLAYED, MOVE UP, REMOVE ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        System.out.println("moveUp(2): " + morning.moveUp(2));
        System.out.println("moveUp(0): " + morning.moveUp(0));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        morning.printReport();
        System.out.println("The removed song still lives in Evening: " + evening.get(1));
        System.out.println();

        System.out.println("=== getSongs() RETURNS A COPY ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("Playlist still has:       " + morning.get(0));
    }
}
