public class Main {

	public static void main(String[] args) {
		University university = new University("Университет ВГУ");

		Faculty faculty = new Faculty("Факультет компьютерных наук");
		Institute softwareInstitute = new Institute("Кафедра программирования", "корпус 1, ауд. 301");
		Institute mathInstitute = new Institute("Кафедра математики", "корпус 2, ауд. 105");
		faculty.addInstitute(softwareInstitute);
		faculty.addInstitute(mathInstitute);
		university.addFaculty(faculty);

		AdministrativeEmployee admin = new AdministrativeEmployee(1001, "Иванова А.С.", "ivanova@univ.ru");
		ResearchAssociate researcher = new ResearchAssociate(1002, "Петров П.П.", "petrov@univ.ru", "Машинное обучение");
		Lecturer lecturer = new Lecturer(1003, "Сидоров С.С.", "sidorov@univ.ru", "Программная инженерия");

		university.hireEmployee(admin);
		university.hireEmployee(researcher);
		university.hireEmployee(lecturer);
		faculty.setDean(lecturer);

		researcher.attachToInstitute(mathInstitute);
		lecturer.attachToInstitute(softwareInstitute);

		Project project = new Project("Интеллектуальная система расписания", "01.09.2026", "31.05.2027");
		researcher.joinProject(project, 20);
		lecturer.joinProject(project, 10);

		lecturer.teachCourse(new Course(1, "ПИАПС", 4));
		lecturer.teachCourse(new Course(2, "Объектно-ориентированное программирование", 2));

		System.out.println();
		university.printInfo();
		System.out.println();
		project.printInfo();
	}
}
