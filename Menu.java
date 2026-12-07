/*Our group has only used resources indicated below that are allowable. Any use of AI followed the course AI Use Policy and is documented in our code. The work submitted is
our group’s, and only our group’s, work. 
Anna M
Genesis I
Jamey B
Jiya M
12/7/2026*/


import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Menu{
    public static void main(String[] args) {
    //central menu system
        //ov
        System.out.print("");
        //loop
        Boolean playing=true;
                System.out.print("");
        int score=0;
        Scanner scanner=new Scanner(System.in);
        int chooseGame=0;
        String name="";
    
        System.out.println("Enter name");
        name=scanner.next();


//Anna tester; feel free to make your own testing file!
//File System 
//Scanner file_scanner = new Scanner (System.in);
Path filepath = Path.of("Game_file.txt");
boolean player_found=false; 
int lineNumber = 0; 
try{
    if(Files.exists(filepath)){
        Scanner fileScanner = new Scanner(filepath);
        while (fileScanner.hasNextLine()){
            String line = fileScanner.nextLine();
            lineNumber++;
            if(line.equals(name)&&!name.equals("")){
                System.out.println("Found"+ name + "on line " + lineNumber);
                if (fileScanner.hasNextLine()){
                    String scoreLine = fileScanner.nextLine();
                    lineNumber++;
                    score = Integer.parseInt((scoreLine));
                    System.out.println("Score is on line " + lineNumber + ": "+ score);
                }
                player_found = true;
                break; 

            }

        }
        fileScanner.close();
    }
    if (!player_found && name.equals("")){
        String new_entry = name;
        Files.writeString(filepath,
            name+'\n', 
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }
}catch (FileNotFoundException e){
    //random stuff 
} catch (IOException a){
    //random stuff 
}
try {
    if(!player_found){
        String score_entry = ""+score;
        Files.writeString(
            filepath, 
            score_entry+'\n',
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }else{
        ArrayList<String> lines = new ArrayList<>(Files.readAllLines(filepath));
        lines.set(lineNumber-1, ""+score);
        Files.write(filepath, lines);
    }
    Files.writeString(Path.of("Game_file.txt"), "The username is : " + name + "\nThe Score is: " + score );
} catch (IOException e) {
    System.out.println("File failed");
}






        while(playing){
        chooseGame=0;
        System.out.println("1: oomf brawl\n2: Genesis game\n3:JAmey game\n4:Jiya game");
        while(chooseGame!=1&&chooseGame!=2&&chooseGame!=3&&chooseGame!=4){
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            chooseGame=0;
            scanner.next();
        }}
        switch(chooseGame){
            case 1: score+=Game.oomfBrawl(name); break;
            case 2: score+=Game.Wordle();break;
            case 3: score+=Game.Jamygame(name);break;
            case 4: score+=Game.Jiyagame();break;
            default: System.out.print("Not a game lol");
        }

        chooseGame=0;
        System.out.println("Score: "+score);
        System.out.println("Continue playing? 1 Yes 2 No");
        while(chooseGame!=1&&chooseGame!=2){
        try{
        chooseGame=scanner.nextInt();
        }catch(InputMismatchException ex){
            System.out.println("Input a number");
            chooseGame=0;
            scanner.next();
        }
    }
        switch(chooseGame){
            case 1: playing=true;break;
            case 2: playing=false;break;
            default: System.out.println("don't try to be funny");playing=false;break;
        }
        }



    }
}



