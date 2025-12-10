package basicprogram;
import java.util.List;
import java.util.Arrays;

public class sorted {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(3,5,6,4,8,9);
        list.stream().sorted().
        forEach(System.out::println);
		
	}
}
