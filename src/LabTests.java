public class LabTests {
    private static int passed = 0, failed = 0;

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
        Artist artist1 = new Artist("Lana", "pop", 2005);
        check("normal: name stored", artist1.getName().equals("Lana"));
        check("normal: genre stored", artist1.getGenre().equals("pop"));
        check("normal: debut year stored", artist1.getDebutYear() == 2005);
        Artist artist2 = new Artist("Taylor", "soft rock", 2026);
        check("boundary: debut year 2026 accepted", artist2.getDebutYear() == 2026);
        Playlist playlist1 = new Playlist("My songs", 100);
        check("boundary: capacity 100 accepted", playlist1.getCapacity() == 100);
        Playlist playlist2 = new Playlist("Favorites", 1);
        check("boundary: capacity 1 accepted", playlist2.getCapacity() == 1);
        Song song6 = new Song("", artist2, -34);
        check("song6: empty title replaced",song6.getTitle().equals("Untitled"));
        check("song6: empty seconds replaced",song6.getSeconds() == 0);
        Song song3 = new Song("", artist1, 264);
        check("song3: empty title replaced",song3.getTitle().equals("Untitled"));
        Playlist p1= new Playlist("Testvariant", 5);
        check("copy test passed", p1.get(0) == null);
        System.out.println("passed:" + passed + ", failed :" + failed);
    }
}
