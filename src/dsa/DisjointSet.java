
package dsa;

public class DisjointSet {
    int parent[];
    int size[];
    int vertices;
    DisjointSet(int vertices){
        this.vertices=vertices;
        parent=new int[vertices];
        size=new int[vertices];
        for(int i=0;i<vertices;i++){
            parent[i]=-1;
            size[i]=0;
        }
    }
    
    void cycleDetection(int u, int v){
        int uabsroot=find(u);
        int vabsroot=find(v);
        if(uabsroot==vabsroot){
            System.out.println("cycle detected while creating edge between "+u+" and "+v);
            return;
        }
        union(uabsroot,vabsroot);//merge two independent set
        //add edge to graph addEdge(u,v)
    }
    
    int find(int u){
        if(parent[u]==-1){
            return u;
        }
        parent[u]=find(parent[u]);
        return parent[u];
    }
    
    void union(int uabsroot, int vabsroot){
        if(size[uabsroot]>size[vabsroot]){
            parent[vabsroot]=uabsroot;
        }
        else if(size[vabsroot]>size[uabsroot]){
            parent[uabsroot]=vabsroot;
        }
        else{
            parent[uabsroot]=vabsroot;
            size[vabsroot]++;
        }
    }
    
    public static void main(String[] args) {
        DisjointSet d=new DisjointSet(4);
        d.cycleDetection(0, 1);
        d.cycleDetection(1, 3);
        d.cycleDetection(3, 2);
        d.cycleDetection(2, 0);//
    }
            
    
    
}
