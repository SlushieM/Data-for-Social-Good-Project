import java.util.Scanner;

public class DataRunner {
  public static void main(String[] args) {
String[] teams = FileReader.toStringArray("teams.txt");
    double[] wins = FileReader.toDoubleArray("wins.txt");
    double[] loss = FileReader.toDoubleArray("Loss.txt");
    double[] championships = FileReader.toDoubleArray("championships.txt");
    //changed to DoubleArray after int doesn't work
    
  
UserStory nba = new UserStory(teams, wins, loss, championships);
    System.out.println("NBA best teams analysis");
    System.out.println(nba);
    System.out.println();
    System.out.println(nba.findChampionships());
    System.out.println(nba.bestRecord());



    


    
    
    
  }
}
