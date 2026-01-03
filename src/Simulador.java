import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.StringTokenizer;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;

public class Simulador extends JFrame implements ActionListener {

	private JLabel labelInstrucoes;
	private JTextArea textoInstrucoes;
	private JButton botaoPlay;
	private JButton botaoReset;
	private JLabel labelAcumulador;
	private JTextField textoAcumulador;

	// Valor que o usuario vai informar
	private int acumulador;

	public Simulador() {

		// configurações da janela
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		setTitle("SIMULADOR DE ASSEMBLY");
		setSize(400, 450);
		setResizable(true);

		// adiciona um painel e sub-painéis para a organização visual
		JPanel painel = new JPanel();
		painel.setLayout(new BoxLayout(painel, BoxLayout.Y_AXIS));

		add(painel);
		
		JPanel subPainel1 = new JPanel();
		JPanel subPainel2 = new JPanel();
		JPanel subPainel3 = new JPanel();
		JPanel subPainel4 = new JPanel();
		
		painel.add(subPainel1);
		painel.add(subPainel2);
		painel.add(subPainel3);
		painel.add(subPainel4);

		// Label e área de texto para as instruções
		labelInstrucoes = new JLabel("COMMANDLINE:");
		subPainel1.add(labelInstrucoes);

		textoInstrucoes = new JTextArea(10, 20);
		textoInstrucoes.setBorder(new LineBorder(Color.black));
		subPainel2.add(textoInstrucoes);

		// Botões play e reset
		botaoPlay = new JButton("RUN");
		subPainel3.add(botaoPlay);
		botaoReset = new JButton("Reset");
		subPainel3.add(botaoReset);

		// Label e campo de texto do acumulador
		labelAcumulador = new JLabel("ACUMULADOR (ACC): ");
		subPainel4.add(labelAcumulador);

		textoAcumulador = new JTextField(11);
		textoAcumulador.setEditable(false);
		subPainel4.add(textoAcumulador);

		// Adiciona os ouvintes de evento aos botões
		botaoPlay.addActionListener(this);
		botaoReset.addActionListener(this);

		// Inicializa todos os campos e o acumulador
		reset();

	}

	/**
	 * Limpa os campos de texto e seta o acumulador como zero
	 */
	private void reset() {
		acumulador = 0;
		textoAcumulador.setText("0");
		textoInstrucoes.setText("");
	}

	@Override
	/**
	 * Executa as ações quando o usuário clica em um botão
	 */
	public void actionPerformed(ActionEvent e) {

		// Caso o botão seja o "play", executa as instruções na área de texto
		if (e.getSource() == botaoPlay) {

			// Primeiro, extrai linha por linha
			StringTokenizer lineSt = new StringTokenizer(textoInstrucoes.getText());
			String line = lineSt.nextToken("\n");

			// Para cada linha extraída, extrai uma instrução e um operandor,
			// até que não haja mais linhas.
			while (true) {

				StringTokenizer instructionSt = new StringTokenizer(line);
				String instrucao = instructionSt.nextToken();
				int operando = Integer.valueOf(instructionSt.nextToken());

				// Identifica e executa a instrução
				if (instrucao.equals("ADD")) {
					acumulador += operando;
				} else if (instrucao.equals("SUB")) {
					acumulador -= operando;
				} else if (instrucao.equals("LOAD")) {
					acumulador = operando;
				}

				textoAcumulador.setText(String.valueOf(acumulador));
				System.out.println("ACC = " + acumulador);

				// caso a linha obtida seja nula, sai do lopp
				try {
					line = lineSt.nextToken("\n");
				} catch (Exception ex) {
					break;
				}
			}

		} else if (e.getSource() == botaoReset) {
			// Caso o botão tenha sido "reset"
			reset();

		}

	}

	/**
	 * Executa o programa
	 * @param args
	 */
	public static void main(String[] args) {
		Simulador sim = new Simulador();

		sim.setVisible(true);
	}

	
}
