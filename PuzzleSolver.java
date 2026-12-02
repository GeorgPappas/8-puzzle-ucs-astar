import java.util.PriorityQueue;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

public class PuzzleSolver{
    
    public void solveUCS(State initialState, State goalState){
        PriorityQueue<State> openList = new PriorityQueue<>();
        HashSet<State> closedSet = new HashSet<>();
        int expansions = 0; 
        openList.add(initialState);
        while(!openList.isEmpty()){
            State current = openList.poll();
            if(current.equals(goalState)){
                System.out.println("Βρέθηκε λύση με τη μέθοδο UCS");
                printSolution(current, expansions);
                return;
            }
            if(closedSet.contains(current)){
                continue;
            }
            closedSet.add(current);
            expansions++;
            List<State> children = current.generateSuccessors(); 
            for(State child : children){
                if(!closedSet.contains(child)){
                    openList.add(child);
                }
            }
        }
        System.out.println("Η ουρά άδειασε, Δεν βρέθηκε λύση");
    }

    private void printSolution(State goalNode, int expansions){
        List<State> path = new ArrayList<>();
        State current = goalNode;
        while(current != null){
            path.add(current);
            current = current.parent;
        }
        System.out.println("Αριθμός Επεκτάσεων: " + expansions);
        System.out.println("Συνολικό Κόστος: " + goalNode.g);
        System.out.println("Μονοπάτι:");
        int stepCounter = 0;
        for(int i = path.size()-1;i>=0;i--){
            System.out.println("Βήμα " + stepCounter + " (Κόστος μέχρι εδώ: " + path.get(i).g + "):");
            printBoard(path.get(i).board);
            System.out.println();
            stepCounter++;
        }
    }

    private void printBoard(int[][] board){
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void solveAStar(State initialState, State goalState){
        PriorityQueue<State> openList = new PriorityQueue<>();
        HashSet<State> closedSet = new HashSet<>();
        int expansions = 0; 
        initialState.calculateAndSetH(goalState);
        openList.add(initialState);

        while(!openList.isEmpty()){
            State current = openList.poll();
            if(current.equals(goalState)){
                System.out.println("Βρέθηκε λύση με τη μέθοδο A*");
                printSolution(current, expansions);
                return;
            }
            if(closedSet.contains(current)){
                continue;
            }
            closedSet.add(current);
            expansions++;
            List<State> children = current.generateSuccessors(); 
            for(State child : children){
                if(!closedSet.contains(child)){
                    child.calculateAndSetH(goalState);
                    openList.add(child);
                }
            }
        }
        System.out.println("Η ουρά άδειασε, Δεν βρέθηκε λύση με τον Α*");
    }
}
