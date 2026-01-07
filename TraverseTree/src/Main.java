public class Main {
    public static void main(String[] args) {

        // Tree Traversal (recorrido de árbol):
        // Es el proceso de visitar todos los nodos de un árbol en un orden específico.
        // Existen varios tipos:
        //
        // In-Order   -> izquierda → raíz → derecha
        //              (en un árbol binario de búsqueda imprime los valores en orden ascendente)
        //
        // Pre-Order  -> raíz → izquierda → derecha
        //              (útil para copiar o serializar el árbol)
        //
        // Post-Order -> izquierda → derecha → raíz
        //              (útil para eliminar o evaluar expresiones)
        //
        // Level-Order -> por niveles, usando una cola (similar a BFS en grafos)
        //
        // En resumen: "traverseTree" significa recorrer sistemáticamente todos los nodos del árbol
        // siguiendo una estrategia definida.

        // Crear nodos
        Node root = new Node(10);
        root.left = new Node(5);
        root.right = new Node(15);
        root.left.left = new Node(3);
        root.left.right = new Node(7);
        root.right.right = new Node(20);

        // Crear árbol y recorrerlo
        BinaryTree tree = new BinaryTree();
        System.out.println("In-order traversal:");
        tree.traverseTree(root);
    }
}
