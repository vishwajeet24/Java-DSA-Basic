public class Main {
    public static void main(String[] args) {
        /* public = the method can be accessed anywhere
        static = it belongs to the class, not an object
        void = the method does not return any value
        main() = name of the method
        String[] args = an array of strings that store command-line arguments */

        // primitive data types
        int number = 32;
        float decimal = 3.4f;
        double dDecimal = 3.44;
        var character = 'A';
        long larg = 34454;
        short S = 234;
        byte small = 2;
        String FirstName ="Vishwajeet";
        String midleName ="suresh";
        String LastName = "shinde";
        int age = 18;
        System.out.println(FirstName+ " "+midleName+" "+LastName);
        System.out.println(age);

        System.out.println(number + " " + decimal + " " + dDecimal + " " + character + " " + larg + " " + S + " " + small);
        int x, y, z;
        x=10;
                y=20;
                        z=14;

        System.out.println(x+" "+y+" "+z);
        //var key word atomaticaly detect a data type and assine the value
        final var minuts_per_hour = 60;
        final int birth_year = 2006;
        System.out.println("minuts_per_hour = " + minuts_per_hour);
        System.out.println("birth_year = " + birth_year);


        //make a student id
        int studentID = 23;
        float score = 93.2f;
        char Grade = 'O';

        System.out.println(studentID +" " + score+ " "+ Grade);

        // Java type casting
        // Widning Casting= convert to the smaller size to the longer size
        int mynum = 18;
        double mydouble = mynum;

        System.out.println(mynum);
        System.out.println(mydouble);

        //Narrowing casting = convert long size to the smaller size
         double mynumber = 18;
         int mynumbses = (int) mynumber;
         System.out.println(mynumber);
         System.out.println(mynumbses);
           // Java Operaters
        int b = 5;
        int n = 6;
        int f = b + n;
        System.out.println(f);

        int xn = 2;
        int xm = 3;
        System.out.println(2 > 3);

        int i = 10;
        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }
}
