package Java.Interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class DiffbyCatg {

        public static void main(String[] args) {
                String[] input = {
                                "fruit:banana",
                                "fruit:apple",
                                "veg:Tomato"
                };

                Map<String, List<String>> map = Arrays.asList(input).stream()
                                .map((words) -> words.split(":"))
                                .collect(
                                                Collectors.groupingBy(
                                                                (words) -> words[0],
                                                                Collectors.mapping(
                                                                                (words) -> words[1],
                                                                                Collectors.toList())));

                System.out.println(map);
        }
}
