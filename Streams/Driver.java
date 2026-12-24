import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Driver {
	public static void main(String[] args) {
		List<Student> students = new ArrayList<Student>();

		students.add(new Student(1, "JJ. Jognson", 38));
		students.add(new Student(2, "P. Tibbs", 48));
		students.add(new Student(3, "W. Major", 28));
		students.add(new Student(4, "P. Turner", 60));
		students.add(new Student(5, "A. Ball", 20));
		students.add(new Student(6, "B. Smithy", 90));
		students.add(new Student(7, "R. Jules", 71));
		students.add(new Student(8, "T. Verne", 97));

		System.out.println("1.1 All students:");
		students.stream()
				.forEach(System.out::println);

		System.out.println("\n1.2 Students with a grade over 70%:");
		students.stream()
				.filter(s -> s.getGrade() > 70)
				.forEach(System.out::println);

		System.out.println("\n1.3 Sorted upper-case names:");
		Object[] studentArray = students.stream()
				.map(s -> s.getName().toUpperCase())
				.sorted()
				.toArray();
		System.out.println(Arrays.toString(studentArray));

		System.out.println("\n1.4 Average grade:");
		double aveGrade = students.stream()
				.mapToDouble(s -> s.getGrade())
				.average()
				.getAsDouble();
		System.out.println("Average grade is : " + aveGrade);

		System.out.println("\n2.1 Cubes of 90 to 100:");
		IntStream.rangeClosed(90, 100)
				.map(n -> n * n * n)
				.forEach(System.out::println);

		System.out.println("\n2.2 / 2.3 Random values (duplicates removed):");
		List<Integer> numList = Stream.generate(Math::random)
				.map(n -> (int) (n * 5 + 1))
				.limit(10)
				.distinct()
				.collect(Collectors.toList());

		for (int next : numList)
			System.out.println("Next value is : " + next);
	}
}
