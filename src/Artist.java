public class Artist {
    private String name;
    private String genre;
    private int albumCount;

    public Artist() {
        this.name = "Unknown";
        this.genre = "Unknown";
        this.albumCount = 0;
    }

    public Artist(String name, String genre, int albumCount) {
        this.name = name;
        this.genre = genre;
        this.albumCount = albumCount;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getAlbumCount() {
        return albumCount;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setAlbumCount(int albumCount) {
        this.albumCount = albumCount;
    }

    public void displayInfo() {
        System.out.println("Artist: " + name + " - Genre: " + genre + " - Albums: " + albumCount);
    }

    public String toString() {
        return "Artist{name='" + name + "', genre='" + genre + "', albumCount=" + albumCount + "}";
    }
}