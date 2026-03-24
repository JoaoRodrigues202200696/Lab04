public class Station
{
    private double frequency;
    private String name;

    public Station(double frequency, String name)
    {
        if(frequency > 0)
        {
            this.frequency = frequency;
        }
        else
        {
            throw  new IllegalArgumentException("ERRO, frequencia deve ser maior que 0!");
        }
        if(!name.isEmpty())
        {
            this.name = name;
        }
        else
        {
            throw new IllegalArgumentException("ERRO, o nome não pode ser vazio");
        }
    }

    public String getName()
    {
        return name;
    }
}
