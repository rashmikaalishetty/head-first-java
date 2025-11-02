import java.util.ArrayList;
import java.util.Scanner;

public class GameHelper {

  Scanner sc = new Scanner(System.in);

  public ArrayList<String> placeStartUp(int len, StartUp startUp) {
    ArrayList<String> locationCells = new ArrayList<>();
    System.out.println("enter location of the startup " + startUp.getName());
    for (int i = 0; i < len; i++) {
      String loc = sc.nextLine();
      locationCells.add(loc);
    }

    return locationCells;
  }

  public String getUserInput() {
    System.out.println("Enter the guess");
    String str = sc.nextLine();
    return str;
  }

}
