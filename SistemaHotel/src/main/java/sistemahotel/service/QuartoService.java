package sistemahotel.service;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import sistemahotel.model.Disponibilidade;
import sistemahotel.model.Hotel;
import sistemahotel.model.Quarto;
import sistemahotel.model.Tipo;
import sistemahotel.strategy.EstrategiaPreco;
import sistemahotel.strategy.PrecoNormal;
import sistemahotel.strategy.PrecoPromocional;
import sistemahotel.utils.FiltroPorDisponibilidade;

@Service
public class QuartoService {

	private final Hotel hotel = new Hotel();

	private long proximoId = 1;

	private final Map<String, EstrategiaPreco> estrategias = Map.of(
			"NORMAL", new PrecoNormal(),
			"PROMOCIONAL", new PrecoPromocional());

	public QuartoService() {
		adicionar(new Quarto(101, 180.0, Tipo.SIMPLES, Disponibilidade.DISPONIVEL));
		adicionar(new Quarto(105, 110.0, Tipo.DUPLO, Disponibilidade.OCUPADO));
		adicionar(new Quarto(103, 500.0, Tipo.COBERTURA, Disponibilidade.DISPONIVEL));
		adicionar(new Quarto(104, 280.0, Tipo.SUITE, Disponibilidade.DISPONIVEL));
		adicionar(new Quarto(102, 250.0, Tipo.SIMPLES, Disponibilidade.MANUTENCAO));
	}

	public List<Quarto> listar() {
		return hotel.getQuartos();
	}

	public Quarto buscarPorId(Long id) {
		return hotel.getQuartos().stream()
				.filter(q -> q.getId().equals(id))
				.findFirst()
				.orElse(null);
	}

	public Quarto adicionar(Quarto quarto) {
		quarto.setId(proximoId++);

		if (quarto.getDisponibilidade() == null) {
			quarto.setDisponibilidade(Disponibilidade.DISPONIVEL);
		}

		hotel.adicionarQuarto(quarto);
		return quarto;
	}

	public Quarto atualizar(Long id, Quarto novosDados) {
		Quarto quarto = buscarPorId(id);

		if (quarto == null) {
			return null;
		}

		quarto.setNumero(novosDados.getNumero());
		quarto.setValorDiaria(novosDados.getValorDiaria());
		quarto.setTipo(novosDados.getTipo());
		quarto.setDisponibilidade(novosDados.getDisponibilidade());

		return quarto;
	}

	public boolean remover(Long id) {
		return hotel.getQuartos().removeIf(q -> q.getId().equals(id));
	}

	public List<Quarto> buscarPorTipo(Tipo tipo) {
		return hotel.filtrar(q -> q.getTipo() == tipo);
	}

	public List<Quarto> listarDisponiveis() {
		return hotel.filtrar(new FiltroPorDisponibilidade());
	}

	public List<Quarto> consultar(Tipo tipo,
								  Double valorMaximo,
								  Disponibilidade disponibilidade) {

		Predicate<Quarto> criterio = q -> true;

		if (tipo != null) {
			criterio = criterio.and(q -> q.getTipo() == tipo);
		}

		if (valorMaximo != null) {
			criterio = criterio.and(q -> q.getValorDiaria() <= valorMaximo);
		}

		if (disponibilidade != null) {
			criterio = criterio.and(q -> q.getDisponibilidade() == disponibilidade);
		}

		return hotel.filtrar(criterio);
	}

	public Double calcularPreco(Long id, int dias, String tipoTarifa) {
		Quarto quarto = buscarPorId(id);

		if (quarto == null) {
			return null;
		}

		if (dias <= 0) {
			throw new IllegalArgumentException("A quantidade de dias deve ser maior que zero");
		}

		EstrategiaPreco estrategia = estrategias.get(tipoTarifa.toUpperCase());

		if (estrategia == null) {
			throw new IllegalArgumentException("Tipo de tarifa inválido: " + tipoTarifa);
		}

		return estrategia.calcular(quarto.getValorDiaria(), dias);
	}
}
