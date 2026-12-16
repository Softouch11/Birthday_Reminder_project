import java.io.*;
import java.util.Date;

class Update
{
    public String[] getUpdate( Date d)throws IOException
    {
        int i=0,j=0;
        int m=d.getDate();
        int n=d.getMonth()+1;
        String[] st=new String[7];
        String temp;
        FileInputStream f=new FileInputStream("FDB/fileDB"+n+".txt");
        DataInputStream dis=new DataInputStream(f);
        BufferedReader in=new BufferedReader(new InputStreamReader(dis));
        FileInputStream f1=new FileInputStream("FDB/fileDB"+(n+1)+".txt");
        DataInputStream dis1=new DataInputStream(f1);
        BufferedReader out=new BufferedReader(new InputStreamReader(dis1));
        while(i!=m-1)
        {
            in.readLine();
            i++;
        }
        String mon;
        while(j<7)
        {
            mon=getMonth(n);
            temp=in.readLine();
            st[j]=mon +"  "+ temp;
            if(temp==null)
            {
                mon=getMonth(n+1);
                st[j]=mon +"  "+ out.readLine();
            }
            j++;
        }
        in.close();
        out.close();
        return st;
    }

    public String getMonth(int m)
    {
        return switch (m) {
            case 1 -> "January";
            case 2 -> "February";
            case 3 -> "March";
            case 4 -> "April";
            case 5 -> "May";
            case 6 -> "June";
            case 7 -> "July";
            case 8 -> "August";
            case 9 -> "September";
            case 10 -> "October";
            case 11 -> "November";
            case 12 -> "December";
            default -> null;
        };
    }
}