import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    String[][] spaceGrid = {
            {"Empty", "Asteroids", "Planet"},
            {"Alien Ship", "Empty", "Space Station"},
            {"Comet", "Black Hole", "Empty"}
    };

    // Display the initial state of the space grid
    //TODO
        System.out.println("Space Grid:");
        displayGrid(spaceGrid);

    // Simulate traveling through space by visiting random sectors
    //TODO
        System.out.println("Starting space travel...");
    Random random=new Random();
    random.nextInt()
    int totalEvents = 5;
        for (int i = 0; i < totalEvents; i++) {
        // Get random row index
            int row= random.nextInt(spaceGrid.length);
        // Get random column index
            int col=random.nextInt(spaceGrid[row].length);
        //TODO

        System.out.println("Visiting sector [" + row + "][" + col + "]: " + spaceGrid[row][col]);
    }

    // Calculate the number of "Empty" sectors
    //TODO

        int emptySectors=countEmptySectors(spaceGrid);
        System.out.println("\n\n\nTotal empty sectors: "+emptySectors);

    // Find the largest "event" (based on ASCII comparison) in the space grid
    //TODO
        String largeEvent=findLargestEvent(spaceGrid);
        System.out.println("Largest event in space grid: "+largeEvent);

    }

// Method to display the space grid
public static void displayGrid(String[][] grid) {
    for (String[] rows:grid){
        for (String cell: rows)
        {
            System.out.print(cell+" ");
        }
        System.out.println();
    }
}

// Method to count the number of "Empty" sectors in the space grid
public static int countEmptySectors(String[][] grid) {
        int emptySectors=0;
        String str="Empty";
    for (String[] rows:grid){
        for (String cell: rows)
        {
            if(cell.equalsIgnoreCase(str)){
                emptySectors+=1;
            }
        }

    }
    return emptySectors;
}

// Method to find the largest event in the space grid (lexicographically)
public static String findLargestEvent(String[][] grid) {
    //TODO
    String largeEvent=grid[0][0];
    for (String[] row:grid){
        for( String cell:row){
            if (largeEvent.compareToIgnoreCase(cell)<0){
                largeEvent=cell;
            }
        }
    }
    return largeEvent;
}
}