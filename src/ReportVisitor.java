public class ReportVisitor implements FootballVisitor {
    @Override
    public void visit(Player player) {
        System.out.println("PLAYER: " + player.getName() + ", Age=" + player.getAge() + ", Pos=" + player.getPosition() + ", Goals=" + player.getGoalsScored());
    }
    @Override
    public void visit(Team team) {
        System.out.println("TEAM: " + team.getTeamName() + ", W=" + team.getWins() + ", L=" + team.getLosses() + ", Players=" + team.getPlayers().size());
    }
    @Override
    public void visit(Stadium stadium) {
        System.out.println("STADIUM: " + stadium.getStadiumName() + ", City=" + stadium.getCity() + ", Number of seats=" + stadium.getSeats());
    }
    public String getReport() {
        return "";
    }

    public void printReport() {
        System.out.println();
        System.out.println(" REPORT END ");
    }
}

