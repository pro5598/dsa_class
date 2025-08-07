package dsa;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Nitro 5
 */
public class AdjMatrix {
  int v;
  int[][] matrix;

  AdjMatrix(int v) {
    this.v = v;
    matrix = new int[v][v];
  }

  void addEdge(int source, int destination, int w) {
    matrix[source][destination] = w;
    //matrix[destination][source] = w;
  }

  void printGraph() {
    for (int i = 0; i < v; i++) {
      System.out.print(i + "isConnected to = ");
      for (int j = 0; j < v; j++) {
        if (matrix[i][j] != 0) {
          System.out.print(j + " ");
        }
      }
      System.out.println();
    }
  }
  
  void BFS(int source){
      Queues q = new Queues(v);
      boolean visited[] = new boolean[v];
      q.enqueue(0);
      visited[0] = true;
      while(!q.isEmpty()){
          int x = q.dequeue();
          System.out.println(x);
          for(int j = 0; j<v ;j++){
              if(matrix[x][j] != 0 && !visited[j]){
                  q.enqueue(j);
                  visited[j] = true;
              }
          }
      }
  }
  
  void dfs(int source, boolean [] visited){
      System.out.println(source);
      visited [source] = true;
      for(int j = 0; j<v; j++){
          if(matrix[source][j] != 0 && !visited[j]){
              dfs(j,visited);
          }
        }
  }
      
  void depthFirstSearch(int source){
      boolean visited[] = new boolean[v];
      dfs(source,visited);
  }
  
  int dijkstra(int source, int destination){
      int dist[] = new int [v];
      int prevpath[] = new int [v];
      boolean[] visited = new boolean[v];
      for(int i = 0; i<v; i++){
          dist[i] = Integer.MAX_VALUE;
          prevpath[i] = 1;
      }
      dist[source] = 0;
      for(int i = 0; i<v; i++){
          int minvertex = findMinVertex(dist, visited);
          visited[minvertex] = true;
          for(int j = 0; j < v; j++){
              if(matrix[minvertex][j] != 0){
                  if(!visited[j] && dist[minvertex] + matrix[minvertex] [j] < dist[j]){
                      dist[j] = dist[minvertex] + matrix[minvertex][j];
                  }
              }
          }
      }
      //write an algorithm to print path
      
      return dist[destination];
  }
  
  int findMinVertex(int dist[], boolean visited[]){
      int minvertex = -1;
      for(int i = 0; i<v; i++){
          if(!visited[i] && (minvertex == -1 || dist[i] < dist[minvertex])){
              minvertex = i;
          }
      }
      return minvertex;
  }
      
  //graph must be directed therefore change addEdge function 
  //remove line matrix[destination][source] = w
  boolean topoSort(){int inDegree[] = new int[v];
      Queues q = new Queues(v);
      
      //calculate indegree by traversing a graph
      for(int i = 0; i<v ;i++){
          for (int j = 0; j<v; j++){
               if(matrix[i][j] != 0){
                inDegree[j]++;
      }
          }
      }
      for(int i = 0; i<v; i++){
          if(inDegree[i] == 0){
              q.enqueue(i);
              
        
          }
          int count = 1;
          
          while(!q.isEmpty()){
              int x =q.dequeue();
              count++;
              System.out.print(x+ ","); 
              if(count!=v){
                  return true; //cyclic grsph detected
              }
              //execute task or process node for simply add it to any list in
              //ordering  finding neighbours of x  and decreasing indegree of those neighbours
              
              for (int j =0 ; j<v ; j++){
                  if(matrix[x][j]!=0){
                  inDegree[j]--;
                   if(inDegree[j]==0){
                       q.enqueue(j);
                   }
                      
       
              }
               
          }
      }
          //extraacting element from queue having index 0
          
  }
      System.out.println("");
      return false;
  }

  public static void main(String[] args) {
    AdjMatrix adj = new AdjMatrix(6);
    adj.addEdge(0, 1, 10);
    adj.addEdge(0, 2, 5);
    adj.addEdge(0, 5, 50);
    adj.addEdge(1, 3, 10);
    adj.addEdge(1, 2, 15);
    adj.addEdge(2, 3, 5);
    adj.addEdge(2, 4, 8);
    adj.addEdge(3, 5, 2);
    adj.addEdge(4,5,7);
//    adj.printGraph();
//    adj.BFS(0);
//    adj.depthFirstSearch(0);
  }
}
