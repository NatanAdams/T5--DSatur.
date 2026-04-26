public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            throw new IllegalArgumentException(
                    "informe o arquivo de entrada. Ex.: java Main ../dados/brasil.txt"
            );
        }

        In in = new In(args[0]);
        Graph graph = new Graph(in);
        GraphColoringDSatur dsatur = new GraphColoringDSatur(graph);

        StdOut.println("Grafo carregado:");
        StdOut.println(graph);
        StdOut.println();

        // 1. Executar o DSatur
        dsatur.color();

        // 2. Exibir a ordem de coloração
        StdOut.println("=========================================");
        StdOut.println("          ORDEM DE COLORAÇÃO             ");
        StdOut.println("=========================================");
        int[] order = dsatur.getColoringOrder();
        for (int i = 0; i < order.length; i++) {
            int v = order[i];
            // O getLabel(v) pega a sigla do estado e o getColor(v) a cor final
            StdOut.println((i + 1) + "º a ser colorido: " + dsatur.getLabel(v) + " (Cor " + dsatur.getColor(v) + ")");
        }

        // 3. Exibir as cores finais de cada vértice (índice 0 ao 26)
        StdOut.println("\n=========================================");
        StdOut.println("          CORES POR ESTADO               ");
        StdOut.println("=========================================");
        for (int v = 0; v < graph.V(); v++) {
            StdOut.println(dsatur.getLabel(v) + " -> Cor " + dsatur.getColor(v));
        }

        // 4. Exibir o total de cores utilizadas
        StdOut.println("\n=========================================");
        StdOut.println("                RESULTADO                ");
        StdOut.println("=========================================");
        int totalColors = dsatur.getColorCount();
        StdOut.println("Total de cores utilizadas: " + totalColors);

        // 5. Validar se a coloração produzida é válida
        boolean valid = dsatur.isValidColoring();
        if (valid) {
            StdOut.println("Validação: A coloração gerada é VÁLIDA.");
        } else {
            StdOut.println("Validação: A coloração gerada é INVÁLIDA (Há vizinhos com a mesma cor).");
        }
    }
}

        // Exemplo de chamadas esperadas apos a implementacao:
        // dsatur.color();
        // int[] order = dsatur.getColoringOrder();
        // int totalColors = dsatur.getColorCount();
        // boolean valid = dsatur.isValidColoring();