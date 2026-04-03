package ex01;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class Person {
	private String name;
	private int age;
	
//constructor	
	public Person(String name, int age) {
		this.name = name;
		this.age = age;
		
		
	}//constructor
	
//getter,setter
	public String getName() {return name;}
	public int getAge() {return age;}
	public void setName(String name) {this.name = name;}
	public void setAge(int age) {this.age = age;}
//toString
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	
}//class
public class StreamTest04 {
	public static void main(String[] args) {
		
		//int[]
		//	-> IntStream : Arrays.stream(arr) int type 의 Stream
		//	-> Stream<Integer> :   .boxed()	  int     -> Integer
		// 	-> List<Integer>   : 	.toList()
		
// (1)	int[] 배열
		int [] arr = {1,2,3,4,5};

// (2)	int[] -> List<Integer>
		List<Integer> list = Arrays.stream(arr)
				.boxed()
				.toList();
		
		System.out.println("원본 List : " + list);
		
// (3)	전체 합계				// :: 이중콜론 람다식 파라미터로 사용됨
		//mapToInt : Stream 안에 있는 내용을 하나씩 꺼내서 변경하는 작업이다. -> 람다식으로 써도 된다
		//Intefer :: intValue  : int <- Integer
		//Intefer.valueOf(int) : int -> Integer
		int sum = list.stream()
				.mapToInt(Integer::intValue)		//js -> map(배열방에 대해서 각각 값 바꿀 때) , filter(홀수), foreach
				.sum();	
		Integer.valueOf(30);
		System.out.println("합계 sum : " + sum);
		
// (4) filter : 짝수만 추출
		List<Integer> evenList = list.stream()
				.filter( n -> n % 2 == 0)
				.toList();
		System.out.println("짝수 목록" + evenList);
		
		
// (5) map : 모든 데이터를 10배로 전환
		List<Integer> mappedList = list.stream()
				.map( n -> n * 10 )
				.toList(); 							// stream list -> arraylist 변환
		System.out.println(" 10배 " + mappedList);
		
		
// (6) filter + map + sum
		int result = list.stream()
				.filter( n ->   n >= 3 )
				.map( n -> n * n )
				.mapToInt(Integer::intValue)	//sum() 하려고 Integer -> int 로 변환	// sum 은 int 만 sum 할 수 있기 때문에
				.sum();			// 결과는 int
		System.out.println(result);
		
		
/* (6-2) double ver.
 
 		
		double result2 = list.stream()
				.filter( n-> n>= 3)
				.map( n-> n * n )
				.mapToDouble(Integer::doubleValue)  
				.average()
				.orElse(0.0);	
							//Optional<Double> : 결과가 null 될 수 없다
							// 만약 null 이면 .orElse(0.0) 추가해서 0.0 으로 만들어 주어야한다
							// .sum();  결과는 int
							System.out.println("최종결과 : " + result2); 
					 		 
 		
*/
		
// (7) forEach
//		Stream<String> stream = Stream.of("apple","banana","cherry","durian");
		String [] fruits = {"apple","banana","cherry","durian"};
		List<String> fruitList = Arrays.asList(fruits);
		
		fruitList.stream()
			.distinct() // 중복제거
			.sorted()   // 정렬하기(해서)			
			.limit(3)	// 작업대상 갯수 n 개만 작업하기 (제한)
			.forEach( fruit -> System.out.println(fruit.toUpperCase()));
			
//(8)

		List<Person> people = Arrays.asList(
				new Person("John", 25),
				new Person("Jane", 30),
				new Person("Bob", 25),
				new Person("Alice", 30));
		
		
		Map<Integer, List<Person>> result2
			= people.stream()
					.collect(Collectors.groupingBy(Person::getAge) );
		System.out.println(result2);
			
				
		
	}//main
}//class
