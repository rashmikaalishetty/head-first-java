import java.util.ArrayList;

public class StartupBust {

  private ArrayList<StartUp> startups = new ArrayList<>();
  private GameHelper helper = new GameHelper();
  private int numberOfGuesses = 0;

  private void setUpGame() {
    StartUp one = new StartUp();
    StartUp two = new StartUp();
    StartUp three = new StartUp();
    one.setName("poniez");
    two.setName("hacqi");
    three.setName("cabista");

    startups.add(one);
    startups.add(two);
    startups.add(three);

    System.out.println("Your goal is to sink three startups.");
    System.out.println("poniez, hacqi, cabista");
    System.out.println("Try to sink them all in fewest number of guesses");

    for (StartUp startUp : startups) {
      ArrayList<String> newLocation = helper.placeStartUp(3, startUp);
      startUp.setLocationCells(newLocation);
    }
  }

  private void startPlaying() {
    while (!startups.isEmpty()) {
      String userGuess = helper.getUserInput();
      checkUserGuess(userGuess);
    }
  }

  private void checkUserGuess(String userGuess) {
    numberOfGuesses++;
    String result = "miss";

    for (StartUp startUpToTest : startups) {
      result = startUpToTest.checkYourself(userGuess);

      if (result == "hit") {
        break;
      }
      if (result == "kill") {
        startups.remove(startUpToTest);
        break;
      }
    }
    System.out.println(result);
  }

  public static void main(String[] args) {
    StartupBust game = new StartupBust();
    game.setUpGame();
    game.startPlaying();
  }
}