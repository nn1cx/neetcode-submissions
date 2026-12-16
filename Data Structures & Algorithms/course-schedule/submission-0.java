class Solution {

    HashMap<Integer, List<Integer>> preMap = new HashMap<>();
    HashSet<Integer> visitSet = new HashSet<>();

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        for (int i = 0; i < numCourses; i++) {
            preMap.put(i, new ArrayList<>());
        }

        for (int[] prereq: prerequisites) {
            preMap.get(prereq[0]).add(prereq[1]);
        }

        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c)) {
                return false;
            }
        
        }

        return true;
    }

    private boolean dfs(int course) {
        if (visitSet.contains(course)) {
            return false;
        }

        if (preMap.get(course).isEmpty()) {
            return true;
        }

        visitSet.add(course);
        for (int pre: preMap.get(course)) {
            if (!dfs(pre)) {
                return false;
            }
        }

        visitSet.remove(course);
        preMap.put(course, new ArrayList<>());
        return true;
    }
}
