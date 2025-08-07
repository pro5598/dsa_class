/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;
import java.util.Arrays;
/**
 *
 * @author Nitro 5
 */
public class KrushkalAlgorithm {
    
    public static class Edge implements Comparable<Edge>{
        int u;
        int v;
        int w;
        Edge(int u, int v, int w){
            this.u = u;
            this.v = v;
            this.w = w;
        }
        
        @Override
        public int compareTo(Edge o){
            return this.w - o.w;
        }
    }
    
    Edge edge[];
    int vertices;
    int edgecount = -1;
    
    KrushkalAlgorithm(int vertices){
        this.vertices = vertices;
        edge = new Edge[vertices * (vertices - 1) / 2];
    }
    
    void addEdge(int u, int v, int w){
        edge[++edgecount] = new Edge(u, v, w);
    }
    
    void Krushkal(){
        int mstGraph[][] = new int[vertices][vertices];
        int size[] = new int[vertices];
        int parent[] = new int[vertices];
        
        // Initialize parent array
        for(int i = 0; i < vertices; i++){
            parent[i] = -1;
            size[i] = 1; 
        }
        
        // Sort edges by weight
        Arrays.sort(edge, 0, edgecount + 1);
        
        int edgesTaken = 0;
        int currentEdge = 0;
        
        System.out.println("Minimum Spanning Tree edges:");
        int totalWeight = 0;
        
        while(edgesTaken < vertices - 1 && currentEdge <= edgecount){
            Edge e = edge[currentEdge++];
            int u = e.u;
            int v = e.v;
            int w = e.w;
            
            int uRoot = find(parent, u);
            int vRoot = find(parent, v);
            
            if(uRoot != vRoot){
                mstGraph[u][v] = w;
                mstGraph[v][u] = w; // For undirected graph
                union(uRoot, vRoot, parent, size);
                System.out.println("Edge: " + u + " - " + v + " with weight " + w);
                totalWeight += w;
                edgesTaken++;
            }
        }
        
        System.out.println("Total weight of MST: " + totalWeight);
    }
    
    int find(int[] parent, int u){
        if(parent[u] == -1){
            return u;
        }
        parent[u] = find(parent, parent[u]); // Path compression
        return parent[u];
    }
    
    void union(int uRoot, int vRoot, int[] parent, int[] size){
        if(size[uRoot] > size[vRoot]){
            parent[vRoot] = uRoot;
            size[uRoot] += size[vRoot];
        }
        else if(size[uRoot] < size[vRoot]){
            parent[uRoot] = vRoot;
            size[vRoot] += size[uRoot];
        }
        else{
            parent[uRoot] = vRoot;
            size[vRoot] += size[uRoot];
        }
    }
    
    public static void main(String[] args) {
        KrushkalAlgorithm k = new KrushkalAlgorithm(9);
        k.addEdge(0, 1, 4);
        k.addEdge(0, 7, 8);
        k.addEdge(1, 7, 11);
        k.addEdge(1, 2, 8);
        k.addEdge(2, 8, 2);
        k.addEdge(2, 3, 7);
        k.addEdge(2, 5, 4);
        k.addEdge(3, 4, 9);
        k.addEdge(3, 5, 14);
        k.addEdge(4, 5, 10);
        k.addEdge(5, 6, 2);
        k.addEdge(6, 8, 6);
        k.addEdge(6, 7, 1);
        k.addEdge(7, 8, 7);
        
        k.Krushkal();
    }
}