import java.util.*;
public class rock_paper_scissor {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        Random random=new Random();
        String option,Aiguess;
        int count=0;
        String[] guess={"rock","paper","scissor"};
        System.out.println("------------------------------------");
        System.out.println("      Rock paper scissor game    ");
        System.out.println("------------------------------------");
        System.out.println("");
        System.out.print("enter the number of rounds:");
        int n=input.nextInt();
        for(int i=1;i<=n;i++){
            System.out.println("Choose your move: ");
            System.out.println("1. Rock ");
            System.out.println("2. Paper ");
            System.out.println("3. scissor ");
            input.nextLine();
            System.out.print("enter the option(rock,paper,scissor) :");
            option=input.nextLine().toLowerCase();
            Aiguess=guess[random.nextInt(guess.length)];
            if(Aiguess.equals("rock")){
                switch (option) {
                    case "rock"->System.out.println("Tie or round draw");
                    case "paper"->{System.out.println("win the round");
                    count++;}
                    case "scissor"->{
                        System.out.println("lose the round!");
                    }                    
                }
            }

            else if(Aiguess.equals("paper")){
                switch (option) {
                    case "rock"->System.out.println("lose the round");
                    case "paper"->System.out.println("Tie or round draw");
                    case "scissor"->{
                        System.out.println("win the round!");
                        count++;
                    }                    
                }
            }

            else if(Aiguess.equals("scissor")){
                switch (option) {
                    case "rock"->{System.out.println("Win the round");
                    count++;}
                    case "paper"->System.out.println("lose the round");
                    case "scissor"->{
                        System.out.println("Tie or round draw");
                    }                    
                }
            }else{
                System.out.println("invalid quess selection..,");
            }
        }
            String res= (count!=0)?("Number of round u win :("+count+"/"+n):("Number of round u win : "+count);
            System.out.println("");
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            System.out.println("         "+res+"      ");
            System.out.println("-----------------------------------------------------------------------------------------------------------------");
            if(count>n/2){
                System.out.println("your won the game..,");
            }else if(count<n/2){
                System.out.println("your lose the game");
            }else{
                System.out.println("Game draw..,");
            }    
    }  
}
