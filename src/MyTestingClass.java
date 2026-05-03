public class MyTestingClass {
    int id;
    String label;

    public MyTestingClass(int id, String label) {
        this.id = id;
        this.label = label;
    }

    @Override
    public int hashCode() {
        return id * 37 + label.length();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;

        MyTestingClass other = (MyTestingClass) obj;
        return id == other.id && label.equals(other.label);
    }
}