package hibernateconnection2;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class File {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    List<BillGenerator>li=Arrays.asList(
    		new BillGenerator ("Paractamol",50.0,500),
    		new BillGenerator ("Cold and Flu",70.0,400),
    		new BillGenerator ("Crocin",20.0,100),
    		new BillGenerator ("Bendrial",40.0,800)
    		);
    try {
    	FileWriter fw=new FileWriter("Bill.txt");
    	BufferedWriter bw = new BufferedWriter(fw);
    	 bw.write("Medicine Bill "+LocalDate.now());
    	  bw.newLine();
    	  bw.write("==================");
    	  bw.newLine();
    	  double total=0;
    	  for(BillGenerator i:li) {
    		  double amt=i.getPrice()*i.getQunatity();
    		  total=total+amt;
    		  bw.write(i.getName()+"|"+i.getPrice()+" * "+i.getQunatity()+" ="+amt);
    		  bw.newLine();
    	  }
    	  
    	 bw.write("==================");
    	 bw.newLine();
    	 bw.write("Total amount"+total);
    	 bw.newLine();
    	 bw.write("==========================");
    	 bw.close();
    } catch (IOException e) {
    	// TODO Auto-generated catch block
    	e.printStackTrace();
    }
       
	}

}
