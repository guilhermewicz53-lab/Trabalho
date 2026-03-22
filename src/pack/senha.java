package pack;

import java.util.Scanner;

public class senha {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);

		System.out.println(" \n digite uma senha de 8 caracteres: \n");

		System.out.println(
				" A senha precisa ter 8 caracteres \n uma letra Maiúscula \n uma letra minúscula \n um número.");
		
		String senha = new String("");
		senha = teclado.nextLine();
		
		if ( verificar(senha)) {
			System.out.println(" Sua SENHA é válida !");
		} 
		else {
			System.out.println(" Sua SENHA é inválida \n E não atente os requisitos de segurança !!");
		}
		
		
		
		
		
		System.out.println( senha);

	}
	private static boolean verificar ( String senha) {
		
		boolean maiuscula = false;
		boolean minuscula = false;
		boolean numero = false;
		
		for (char l : senha.toCharArray()) {
			if (Character.isUpperCase(l)) maiuscula = true;
			else if (Character.isLowerCase(l)) minuscula = true;
			else if (Character.isDigit(l)) numero = true;
			
			if (maiuscula && minuscula && numero ) break;
		}
		
		if (senha.length() < 8) {
			return false;}
			
			return maiuscula && minuscula && numero;
		}
	}


