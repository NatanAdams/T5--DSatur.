import java.util.HashSet;
import java.util.Set;

public class GraphColoringDSatur {

    private final Graph graph;
    private int[] colors;
    private int[] coloringOrder;
    private int colorCount;
    private boolean colored;

    private static final String[] LABELS = {
            "AC", "AL", "AM", "AP", "BA", "CE", "DF",
            "ES", "GO", "MA", "MG", "MS", "MT", "PA",
            "PB", "PE", "PI", "PR", "RJ", "RN", "RO",
            "RR", "RS", "SC", "SE", "SP", "TO"
    };

    public GraphColoringDSatur(Graph graph) {
        if (graph == null) {
            throw new IllegalArgumentException("graph nao pode ser nulo");
        }
        this.graph = graph;
        this.colors = new int[graph.V()];
        this.coloringOrder = new int[graph.V()];
        this.colorCount = 0;
        this.colored = false;
        for (int i = 0; i < graph.V(); i++) {
            colors[i] = -1;
        }
    }

    public Graph getGraph() {
        return graph;
    }

    public void color() {
        int V = graph.V();
        boolean[] inR = new boolean[V];
        for (int i = 0; i < V; i++) inR[i] = true;

        int maxDeg = -1;
        int startVertex = 0;
        for (int v = 0; v < V; v++) {
            if (graph.degree(v) > maxDeg) {
                maxDeg = graph.degree(v);
                startVertex = v;
            }
        }
        colors[startVertex] = 1;
        coloringOrder[0] = startVertex;
        inR[startVertex] = false;
        colorCount = 1;

        for (int step = 1; step < V; step++) {
            int bestVertex = -1;
            int bestSat   = -1;
            int bestDegree = -1;

            for (int v = 0; v < V; v++) {
                if (!inR[v]) continue;

                Set<Integer> neighborColors = new HashSet<>();
                for (int w : graph.adj(v)) {
                    if (colors[w] != -1) {
                        neighborColors.add(colors[w]);
                    }
                }
                int sat = neighborColors.size();
                int deg = graph.degree(v);

                if (sat > bestSat || (sat == bestSat && deg > bestDegree)) {
                    bestSat    = sat;
                    bestDegree = deg;
                    bestVertex = v;
                }
            }

            Set<Integer> usedColors = new HashSet<>();
            for (int w : graph.adj(bestVertex)) {
                if (colors[w] != -1) {
                    usedColors.add(colors[w]);
                }
            }

            int color = 1;
            while (usedColors.contains(color)) {
                color++;
            }

            colors[bestVertex] = color;
            coloringOrder[step] = bestVertex;
            inR[bestVertex] = false;

            if (color > colorCount) {
                colorCount = color;
            }
        }

        colored = true;
    }

    public int getColor(int vertex) {
        if (!colored) {
            throw new UnsupportedOperationException("Execute color() antes de consultar cores");
        }
        return colors[vertex];
    }

    public int getColorCount() {
        if (!colored) {
            throw new UnsupportedOperationException("Execute color() antes de consultar o total de cores");
        }
        return colorCount;
    }

    public int[] getColoringOrder() {
        if (!colored) {
            throw new UnsupportedOperationException("Execute color() antes de consultar a ordem");
        }
        return coloringOrder.clone();
    }

    public boolean isValidColoring() {
        if (!colored) {
            throw new UnsupportedOperationException("Execute color() antes de validar");
        }
        for (int v = 0; v < graph.V(); v++) {
            for (int w : graph.adj(v)) {
                if (colors[v] == colors[w]) {
                    return false;
                }
            }
        }
        return true;
    }

    public String getLabel(int vertex) {
        if (vertex < 0 || vertex >= LABELS.length) {
            throw new IllegalArgumentException("Vertice invalido: " + vertex);
        }
        return LABELS[vertex];
    }
}