import javax.swing.*;
import java.awt.*;
import java.awt.event.*;//allhlepidra me grafix


public class CurrencyCorverter extends JFrame{ //////JFrame inherites 
                 /*
                  * δηλωση μεταβλητων γραφικων 
                  * α πλασια κειμενοθ -JTextField
                  * β κοθμπια -JButton
                  * γ ετικετεσ - JLabel 
                  */
	
	      
	
	      private JTextField euroField;
	      private JTextField drachField;
	      private JButton eurotodrachmabutton;
	      private JButton drachmatoeurobutton;
	      private JLabel result;
	      
	      
	      
	      //constructor
	      public CurrencyCorverter() {
	    	  //dhmeiourgeia parauhrvn JPanel parathiro
	    	  JPanel mainPanel =new JPanel(new GridLayout(4,2));
	    	  
	    	  //dhmeiourgia etiketvn kai plasivn keimeniy
	    	  JLabel euroLabel =new JLabel ("give me a euro amount");
	    	  euroField = new JTextField();
	    	  JLabel drachLabel = new JLabel("give me a drachma amount");
	    	  drachField = new JTextField();
	    	  
	    	  
	    	  
	    	  
	    	 //dhmeiourgeia koumpivn
	    	  eurotodrachmabutton =new JButton("euro to drachma");
	    	  drachmatoeurobutton = new JButton("drachma to euro");
	    	  
	    	 //dimiourgia etoiketaw gia emfanish toy apotelesmatow 
	    	  
	    	  result = new JLabel();
	    	 
	    //prosuhkh ollon ton koumpion mazi
	    	mainPanel.add(euroLabel);  
	    	mainPanel.add(euroField); 
	    	mainPanel.add(drachLabel); 
	    	mainPanel.add(drachField); 
	    	mainPanel.add(eurotodrachmabutton); 
	    	mainPanel.add(drachmatoeurobutton); 
	    	mainPanel.add(result); 
	    	
	    //diamorfosh kentrikou parathirou
	    	setTitle("Currenty Converter by fio");
	    	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	    	setContentPane(mainPanel);
	    	pack();
	    	setVisible(true);
	    	
	    //prosuhkh action listener allilepirdasis sto koumpj euro to drachma button	
	    	try{eurotodrachmabutton.addActionListener(new ActionListener() {
	    		public void actionPerformed(ActionEvent e) {
	    			converttodrachma();
	    		}
	    	});
	    	}catch(Exception e) {
	    		drachmatoeurobutton.addActionListener(new ActionListener() {
		    		public void actionPerformed(ActionEvent e) {
		    			texterror();
		    		}
		    	});
	    	}
	    	
/////////////////////////////////////////////////////////////////////////	    	
	    	try{drachmatoeurobutton.addActionListener(new ActionListener() {
	    		public void actionPerformed(ActionEvent e) {
	    			converttoeuro();
	    		}
	    	});
	    	}catch(Exception e) {
	    		drachmatoeurobutton.addActionListener(new ActionListener() {
		    		public void actionPerformed(ActionEvent e) {
		    			texterror();
		    		}
		    	});
	    	}
//////////////////////////////////////////////////////////////////////////	    	
	    	
	    	
	      }
	//euro to drachma
	private void converttodrachma() {
		double euroamount = Double.parseDouble(euroField.getText());
		double drachmaamount = euroamount *340.75;
		result.setText(String.format("%.2f euro is  %.2f drachma",
				euroamount,drachmaamount));
	}
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
	 private void converttoeuro() {
	      double drachmaamount = Double.parseDouble(drachField.getText());
	      double euroamount= drachmaamount/340.75;
	      result.setText(String.format("%.2f drachma is %.2f euro ",
	    		  drachmaamount,euroamount));
	 }
	
	private void texterror() {
		System.out.println("you have to give me a amount to change");
	}
	 
	 
	
///////////////////////////////////////////////////////////////////////////////////////////////////////////////////	
	public static void main(String[] args) {
		
		SwingUtilities.invokeLater(new Runnable() {
			public void run () {
				new CurrencyCorverter();
			}
		});
		
		
		
	}

}



