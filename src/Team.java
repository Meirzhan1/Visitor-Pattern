import java.util.ArrayList;
import java.util.List;

public class Team implements FootballElement {
    private final String teamName;
    private final List<Player> players;
    private final int wins;
    private final int losses;

    private Team(Builder builder) {
        this.teamName=builder.teamName;
        this.players=new ArrayList<>(builder.players);
        this.wins=builder.wins;
        this.losses=builder.losses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getTeamName() {
        return teamName;
    }

    public List<Player> getPlayers() {
        return new ArrayList<>(players);
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    @Override
    public void accept(FootballVisitor visitor) {
        visitor.visit(this);
    }

    public static class Builder {
        private String teamName;
        private final List<Player> players =new ArrayList<>();
        private int wins;
        private int losses;

        public Builder teamName(String teamName) {
            this.teamName =teamName;
            return this;
        }

        public Builder wins(int wins) {
            this.wins=wins;
            return this;
        }

        public Builder losses(int losses) {
            this.losses=losses;
            return this;
        }

        public Builder addPlayer(Player player) {
            players.add(player);
            return this;
        }

        public Team build() {
            return new Team(this);
        }
    }
}



