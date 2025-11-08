public interface FootballVisitor {
    void visit(Player player);
    void visit(Team team);
    void visit(Stadium stadium);
}

