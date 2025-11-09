/*
 * Programmer: Jose Melo
 * Program: Advanced Calculator
 * Purpose: A calculator that references another self-made calculator to proceed and 
 *          work out more advanced calculations based on the Class / Topic it comes from
 * Date: Start = 11/8/2025 | End =
 * Time: Start = 6:01 PM | End = 
 */
import java.util.LinkedList;
import java.util.Scanner;
public class MeloAdvancedPersonalCalc {
    public static void main (String [] args){
        String newClass;
        String chooseClass;

        LinkedList<String> classList = new LinkedList<>();
        classList.add("AP Physics 1");
        classList.add("AP Pre - Calculus");
        classList.add("Chemistry");


        
        System.out.println("Welcome to the Advanced Calculator!");
        System.out.println("In this program, you can solve things from AP Physics 1 to AP Pre Calculus");

        Scanner input = new Scanner (System.in);
        System.out.println("Would you like to add a Class to the list?");
        newClass = input.next();

        if ("yes".equals(newClass.toLowerCase()) || "y".equals(newClass.toLowerCase())){
            //create class and ask for equations,
            //make sure you make a end / break section to prompt the program to stop
        }
        
        if ("no".equals(newClass.toLowerCase()) || "n".equals(newClass.toLowerCase())){
            System.out.println("Choose a Class to use an equation from: " + classList);
            chooseClass = input.nextLine();

            if ("ap physics".equals(chooseClass.toLowerCase()) || "physics".equals(chooseClass.toLowerCase())){
                //run physics class and their equations

            }

            if ("ap precal".equals(chooseClass.toLowerCase()) || "precal".equals(chooseClass.toLowerCase())){
                //run precal class and their equations
            }
            
        }
        
        //prompt user to see if they want to add a new class to the list, 
        //then ask for equations to fill in the class, 
        //(basically makes the program dynamic without having to update the code to add classes to the list)
        
        input.close();
        


        //MeloPersonalCalc.addition(num1, num2)
    }

    
}

class Physics{
    private static LinkedList<String> units = new LinkedList<>();
    private static String addUnit;

    public static void main (String [] args){
        units.add("Unit 1A: Kinematics");
        units.add("Unit 1B: Kinematics 2D");
        units.add("Unit 2: Forces");
        units.add("Unit 3: Energy");
        units.add("Unit 4: Momentum");
        units.add("Unit 5: Rotational Kinematics");

        System.out.println("These are the units currently saved: " + units);
        System.out.println("Would you like to add a new unit? ");
        try (Scanner input = new Scanner (System.in)) {
            addUnit = input.nextLine();
            
            if ("y".equals(addUnit.toLowerCase()) || "yes".equals(addUnit.toLowerCase())){
                //add unit
            }
            
            if ("n".equals(addUnit.toLowerCase()) || "no".equals(addUnit.toLowerCase())){
                //continue with unit and proceed calculations
            }
        }
    }
/*   
    public Physics (){
        units.add("Unit 1A: Kinematics");
        units.add("Unit 1B: Kinematics 2D");
        units.add("Unit 2: Forces");
        units.add("Unit 3: Energy");
        units.add("Unit 4: Momentum");
        units.add("Unit 5: Rotational Kinematics");

        Scanner input = new Scanner (System.in);
        addUnit = input.nextLine();


    }
*/

}

class PreCalc{

}

class Chemistry{

}