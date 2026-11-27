package library.model;
public class StudentMember extends Member {
 private final String level;
 public StudentMember(String number,String name,String email,String level){super(number,name,email);this.level=level;}
 public String getLevel(){return level;} @Override public int maxLoans(){return 5;}
}
