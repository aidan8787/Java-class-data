package Q2;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Msoe2024_9 {
    public static void main(String[] args) {
         try {
            var file = new Scanner(new File("Langdat/MSOE2024_9.dat"));
            String temp="";
            int re=0;
            int spiders=0;
            int ce=-1;
            String current;
            int rf=0;
            int cf=-1;
            var g= new ArrayList<String[]>();
            while (file.hasNextLine()) {
                temp=file.next();
                if(temp.indexOf(">")>-1){
                    ce=temp.indexOf(">");
                }
                if(ce==-1)
                {
                    re++;
                }
                if(temp.indexOf("f")>-1){
                    cf=temp.indexOf("f");
                }
                if(cf==-1)
                {
                    rf++;
                }
                String[] col=temp.split("");
                g.add(col);
          }
          current=g.get(re)[ce];
          int rows=g.size();
          int cols=g.get(0).length;
          String[][]grid=new String[rows][cols];
          for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                grid[r][c]=g.get(r)[c];
            }
          }
          int y=re;
          int x=ce;
          while(!current.equalsIgnoreCase("f"))
          {
            while(x<cf)
            {
            if(x+1<cols&&!grid[y][x+1].equalsIgnoreCase("s")){
                x++;
            }else{
                if(y+1<rows&&x+1<cols&&y<rf&&(!grid[y+1][x+1].equalsIgnoreCase("s"))){
                    x++;
                    y++;
                }else{
                    if(y-1>0&&x+1<cols&&y<rf&&(!grid[y-1][x+1].equalsIgnoreCase("s"))){
                    x++;
                    y++;
                }else{
                    while(grid[y][x+1].equalsIgnoreCase("s")){
                        if(y<rf&& (!grid[y+1][x].equalsIgnoreCase("s"))){
                            y++;
                        }else{
                            if(y<rf&&(!grid[y+1][x-1].equalsIgnoreCase("s"))){
                             y++;
                             x--;
                             if(grid[y][x].equalsIgnoreCase("f"))
                             {
                                break;
                             }else{
                               if(y+1<rows&&x+1<cols&&y<rf&&(!grid[y+1][x+1].equalsIgnoreCase("s"))){
                                  x++;
                                  y++;
                               }
                             }
                            }
                        }
                    }
                }
            }
        }
            }
            while(y<rf){
                if(y+1<rows && (!grid[y+1][x].equalsIgnoreCase("s"))){
                    y++;
                }else if(y+1<rows && x-1>0 && (!grid[y+1][x-1].equalsIgnoreCase("s"))){
                    y++;
                    x--;
                    if(y<rf && x+1<cols &&(!grid[y+1][x+1].equalsIgnoreCase("s"))){
                        y++;
                        x++;
                    }
                }else{
                    if(x>cf && x-1>0&&grid[y][x-1].equalsIgnoreCase("s")){
                        x--;
                    }
                }
            }
            while(x>cf)
            {
            if(x-1>0&&(!grid[y][x-1].equalsIgnoreCase("s"))){
                x--;
            }else{
                if(y+1<rows&&x-1>0&&y<rf&&(!grid[y+1][x-1].equalsIgnoreCase("s"))){
                    x--;
                    y++;
                }else{
                    if(y-1>0&&x-1>0&&(!grid[y-1][x-1].equalsIgnoreCase("s"))){
                    x++;
                    y++;
                }else{
                    while(grid[y][x+1].equalsIgnoreCase("s")){
                        if(y<rf&&(!grid[y+1][x].equalsIgnoreCase("s"))){
                            y++;
                        }else{
                            if(y<rf&&x-1>0&&(!grid[y+1][x-1].equalsIgnoreCase("s"))){
                             y++;
                             x--;
                             if(grid[y][x].equalsIgnoreCase("f"))
                             {
                                break;
                             }else{
                               if(y+1<rows&&x+1<cols&&y<rf&&(!grid[y+1][x+1].equalsIgnoreCase("s"))){
                                  x++;
                                  y++;
                               }
                             }
                            }
                        }
                    }
                }
            }
        }
    }
          current=grid[x][y];
        }
            file.close();
        System.out.println(spiders);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}