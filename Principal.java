
package View;
import Lib.FilaGenerica.Fila;
import Model.Cliente;
import Controller.OperacaoController;

public class Principal {

	public static void main(String[] args) {
		
		Fila<Cliente> abobrinha = new Fila<>();
		
		for (int i = 1; i <= 5; i++) {
            String nome = "Cliente" + i;
            int quantidade = (int)((Math.random() *31) + 20);
            double valor = (double)((Math.random() *96.0) + 5.0);

            Cliente cliente = new Cliente(nome, quantidade, valor);
            abobrinha.insert(cliente);
        }
		OperacaoController op = new OperacaoController();
		
		op.Caixa(abobrinha);
		
	}
}

/*
2) Criar uma classe view (Principal.java) que, na main:
a. Inicialize uma nova fila
b. Insira 20 clientes com suas caracterís�cas, sendo:
i. Nome (Cliente1, Cliente2, Cliente3, ...)
ii. Quan�dade de peças (Número entre 20 e 50)
iii. Valor das Peças (Número entre 5.00 e 100.00)
*/
