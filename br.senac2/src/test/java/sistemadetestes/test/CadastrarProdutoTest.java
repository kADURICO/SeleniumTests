package sistemadetestes.test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import sistemadetestes.pageObject.CadastrarProdutoPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class CadastrarProdutoTest extends BaseTest {

    private static CadastrarProdutoPO cadastroPage;

    @BeforeClass
	public static void prepararTestes() {
		cadastroPage = new CadastrarProdutoPO(driver);
	}

    @Test
	public void TC001_naoDeveCadastrarProdutoComTodosOsCamposVazios() {
    	cadastroPage.abrirModalCriacaoDeItem();
		cadastroPage.executarAcaoDeAdicionarProduto("", "", "", "", "");
		
		String mensagem = cadastroPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
		
		cadastroPage.sairDoModal();
		cadastroPage.sairDoModal();
	}
    
    
    @Test
	public void TC003_naoDeveCadastrarProdutoComValorVazio() {
    	
		cadastroPage.executarAcaoDeAdicionarProduto("1", "", "1", "1", "1");
		
		String mensagem = cadastroPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
		
		cadastroPage.sairDoModal();
	}
    
    @Test
	public void TC004_naoDeveCadastrarProdutoComQuantidadeVazia() {
    	
		cadastroPage.executarAcaoDeAdicionarProduto("1", "1", "", "1", "1");
		
		String mensagem = cadastroPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
		
		cadastroPage.sairDoModal();
	}

}