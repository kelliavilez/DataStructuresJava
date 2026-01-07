public class Main {
    public static void main(String[] args){

        // graph = A data structure that models relationships between objects (nodes/vertices).
        //         Nodes are connected by edges (links).
        //         Can represent networks, maps, dependencies, etc.
        //
        //         Common types: Directed, Undirected
        //         Common representations: Adjacency List, Adjacency Matrix

        // directed graph = edges have direction (from → to)
        //                  useful for modeling one-way relationships (e.g., web links, tasks, flights)
        //
        // undirected graph = edges have no direction (A ↔ B)
        //                    useful for modeling mutual relationships (e.g., friendships, roads)

        // adjacency list = each node stores a list of its adjacent nodes
        //                  efficient for sparse graphs
        //                  uses less memory than adjacency matrix
        //
        //                  Example:
        //                  A → [B, C]
        //                  B → [A, D]
        //                  C → [A]
        //                  D → [B]

        // adjacency matrix = 2D array used to represent a graph
        //                    rows and columns represent vertices
        //                    cell[i][j] = 1 (or weight) if edge exists
        //                    cell[i][j] = 0 if no edge

        // directed graph → matrix is not symmetric
        // undirected graph → matrix is symmetric


    }
}
