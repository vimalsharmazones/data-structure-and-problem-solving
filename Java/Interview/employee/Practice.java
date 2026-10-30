package Java.Interview.employee;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.swing.GroupLayout.Group;

public class Practice {
        public static void main(String[] args) {

                String[] names = { "Java", "Python", "Java", "C++", "Python", "Java", "Go" };

                Map<String, Long> map = Arrays.stream(names)
                                .collect(
                                                Collectors.groupingBy(
                                                                word -> word,
                                                                Collectors.counting()));

                for (Map.Entry<String, Long> entry : map.entrySet()) {
                        if (entry.getValue() == 1) {
                                System.out.println(entry.getKey());
                                break;
                        }
                }

        }
}
