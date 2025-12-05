package h2;

import java.util.Arrays;

public class H2_main {
	public static void main(String[] args) {
		
	}
	
	public static int[] change(int[] a, int[] b, int start, int end) {
		if (end > start && Arrays.compare(a, b) != 0) {
			int[] z = Arrays.copyOfRange(a, 0, a.length);
			return z;
		}
		if (end > start && Arrays.compare(a, b) == 0) {
			Arrays.sort(a);
			int[] y = Arrays.copyOfRange(a, start, end);
			return y;
		}
		
		int[] x = new int[0];
		return x;
	}
	
	
}
