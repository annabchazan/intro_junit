package jokenpo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JokenpoTest {

	private static final int PAPEL = 1;
	private static final int PEDRA = 2;
	private static final int TESOURA = 3;

	private Jokenpo jokenpo;

	@BeforeEach
	public void inicializa() {
		jokenpo = new Jokenpo();
	}

	@Test
	public void testEmpatePapel() {
		assertEquals(0, jokenpo.jogar(PAPEL, PAPEL));
	}

	@Test
	public void testEmpatePedra() {
		assertEquals(0, jokenpo.jogar(PEDRA, PEDRA));
	}

	@Test
	public void testEmpateTesoura() {
		assertEquals(0, jokenpo.jogar(TESOURA, TESOURA));
	}

	@Test
	public void testPapelVencePedra() {
		assertEquals(1, jokenpo.jogar(PAPEL, PEDRA));
		assertEquals(2, jokenpo.jogar(PEDRA, PAPEL));
	}

	@Test
	public void testPedraVenceTesoura() {
		assertEquals(1, jokenpo.jogar(PEDRA, TESOURA));
		assertEquals(2, jokenpo.jogar(TESOURA, PEDRA));
	}

	@Test
	public void testTesouraVencePapel() {
		assertEquals(1, jokenpo.jogar(TESOURA, PAPEL));
		assertEquals(2, jokenpo.jogar(PAPEL, TESOURA));
	}

}
