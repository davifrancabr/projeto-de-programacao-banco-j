import java.util.ArrayList;

public class CalculadoraDeImposto {
    private ArrayList<Tributavel>  tributaveis;

    public CalculadoraDeImposto() {
        this.tributaveis = new ArrayList<>();
    }

    public void registrarTributo(Tributavel t) {
        tributaveis.add(t);
    }

    public double calcularImpostos() {
        double total = 0;
        for (Tributavel t : tributaveis) {
            total += t.calcularTributo();
        }
        return total;
    }

    public int totalRegistrados() {
        return tributaveis.size();
    }
}
