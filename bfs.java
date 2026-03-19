import java.io.*;
public class bfs 
{
    public static int q[]=new int[20],rear=-1,front=-1,vis[]=new int[20];
    public static int a[][]=new int[20][20];
    public static void bfs1(int s,int n)
    {
        int p,i;
        add(s);
        vis[s]=1;
        System.out.println("nodes visited during this iterartion is");
        do
        {
            p=delete();
            if(p!=0)
            System.out.println(p);
            for(i=1;i<=n;i++)
            if((a[p][i]!=0)&&vis[i]==0)
            {
                add(i);
                vis[i]=1;
            }
        }while(p!=0);
        for(i=1;i<=n;i++)
        if(vis[i]==0)
        bfs1(i,n);
    }
    public static void add(int item)
    {
        if(rear==19)
            System.out.println("queue full");
        else
        {
            if(rear==-1)
            {
                q[++rear]=item;
                front++;
            }
            else
                q[++rear]=item;
        }
    }
    public static int delete()
    {
        int k;
        if((front>rear)||(front==-1))
            return(0);
        else
        {
            k=q[front++];
            return(k);
        }
    }
    public static void main(String args[])throws IOException
    {
        DataInputStream in=new DataInputStream(System.in);
        int n,i,j,s;
        System.out.println("enter the no of vertex");
        n=Integer.parseInt(in.readLine());
        System.out.println("enter the adjacency matrix");
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n;j++)
            {
                System.out.println("enter 1 if"+i+"has a node with"+j+"else 0");
                a[i][j]=Integer.parseInt(in.readLine());

            }
        }
        System.out.println("the adjacency matrix is");
        for(i=1;i<=n;i++)
        {
            for(j=1;j<=n;j++)
            {
                System.out.print(a[i][j]+"\t");

            }
            System.out.println();
        }
        System.out.println("enter the source vertex");
        s=Integer.parseInt(in.readLine());
        System.out.println("nodes are visited in");
        for(i=1;i<=n;i++)
        vis[i]=0;
        bfs1(s,n);
    }
}
