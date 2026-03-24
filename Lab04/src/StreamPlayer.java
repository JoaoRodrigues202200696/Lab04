public class StreamPlayer extends MediaPlayer
{
    private Podcast podcast;

    public StreamPlayer()
    {
        super();
        this.podcast = new Podcast("generico");
    }

    public Podcast getPodcast() {
        return podcast;
    }

    public void setPodcast(Podcast podcast)
    {
        this.podcast = podcast;
    }

    @Override
    public String whatsPlaying()
    {
        return String.format("Stream Player: %s", getPodcast().getTitle());
    }
}
