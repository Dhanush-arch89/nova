import java.io.*;
import java.lang.*;
class dijimon1
{
    public static int V;
    int minDistance(int dist[],boolean sptSet[])
    {
        int min=Integer.MAX_VALUE,min_index=-1;
        for(int v=0;v<V;v++)
        {
            if(sptSet[v]==false && dist[v]<min)
            {
                min=dist[v];
                min_index=v;

            }
        }
        return min_index;
    }
    void printSol(int dist[],int src)
    {
        System.out.println("vertex distance from source"+src);
        for(int i=0;i<V;i++)
        {
            System.out.println(src+" to "+i+" is "+dist[i]);
        }
    }
    void diji(int graph[][],int src)
    {
        int dist[]=new int[V];
        boolean sptSet[]=new boolean[V];
        for(int i=0;i<V;i++)
        {
            dist[i]=Integer.MAX_VALUE;
            sptSet[i]=false;
        }
        dist[src]=0;
        for(int count=0;count<V-1;count++)
        {
            int u=minDistance(dist,sptSet);
            sptSet[u]=true;
            for(int v=0;v<V;v++)
            {
                if(sptSet[v]==false && graph[u][v]!=0 && dist[u]!=Integer.MAX_VALUE && dist[u]+graph[u][v]<dist[v])
                {
                    dist[v]=dist[u]+graph[u][v];
                }
            }
        }
        printSol(dist,src);
    }

    public static void main(String args[])throws IOException 
    {
        int graph[][];
        DataInputStream in=new DataInputStream(System.in);
        System.out.println("enter the no of nodes:");
        V=Integer.parseInt(in.readLine());
        graph=new int[V][V];
        System.out.println("enter the cost matrix:");
        for(int i=0;i<V;i++)
        {
            for(int j=0;j<V;j++)
            {
                graph[i][j]=Integer.parseInt(in.readLine());
                
            }
        }
        System.out.println("the matrix is:");
        for(int i=0;i<V;i++)
        {
            for(int j=0;j<V;j++)
            {
                System.out.print(graph[i][j]+"\t");
                
            }
            System.out.println();
        }
        System.out.println("enter the source vertex:");
        int s=Integer.parseInt(in.readLine());
        dijimon1 t=new dijimon1();
        t.diji(graph,s);
    }
}