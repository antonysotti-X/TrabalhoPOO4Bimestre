package sistemahotel.strategy;

public class PrecoPromocional implements EstrategiaPreco {

	@Override
	public double calcular(double valorDiaria, int dias) {
		return valorDiaria * dias * 0.80;
	}
}
