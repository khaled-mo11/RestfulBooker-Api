

package Pojo;

public class PojoPatch {
    private String firstname;
    private String lastname;
    private int totalprice;

    public PojoPatch(String firstName, String lastName, int totalPrice) {
        this.firstname = firstName;
        this.lastname = lastName;
        this.totalprice = totalPrice;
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
}
