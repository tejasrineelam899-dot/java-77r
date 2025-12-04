package interview;

public class Sumofdigits {
	public static void main(String[]args) {
		int num=75547;
		int temp=num;
		int last=temp%10;
		temp=temp/10;
		int mid=0;
		int first=0;
		while(temp>9) {
			mid+=temp%10;
			temp=temp/10;	
		}
		first=temp;
		if(first+last==mid) {
			System.out.println("Equal");
		}
		else {
			System.out.println("Not Equal");
		}
	}

}
