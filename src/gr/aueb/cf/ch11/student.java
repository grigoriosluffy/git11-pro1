package gr.aueb.cf.ch11;

public class student {
    int id;
    String firstNmae;
    String lastName;
    public student (){};

    public student(int id, String firstNmae, String lastName) {
        this.id = id;
        this.firstNmae = firstNmae;
        this.lastName = lastName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstNmae() {
        return firstNmae;
    }

    public void setFirstNmae(String firstNmae) {
        this.firstNmae = firstNmae;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}

