import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AppStart
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int option = -1;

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

        /*
        do
        {
            System.out.println("===MENU DE MIDIA ===========");
            System.out.println("1- O QUE ESTÁ A TOCAR ?");
            System.out.println("2- AUMENTAR VOLUME");
            System.out.println("3- DIMINUIR VOLUME");
            System.out.println("4- PRÓXIMA ESTAÇÃO");
            System.out.println("5- ESTAÇÃO ANTERIOR");
            System.out.println("Escolha uma opção");
            option = input.nextInt();
        }while (option != 0);
        */
        
        st1.setPodcast(podcasts.get(0));
        System.out.println(st1.whatsPlaying());

        lr1.setStationList(stations);

        lr1.increaseVolume();
        lr1.increaseVolume();
        lr1.increaseVolume();

        lr1.nextStation();
        System.out.printf("Volume da rádio ao vivo: %d \n", lr1.getVolume());
        lr1.increaseVolume();
        lr1.increaseVolume();
        lr1.increaseVolume();
        System.out.printf("Volume da rádio ao vivo depois do aumento: %d \n", lr1.getVolume());

        System.out.printf("%s \n",lr1.whatsPlaying());

        lr1.nextStation();
        System.out.printf("%s (depois de avançar): \n",lr1.whatsPlaying());

        lr1.nextStation();
        System.out.printf("%s (depois de avançar): \n",lr1.whatsPlaying());


        lr1.previousStation();
        System.out.printf("%s (depois de recuar): \n",lr1.whatsPlaying());

        for(MediaPlayer mediaPlayer : mediaPlayers)
        {
            System.out.printf("\n %s", mediaPlayer.whatsPlaying());
        }
    }


}
