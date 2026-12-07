package kz.ektu.mwt.lab10.adilkhanov.kuanysh;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

// Группировка и агрегирование через Stream API
public class StudentStats {

    // 2.1: группировка по одному полю + статистика (количество, сумма, среднее, мин, макс)
    public static <K> Map<K, DoubleSummaryStatistics> statsBy(List<Student> students,
                                                               Function<Student, K> key) {
        return students.stream()
                .collect(Collectors.groupingBy(key, TreeMap::new,
                        Collectors.summarizingDouble(Student::getScore)));
    }

    // 2.2: группировка по двум признакам: группа -> город -> список студентов
    public static Map<String, Map<String, List<Student>>> byGroupAndCity(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getGroup, TreeMap::new,
                        Collectors.groupingBy(Student::getCity, TreeMap::new, Collectors.toList())));
    }

    // Дополнительно: группа -> курс -> средний балл
    public static Map<String, Map<Integer, Double>> avgByGroupAndCourse(List<Student> students) {
        return students.stream()
                .collect(Collectors.groupingBy(Student::getGroup, TreeMap::new,
                        Collectors.groupingBy(Student::getCourse, TreeMap::new,
                                Collectors.averagingDouble(Student::getScore))));
    }
}
