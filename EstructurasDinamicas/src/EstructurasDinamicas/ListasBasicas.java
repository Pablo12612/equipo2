package EstructurasDinamicas;

import javax.swing.*;
import java.awt.*;
import java.awt.Event;
import java.util.ArrayList;

public class ListasBasicas extends JFrame {
	private ArrayList<String> lista;
	private JTextField txtValor;
	private JTextArea txtSalida;
	
	public ListasBasicas () {
		setTitle("Ejemplo de Listas Dinámicas");
		setSize(700,500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(new BorderLayout(10,10));
		
		lista = new ArrayList<>();
		
		JPanel panelSuperior = new JPanel();
		panelSuperior.setLayout(new FlowLayout());
		
		JLabel lblElemento = new JLabel("Elemento: ");
		txtValor = new JTextField(10);
		JButton btnAgregar = new JButton("Agregar");
		JButton btnEliminar = new JButton("Eliminar");
		JButton btnMostrar = new JButton("Mostrar");
		JButton btnLimpiar = new JButton("Limpiar");
		
		panelSuperior.add(lblElemento);
		panelSuperior.add(txtValor);
		panelSuperior.add(btnAgregar);
		panelSuperior.add(btnEliminar);
		panelSuperior.add(btnMostrar);
		panelSuperior.add(btnLimpiar);
		
		add(panelSuperior,BorderLayout.NORTH);
		
		txtSalida = new JTextArea();
		txtSalida.setEditable(false);
		add(new JScrollPane(txtSalida), BorderLayout.CENTER);
		
		btnAgregar.addActionListener(e -> agregarElemento());
		btnEliminar.addActionListener(e -> eliminarElemento());
		btnMostrar.addActionListener(e -> mostrarLista());
		btnLimpiar.addActionListener(e -> limpiarLista());


		
	}
	private void agregarElemento() {
		String elemento = txtValor.getText().trim();
		if(!elemento.isEmpty()) {
			lista.add(elemento);
			txtSalida.append("Agregado: " + elemento + "\n");
			txtValor.setText("");
		}else {
			JOptionPane.showMessageDialog(this, "Ingrese un Elemento", "Aviso", JOptionPane.WARNING_MESSAGE);
		}		
	
		
	}
	private void eliminarElemento() {
		String elemento = txtValor.getText().trim();
		if(lista.remove(elemento)) {
			txtSalida.append("Eliminado: " + elemento + "\n");
		}else {
			JOptionPane.showMessageDialog(this, "Elemento no Encontrado", "Error", JOptionPane.ERROR_MESSAGE);

		}
		txtValor.setText("");

		
	}
	private void mostrarLista() {
		txtSalida.append("\n Lista Actual: \n");
		for (String item : lista) {
			txtSalida.append("- " + item + "\n");
		}
		txtSalida.append("\n");
		

		
	}
	
	private void limpiarLista() {
		
		txtSalida.setText("");
		lista.clear();
		
	}
	

	public static void main(String[] args) {
		SwingUtilities.invokeLater(()-> new ListasBasicas().setVisible(true));
		
		
		

	}

}
