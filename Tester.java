import java.util.ArrayList;
import java.util.Scanner;
//Anna tester; feel free to make your own testing file!
public class Tester{
    public static void main(String[] args) {
    oomfBrawl();
    
    }

    public static void oomfBrawl(){
        ArrayList<Oomf> oomfs=new ArrayList<>();
        Scanner scanner= new Scanner(System.in);
        System.out.println("Enter name");
        String name=scanner.nextLine();
        Oomf oomf=new Oomf("J",new String[]{"A","aa","f","f"});
        oomfs.add(oomf);
        Player player=new Player(100,name);
        System.out.print("Hi "+player.getName());
        System.out.print(player.compareTo(oomfs.get(0)));
        for(int i=0;i<oomfs.size();i++){
            if(player.compareTo(oomfs.get(i))==1){
                System.out.println("You have the same name as "+oomfs.get(i).getName());
            }
        }
    
    }
}