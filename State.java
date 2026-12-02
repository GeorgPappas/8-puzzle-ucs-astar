import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class State implements Comparable<State>{
    int[][] board;
    double g;
    double h;
    State parent;

    public State(int[][] board, double g, double h, State parent){
        this.board = new int[3][3];
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                this.board[i][j] = board[i][j];
            }
        }
        this.g = g;
        this.h = h;
        this.parent = parent;
    }

    public double getF(){
        return g + h;
    }

    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }else if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        State other = (State) obj;
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                if(this.board[i][j] != other.board[i][j]){
                    return false; 
                }
            }
        }
        return true;
    }

    public int hashCode(){
        return Arrays.deepHashCode(this.board);
    }

    public int compareTo(State other){
        return Double.compare(this.getF(), other.getF());
    }

    public double getWrapDistance(int r1, int c1, int r2, int c2){
        int rowDiff = Math.abs(r1 - r2);
        int colDiff = Math.abs(c1 - c2);
        int rowDist = Math.min(rowDiff, 3 - rowDiff);
        int colDist = Math.min(colDiff, 3 - colDiff);
        return rowDist + colDist;
    }

    public void calculateAndSetH(State goalState){
        double totalH = 0.0;
        for(int r1 = 0;r1<3;r1++){
            for(int c1 = 0;c1<3;c1++){
                int tile = this.board[r1][c1];
                if(tile == 0){
                    continue;
                }
                int r2 = -1;
                int c2 = -1;
                boolean found = false;
                for(int i = 0;i<3 && !found;i++){
                    for(int j =0;j<3 && !found;j++){
                        if(goalState.board[i][j] == tile){
                            r2 = i;
                            c2 = j;
                            found = true;
                        }
                    }
                }
                double directCost = getWrapDistance(r1,c1,r2,c2);

                double viaBottomLeft = getWrapDistance(r1,c1,2,0) + 0.5 + getWrapDistance(0,2,r2,c2);

                double viaTopRight = getWrapDistance(r1,c1,0,2) + 0.5 + getWrapDistance(2,0,r2,c2);

                double minCost = Math.min(directCost, Math.min(viaBottomLeft,viaTopRight));
                totalH += minCost;
            }
        }
        this.h = totalH;
    }

    public State createSuccessor(int zeroRow,int zeroCol, int targetRow, int targetCol, double moveCost){
        int[][] newBoard = new int[3][3];
        for(int i = 0;i<3;i++){
            for(int j = 0;j<3;j++){
                newBoard[i][j] = this.board[i][j];
            }
        }
        newBoard[zeroRow][zeroCol] = newBoard[targetRow][targetCol];
        newBoard[targetRow][targetCol] = 0;
        double newG = this.g + moveCost;
        return new State(newBoard,newG,0.0,this);
    }



    public List<State> generateSuccessors(){
        List<State> successors = new ArrayList<>();
        int row = -1;
        int col = -1;
        for(int i = 0;i<3;i++){
            for(int j = 0; j<3;j++){
                if(this.board[i][j] == 0){
                    row = i;
                    col = j;
                    break;
                }
            }
        }

        if(row > 0){
            successors.add(createSuccessor(row,col, row-1,col, 1.0));
        }
        if(row < 2){
            successors.add(createSuccessor(row,col, row+1,col, 1.0)); 
        }
        if(col > 0){
            successors.add(createSuccessor(row,col,row, col-1, 1.0)); 
        }
        if(col < 2){
            successors.add(createSuccessor(row,col,row, col+1, 1.0)); 
        }

        if(row == 0){
            successors.add(createSuccessor(row,col, 2,col, 1.0)); 
        }
        if(row == 2){
            successors.add(createSuccessor(row,col, 0,col, 1.0));
        }
        if(col == 0){
            successors.add(createSuccessor(row,col,row,2, 1.0));
        }
        if(col == 2){
            successors.add(createSuccessor(row,col,row,0, 1.0)); 
        }

        if(row == 2 && col == 0){
            successors.add(createSuccessor(row,col, 0, 2, 0.5));  
        }
        if(row == 0 && col == 2){
            successors.add(createSuccessor(row,col, 2, 0, 0.5)); 
        }

        return successors;
    }


}
