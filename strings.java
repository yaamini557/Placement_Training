class strings{
    public static void main(String[] args) {

        // COMPARISON USING == AND EQUALS 
        String s1="Java";
        String s2="Java";
        String s3=new String("Java");
        String s4="JAVA";
        System.out.println(s1==s2); // COMPARES REFERENCE 
        System.out.println(s1==s3);
        System.out.println(s1.equals(s2)); // COMPARES STRING VALUES
        System.out.println(s1.equalsIgnoreCase(s4)); // TO IGNORE CASE


        // CONCATENATION
        String name="Java";
        name.concat(" Programming"); // DOES NOT SAVE TO THE REFERENCE
        System.out.println(name);

        String con_name =name.concat(" Programming"); // SAVES IN THE VARIABLE NAME
        System.out.println(con_name);

        name =name.concat(" Programming"); // REASSIGNS THE VARIABLE NAME TO NEW OBJECT
        System.out.println(name);

        int n1=20;
        String n2="21";
        String n3="22";
        int n4=40;
        System.out.println(n1+n2);
        System.out.println(n3+n2);
        System.out.println(n1+n4);
    
        System.out.println(name.length()); // FIND LENGTH
        System.out.println(name.charAt(0)); //ACCESSING CHARACTER AT SPECIFIC INDEX 

        // SUBSTRING
        String n = "Divya";
        System.out.println(n.substring(3));// EXTRACTS FROM INDEX 3 TO LAST
        System.out.println(n.substring(1,4));// EXTRACTS FROM INDEX 1 TO 3 (4-1)

        // CONVERSION AND TRIMMING
        String M = " Java Programming ";
        System.out.println(M.toUpperCase());
        System.out.println(M.toLowerCase());
        System.out.println(M.trim()); 

        // STRING METHODS
        String str="Java Programming";
        System.out.println(str.contains("j"));
        System.out.println(str.indexOf("a"));
        System.out.println(str.lastIndexOf("a"));
        System.out.println(str.startsWith("java"));
        System.out.println(str.endsWith("ming")); 

        // REPLACE
        String string="python,java,java,abc";
        System.out.println(string.replace("java","python"));
        System.out.println(string.replaceFirst("java","python"));
        System.out.println(string.replaceAll("java","python"));

        String[] arr=string.split(",");
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}