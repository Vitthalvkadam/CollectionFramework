import java.util.*;
import java.util.NoSuchElementException;
public class Main {
    public static  void main(String[] args){
//        ArrayList Syntax
//
//        ArrayList<String> names = new ArrayList<>();
//        names.add("vitthal");
//        names.add("Aryan");
//
//        System.out.println(names);
//
//        HashSet Syntax
//        HashSet<Integer> set = new HashSet<>();
//        set.add(20);
//        set.add(30);
//        set.add(40);
//        System.out.println(set);
//
//        Tree set
//        TreeSet<Integer> numbers = new TreeSet<>();
//
//        numbers.add(30);
//        numbers.add(10);
//        numbers.add(20);
//
//        System.out.println(numbers);
//
//       Queue
//        PriorityQueue<Integer> pq = new PriorityQueue<>();
//
//        pq.add(30);
//        pq.add(10);
//        pq.add(20);
//
//        System.out.println(pq.remove(10) +" " +pq);
//
//       HashMap
//        HashMap<Integer, String> students = new HashMap<>();
//
//        students.put(1, "Vitthal");
//        students.put(2, "Aryan");
//
//        System.out.println(students.get(1));
//        System.out.println(students.get(2));



        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();
        HashSet<Integer> ids = new HashSet();

        Scanner sc = new Scanner(System.in);

        while(true){
            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Topper");
            System.out.println("5.Unique Departments");
            System.out.println("6.Exit");

            System.out.print("Enter Choice :");
            int choice = sc.nextInt();

            switch (choice){

                case 1:
                    System.out.print("Enter ID:");
                    int id = sc.nextInt();

                    if(ids.contains(id)){
                        System.out.println("Duplicate ID !");
                            break;
                    }
                    sc.nextLine();

                    System.out.println("Enter name: ");
                    String name = sc.nextLine();


                    System.out.print("Enter Department:");
                    String dept = sc.nextLine();

                    System.out.print("Enter Marks:");
                    double marks = sc.nextDouble();

                    Student s = new Student(id,name,dept,marks);
                    students.add(s);
                    map.put(id,s);
                    ids.add(id);

                    System.out.println("Student Added !.");
                    break;

                case 2:
                    for(Student student:students){
                        System.out.println(student);
                    }
                    break;
                case 3:
                    System.out.print("Enter ID:");
                    int searchId = sc.nextInt();

                    Student found = map.get(searchId);
                    if(found != null){
                        System.out.println(found);
                    }else{
                        System.out.println("Student is not found ");
                    }
                    break;
                case 4:
                    Student topper = Collections.max(students,Comparator.comparingDouble(Student :: getMarks));
                    System.out.print("Topper is : "+ topper);
                    break;

                case 5:
                    try{
                        HashSet<String> departments  = new HashSet<>();
                        for(Student student: students){
                            departments.add(student.getDepartment());
                        }
                        System.out.println(departments);
                    }catch(NoSuchElementException e){
                        System.out.println("No student is in list");
                }

                    break;

                case 6:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice !");
            }
        }
    }
}