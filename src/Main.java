//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Artist artist1 = new Artist("Lana", "pop", 2005);
        Artist artist2 = new Artist("Taylor", "soft rock", 2006);
        Song song1 = new Song("Love Story", artist2, 295);
        Song song2 = new Song("Cruel summer", artist2, 289);
        Song song3 = new Song("Summertime Sadness", artist1, 264);
        Song song4 = new Song("Young and beautiful", artist1, 231);
        Song song5 = new Song("Kausar", artist1, 200);
        Artist artist3 = new Artist("", "rock", 2026);
        System.out.println(artist3);
        Song song6 = new Song("", artist2, 276);
        System.out.println(song6);
        Playlist playlist1 = new Playlist("My songs", 10);
        Playlist playlist2 = new Playlist("Favorites", 15);
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song4);
        playlist1.add(song6);
        playlist2.add(song1);
        playlist2.add(song2);
        playlist2.add(song3);
        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();
        song1.like();
        song5.like();
        song4.like();
        song3.like();
        song1.like();
        playlist1.printReport();
        playlist2.printReport();
        System.out.println("In playlist 1: " + playlist1.get(0).getPlays());
        System.out.println("In playlist 2: " + playlist2.get(0).getPlays());
        playlist1.moveUp(1);
        playlist1.printReport();
        Song removed = playlist1.remove(1);
        playlist1.printReport();
        Song topsong1 = playlist1.mostPlayed();
        System.out.println("Most played song in playlist 1: " + topsong1);
        Song topsong2 = playlist2.mostPlayed();
        System.out.println("Most played song in playlist 2: " + topsong2);
        Song[] array2 = playlist1.getSongs();
        array2[0] = null;
        playlist1.printReport();
        Playlist p1= new Playlist("Testvariant", 5);
        p1.add(new Song("Testsong", artist2, 200));
        Song[] test = p1.getSongs();
        test[0] = null;
    }
}
