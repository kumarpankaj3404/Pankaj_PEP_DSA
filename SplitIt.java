
import java.util.*;


public class SplitIt {

    static class Person{
        String name;
        int amount;
        Person(String n, int a){
            this.name = n;
            this.amount = a;
        }
    }

    private Map<String,Integer> Balance = new HashMap<>();


    private void addTransaction(String from, String to, int amount){
        Balance.put(from,Balance.getOrDefault(from, 0) - amount);
        Balance.put(to,Balance.getOrDefault(to, 0) + amount);

        System.out.println("Amount $"+amount+" Sent from: "+from+" To: "+to+"'s Account.");
    }

    private void settle(){

        PriorityQueue<Person> give = new PriorityQueue<>((a,b) -> Integer.compare(a.amount, b.amount));
        PriorityQueue<Person> take = new PriorityQueue<>((a,b) -> Integer.compare(b.amount, a.amount));

        for(Map.Entry<String,Integer> entry : Balance.entrySet()){
            if(entry.getValue() < 0){
                give.add(new Person(entry.getKey(),entry.getValue()));
            }else if(entry.getValue() > 0){
                take.add(new Person(entry.getKey(),entry.getValue()));
            }
        }

        System.out.println("Starting Settling...");
        int totalTransaction = 0;
        while(!give.isEmpty() && !take.isEmpty()){
            Person creditTo = give.poll();
            Person deptFrom = take.poll();

            int amount = Math.min(Math.abs(creditTo.amount),deptFrom.amount);
            totalTransaction++;
            System.out.println("Transferred from :"+ deptFrom.name+" To :"+creditTo.name+"\nAmount of : "+amount);

            creditTo.amount += amount;
            deptFrom.amount -= amount;

            if(creditTo.amount < 0) give.add(creditTo);
            if(deptFrom.amount > 0) take.add(deptFrom);
        }

        System.out.println("Total transaction required :"+ totalTransaction);
        System.out.println("=================================\n");
        Balance.clear();
    }


    private void currStatus(){
        System.out.println("Current Map of Balance: \n");
        for(Map.Entry<String,Integer> entry : Balance.entrySet()){

            System.out.println("Name: "+entry.getKey()+" \t\t Balance: "+entry.getValue());
        }
        System.out.println("\n Balance printed");
    }
    public static void main(String[] args) {
        boolean run = true;
        Scanner sc = new Scanner(System.in);
        SplitIt app = new SplitIt();
        System.out.println("\n \n Hello Welcome to SplitIt \nApp for setteling dept optimally. \n \n");
        while(run){
            System.out.println("Press 1 to add transaction...");
            System.out.println("Press 2 to settle transaction till now...");
            System.out.println("Press 3 to print current status");
            System.out.println("Press 4 to close App");

            int inp = sc.nextInt();
            switch(inp){
                case 1:
                    sc.nextLine();
                    System.out.println("Enter name of sender (From) : ");
                    String from = sc.nextLine();
                    System.out.println("Enter name of receiver (To) : ");
                    String to = sc.nextLine();
                    System.out.println("Enter total amount : ");
                    int amount = sc.nextInt();
                    app.addTransaction(from,to,amount);
                    System.out.println("");
                    break;
                case 2:
                    app.settle();
                    System.out.println("\n \nTransaction Setteled.. \n \n");
                    break;
                case 3:
                    app.currStatus();
                    System.out.println("\n \nTransaction Printed.. \n \n ");
                    break;
                case 4:
                    System.out.println("\n \nApp closing.. \n \n ");
                    run = false;
                    break;
                default:
                    System.out.println("\n \nError X wrong input.. \n \n");
                    break;
            }
        }
    }
}
