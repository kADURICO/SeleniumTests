package sistemadetestes.pageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;

/**
 * Page Object para a página de cadastro de produtos.
 */

public class CadastrarProdutoPO extends BasePO {

    @FindBy(id = "codigo")
	public WebElement inputCodigo;

    @FindBy(id = "nome")
	public WebElement inputNome;

    @FindBy(id = "quantidade")
	public WebElement inputQuantidade;

    @FindBy(id = "valor")
	public WebElement inputValor;

    @FindBy(id = "data")
	public WebElement inputDataCadastro;

	@FindBy(css = "div.alert.alert-danger.text-center.alert-dismissible>span")
	public WebElement mensagemAlert;
	
	@FindBy(id = "btn-adicionar")
	public WebElement btnAdicionar;
	
	@FindBy(id = "btn-salvar")
	public WebElement btnSalvar;
	
	@FindBy(id = "btn-sair")
	public WebElement btnSair;

	
	/**
	 * Construtor padrão para criação de uma nova instância da página de login
	 * @param driver Driver da página de login
	 * */
    public CadastrarProdutoPO(WebDriver driver) {
		super(driver);
	}
    
	public String obterMensagem() {
		return this.mensagemAlert.getText();
	}
	
	public void escrever(WebElement input, String texto) {
		input.clear();
		input.sendKeys(texto + Keys.TAB);
	}
	
	
	/**
	 * Método que tenta executar a ação no sistema
	 * @param nome Nome para tentativa de cadastro de item
	 * @param valor Valor para tentativa de cadastro de item
	 * @param quantidade Quantidade para tentativa de cadastro de item
	 * @param codigo Codigo para tentativa de cadastro de item
	 * @param data Data para tentativa de cadastro de item
	 * */
	public void executarAcaoDeAdicionarProduto(String nome, String valor, String quantidade, String codigo, String data) {
		abrirModalCriacaoDeItem();
		escrever(inputCodigo, codigo);
		escrever(inputNome, nome);
		escrever(inputQuantidade, quantidade);
		escrever(inputValor, valor);
		escrever(inputDataCadastro, data);
		btnSalvar.click();
	}
	
	public void abrirModalCriacaoDeItem() {
		btnAdicionar.click();
	}
	
	public void sairDoModal() {
		btnSair.click();
	}
	
	
    
    
}
