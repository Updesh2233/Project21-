// if statement
public class main {
    static void main() {

        int age = 22;
        if (age > 18) {
            System.out.println("you are eligible to drive");
        }
        
        // if -else statement
        int score = 42;
        if (age <= 50){
            System.out.println("Pass");
        }
        else{
            System.out.println("fail");
        }
    }
    //if else if ladder
    public static void main(String[] agrs) {

        int accuracy = 160;
        if (accuracy <= 190){
            System.out.println("Excellent");
        }
        else if(accuracy <= 160){
            System.out.println("Good work");
        }
        else if(accuracy > 100){
            System.out.println("Average");
        }
        else{
            System.out.println("not good");
        }
    


    // nested if else( it means condition inside a condition like if else inside another if else)

    // public static void main(String[] agrs) {

        boolean hasSubcription = true;
        int solvedProblem = 200;

        if (hasSubcription)

            if(solvedProblem >= 200){
                System.out.println("Advanced sheet is unlocked");
            }else{
                System.out.println("Advanced sheet is locked! Try again");
            }
        else{
            System.out.println("Upgrade to the premimum version.");
        }
        
        
        // ternary Operator

        int streakDays = 35;
        String status = (streakDays >= 30) ? "Consistent" : "Irregular" ;

        System.out.println(status);

        int age = 100;

        int ans = (age> 18) ? 22 : 12 ;
            System.out.println(ans);

        
            

        //Switch Statement
         int dayNumber = 3;
         
         switch (dayNumber) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            default:
                System.out.println("Invalid day"); 
        }
    }    
}

