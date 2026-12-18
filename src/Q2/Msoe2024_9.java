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
          int[][] distance=new int[rows][cols];
          for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                distance[r][c]=Integer.MAX_VALUE;
            }
          }
          distance[y][x]=0;
          for(int c=0;c<cols;c++){
            for(int r=0;r<rows;r++){
                if(grid[r][c].equalsIgnoreCase("s"))
                {
                distance[r][c]=1;
                }
            }
          }
      for(int i=0;i<cols;i++){
        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                 if(distance[r][c]==0)
                 {
                 if(r+1<rows)
                 {
                    if(distance[r+1][c]!=1)
                    {
                     distance[r+1][c]=0;
                    }
                    if(c+1<cols&&distance[r+1][c+1]!=1){
                     distance[r+1][c+1]=0;
                    }
                    if(c-1>-1&&distance[r+1][c-1]!=1)
                    {
                        distance[r+1][c-1]=0;
                    }
                }
                if(r-1>-1)
                {
                    if(distance[r-1][c]!=1)
                    distance[r-1][c]=0;
                    if(c+1<cols&& distance[r-1][c+1]!=1){
                     distance[r-1][c+1]=0;
                    }
                    if(c-1>-1&&distance[r-1][c-1]!=1)
                    {
                        distance[r-1][c-1]=0;
                    }
                }
                if(c-1>-1&& distance[r][c-1]!=1){
                     distance[r][c-1]=0;
                }
                if(c+1<cols&&distance[r][c+1]!=1){
                     distance[r][c+1]=0;
               }
        }
    }
}
         }
        for(int r=0;r<rows;r++){
            for(int c=0;c<cols;c++){
                if(distance[r][c]!=0)
                {
                int spot1=Integer.MAX_VALUE;
                int spot2=Integer.MAX_VALUE;
                int spot3=Integer.MAX_VALUE;
                int spot4=Integer.MAX_VALUE;
                int spot5=Integer.MAX_VALUE;
                int spot6=Integer.MAX_VALUE;
                int spot7=Integer.MAX_VALUE;
                int spot8=Integer.MAX_VALUE;
                if(r+1<rows)
                {
                    spot1=distance[r+1][c];
                    if(c+1<cols){
                     spot2=distance[r+1][c+1];
                    }
                    if(c-1>-1)
                    {
                        spot3=distance[r+1][c-1];
                    }
                }
                if(r-1>-1)
                {
                    spot4=distance[r-1][c];
                    if(c+1<cols){
                     spot5=distance[r-1][c+1];
                    }
                    if(c-1>-1)
                    {
                        spot6=distance[r-1][c-1];
                    }
                }
                if(c-1>-1){
                     spot7=distance[r][c-1];
                }
                if(c+1<cols){
                     spot8=distance[r][c+1];
               }
               if(distance[r][c]!=Integer.MAX_VALUE)
               {
                  distance[r][c]=Math.min(spot1,Math.min(spot2,Math.min(spot3,Math.min(spot4,Math.min(spot5,Math.min(spot6,Math.min(spot7,spot8)))))))+distance[r][c];
               }else{
               distance[r][c]=Math.min(spot1,Math.min(spot2,Math.min(spot3,Math.min(spot4,Math.min(spot5,Math.min(spot6,Math.min(spot7,spot8)))))));
               }
            }
        }
    }
    for(int r=0;r<rows;r++){
        for(int c=0;c<cols;c++){
            System.out.print(distance[r][c]+" ");
        }
        System.out.println();
    }
          System.out.println();
          spiders=distance[rf][cf];
        file.close();
        System.out.println(spiders);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}