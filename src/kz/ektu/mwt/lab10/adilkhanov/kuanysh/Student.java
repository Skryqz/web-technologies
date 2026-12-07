package kz.ektu.mwt.lab10.adilkhanov.kuanysh;

// Сущность «Студент»: имя;группа;курс;город;средний балл
public class Student {
    private final String name;
    private final String group;
    private final int course;
    private final String city;
    private final double score;

    public Student(String name, String group, int course, String city, double score) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.city = city;
        this.score = score;
    }

    // Разбор строки файла; при ошибке — IllegalArgumentException с причиной
    public static Student parse(String line) {
        String[] p = line.split(";");
        if (p.length != 5) {
            throw new IllegalArgumentException("ожидалось 5 полей, найдено " + p.length);
        }
        int course;
        double score;
        try {
            course = Integer.parseInt(p[2].trim());
            score = Double.parseDouble(p[4].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("курс и балл должны быть числами");
        }
        if (course < 1 || course > 4) throw new IllegalArgumentException("курс должен быть от 1 до 4");
        if (score < 0 || score > 100) throw new IllegalArgumentException("балл должен быть от 0 до 100");
        return new Student(p[0].trim(), p[1].trim(), course, p[3].trim(), score);
    }

    public String getName() { return name; }
    public String getGroup() { return group; }
    public int getCourse() { return course; }
    public String getCity() { return city; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return String.format("%-22s %-7s %d курс  %-9s %5.1f", name, group, course, city, score);
    }
}
