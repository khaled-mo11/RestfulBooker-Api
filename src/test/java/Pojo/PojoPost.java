package Pojo;

public class PojoPost {
    public class PojoPut {
        private String firstname;
        private String lastname;
        private int totalprice;
        private boolean depositpaid;
        private Bookingdates dates;
        private String additionalneeds;

        public PojoPut(String firstname, String lastname, int totalprice, boolean depositpaid, Bookingdates dates, String additionalneeds) {
            this.firstname = firstname;
            this.lastname = lastname;
            this.totalprice = totalprice;
            this.depositpaid = depositpaid;
            this.dates = dates;
            this.additionalneeds = additionalneeds;
        }

        public String getFirstname() {
            return this.firstname;
        }

        public void setFirstname(String firstname) {
            this.firstname = firstname;
        }

        public String getLastname() {
            return this.lastname;
        }

        public void setLastname(String lastname) {
            this.lastname = lastname;
        }

        public int getTotalprice() {
            return this.totalprice;
        }

        public void setTotalprice(int totalprice) {
            this.totalprice = totalprice;
        }

        public boolean isDepositpaid() {
            return this.depositpaid;
        }

        public void setDepositpaid(boolean depositpaid) {
            this.depositpaid = depositpaid;
        }

        public Bookingdates getBookingdates() {
            return this.dates;
        }

        public void setBookingdates(Bookingdates bookingdates) {
            this.dates = bookingdates;
        }

        public String getAdditionalneeds() {
            return this.additionalneeds;
        }

        public void setAdditionalneeds(String additionalneeds) {
            this.additionalneeds = additionalneeds;
        }
    }
}
