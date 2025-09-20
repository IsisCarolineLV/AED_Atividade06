/* ***************************************************************
 * Classe InterfaceVisual
 * Funcao: mostrar as coisas na tela de forma organizada e bonitinha
 * *************************************************************** */
package visao;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controle.Sistema;
import modelo.Paciente;

public class InterfaceVisual {
	private JLabel labelSenha;	//mostra a senha que esta sendo chamada
	private Sistema sistema;	//possui todas as funcoes do programa
	private JLabel labelAcao;	//se esta chamando senha ou se nao tem ngm
	private JLabel labelNome;
	private JLabel tamVerde, tamAmarelo, tamVermelho;
	private JButton botaoCadastrar, botaoGerarRelatorio, botaoChamarProximo;	//botoes
	private JPanel painelPrincipal = new JPanel(), painelGeral;
    private CardLayout cardLayout = new CardLayout();	//elemento para podermos trocar a tela
    private JFrame frame = new JFrame("Pronto-Socorro");
	
    /* **************************************************************************
	 * Construtor
	 */
	public InterfaceVisual() {
		
		labelAcao = textoTitulo(0,0,"Nenhum paciente na fila", 30);
		labelSenha = new JLabel("10");
		labelNome = new JLabel();
		sistema= new Sistema();
		botaoCadastrar = new JButton("Cadastrar novo paciente");
		botaoGerarRelatorio = new JButton("Gerar Relatorio");
		botaoChamarProximo = new JButton("Chamar proximo");
		frame.setSize(500, 400); // Largura x Altura
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
	}//fim do construtor ********************************************************
	
