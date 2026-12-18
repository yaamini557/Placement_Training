class stat_and_inst{
    //INSTANCE VARIABLE
    String name;
    String dept;
    int year;
    static void display(){
        //LOCAL VARIABLE
        String clg="ngp";
        System.out.println("welcome to "+clg+" college");
    }
    void stud_data(){
        System.out.println(name);
        System.out.println(dept);
        System.out.println(year);
    }

    public static void main(String[] args) {
        //CALLING STATIC AND INSTANCE METHOD IN CLASS STAT_AND_INST
        stat_and_inst s1=new stat_and_inst();
        s1.display();
        s1.name="Yaamini";
        s1.dept="ai&ds";
        s1.year=2;
        s1.stud_data();
    }
}