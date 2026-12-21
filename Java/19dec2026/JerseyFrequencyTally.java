public class JerseyFrequencyTally {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        boolean[] visited = new boolean[tags.length];

        for (int i = 0; i < tags.length; i++) {
            if (visited[i]) {
                continue;
            }
            int count = 1;
            for (int j = i + 1; j < tags.length; j++) {
                if (tags[j] == tags[i]) {
                    visited[j] = true;
                    count++;
                }
            }
            System.out.println(tags[i] + " -> " + count + " player(s)");
        }
    }
}
