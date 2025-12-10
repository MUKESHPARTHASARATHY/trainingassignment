package basicprogram;
import java.util.List;
import java.util.Arrays;

public class reducedemo {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(3,5,6,4,8,9);
        int sum = list.stream().reduce(0, (n1, n2) -> n1 + n2);
        System.out.println(sum);
		
	}
}
