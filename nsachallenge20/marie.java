import java.io.*;
public class disassemble {
	public static void main(String args[]) throws FileNotFoundException{
		//System.setIn(new FileInputStream("C:\\Users\\shawn\\Desktop\\input.txt"));
		Scanner kb=new Scanner(System.in);
		
		String a[]={"JnS","Load","Store","Add","Subt","Input","Output","Halt","Skipcond","Jump", "Clear","AddI","JumpI","LoadI","StoreI","ERROR"};
		int ind=0;
		boolean done=false;
		int total=0;
		int[] mem=new int[4096];
		String[] strmem=new String[4096];
		while(kb.hasNext()){
			strmem[total]=kb.nextLine();
			mem[total]=Integer.parseInt(strmem[total], 16);
			total++;
		}	
		boolean inst[];
		
		for(int i=0;i<total;i++){
			int op=mem[i]/4096;
			
			if(!done){
				System.out.printf("%03x: "+a[op]+(op!=10&&op!=5&&op!=6&&op!=7?(" "+strmem[i].substring(1,4)+"\n"):"\n"),ind);
				if(op==7){
					System.out.println("Next: []");
					if(i!=total-1) System.out.println();
				}
				if(op==8){
					System.out.printf("Next: [%03x, %03x]\n",i+1,i+2);
					if(i!=total-1) System.out.println();
				}
				if(op==0){
					System.out.printf("Next: [%03x]\n",i+1);
					if(i!=total-1) System.out.println();
				}
				if(op==9){
					System.out.printf("Next: [%03x]\n",Integer.parseInt(strmem[i].substring(1,4)));
					if(i!=total-1) System.out.println();
				}
				if(op==12){
					System.out.printf("Next: [%03x]\n",Integer.parseInt(strmem[Integer.parseInt(strmem[i].substring(1,4))].substring(1,4)));
					if(i!=total-1) System.out.println();
				}
				
				
				
				
			}
			else{
				System.out.printf("%03x: HEX "+strmem[i]+"\n",ind);
			}
			if(op==7) done=true;
			
			
			ind++;
		}
	}
}