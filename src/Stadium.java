public class Stadium implements FootballElement {
    private final String stadiumName;
    private final int seats;
    private final String city;

    private Stadium(Builder builder) {
        this.stadiumName = builder.stadiumName;
        this.seats = builder.seats;
        this.city = builder.city;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getStadiumName() {
        return stadiumName;
    }

    public int getSeats() {
        return seats;
    }

    public String getCity() {
        return city;
    }

    @Override
    public void accept(FootballVisitor visitor) {
        visitor.visit(this);
    }

    public static class Builder {
        private String stadiumName;
        private int seats;
        private String city;

        public Builder stadiumName(String stadiumName) {
            this.stadiumName = stadiumName;
            return this;
        }

        public Builder seats(int seats) {
            this.seats = seats;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Stadium build() {
            return new Stadium(this);
        }
    }
}

