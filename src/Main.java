public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Kairat Pulse", "electronic", 2021);

        Song s1 = new Song("Patrick", a1, 185);
        Song s2 = new Song("Spongbob", a1, 210);
        Song s3 = new Song("Rain", a2, 240);
        Song s4 = new Song("Morgan Friman", a2, 195);

        Artist badArtist = new Artist("   ", "", 1800);
        Song badSong = new Song(null, null, 5000);
        System.out.println(badArtist);
        System.out.println(badSong);

        Playlist p1 = new Playlist("Morning Vibes", 5);
        Playlist p2 = new Playlist("Workout Mix", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s1.like();
        s2.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Shared song plays in p1: " + p1.get(0).getPlays()
                + ", in p2: " + p2.get(0).getPlays());

        p1.moveUp(2);
        System.out.println("Removed: " + p1.remove(1));
        System.out.println("Most played: " + p1.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("After copy[0] = null, p1.get(0): " + p1.get(0));
    }
}