package sistemahotel.utils;

import java.util.function.Predicate;

import sistemahotel.model.Disponibilidade;
import sistemahotel.model.Quarto;

public class FiltroPorDisponibilidade 
	implements Predicate<Quarto>{

	@Override
	public boolean test(Quarto t) {
		if(t.getDisponibilidade() == 
				Disponibilidade.DISPONIVEL) {
			return true;
		}
		
		return false;
	}

}
