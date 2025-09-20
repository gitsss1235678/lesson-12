class Student {
private String name;
public String getName() {
return name;
}
public void setName(String Name) {
this.name = name;
}
}
Class Main1{
public static void main(String[] args) {
Student s=new Student();
s.setName("Aashish @Codingal");
System.out.println(s.getName());
}
}