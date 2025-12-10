package basicprogram;
import java.util.Arrays;
import java.util.List;


public class streamsdemo {
	public static void main(String[] args) {
		List<String> list=Arrays.asList("ab","bc","cd","ds");
		list.stream().filter(x->x.charAt(0)=='a').forEach(x->System.out.print(x  +" "));
	}
	

}
