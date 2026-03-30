import static java.lang.Character.getName;

public class Main {
    public static void main(String[] args){


        Student na = new Student("ali", 1);
        System.out.println(na.getName());
        System.out.println(na.getId());
        System.out.println("полная информация: ");
        System.out.println(na.getInfo());




        System.out.println(getName(2) + " онлайн окуп жатат " + "platfor" + " аркылуу");


    }
}

 class Student {


    private String name;
    private int id;


    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getInfo(){
        return name + " " + id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    }

