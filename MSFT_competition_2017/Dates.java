import java.util.*;

public class Dates{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		while(in.hasNext()){
			String raw = in.next();
			String inputFormat = in.next();
			String outputFormat = in.next();
			//System.out.println(raw + " " + inputFormat + " " + outputFormat);
			String to_output = "";
			String month = "";
			String day = "";
			String year = "";
			if(outputFormat.indexOf("mm") != -1)
				month = raw.substring(inputFormat.indexOf("mm"), inputFormat.indexOf("mm")+2);
			if(outputFormat.indexOf("dd") != -1)
				day = raw.substring(inputFormat.indexOf("dd"), inputFormat.indexOf("dd")+2);
			if(outputFormat.indexOf("yyyy") != -1)
				year = raw.substring(inputFormat.indexOf("yyyy"), inputFormat.indexOf("yyyy")+4);
			String divider = "";
			if(outputFormat.indexOf("mm") != -1 && outputFormat.indexOf("mm")+2 < 9){
				divider = outputFormat.substring(outputFormat.indexOf("mm")+2, outputFormat.indexOf("mm")+3);
			}
			if(outputFormat.indexOf("dd") != -1 && outputFormat.indexOf("dd")+2 < 9){
				divider = outputFormat.substring(outputFormat.indexOf("dd")+2, outputFormat.indexOf("dd")+3);
			}
			if(outputFormat.indexOf("yyyy") != -1 && outputFormat.indexOf("yyyy")+4 < 9){
				divider = outputFormat.substring(outputFormat.indexOf("yyyy")+4,outputFormat.indexOf("yyyy")+5);
			}
			//System.out.println(divider);
			int curr_index = 0;
			while(curr_index < 9){
				//System.out.println(curr_index);
				if(outputFormat.charAt(curr_index) == 'm'){
					to_output += month;
					curr_index += 2;
					if(curr_index < 9){
						to_output += divider;
						++curr_index;
					}
				} else if(outputFormat.charAt(curr_index) == 'd'){
					to_output += day;
					curr_index += 2;
					if(curr_index < 9){
						to_output += divider;
						++curr_index;
					}
				} else if(outputFormat.charAt(curr_index) == 'y'){
					to_output += year;
					curr_index += 4;
					if(curr_index < 9){
						to_output += divider;
						++curr_index;
					}
				}
			}
			System.out.println(to_output);
		}
		
	}
}