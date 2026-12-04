import java.util.Scanner;
public class Menu{
    public static void main(String[] args) {
    //central menu system
        //ov
        System.out.print("");
        //loop
        int score=0;
        Scanner scanner=new Scanner(System.in);
        int chooseGame=0;
        System.out.print("1: oomf brawl\n2: Genesis game\n3:JAmey game\n4:Jiya game");
        chooseGame=scanner.nextInt();
        switch(chooseGame){
            case 1: score+=oomfBrawl(); break;
        }
    }

    public static int oomfBrawl(){
        return 1;
    }
    public static int gensisgame(){
        return 1;
    }
    public static int Jamygame(){
        return 1;
    }
    public static int Jiyagame(){
        return 1;
    }
}