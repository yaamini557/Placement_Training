class stringbuilder{
    public static void main(String[] args) {
        //STRING BUILDER 
        StringBuilder s=new StringBuilder("Java is a ");
        System.out.println(s.append("Programming Language"));
        System.out.println(s.insert(4," ,Python"));
        System.out.println(s.delete(6,9));
        System.out.println(s.deleteCharAt(0));
        System.out.println(s.replace(0,4,"C++"));
        System.out.println(s.length());
        System.out.println(s.charAt(5));
        s.setCharAt(1,'d');
        System.out.println(s);
        System.out.println(s.length());
        System.out.println(s.capacity());
        System.out.println(s.reverse());

        StringBuilder sb=new StringBuilder("hi Good");
        System.out.println(sb.append(" Morning"));
        System.out.println(sb.insert(2,","));
        System.out.println(sb.capacity());  
    }
}