public class Playlist {
    private String name;
    private String creator;
    private int songCount;
    private String category;

    public Playlist() {
        this.name = "My Playlist";
        this.creator = "Unknown";
        this.songCount = 0;
        this.category = "General";
    }

    public Playlist(String name, String creator, int songCount, String category) {
        this.name = name;
        this.creator = creator;
        this.songCount = songCount;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public String getCreator() {
        return creator;
    }

    public int getSongCount() {
        return songCount;
    }

    public String getCategory() {
        return category;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void setSongCount(int songCount) {
        this.songCount = songCount;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void displayInfo() {
        System.out.println("Playlist: " + name + " by " + creator + " - " + songCount + " songs - Category: " + category);
    }

    public String toString() {
        return "Playlist{name='" + name + "', creator='" + creator + "', songCount=" + songCount + ", category='" + category + "'}";
    }
}