import javax.swing.*;
import java.awt.*;
import java.awt.event.*;



public class LOginRegisterApp {
  public static void main(String[] args) {
	  SwingUtilities.invokeLater(()->new LoginFrame());
	  
	  
  }
}


class LoginFrame extends JFrame{
	
	private JTextField usernameField;
	private JTextField passwordField;
	
	public LoginFrame() {
		setTitle("Userlogin/register");
		setSize(350,200);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		JPanel userPanel = new JPanel(new GridLayout(4,2));
		
		userPanel.add (new JLabel("username:"));
		usernameField = new JTextField();
		userPanel.add(usernameField);
		
		userPanel.add(new JLabel("password"));
		passwordField = new JTextField();
		userPanel.add(passwordField);
		
		JButton loginButton = new JButton("Login");
		JButton registerButton = new JButton("Register");
		
		userPanel.add(loginButton);
		userPanel.add(registerButton);
		
		
		loginButton.addActionListener(e->handleLogin());
		registerButton.addActionListener(e->handleRegister);
		
		add(userPanel);
		setVisible(true);
		
	}
	//methodos pou diaxeirizete thn eisodo eidh eggegkramenvn xrhstvn 
	private void handleLogin() {
		String username = usernameField.getText();
		String password = new String(passwordField.getPassword());
		
		if(UserManager.validateuser(username, password)) {
			// na emfanish hmnyma epithxous sundeshw
		   //na treksi to programa thw isotimias 
		
		}else {
		 //na emfanizei mynhhma apetixe
		}
	}
	
	private void handleRegister() {
		
	}
	
	
	
}








