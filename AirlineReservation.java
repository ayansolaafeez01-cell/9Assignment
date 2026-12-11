import java.util.Scanner;
import java.util.Arrays;
public class AirlineReservation{

	public static void main(String[] args){
	Scanner input = new Scanner(System.in);
	
	int [][] seats = new int[5][4];

	System.out.print("Enter row");
	int row = input.nextInt();
	
	System.out.print("Enter seat");
	int seat = input.nextInt();
	
	if(seats[row][seat] == 1){
		System.out.print("seat is taken");
	} else{
		seats[row][seat] = 1;
	}

	System.out.print(Arrays.deepToString(seats));
	
	}


}
