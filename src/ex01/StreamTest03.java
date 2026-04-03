package ex01;
//Java 20번 File. #3.4.collect{}

import java.util.Arrays;
import java.util.List;

public class StreamTest03 {

	public static void main(String[] args) {
//		Integer [] arr = {1,2,3,4,5};
		
		List<Integer> numbers = Arrays.asList(1,2,3,4,5); //add cast 어쩌고
		System.out.println(numbers);	
		int	 sum1 = numbers.stream().reduce(0, Integer::sum);	//pop , stack 해서 계산 후 => 배열이 비게됨 so, reduce 하면 끝남
		System.out.println(sum1);
		//Integer::sum -> 정적(static) 메소드 호출
		
		
		//Integer 클래스의 정적 매소드 sum (int a, int b) : Integer.sum(int a, int b)
		//람다식 :    (a,b) -> a + b
		
		List<Integer> list = Arrays.asList(10,20,30,40,50);
		int sum2 = numbers.stream().reduce(0, Integer::sum);
		
		System.out.println(sum2);
	}

}
