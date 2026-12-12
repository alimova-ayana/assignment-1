public class Main{
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || top.getGpa() < arr[i].getGpa()) {
                    top = arr[i];
                    }
                }
            }
            return top;
        }
    public static int countHonors(Student[] arr){
        int count=0;
        for(int i=0; i<arr.length; i++){
            if(arr[i].isHonors()){
                count++;
            }
        }
        return count;
    }
    public static int totalCredits(Student[] arr){
        int total=0;
        for(int i=0; i<arr.length;i++){
            total+=arr[i].getCredits();
        }
        return total;
    }

public static void main(String[] args){
    Student s1= new Student("Arman",101,"Data Science");
    Student s2= new Student("Adil",102,"Computer Science");
    Student s3= new Student("Alikhan",103,"Big Data");
    Student s4= new Student("Nurasil",104,"Data Science");
    Student s5= new Student("Zhangirkhan",105,"Computer Science");

    s1.updateGPA(3.8);
    s1.addCredits(90);

    s2.updateGPA(3.2);
    s2.addCredits(120);

    s3.updateGPA(3.6);
    s3.addCredits(80);

    s4.updateGPA(3.9);
    s4.addCredits(60);

    s5.updateGPA(3.1);
    s5.addCredits(100);

Student[] students = {s1, s2, s3, s4, s5};

    for (int i = 0; i < students.length; i++) {
        System.out.println(students[i]);
    }

Course course = new Course("Programming", "Mr. Smith", 5);

    for (int i = 0; i < students.length; i++) {
        course.addStudent(students[i], i);
    }

        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
        System.out.println("Course average GPA: " + course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent());
        }
}
