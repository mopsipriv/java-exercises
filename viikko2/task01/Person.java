package viikko2.task01;

public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.age = age;
        this.name = name;
    }

    public Person(String name) {
        age = 0;
        this.name = name;
    }

    public int birthday() {
        age = age + 1;
        return age;
    }

    @Override
    public String toString(){
        return "Person{name='"+name + "', age=" + age + "}";
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Person)) return false;
        Person other = (Person)o;
        return this.age == other.age && java.util.Objects.equals(this.name, other.name);
    }

    public static void main(String[] args) throws Exception {
        Person[] people = {
            new Person("Mops", 30),
            new Person("Vidra", 40)
        };
        for(Person p : people){
            p.birthday();
            System.out.println(p);
        }
    }
}
