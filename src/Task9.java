import java.util.ArrayList;

public class Task9{

    public static void main(String[] args) {

        Team team = new Team();

        team.showPlayers();

        team = null;

        System.out.println("Team reference removed");
    }
}
class Team {

    private static class Player {

        private String name;

        public Player(String name) {
            this.name = name;
        }

        public void display() {
            System.out.println("Player: " + name);
        }
    }

    private ArrayList<Player> players;

    public Team() {

        players = new ArrayList<>();

        players.add(new Player("Ram"));
        players.add(new Player("Shyam"));
        players.add(new Player("Hari"));
    }

    public void showPlayers() {

        for (Player p : players) {
            p.display();
        }
    }
}

