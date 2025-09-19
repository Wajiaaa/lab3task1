public class Student{
      private String studentId; //only get,no set
      private String name;
      private String gender;
      private String dateOfBirth;
      private String address; 
      private static int idCounter =1;
Student(){
      this.studentId="Unknown";
      this.name="Unknown";
      this.gender= "Unspecified";
      this.dateOfBirth= "01-01-01";
      this.address="Field unfilled";
 }
Student(String studentId, String name, String gender, String dateOfBirth, String address){
      this.studentId= studentId;
      this.name= name;
      this.gender= gender;
      this.dateOfBirth = dateOfBirth;
      this.address= address;
 }
Student( Student s1){
      this.studentId=s1.studentId;
      this.name=s1.name;
      this.gender=s1.gender;
      this.dateOfBirth=s1.dateOfBirth;
      this.address=s1.address;
 }
Student(String name, String gender, String dateOfBirth, String address){
     this.studentId=String.format("SP25-BCS-B-%03d", idCounter++);
     this.name=name;
     this.gender=gender;
     this.dateOfBirth=dateOfBirth;
     this.address= address;
 }
public String getStudentId(){
     return String.format("SP25-BCS-B-%03d", idCounter++);
}
public String getName(){
     return name;
}
public String getGender(){
     return gender;
}
public String getDateOfBirth(){
    return dateOfBirth;
}
public String getAddress(){
    return address;
}
public void setName(){
   if (name!=null)
   this.name= name;
}
public void setGender(){
   if(gender!= null)
   this.gender= gender;
}
public void setDateOfBirth(){
   if(dateOfBirth!=null)
   this.dateOfBirth=dateOfBirth;
}
public void setAddress(){
   if(address!=null)
   this.address=address;
}
public String toString(){
   String display = String.format("Student ID: %s , Student Name:  %s, Student Gender: %s, Student DOB: %s, Student Address: %s", studentId, name, gender, dateOfBirth, address); 
  return display;
 }
@Override
public boolean equals(Object o){
   Student s= (Student) o;
  return this.studentId.equals(s.studentId);
}


}