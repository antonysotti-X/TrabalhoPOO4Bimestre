package sistemahotel.strategy;

public class PrecoNormal implements EstrategiaPreco {

	@Override
	public double calcular(double valorDiaria, int dias) {
		return valorDiaria * dias;
	}
}
