import java.util.HashMap;
import java.util.Map;

public class LC_200_NumberOf_Islands {
    public void charak(char[][] grid, int i, int j){
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] == '0')
            return;
        grid[i][j] = '0';
        charak(grid, i - 1, j);
        charak(grid, i + 1, j);
        charak(grid, i, j -1);
        charak(grid, i, j + 1);
    }

    public int numIslands(char[][] grid) {
        int res = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == '1'){
                    res++;
                    charak(grid ,i, j);
                }
            }
        }

        return res;
    }
}
