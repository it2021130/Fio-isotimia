import java.io.*; //gia diasindesi users.txt

public class UserManager {
  private static final String FILE_NAME = "users.txt";
  
//methodos tautopoihsh xrhsth
  public static boolean validateuser(String username ,String password){
	  try(BufferedReader reader = new BufferedReader
			  (new FileReader(FILE_NAME))){
		  String line;
		  while((line = reader.readLine()) != null) {
			  String[] parts = line.split(",");
			  if(parts.length == 2 && parts[0].equals(username) 
				  && parts[1].equals(password)){
					return true;  
				  }
		  }
	  }catch(IOException e) {
		  e.printStackTrace();
	  }
	  return false;
  }
	
}
