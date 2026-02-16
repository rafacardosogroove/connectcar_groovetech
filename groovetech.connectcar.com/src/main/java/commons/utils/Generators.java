package commons.utils;

import java.util.Random;

public class Generators {

	public static String geraNomeUsuario() {

		String nomesUsuarios = "Vanderson/Noeli/Rafael/Rodrigo/Telma/Selmo/Carlos/Yara/Rapha/Ana/Joao";
		

		String[] nomeUsuario = nomesUsuarios.split("/");

		Random random = new Random();

		int intervaloRandomNomeUsuario = random.nextInt(999999999);

		return nomeUsuario[intervaloRandomNomeUsuario];
		
		
		
	}

	
	
	public static String geraSobrenome() {

		String nomesUsuarios = "Vanderson/Noeli/Rafael/Rodrigo/Telma/Selmo/Carlos/Yara/Rapha/Ana/Joao";

		String[] nomeUsuario = nomesUsuarios.split("/");

		Random random = new Random();

		int intervaloRandomNomeUsuario = random.nextInt(nomeUsuario.length);

		return nomeUsuario[intervaloRandomNomeUsuario];
	}
	
	
}
