package carrinho;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import produto.Produto;
import produto.ProdutoNaoEncontradoException;

public class CarrinhoTest {

	private Carrinho carrinho;
	private Produto livro;
	private Produto caderno;

	@BeforeEach
	public void inicializa() {
		carrinho = new Carrinho();
		livro = new Produto("Introdução ao Teste de Software", 100.00);
		caderno = new Produto("Caderno", 15.00);
	}

	@Test
	public void testCarrinhoNovoEstaVazio() {
		assertEquals(0, carrinho.getQtdeItems());
		assertTrue(carrinho.getValorTotal() == 0.0);
	}

	@Test
	public void testAddItem() {
		carrinho.addItem(livro);

		assertEquals(1, carrinho.getQtdeItems());
		assertTrue(carrinho.getValorTotal() == 100.00);
	}

	@Test
	public void testAddVariosItens() {
		carrinho.addItem(livro);
		carrinho.addItem(caderno);

		assertEquals(2, carrinho.getQtdeItems());
		assertEquals(115.00, carrinho.getValorTotal());
	}

	@Test
	public void testRemoveItemExistente() throws ProdutoNaoEncontradoException {
		carrinho.addItem(livro);
		carrinho.addItem(caderno);

		carrinho.removeItem(livro);

		assertEquals(1, carrinho.getQtdeItems());
		assertTrue(carrinho.getValorTotal() == 15.00);
	}

	@Test
	public void testRemoveItemQueNaoExiste() {
		carrinho.addItem(caderno);

		assertThrows(ProdutoNaoEncontradoException.class,
				() -> carrinho.removeItem(livro));
	}

	@Test
	public void testEsvazia() {
		carrinho.addItem(livro);
		carrinho.addItem(caderno);

		carrinho.esvazia();

		assertEquals(0, carrinho.getQtdeItems());
		assertTrue(carrinho.getValorTotal() == 0.0);
	}

}
