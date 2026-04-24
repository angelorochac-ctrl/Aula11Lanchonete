package Aula11;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextPane;
import javax.swing.ImageIcon;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;

public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 437);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 128, 64));
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTitulo = new JLabel("Faça seu pedido");
		lblTitulo.setBounds(117, 21, 102, 14);
		contentPane.add(lblTitulo);
		
		JLabel lblLanche = new JLabel("Lanche:");
		lblLanche.setBounds(13, 110, 46, 14);
		contentPane.add(lblLanche);
		
		JComboBox cmBoxLanche = new JComboBox();
		cmBoxLanche.setModel(new DefaultComboBoxModel(new String[] {"X burger", "X Salada", "X Bacon"}));
		cmBoxLanche.setBounds(13, 135, 82, 22);
		contentPane.add(cmBoxLanche);
		
		JLabel lblNewLabel = new JLabel("New label");
		lblNewLabel.setIcon(new ImageIcon(Tela.class.getResource("/Aula11/download.jpg")));
		lblNewLabel.setBounds(13, 11, 102, 91);
		contentPane.add(lblNewLabel);
		
		JLabel lblTamanho = new JLabel("Escolha o tamanho");
		lblTamanho.setBounds(13, 178, 134, 14);
		contentPane.add(lblTamanho);
		
		JLabel lblNewLabel_1 = new JLabel("Escolha a bebida:");
		lblNewLabel_1.setBounds(13, 252, 87, 14);
		contentPane.add(lblNewLabel_1);
		
		JRadioButton rdbtnGrande = new JRadioButton("Grande");
		rdbtnGrande.setBounds(13, 208, 109, 23);
		contentPane.add(rdbtnGrande);
		
		JRadioButton rdbtnMedio = new JRadioButton("Médio");
		rdbtnMedio.setBounds(124, 208, 109, 23);
		contentPane.add(rdbtnMedio);
		
		JRadioButton rdbtnPequeno = new JRadioButton("Pequeno");
		rdbtnPequeno.setBounds(235, 208, 109, 23);
		contentPane.add(rdbtnPequeno);
		
		JComboBox cmboxBebida = new JComboBox();
		cmboxBebida.setModel(new DefaultComboBoxModel(new String[] {"Coca-Cola", "Pepsi", "Dolly"}));
		cmboxBebida.setBounds(13, 277, 87, 22);
		contentPane.add(cmboxBebida);
		
		JLabel lblNewLabel_2 = new JLabel("Adicionais");
		lblNewLabel_2.setBounds(13, 310, 65, 14);
		contentPane.add(lblNewLabel_2);
		
		JCheckBox chckbxNewCheckBox = new JCheckBox("Bacon");
		chckbxNewCheckBox.setBounds(13, 331, 97, 23);
		contentPane.add(chckbxNewCheckBox);
		
		JCheckBox chckbxNewCheckBox_1 = new JCheckBox("Cheddar");
		chckbxNewCheckBox_1.setBounds(13, 357, 97, 23);
		contentPane.add(chckbxNewCheckBox_1);
		
		JCheckBox chckbxNewCheckBox_2 = new JCheckBox("Picles");
		chckbxNewCheckBox_2.setBounds(112, 331, 97, 23);
		contentPane.add(chckbxNewCheckBox_2);
		
		JButton btnNewButton = new JButton("Finalizar a ordem");
		btnNewButton.setBounds(311, 364, 113, 23);
		contentPane.add(btnNewButton);

	}
}
