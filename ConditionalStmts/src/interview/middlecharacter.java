package interview;

public class middlecharacter {
	public static void main(String []args) {
		String str="Wonder";
		int len=str.length();
		String res="";
		if(len%2==0) {
			res=str.substring(len/2-1,len/2+1);
		}
		else {
			res=str.substring(len/2,len/2+1);
		}
		System.out.println(res);
	}

}
