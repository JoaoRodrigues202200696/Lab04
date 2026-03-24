import java.util.ArrayList;
import java.util.List;

public class AppStart
{
    public static void main(String[] args)
    {

        //CRIAR OBJETOS
        StreamPlayer st1 = new StreamPlayer();

        LiveRadioPlayer lr1 = new LiveRadioPlayer();
        //FIM DE CRIAR OBJETOS

        //CRIAR LISTAS
        List<Podcast> podcasts = new ArrayList<>();

        List<Station> stations = new ArrayList<>();

        List<MediaPlayer> mediaPlayers = new ArrayList<>();
        //FIM DE CRIAR LISTAS

        //PREENCHER LISTAS
        stations.add(new Station(88.3, "KFM"));
        stations.add(new Station(93.2, "RFM"));
        stations.add(new Station(95.7, "Antena 1"));
        stations.add(new Station(97.4, "Rádio Comercial"));
        stations.add(new Station(101.9, "Orbital"));

        podcasts.add(new Podcast("O CEO é o limite"));

        mediaPlayers.add(st1);
        mediaPlayers.add(lr1);


        //FIM DE PREENCHER LISTAS
        st1.setPodcast(podcasts.get(0));
        System.out.println(st1.whatsPlaying());

        lr1.setStationList(stations);

        lr1.increaseVolume();
        lr1.increaseVolume();
        lr1.increaseVolume();

        lr1.nextStation();
        System.out.printf("Volume da rádio ao vivo: %d \n", lr1.getVolume());

        lr1.nextStation();
        System.out.printf("Estação atual: %s \n",lr1.whatsPlaying());

        lr1.nextStation();
        System.out.printf("Estação atual: %s \n",lr1.whatsPlaying());


        for(MediaPlayer mediaPlayer : mediaPlayers)
        {
            System.out.printf(mediaPlayer.whatsPlaying());
        }

    }
}
