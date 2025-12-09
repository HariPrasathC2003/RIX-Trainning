package com.graphdemo;
import java.util.*;
public class Graphdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] [] graph = {
				{0,1,0,0,1},
				{1,0,1,0,1},
				{0,1,0,1,0},
				{0,0,1,0,1},
				{1,1,0,1,0}
		};

		
		
//		   System.out.print("Enter number of nodes: ");
//		        int n = sc.nextInt();
//		        Scanner sc =new Scanner (System.in);
//
//		        // Create adjacency matrix
//		        int[][] graph = new int[n][n];
//
//		        System.out.println("Enter adjacency matrix (row by row):");
//		        for (int i = 0; i < n; i++) {
//		            for (int j = 0; j < n; j++) {
//		                graph[i][j] = sc.nextInt();
//		            }
//		        }
		
		
//graph[i].length gives the number of columns in row i (which also equals the number
		//of nodes for a square matrix).
//So, for each node i, we iterate through all possible nodes j to 
		//check if there is a connection (graph[i][j] == 1).
////		

		
		
		for (int i = 0; i < graph.length; i++) {
		    System.out.print("Node " + i + " is connected to: ");
		    for (int j = 0; j < graph[i].length; j++) {
		        if (graph[i][j] == 1) {
		            System.out.print(j + " ");
		        }
		    }
		    System.out.println();
		}

		
		
//		List<String> edges = new ArrayList<>();
//
//        for (int i = 0; i < graph.length; i++) {
//            for (int j = i + 1; j < graph[i].length; j++) { // avoid duplicates
//                if (graph[i][j] == 1) {
//                    edges.add("(" + i + ", " + j + ")");
//                }
//            }
//        }
//
//        System.out.println("Edges in the graph: " + edges);


	}

}
