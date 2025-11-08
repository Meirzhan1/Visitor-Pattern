public class Player implements FootballElement {
    private final String name;
    private final int age;
    private final String position;
    private final int goalsScored;

    private Player(Builder builder) {
        this.name=builder.name;
        this.age=builder.age;
        this.position=builder.position;
        this.goalsScored =builder.goalsScored;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPosition() {
        return position;
    }

    public int getGoalsScored() {
        return goalsScored;
    }

    @Override
    public void accept(FootballVisitor visitor) {
        visitor.visit(this);
    }

    public static class Builder {
        private String name;
        private int age;
        private String position;
        private int goalsScored;

        public Builder name(String name) {
            this.name=name;
            return this;
        }

        public Builder age(int age) {
            this.age=age;
            return this;
        }

        public Builder position(String position) {
            this.position=position;
            return this;
        }

        public Builder goalsScored(int goalsScored) {
            this.goalsScored=goalsScored;
            return this;
        }

        public Player build() {
            return new Player(this);
        }
    }
}

