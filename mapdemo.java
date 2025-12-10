package basicprogram;
import java.util.List;
import java.util.Arrays;

public class mapdemo {
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(3,4,5,6,9,10);
		list.stream().map(num->num*num).forEach(num->System.out.print(num+ " "));
	}

}
