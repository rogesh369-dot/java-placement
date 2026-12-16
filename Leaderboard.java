
import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {
    public static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must be equal");
        }
        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < players.length; i++) {
            indexes[i] = i;
        }
        Arrays.sort(indexes, new Comparator<Integer>() {
            public int compare(Integer a, Integer b) {
                int scoreCompare = Integer.compare(scores[b], scores[a]);
                if (scoreCompare != 0) {
                    return scoreCompare;
                }
                return players[a].compareToIgnoreCase(players[b]);
            }
        });

        String[] sortedPlayers = new String[players.length];
        for (int i = 0; i < players.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }
        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {

        String[] players = {"Ravi", "arun", "Kumar", "Bala"};
        int[] scores = {90, 95, 90, 95};
        rankPlayers(players, scores);
        System.out.println("Leaderboard:");
        for (int i = 0; i < players.length; i++) {
            System.out.println(players[i]);
        }
        System.out.println("Original Scores:");
        System.out.println(Arrays.toString(scores));
    }
}
