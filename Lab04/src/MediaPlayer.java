public class MediaPlayer
{
    private int volume;
    private boolean muted;

    public MediaPlayer()
    {
        this.volume = 5;
        this.muted = false;
    }

    public int getVolume()
    {
        return this.volume;
    }

    public void setVolume(int volume)
    {
        this.volume = volume;
    }

    public boolean isMuted()
    {
        return this.muted;
    }

    public void setMuted(boolean muted)
    {
        this.muted = muted;
    }

    public void increaseVolume()
    {
        this.volume++;
    }

    public void decreaseVolume()
    {
        this.volume--;
    }

    public String whatsPlaying()
    {
        return "Nothing to Play";
    }

    @Override
    public String toString()
    {
        return String.format("\n Volume: %d \n %s", getVolume(), whatsPlaying());
    }
}
