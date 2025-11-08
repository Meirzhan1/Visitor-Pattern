public class Main {
    public static void main(String[] args) {
        System.out.println(" Football Management System \n");
        Data data = Factory.create();

        StatisticsVisitor statsVisitor = new StatisticsVisitor();
        System.out.println(" Collecting Statistics ");
        data.messi.accept(statsVisitor);
        data.ronaldo.accept(statsVisitor);
        data.barcelona.accept(statsVisitor);
        data.realMadrid.accept(statsVisitor);
        data.campNou.accept(statsVisitor);
        data.bernabeu.accept(statsVisitor);
        statsVisitor.printStatistics();
        
        ReportVisitor reportVisitor = new ReportVisitor();
        data.messi.accept(reportVisitor);
        data.barcelona.accept(reportVisitor);
        data.campNou.accept(reportVisitor);
        reportVisitor.printReport();
    }
}
