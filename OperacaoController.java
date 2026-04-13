package Controller;

import Lib.FilaGenerica.Fila;
import Model.Cliente;

public class OperacaoController {

	public void Caixa(Fila<Cliente> abobrinha) {
		while (!abobrinha.isEmpty()) {
			try {
				Cliente cliente = abobrinha.remove();
				double total = cliente.qtdPecas * cliente.valorPecas;

				System.out.println("Cliente: " + cliente.nome);
				System.out.println("Total da compra: R$" + String.format("%.2f", total));
				System.out.println("---------------------------");

			} catch (Exception e) {
				System.out.println(e.getMessage());
			}
		}

	}

}

/*
 * 3) Criar uma classe controller chamada OperacaoController, que tenha um
 * método caixa(Fila:fila): void, que receba a fila populada, como parâmetro, e
 * faça, para cada Cliente: a. Calcular o valor total da compra (quan�dade *
 * valor) b. Exibir o nome do cliente, o valor total da compra
 */