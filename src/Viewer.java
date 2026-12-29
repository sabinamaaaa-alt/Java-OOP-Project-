public class Viewer {
    private String name = "";
    private int age;

    public Viewer() {
    }

    public Viewer(String name, int age) {
        setName(name);
        setAge(age);
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (name != null) {
            this.name = name;
        }
    }

    public int getAge() {
        return age;
    }

    public final void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        }
    }

    public void printInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "Viewer: " + name + ", " + age + " years old";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Viewer other = (Viewer) obj;
        return name.equals(other.name) && age == other.age;
    }

    @Override
    public int hashCode() {
        return 31 * name.hashCode() + age;
    }
}
