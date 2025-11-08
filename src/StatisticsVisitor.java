public class StatisticsVisitor implements FootballVisitor {
    private int totalGoals= 0;
    private int totalWins=0;
    private int totalPlayers=0;
    private int totalCapacity=0;

    @Override
    public void visit(Player player) {
        totalGoals+=player.getGoalsScored();
        totalPlayers++;
        System.out.println("Player: " + player.getName() + " - Goals: " + player.getGoalsScored());
    }

    @Override
    public void visit(Team team) {
        totalWins+=team.getWins();
        System.out.println("Team: " +team.getTeamName() + " - Wins: " +team.getWins() + ", Losses: " +team.getLosses());
        for (Player player : team.getPlayers()) {
            player.accept(this);
        }
    }

    @Override
    public void visit(Stadium stadium) {
        totalCapacity+=stadium.getSeats();
        System.out.println("Stadium: " +stadium.getStadiumName() + " - Number of seats: " +stadium.getSeats());
    }

    public void printStatistics() {
        System.out.println("\n STATISTICS SUMMARY ");
        System.out.println("Total goals: " + totalGoals);
        System.out.println("Total wins: " + totalWins);
        System.out.println("Total players: " + totalPlayers);
        System.out.println("Total number seats: " + totalCapacity);
    }
}

