
// Serialization
static class Student implements Serializable{
    int id;
    String name;

    transient int age;

    static String schoolName = "Girls School";

    Student(int id, String name, int age){
        this.id = id;
        this.name = name;
        this.age = age;
    }
}
void main() {
    // Serialization
//    try {
//        Student s1 = new Student(101, "fatima", 20);
//
//        FileOutputStream file = new FileOutputStream("student.ser");
//        ObjectOutputStream out = new ObjectOutputStream(file);
//
//        out.writeObject(s1);
//
//        out.close();
//        file.close();
//
//        System.out.println("Object Serialization Successfully!");
//    } catch (Exception e) {
//        e.printStackTrace();
//        System.out.println("Here is error message: " + e.getMessage());
//    }

    // Deserialization
//    try {
//        FileInputStream file = new FileInputStream("student.ser");
//        ObjectInputStream in = new ObjectInputStream(file);
//
//        Student s2 = (Student) in.readObject();
//
//        in.close();
//        file.close();
//
//        System.out.println("ID: " + s2.id);
//        System.out.println("Name: " + s2.name);
//        System.out.println("Age (transient): " + s2.age);
//        System.out.println("School (static): " + s2.schoolName);
//    } catch (Exception e) {
//        e.printStackTrace();
//    }

    // Writing to a Text File
//    try {
//        FileWriter fw = new FileWriter("data.txt");
//        BufferedWriter bw = new BufferedWriter(fw);
//
//        bw.write("Hello World");
//        bw.newLine();
//        bw.write("Java File Handling");
//
//        bw.close();
//
//        System.out.println("Data written successfully!");
//    } catch (Exception e){
//        e.printStackTrace();
//    }

    // Reading from a Text File
    try {
        FileReader fr = new FileReader("data.txt");
        BufferedReader br = new BufferedReader(fr);

        String line;

        while ((line = br.readLine()) != null){
            System.out.println(line);
        }

        br.close();
    } catch (Exception e){
        e.printStackTrace();
    }
}