package sistemahotel.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import sistemahotel.model.Disponibilidade;
import sistemahotel.model.Quarto;
import sistemahotel.model.Tipo;
import sistemahotel.service.QuartoService;

@RestController
@RequestMapping("/quartos")
public class QuartoController {

	private final QuartoService service;

	public QuartoController(QuartoService service) {
		this.service = service;
	}

	@GetMapping
	public List<Quarto> listar() {
		return service.listar();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Quarto> buscar(@PathVariable Long id) {
		Quarto quarto = service.buscarPorId(id);

		if (quarto == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(quarto);
	}

	@PostMapping
	public ResponseEntity<Quarto> adicionar(@RequestBody Quarto quarto) {
		Quarto criado = service.adicionar(quarto);

		return ResponseEntity
				.created(URI.create("/quartos/" + criado.getId()))
				.body(criado);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Quarto> atualizar(
			@PathVariable Long id,
			@RequestBody Quarto quarto) {

		Quarto atualizado = service.atualizar(id, quarto);

		if (atualizado == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(atualizado);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> remover(@PathVariable Long id) {

		if (service.remover(id)) {
			return ResponseEntity.noContent().build();
		}

		return ResponseEntity.notFound().build();
	}

	@GetMapping("/tipo")
	public List<Quarto> buscarPorTipo(@RequestParam Tipo tipo) {
		return service.buscarPorTipo(tipo);
	}

	@GetMapping("/disponiveis")
	public List<Quarto> disponiveis() {
		return service.listarDisponiveis();
	}

	@GetMapping("/consulta")
	public List<Quarto> consultar(
			@RequestParam(required = false) Tipo tipo,
			@RequestParam(required = false) Double valorMaximo,
			@RequestParam(required = false) Disponibilidade disponibilidade) {

		return service.consultar(tipo, valorMaximo, disponibilidade);
	}

	@GetMapping("/{id}/preco")
	public ResponseEntity<Double> preco(
			@PathVariable Long id,
			@RequestParam int dias,
			@RequestParam(defaultValue = "NORMAL") String tipoTarifa) {

		try {
			Double valor = service.calcularPreco(id, dias, tipoTarifa);

			if (valor == null) {
				return ResponseEntity.notFound().build();
			}

			return ResponseEntity.ok(valor);

		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().build();
		}
	}
}
