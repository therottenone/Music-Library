public class Main {
    public static void main(String[] args) {
        System.out.println("Music Library System\n");

        System.out.println("Creating Songs");
        Song song1 = new Song("Bohemian Rhapsody", "Queen", 354, "Rock");
        Song song2 = new Song("Hurt", "Nine Inch Nails", 183, "Industrial");
        Song song3 = new Song();
        song3.setTitle("Billie Jean");
        song3.setArtist("Michael Jackson");
        song3.setDuration(294);
        song3.setGenre("Pop");

        System.out.println(song1);
        System.out.println(song2);
        System.out.println(song3);
        System.out.println();

        System.out.println("Creating Artists");
        Artist artist1 = new Artist("The Beatles", "Rock", 13);
        Artist artist2 = new Artist("Aphex Twin", "Ambient", 11);
        Artist artist3 = new Artist();
        artist3.setName("Metallica");
        artist3.setGenre("Metal");
        artist3.setAlbumCount(10);

        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(artist3);
        System.out.println();

        System.out.println("Creating Playlists");
        Playlist playlist1 = new Playlist("Rock Classics", "Dias", 25, "Rock");
        Playlist playlist2 = new Playlist("My Favorites", "Jan", 50, "Mixed");
        Playlist playlist3 = new Playlist();
        playlist3.setName("Workout Music");
        playlist3.setCreator("Ali");
        playlist3.setSongCount(30);
        playlist3.setCategory("Fitness");

        System.out.println(playlist1);
        System.out.println(playlist2);
        System.out.println(playlist3);
        System.out.println();

        System.out.println("Comparing Songs");
        System.out.println("song1 title: " + song1.getTitle());
        System.out.println("song2 title: " + song2.getTitle());
        System.out.println("Are titles equal? " + song1.getTitle().equals(song2.getTitle()));
        System.out.println("song1 duration: " + song1.getDuration() + "s");
        System.out.println("song3 duration: " + song3.getDuration() + "s");
        System.out.println("Is song1 longer than song3? " + (song1.getDuration() > song3.getDuration()));
        System.out.println();

        System.out.println("Comparing Artists");
        System.out.println("artist1 genre: " + artist1.getGenre());
        System.out.println("artist2 genre: " + artist2.getGenre());
        System.out.println("Same genre? " + artist1.getGenre().equals(artist2.getGenre()));
        System.out.println("artist1 albums: " + artist1.getAlbumCount());
        System.out.println("artist3 albums: " + artist3.getAlbumCount());
        System.out.println("Does artist1 have more albums? " + (artist1.getAlbumCount() > artist3.getAlbumCount()));
        System.out.println();

        System.out.println("Comparing Playlists");
        System.out.println("playlist1 creator: " + playlist1.getCreator());
        System.out.println("playlist2 creator: " + playlist2.getCreator());
        System.out.println("Same creator? " + playlist1.getCreator().equals(playlist2.getCreator()));
        System.out.println("playlist1 song count: " + playlist1.getSongCount());
        System.out.println("playlist2 song count: " + playlist2.getSongCount());
        System.out.println("Does playlist2 have more songs? " + (playlist2.getSongCount() > playlist1.getSongCount()));
    }
}