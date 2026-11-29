public class Team {
//returns and combines all data in one
private String name;
  private double wins;
  private double loss;
  private double championships;

  public Team(String name, double wins, double loss, double championships) {

    this.name = name;
    this.wins = wins;
      this.loss = loss;
    this.championships = championships;
  }
  public String getName() {
    return name;
  }
  public double getLosses() {
    return loss;
  }
  public double getChampionships() {
    return championships;
  }
  public double getWins() {
    return wins;
  }
}
