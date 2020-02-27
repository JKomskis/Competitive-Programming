import java.util.*;
import java.awt.Point;

class Solution {
    public int largestIsland(int[][] grid) {
        List<List<HashSet<Point>>> dp = new ArrayList<>();
        for(int r = 0; r < grid.length; ++r) {
            dp.add(new ArrayList<HashSet<Point>>());
            for(int c = 0; c < grid.length; ++c) {
                dp.get(r).add(null);
            }
        }
        boolean atLeastOneZero = false;
        int max = 0;
        
        for(int r = 0; r < grid.length; ++r) {
            for(int c = 0; c < grid.length; ++c) {
                if(grid[r][c] == 0) {
                    atLeastOneZero = true;
                    HashSet<Point> allPoints = new HashSet<>();
                    if(r != 0 && grid[r-1][c] == 1) {
                        if(dp.get(r-1).get(c) == null) dfs(r-1, c, dp, grid, new HashSet<Point>());
                        allPoints.addAll(dp.get(r-1).get(c));
                    }
                    if(r != grid.length-1 && grid[r+1][c] == 1) {
                        if(dp.get(r+1).get(c) == null) dfs(r+1, c, dp, grid, new HashSet<Point>());
                        allPoints.addAll(dp.get(r+1).get(c));
                    }
                    if(c != 0 && grid[r][c-1] == 1) {
                        if(dp.get(r).get(c-1) == null) dfs(r, c-1, dp, grid, new HashSet<Point>());
                        allPoints.addAll(dp.get(r).get(c-1));
                    }
                    if(c != grid.length-1 && grid[r][c+1] == 1) {
                        if(dp.get(r).get(c+1) == null) dfs(r, c+1, dp, grid, new HashSet<Point>());
                        allPoints.addAll(dp.get(r).get(c+1));
                    }
                    
                    max = Math.max(max, allPoints.size() + 1);
                }
                
            }
        }
        
        if(atLeastOneZero) {
            return max;
        } else {
            return grid.length * grid.length;
        }
    }
    
    public void dfs(int r, int c, List<List<HashSet<Point>>> dp, int[][] grid, HashSet<Point> pointsInComponent) {
        dp.get(r).set(c, pointsInComponent);
        pointsInComponent.add(new Point(r, c));
        
        if(r != 0 && grid[r-1][c] == 1) {
            if(dp.get(r-1).get(c) == null) dfs(r-1, c, dp, grid, pointsInComponent);
        }
        if(r != grid.length-1 && grid[r+1][c] == 1) {
            if(dp.get(r+1).get(c) == null) dfs(r+1, c, dp, grid, pointsInComponent);
        }
        if(c != 0 && grid[r][c-1] == 1) {
            if(dp.get(r).get(c-1) == null) dfs(r, c-1, dp, grid, pointsInComponent);
        }
        if(c != grid.length-1 && grid[r][c+1] == 1) {
            if(dp.get(r).get(c+1) == null) dfs(r, c+1, dp, grid, pointsInComponent);
        }
    }
    
    
}