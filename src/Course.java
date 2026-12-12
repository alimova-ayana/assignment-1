public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName,String instructor,int size){
        this.courseName=courseName;
        this.instructor=instructor;
        this.students= new Student[size];
    }
    public void addStudent(Student s, int index){
        students[index]=s;
    }
    public double courseAverageGPA(){
        double sum=0;
        int count=0;
        for(int i=0;i<students.length;i++){
            sum+=students[i].getGpa();
            count++;
        }
        return sum/count;
    }
    public Student highestCreditStudent(){
        Student topStudent=null;
        for(int i=0; i<students.length;i++){
            if(students[i]!=null){
                if(topStudent==null || students[i].getCredits()>topStudent.getCredits()){
                    topStudent=students[i];
                }
            }
        }
        return topStudent;
    }
    @Override
    public String toString(){
        return "Course:"+courseName+",Instructor:"+instructor+",Students:"+students.length;
    }

}