	/* **************************************************************************
	 * Metodo: criarTela
	 * Funcao: define as dimensoes, textos e listeners de todos os elementos da 
	 * tela adiciona-os ao panelGeral, coloca o panelGeral no frame e exibe o 
	 * frame na tela
	 */
	public void criarTela() {
		
		//PAINEL GERAL -------------------------------------------------------
		painelGeral = new JPanel();	//painel onde estarao aparecendo os elementos
		painelGeral.setBackground(new Color(128, 157, 180)); // Azul 
		painelPrincipal.setLayout(cardLayout);
	    painelGeral.setLayout(null);
	    painelPrincipal.add(painelGeral, "telaPrincipal");
	    
	    cardLayout.show(painelPrincipal, "telaPrincipal");
	    frame.setLocationRelativeTo(null); // Centraliza a janela na tela
		//-----------------------------------------------------------------------
		
		//LABEL ACAO ------------------------------------------------------------
	    labelAcao.setBounds(105, 0, 300, 80); // x, y, largura, altura
		labelAcao.setFont(new Font("Arial", Font.BOLD, 25)); // Tipo, estilo, tamanho
		painelGeral.add(labelAcao);
		//-----------------------------------------------------------------------
		
		//LABEL SENHA -----------------------------------------------------------
		labelSenha.setFont(new Font("Arial", Font.BOLD, 50)); // Tipo, estilo, tamanho
		labelSenha.setVisible(false);
		painelGeral.add(labelSenha);
		//-----------------------------------------------------------------------
		
		//LABEL NOME -----------------------------------------------------------
		labelNome.setBounds(100, 50, 200, 150); // x, y, largura, altura
		labelNome.setFont(new Font("Arial", Font.PLAIN, 20)); // Tipo, estilo, tamanho
		painelGeral.add(labelNome);
		//-----------------------------------------------------------------------
		
		//BOTAO CHAMAR O PROXIMO ------------------------------------------------
		botaoChamarProximo.setBounds(135, 220, 220, 50);
		botaoChamarProximo.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        getProximoPaciente();
		    }
		});
		painelGeral.add(botaoChamarProximo);
		//-----------------------------------------------------------------------
		
		//BOTAO CADASTRAR PACIENTE ----------------------------------------------
		botaoCadastrar.setBounds(20, 290, 180, 50);
		botaoCadastrar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        cadastrarPaciente();
		    }
		});
		painelGeral.add(botaoCadastrar);
		//-----------------------------------------------------------------------
		
		//BOTAO GERAR RELATORIO -------------------------------------------------
		botaoGerarRelatorio.setBounds(285, 290, 180, 50);
		botaoGerarRelatorio.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        gerarRelatorio();
		    }
		});
		painelGeral.add(botaoGerarRelatorio);
		//-----------------------------------------------------------------------
		
		//LABELS TAMANHO DAS FILAS ----------------------------------------------
		JLabel labelLeve = textoNormal(64, 160, "LEVE");
		tamVerde = textoNormal(79, 175,sistema.tamanhoDaFilaVerde()+"");
		labelLeve.setForeground(defineCor("verde"));
		tamVerde.setForeground(defineCor("verde"));
		painelGeral.add(labelLeve);
		painelGeral.add(tamVerde);
		JLabel labelModerado = textoNormal(200, 160, "MODERADO");
		tamAmarelo = textoNormal(240, 175,sistema.tamanhoDaFilaAmarela()+"");
		labelModerado.setForeground(defineCor("amarelo"));
		tamAmarelo.setForeground(defineCor("amarelo"));
		painelGeral.add(labelModerado);
		painelGeral.add(tamAmarelo);
		JLabel labelGrave = textoNormal(370, 160, "GRAVE");
		tamVermelho = textoNormal(395, 175,sistema.tamanhoDaFilaVermelha()+"");
		labelGrave.setForeground(defineCor("vermelha"));
		tamVermelho.setForeground(defineCor("vermelha"));
		painelGeral.add(labelGrave);
		painelGeral.add(tamVermelho);
		//-----------------------------------------------------------------------
		
		
		frame.add(painelPrincipal);
	    frame.setVisible(true);
		
	}	// fim do criar Tela ****************************************************
	
	/* **************************************************************************
	 * Metodo: voltarPainelGeral
	 * Funcao: mostra novamente o paneGeral
	 */
	public void voltarPainelGeral() {
		painelPrincipal.add(painelGeral, "telaPrincipal");
		cardLayout.show(painelPrincipal, "telaPrincipal");	//mostra tela principal
	}	//fim do voltarPaineGeral ***********************************************
	
	/* **************************************************************************
	 * Metodo: getProximoPaciente
	 * Funcao: chama o proximo paciente da lista seguindo a prioridade estabelecida 
	 * na classe sistema. Exibe o numero da senha no labelSenha na cor referente ao 
	 * estado
	 */
	public void getProximoPaciente() {
		try {
			Paciente proximo = sistema.getProximo();
			if(proximo!=null) {
				labelAcao.setBounds(135, 0, 250, 80); // x, y, largura, altura
				labelAcao.setText("Chamando senha:");
				labelSenha.setText(proximo.getSenha()+"");
				labelSenha.setForeground(defineCor(proximo.getEstado())); 
				labelNome.setText(proximo.getNome());
				labelNome.setForeground(defineCor(proximo.getEstado()));
				alinharLabel(labelNome, 100);
				alinharLabel(labelSenha, 50);
				atualizarEstadosDasFilas();
				labelSenha.setVisible(true);
				labelNome.setVisible(true);
			}else {
				labelAcao.setBounds(105, 0, 300, 80); // x, y, largura, altura
				labelAcao.setText("Nenhum paciente na fila");
				labelSenha.setVisible(false);
				labelNome.setVisible(false);
			}	//fim do if-else
		} catch (Exception e) {
			// TODO Auto-generated catch block
			frameErro(e);
		}
	}// fim do getProximoPaciente *************************************************
	
	/* **************************************************************************
	 * Metodo: alinharLabel
	 * Funcao: calcula o tamanho do texto e reposiciona ele no painel de forma que 
	 * fique centralizado
	 */
	public void alinharLabel(JLabel label, int posicaoY) {
		// Centraliza horizontalmente
		int posicaoX = (painelGeral.getWidth() - label.getFontMetrics(label.getFont()).stringWidth(label.getText())) / 2;
		label.setBounds(posicaoX, posicaoY, label.getFontMetrics(label.getFont()).stringWidth(label.getText()), 80); // x, y, largura, altura
	}	//fim do alinharLabel *****************************************************
	
	/* ****************************************************************************
	 * Metodo: defineCor
	 * Funcao: conforme o estado do paciente enviado como parametro retorna a cor 
	 * referente.
	 */
	public Color defineCor(String estado) {
		if(estado.equals("verde")) {
			return new Color(129,248,23);
		}else if(estado.equals("amarelo")) {
			return Color.YELLOW;
		}else {
			return Color.RED;
		}
	}//fim do defineCor ***********************************************************
	
	/* **************************************************************************
	 * Metodo: cadastrarPaciente
	 * Funcao: cria um novo Panel onde contem um campo para preencher o nome do 
	 * paciente e uma comboBox para selecionar o estado. Quando o botao cadastrar 
	 * eh selecionado o novo paciente eh adicionado ao sistema e o programa retorna 
	 * para a tela principal
	 */
	public void cadastrarPaciente() {
		//PAINEL DE CADASTRO ----------------------------------------------------
		JPanel painelCadastro = new JPanel();
		painelCadastro.setLayout(null);
		painelCadastro.setBackground(new Color(128, 157, 180)); // Azul 
		//-----------------------------------------------------------------------

		//TITULO ----------------------------------------------------------------
		painelCadastro.add(textoTitulo(150, 30, "Cadastro de paciente", 20));
		//-----------------------------------------------------------------------
		
		//TEXTFIELD NOME --------------------------------------------------------
		painelCadastro.add(textoNormal(30, 90, "Nome:"));
		JTextField textFieldNome = new JTextField();
		textFieldNome.setBounds(30, 120, 300, 20);
		painelCadastro.add(textFieldNome);
		//-----------------------------------------------------------------------
		
		//COMBOBOX DOS ESTADOS --------------------------------------------------
		painelCadastro.add(textoNormal(30, 170, "Estado:"));
		String[] opcoes = {"verde", "amarelo", "vermelho"};
		JComboBox<String> comboBoxEstado = new JComboBox<>(opcoes);
		comboBoxEstado.setBounds(30, 200, 200, 30); // x, y, largura, altura
		painelCadastro.add(comboBoxEstado);
		//-----------------------------------------------------------------------
		
		//BOTAO Cadastrar -------------------------------------------------------
		JButton botaoConfirmar = new JButton("Cadastrar");
		botaoConfirmar.setBounds(150, 270, 180, 50);
		botaoConfirmar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		    	try {
		    		if(!textFieldNome.getText().equals("")) {
		    			String nome = textFieldNome.getText();
			    		String estado =  (String) comboBoxEstado.getSelectedItem();
		    			sistema.adicionarPaciente(nome, estado);
						atualizarEstadosDasFilas();
						voltarPainelGeral();
		    		}
				} catch (Exception e1) {
					frameErro(e1);
				}
		    }
		});
		painelCadastro.add(botaoConfirmar);
		//-----------------------------------------------------------------------
		
		painelPrincipal.add(painelCadastro, "telaCadastro");
		cardLayout.show(painelPrincipal, "telaCadastro");	//mostra a tela de cadastro
		
	}	//fim do cadastrarPaciente
	
	/* **************************************************************************
	 * Metodo: textoNormal
	 * Funcao: retorna um label generico com a fonte branca e tamanho 14
	 */
	public JLabel textoNormal(int x, int y, String texto) {
		JLabel label = new JLabel(texto);
		label.setBounds(x, y, 400, 40); // x, y, largura, altura
		label.setFont(new Font("Arial", Font.BOLD, 14)); // Tipo, estilo, tamanho
		label.setForeground(new Color(223,239,252));	//branco fosco
		return label;
	}	//fim do textoNormal ****************************************************
	
	/* **************************************************************************
	 * Metodo: textoTitulo
	 * Funcao: retorna um label generico mas vc pode definir o tamanho da fonte
	 */
	public JLabel textoTitulo(int x, int y, String texto, int tam) {
		JLabel label = new JLabel(texto);
		label.setBounds(x, y, 300, 50); // x, y, largura, altura
		label.setFont(new Font("Arial", Font.BOLD, tam)); // Tipo, estilo, tamanho
		label.setForeground(new Color(223,239,252));	//branco fosco
		return label;
	}	//fim do textoTitulo ****************************************************
	
	/* **************************************************************************
	 * Metodo: atualizarEstadosDasFilas
	 * Funcao: mudar o texto dos tamanhos de cada fila
	 */
	public void atualizarEstadosDasFilas() {
		tamVerde.setText(sistema.tamanhoDaFilaVerde()+"");
		tamAmarelo.setText(sistema.tamanhoDaFilaAmarela()+"");
		tamVermelho.setText(sistema.tamanhoDaFilaVermelha()+"");
	}	//fim do atualizarEstadosDasFilas ***************************************
	
	/* **************************************************************************
	 * Metodo: gerarRelatorio
	 * Funcao: cria um novo Panel que contem 4 labels dizendo quantos pacientes 
	 * de cada tipo foram atendidos (verde, amarelo, vermelho e total), um botao 
	 * para listar os pacientes atendidos e um scroll pane para exibi-los. Uma 
	 * vez nessa tela o programa deve ser fechado (pois nao faz sentido vc gerar 
	 * o relatorio do dia e seguir chamando pacientes).
	 */
	public void gerarRelatorio() {
		//PAINEL DE RELATORIO ---------------------------------------------------
		JPanel painelRelatorio = new JPanel();
		painelRelatorio.setLayout(null);
		painelRelatorio.setBackground(new Color(128, 157, 180)); // Azul 
		//-----------------------------------------------------------------------
		
		//TITULO ----------------------------------------------------------------
		painelRelatorio.add(textoTitulo(120, 20, "Relatorio do Dia", 30));
		//-----------------------------------------------------------------------
		
		//TOTAL -----------------------------------------------------------------
		painelRelatorio.add(textoNormal(50, 70, "TOTAL: "+(sistema.getPacientesAtendidos().tamanho())));
		//-----------------------------------------------------------------------
		
		//MOSTRAR QUANTOS PACIENTES DE CADA ESTADO-------------------------------
		JLabel relatorioVerde = textoNormal(50, 100, "CLASSE VERDE: "+sistema.getRelatorioVerde());
		relatorioVerde.setForeground(defineCor("verde"));
		painelRelatorio.add(relatorioVerde);
		
		JLabel relatorioAmarelo = textoNormal(50, 130, "CLASSE AMARELA: "+sistema.getRelatorioAmarelo());
		relatorioAmarelo.setForeground(defineCor("amarelo"));
		painelRelatorio.add(relatorioAmarelo);
		
		JLabel relatorioVermelho = textoNormal(50, 160, "CLASSE VERMELHA: "+sistema.getRelatorioVermelho());
		relatorioVermelho.setForeground(defineCor("vermelho"));
		painelRelatorio.add(relatorioVermelho);
		//-----------------------------------------------------------------------
		
		//SCROLLPANE COM OS PACIENTES ATENDIDOS ---------------------------------
		JPanel conteudo = new JPanel();
		conteudo.setLayout(new BoxLayout(conteudo, BoxLayout.Y_AXIS));	//panel que ficara dentro do scroll
		conteudo.setBackground(new Color(223,239,252)); // Azul 
		try {
			Paciente temp =null;
			do {
				temp =sistema.getPacientesAtendidos().desinfileirar();
				JLabel labelI = new JLabel("  "+(temp.getSenha())+"- "+temp.getNome()+" ---------------- classe "+temp.getEstado());
				conteudo.add(labelI);
			} while(temp!=null);	//cria um label para cada paciente atendido e os insere no painel conteudo
		} catch (Exception e) {
			frameErro(e);
		}
		JScrollPane scrollPane = new JScrollPane(conteudo);;
		scrollPane.setBounds(40, 200, 400, 150); // posição e tamanho
		scrollPane.setVisible(false);	//esconde o scrollPane
		painelRelatorio.add(scrollPane);
		//-----------------------------------------------------------------------
       
		//BOTAO MOSTRAR ---------------------------------------------------------
		JButton botaoMostrar = new JButton("Listar pacientes");
		botaoMostrar.setBounds(150, 220, 180, 50);
		botaoMostrar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
					scrollPane.setVisible(true);	//mostrar o scroll pane
					botaoMostrar.setVisible(false);	//esconder o botao
		    }
		});
		botaoMostrar.setVisible(true);	//mostrar botao
		painelRelatorio.add(botaoMostrar);	
		//-----------------------------------------------------------------------
		
		painelPrincipal.add(painelRelatorio, "telaRelatorio");
		cardLayout.show(painelPrincipal, "telaRelatorio");	//mostra Painel
		
	}	//fim do gerarRelatorio 
	
	/* ****************************************************************************
	 * Metodo: frameErro
	 * Funcao: caso haja algum erro cria um painel para exibir esse erro
	 */
	public void frameErro(Exception e) {
		JPanel painelErro = new JPanel();
		painelErro.setLayout(null);
		JLabel label = new JLabel("ERRO: \n"+e);
		label.setBounds(0, 0, 500, 400); // x, y, largura, altura
		label.setFont(new Font("Arial", Font.BOLD, 20)); // Tipo, estilo, tamanho
		label.setForeground(Color.ORANGE); 
		painelErro.add(label);
		painelPrincipal.add(painelErro, "telaErro");
		cardLayout.show(painelPrincipal, "telaErro");
	}//fim do frameErro ************************************************************
	
}//fim da classe InterfaceVisual
