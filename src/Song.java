public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays = 0;
    private int likes = 0;
    Song(String title, Artist artist, int seconds) {
        if(title == null || title.isBlank()) {
            this.title = "Untitled";
        } else {
            this.title = title;
        }
        if(seconds >= 1 && seconds <= 3600) {
            this.seconds = seconds;
        } else {
            this.seconds = 0;
        }
        if(artist == null) {
            this.artist = new Artist(null,null,0);
        } else {
            this.artist = artist;
        }
    }
    public String getTitle() {
        return title;
    }
    public Artist getArtist() {
        return artist;
    }
    public int getSeconds() {
        return seconds;
    }
    public int getPlays() {
        return plays;
    }
    public int getLikes() {
        return likes;
    }
    public int getDurationSeconds() { return seconds; }
    public void play() {
        plays++;
    }
    public boolean like() {
        if(likes == plays) {
            return false;
        } else {
            likes++;
            return true;
        }
    }
    public double likeRate() {
        if(plays == 0) {
             return 0.0;
        } else {
            double reslike = likes;
            double resplay = plays;
            return reslike / resplay;
        }
    }
    public String duration() {
        if(seconds >= 1 && seconds <= 3600) {
            int m = seconds / 60;
            int s = seconds % 60;
            return String.format("%d:%02d", m, s);
        } else {
            return("-:--");
        }
    }
    public String toString() {
        return title + " / " + artist.getName() + " / " + duration() + " / " + plays + " / " + likes;
    }
}
