public class Main{
    public static void main(String[] args){
        int[][] goalBoard = {
            {1,2,3},
            {6,5,4},
            {7,0,8} //Το 0 είναι το κενό
        };
        State goalState = new State(goalBoard,0.0,0.0,null);
        PuzzleSolver solver = new PuzzleSolver();

        int[][] startBoard1 = {
            {1,0,3},
            {6,5,4},
            {7,2,8}
        };
        State initialState1 = new State(startBoard1,0.0,0.0,null);
        System.out.println("Εκτέλεση πειράματος 1");
        System.out.println("\n Τρέχοντας UCS");
        solver.solveUCS(initialState1,goalState);
        System.out.println("\n Τρέχοντας Α*");
        solver.solveAStar(initialState1,goalState);

        int[][] startBoard2 = {
            {1,2,3},
            {6,5,4},
            {7,0,8}
        };
        State initialState2 = new State(startBoard2,0.0,0.0,null);
        System.out.println("Εκτέλεση πειράματος 2");
        System.out.println("\n Τρέχοντας UCS");
        solver.solveUCS(initialState2,goalState);
        System.out.println("\n Τρέχοντας Α*");
        solver.solveAStar(initialState2,goalState);

        int[][] startBoard3 = {
            {1,2,7},
            {6,5,4},
            {0,8,3}
        };
        State initialState3 = new State(startBoard3,0.0,0.0,null);
        System.out.println("Εκτέλεση πειράματος 3");
        System.out.println("\n Τρέχοντας UCS");
        solver.solveUCS(initialState3,goalState);
        System.out.println("\n Τρέχοντας Α*");
        solver.solveAStar(initialState3,goalState);

        int[][] startBoard4 = {
            {4,8,0},
            {5,7,3},
            {2,1,6}
        };
        State initialState4 = new State(startBoard4,0.0,0.0,null);
        System.out.println("Εκτέλεση πειράματος 4");
        System.out.println("\n Τρέχοντας UCS");
        solver.solveUCS(initialState4,goalState);
        System.out.println("\n Τρέχοντας Α*");
        solver.solveAStar(initialState4,goalState);

        int[][] startBoard5 = {
            {1,5,0},
            {4,6,8},
            {3,7,2}
        };
        State initialState5 = new State(startBoard5,0.0,0.0,null);
        System.out.println("Εκτέλεση πειράματος 5");
        System.out.println("\n Τρέχοντας UCS");
        solver.solveUCS(initialState5,goalState);
        System.out.println("\n Τρέχοντας Α*");
        solver.solveAStar(initialState5,goalState);
    }
}
