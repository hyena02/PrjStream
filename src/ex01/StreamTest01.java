package ex01;
// Java 20번 File. #1.Collection 으로부터 생성
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class StreamTest01 {

	public static void main(String[] args) {
/*
 * 람다식 -> 
 * 
 */
		List<String> list = Arrays.asList("apple", "banana", "cherry");
		Optional<String> result = list.stream().filter(s -> s.startsWith("a")).findFirst();
		if(result.isPresent())
			System.out.println(result.get());

	}

}
