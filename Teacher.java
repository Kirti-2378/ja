public class Teacher {
     
    int a,b;
    public class Faculty {
        int c;
     public void show() {
        System.out.println("Within show");
    }
}
        public static void main(String[] args){
            Teacher ob = new Teacher();
            Teacher.Faculty ob2 = ob.new Faculty();
            ob2.show();

    }
}
