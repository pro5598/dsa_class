/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dsa;

/**
 *
 * @author Nitro 5
 */
public class AdjList {
  int v;
  SinglyLinkedList adjList[];

  AdjList(int v) {
    this.v = v;
    adjList = new SinglyLinkedList[v];
    for (int i = 0; i < v; i++) {
      adjList[i] = new SinglyLinkedList();
    }
  }

  void addEdge(int source, int destination) {
    adjList[source].addNode(destination);
    adjList[destination].addNode(source);
  }

  void printGraph() {
    for (int i = 0; i < v; i++) {
      System.out.print(i + "is connected to = ");
      SinglyLinkedList.Node current = adjList[i].head;
      while (current != null) {
        System.out.print(current.data + "connected node");
        current = current.next;
      }
      System.out.println();
    }
  }

  public static void main(String[] args) {
    AdjList adj = new AdjList(6);
    adj.addEdge(0, 1);
    adj.addEdge(0, 2);
    adj.addEdge(0, 5);
    adj.addEdge(1, 3);
    adj.addEdge(2, 3);
    adj.addEdge(2, 4);
    adj.addEdge(3, 5);
    adj.addEdge(4, 5);
    adj.printGraph();
  }
}
