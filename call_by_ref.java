class call_ref{
    String name;
    static void changeName(call_ref s){
        s.name="xyz";
    }
}
class call_by_ref{
    public static void main(String[] args) {
        call_ref s1=new call_ref();
        s1.name="abc";
        System.out.println("before: "+s1.name);
        s1.changeName(s1);
        System.out.println("after: "+s1.name);
    }
}