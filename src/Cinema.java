import java.util.Objects;
public class Cinema {

    private String name;
    private String address;
    private int numberOfHalls;

    public Cinema(String name, String address, int numberOfHalls) {
        this.name = name;
        this.address = address;
        this.numberOfHalls = numberOfHalls;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getNumberOfHalls() {
        return numberOfHalls;
    }

    public void setNumberOfHalls(int numberOfHalls) {
        this.numberOfHalls = numberOfHalls;
    }

    public void displayInfo() {
        System.out.println("Cinema: " + name);
        System.out.println("Address: " + address);
        System.out.println("Number of halls: " + numberOfHalls);
    }
    @Override
    public String toString() {
        return "Cinema{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", numberOfHalls=" + numberOfHalls +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Cinema cinema = (Cinema) obj;

        return numberOfHalls == cinema.numberOfHalls &&
                Objects.equals(name, cinema.name) &&
                Objects.equals(address, cinema.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address, numberOfHalls);
    }
}

