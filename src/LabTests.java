public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases (6)
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        check("artist keeps valid values and prints the year",
                aru.getName().equals("Aru Nova") && aru.getGenre().equals("pop")
                        && aru.getDebutYear() == 2018
                        && aru.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", aru, 185);
        Song b = new Song("B", aru, 60);
        Song c = new Song("C", aru, 5);
        check("song keeps artist object and formats duration",
                a.getArtist() == aru && a.duration().equals("3:05") && c.duration().equals("0:05"));

        a.play();
        a.play();
        boolean liked = a.like();
        check("likeRate is a double", liked && Math.abs(a.likeRate() - 0.5) < 0.001);

        Playlist first = new Playlist("First", 3);
        Playlist second = new Playlist("Second", 3);
        first.add(a);
        first.add(b);
        first.add(c);
        second.add(a);
        first.playAll();
        second.playAll();
        check("shared song counts plays from both playlists",
                first.get(0) == second.get(0) && a.getPlays() == 4 && b.getPlays() == 1);

        check("totalSeconds and mostPlayed work",
                first.totalSeconds() == 250 && first.mostPlayed() == a);

        Song removed = first.remove(0);
        check("remove shifts songs left without gaps",
                removed == a && first.getCount() == 2 && first.get(0) == b
                        && first.get(1) == c && first.get(2) == null);

        // Copy check (1)
        Song[] copy = first.getSongs();
        copy[0] = null;
        check("getSongs returns a copy of length count",
                copy.length == 2 && first.get(0) == b && first.getCount() == 2);

        // Boundary cases (6)
        check("debut year boundaries 1899, 1900, 2026, 2027",
                new Artist("X", "pop", 1899).getDebutYear() == 0
                        && new Artist("X", "pop", 1900).getDebutYear() == 1900
                        && new Artist("X", "pop", 2026).getDebutYear() == 2026
                        && new Artist("X", "pop", 2027).getDebutYear() == 0);

        check("isActiveIn is true from the debut year",
                !aru.isActiveIn(2017) && aru.isActiveIn(2018));

        check("song length boundaries 0, 1, 3600, 3601",
                new Song("X", aru, 0).getSeconds() == 0
                        && new Song("X", aru, 1).getSeconds() == 1
                        && new Song("X", aru, 3600).getSeconds() == 3600
                        && new Song("X", aru, 3601).getSeconds() == 0);

        check("capacity is limited to 1..100",
                new Playlist("X", 0).getCapacity() == 1
                        && new Playlist("X", 100).getCapacity() == 100
                        && new Playlist("X", 101).getCapacity() == 100);

        check("moveUp works only for index 1 to count - 1",
                !first.moveUp(0) && !first.moveUp(2) && first.get(0) == b
                        && first.moveUp(1) && first.get(0) == c && first.get(1) == b);

        Playlist empty = new Playlist("Empty", 2);
        check("mostPlayed is null when empty and the first song on a tie",
                empty.mostPlayed() == null && first.mostPlayed() == c);

        // Invalid cases (5)
        Artist badArtist = new Artist(null, "  ", -5);
        check("invalid artist is stored as unknown",
                badArtist.toString().equals("Unknown artist (other)") && !badArtist.isActiveIn(2026));

        Song badSong = new Song(" ", null, -1);
        check("invalid song is stored as unknown",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.getSeconds() == 0 && badSong.duration().equals("-:--"));

        check("like without a play is rejected",
                !badSong.like() && badSong.getLikes() == 0 && badSong.likeRate() == 0.0);

        Playlist small = new Playlist(null, 2);
        boolean addedA = small.add(a);
        boolean addedTwice = small.add(a);
        boolean addedNull = small.add(null);
        boolean addedB = small.add(b);
        boolean addedToFull = small.add(c);
        check("add rejects duplicate, null and full playlist",
                small.getName().equals("New playlist") && addedA && !addedTwice
                        && !addedNull && addedB && !addedToFull && small.getCount() == 2);

        check("get and remove return null for a bad index",
                small.get(-1) == null && small.get(2) == null
                        && small.remove(-1) == null && small.remove(2) == null
                        && small.getCount() == 2);

        System.out.println("\nPassed: " + passed + ", Failed: " + failed);
    }
}
