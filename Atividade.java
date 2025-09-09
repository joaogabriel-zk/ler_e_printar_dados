import java.util.Scanner;

public class Atividade{
	public static void main(String[] args){


Scanner scanner = new Scanner (System.in);

System.out.print(" Digite seu nome: ");
String nome = scanner.nextLine();

System.out.print("Digite sua idade: ");
int idade = scanner.nextInt();
scanner.nextLine(); //aparentemente dps de usar um nextint tem que colocar um nextLine() pra ele nao ler o espaço em branco quando aperta enter como algo digitado pelo usuario
		    //caso nao colocar o nextLine() é como se o programa "pulasse" a leitura do cpf, pois interpreta o enter apertado como resposta	
System.out.print("Digite seu CPF: ");
String cpf = scanner.nextLine();


System.out.println("Seus dados são: ");
System.out.println("Nome: "+nome);
System.out.println("Idade: "+idade);
System.out.println("CPF: "+cpf);

}
}