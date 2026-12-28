import java.util.Objects;
public class Viewer extends Person {

        private String email;

        public Viewer(String name, int age, String email) {
            super(name, age);
            this.email = email;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        @Override
        public void displayInfo() {
            System.out.println("Viewer: " + getName());
            System.out.println("Age: " + getAge());
            System.out.println("Email: " + email);
        }
    @Override
    public String toString() {
        return "Viewer{" +
                "name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", email='" + email + '\'' +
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

        Viewer viewer = (Viewer) obj;

        return getAge() == viewer.getAge() &&
                Objects.equals(getName(), viewer.getName()) &&
                Objects.equals(email, viewer.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getAge(), email);
    }
    }
