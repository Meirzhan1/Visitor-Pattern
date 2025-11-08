public class Factory {
    public static Data create() {
        Player messi =Player.builder()
                .name("Lionel Messi")
                .age(37)
                .position("Forward")
                .goalsScored(871)
                .build();

        Player ronaldo= Player.builder()
                .name("Cristiano Ronaldo")
                .age(40)
                .position("Forward")
                .goalsScored(953)
                .build();

        Player modric=Player.builder()
                .name("Luka Modric")
                .age(40)
                .position("Midfielder")
                .goalsScored(89)
                .build();

        Team barcelona=Team.builder()
                .teamName("FC Barcelona")
                .wins(25)
                .losses(5)
                .addPlayer(messi)
                .addPlayer(modric)
                .build();

        Team realMadrid=Team.builder()
                .teamName("Real Madrid")
                .wins(28)
                .losses(2)
                .addPlayer(ronaldo)
                .build();

        Stadium campNou=Stadium.builder()
                .stadiumName("Camp Nou")
                .seats(99354)
                .city("Barcelona")
                .build();

        Stadium bernabeu =Stadium.builder()
                .stadiumName("Santiago Bernabeu")
                .seats(80000)
                .city("Madrid")
                .build();

        return new Data(messi, ronaldo, modric, barcelona, realMadrid, campNou, bernabeu);
    }
}
