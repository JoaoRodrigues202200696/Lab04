public class Podcast
{
    private String title;

    public Podcast(String title)
    {
        if(!title.isEmpty())
        {
            this.title = title;
        }
        else
        {
            throw  new IllegalArgumentException("Title cannot be empty");
        }
    }

    public String getTitle()
    {
        return title;
    }
}
