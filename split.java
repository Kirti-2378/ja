public class split {
    public static void main(String[] args) {
        String S1 = "This is my class this is your class";
        String[] S2 = S1.split(" ",5); // limit = limit - 1;
        for(String S:S2)
        System.out.println(S);
    
    }
    
}
