import java.util.ArrayList;
import java.util.List;

public class LiveRadioPlayer extends MediaPlayer
{
    private List<Station> stationList;
    private Station currentStation;

    public LiveRadioPlayer()
    {
        super();
        stationList = new ArrayList<Station>();
    }

    public List<Station> getStationList()
    {
        return stationList;
    }

    public Station getCurrentStation()
    {
        return currentStation;
    }

    @Override
    public String whatsPlaying()
    {
        return String.format("Estação atual: %s",  getCurrentStation().getName());
    }

    public int getCurrentStationPositionInList()
    {
        return stationList.indexOf(currentStation);
    }

    public void nextStation()
    {
        int currentStationPositionInList = getCurrentStationPositionInList();
        if(currentStationPositionInList < stationList.size())
        {
            this.currentStation = stationList.get(currentStationPositionInList +1);
        }
        else
        {
            this.currentStation = stationList.get(0);
        }

    }

    public void previousStation()
    {
        int currentStationPositionInList = getCurrentStationPositionInList();
        if(currentStationPositionInList > 0)
        {
            this.currentStation = stationList.get(currentStationPositionInList -1);
        }
        else
        {
            this.currentStation = stationList.get(getStationList().size());
        }
    }

    public void setStationList(List<Station> lista)
    {
        this.stationList = lista;
    }
}
