import java.text.SimpleDateFormat;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner in = new Scanner(System.in);
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

        University university = new University();
        System.out.print("Количество сотрудников: ");
        university.employeeCount = Integer.parseInt(in.nextLine());

        Faculty faculty = new Faculty();
        System.out.print("Название факультета: ");
        faculty.name = in.nextLine();

        Institute institute = new Institute();
        System.out.print("Название кафедры: ");
        institute.name = in.nextLine();
        System.out.print("Адрес кафедры: ");
        institute.address = in.nextLine();

        AdministrativeEmployee dean = new AdministrativeEmployee();
        System.out.print("Табельный номер декана: ");
        dean.ssNo = Integer.parseInt(in.nextLine());
        System.out.print("Имя декана: ");
        dean.name = in.nextLine();
        System.out.print("E-mail декана: ");
        dean.email = in.nextLine();
        faculty.dean = dean;

        Lecturer lecturer = new Lecturer();
        System.out.print("Табельный номер преподавателя: ");
        lecturer.ssNo = Integer.parseInt(in.nextLine());
        System.out.print("Имя преподавателя: ");
        lecturer.name = in.nextLine();
        System.out.print("E-mail преподавателя: ");
        lecturer.email = in.nextLine();
        System.out.print("Область исследований: ");
        lecturer.fieldOfStudy = in.nextLine();

        Project project = new Project();
        System.out.print("Название проекта: ");
        project.name = in.nextLine();
        System.out.print("Дата начала проекта (дд.мм.гггг): ");
        project.start = dateFormat.parse(in.nextLine());
        System.out.print("Дата окончания проекта (дд.мм.гггг): ");
        project.end = dateFormat.parse(in.nextLine());

        Participation participation = new Participation();
        System.out.print("Часы участия в проекте: ");
        participation.hours = Integer.parseInt(in.nextLine());

        Course course = new Course();
        System.out.print("Номер курса: ");
        course.id = Integer.parseInt(in.nextLine());
        System.out.print("Название курса: ");
        course.name = in.nextLine();
        System.out.print("Часов в неделю: ");
        course.hours = Float.parseFloat(in.nextLine());

        System.out.println("Данные университетской системы");
        System.out.println("Количество сотрудников: " + university.getEmployeeCount());
        System.out.println("Факультет: " + faculty.name);
        System.out.println("Кафедра: " + institute.name + ", адрес: " + institute.address);
        System.out.println("Декан: " + faculty.dean.name + ", " + faculty.dean.email);
        System.out.println("Преподаватель: " + lecturer.name + ", область исследований: " + lecturer.fieldOfStudy);
        System.out.println("Проект: " + project.name + " (" + dateFormat.format(project.start)
                + " - " + dateFormat.format(project.end) + ")");
        System.out.println("Часы участия: " + participation.hours);
        System.out.println("Курс: " + course.id + " - " + course.name + ", часов в неделю: " + course.hours);
    }
}
