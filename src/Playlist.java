public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;
    Playlist(String name, int capacity) {
        if (name == null || name.isBlank()) {
            this.name = "New playlist";
        } else {
            this.name = name;
        }
        if (capacity < 1) {
            capacity = 1;
        } else if (capacity > 100) {
            capacity = 100;
        }
        this.songs = new Song[capacity];
        this.count = 0;
    }
    public String getName() {
        return name;
    }
    public int getCount() {
        return count;
    }
    public int getCapacity() {
        return songs.length;
    }
    public boolean add(Song s) {
        if(s == null || count >= songs.length) {
            return false;
        }
        for(int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }
    public Song get(int index) {
        if(index >= 0 && index < count) {
           return songs[index];
        } else {
            return null;
        }
    }
    public Song remove(int index) {
        if(index < 0 || index>= count) {
            return null;
        } else {
            Song removed = songs[index];
            for(int i = index; i < count-1; i++) {
                songs[i] = songs[i + 1];
            }
            count--;
            songs[count] = null;
            return removed;
        }
    }
    public boolean moveUp(int index){
        if(index <= 0 || index >= count) {
            return false;
        } else {
            Song save = songs[index];
            songs[index] = songs[index - 1];
            songs[index - 1] = save;
            return true;
        }
    }
    public void playAll() {
        for(int i = 0; i < count; i++) {
            songs[i].play();
        }
    }
    public int totalSeconds() {
        int sum = 0;
        for(int i = 0; i < count; i++) {
           sum += songs[i].getDurationSeconds();
        }
        return sum;
    }
    public Song mostPlayed() {
        if(count == 0) {
            return null;
        }
        Song mostplayed = songs[0];
        for(int i = 1; i < count; i++) {
            if(songs[i].getPlays() > mostplayed.getPlays()) {
                mostplayed = songs[i];
            }
        }
        return mostplayed;
    }
    public Song[] getSongs() {
        Song[] a = new Song[count];
        for(int i = 0; i < count; i++) {
            a[i] = songs[i];
        }
        return a;
    }
    public String toString() {
        return name + " / " + count + " / " + songs.length + " / " +  String.format("%d:%02d", totalSeconds() / 60, totalSeconds() % 60);
    }
    public void printReport() {
        for(int i = 0; i < count; i++) {
            System.out.println((i + 1) + "." + songs[i]);
        }
    }
}
