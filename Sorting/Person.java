public class Person {
    private int height;

    private int age;

    private boolean male;

    public Person(int height, int age, boolean male) {
        this.height = height;
        this.age = age;
        this.male = male;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public boolean isMale() {
        return male;
    }

    public void setMale(boolean male) {
        this.male = male;
    }

    @Override
    public String toString() {
        return "Person [height=" + height + "cm, age=" + age + ", gender="
                + (male ? "male" : "female") + "]";
    }
}
