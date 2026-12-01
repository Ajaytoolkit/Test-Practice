package Comparable;

public class Students implements Comparable<Students>
{
  private int rollno;
  private String name;
  private double marks;

    public Students(int rollno, String name, double marks)
  {
      this.rollno = rollno;
      this.name = name;
      this.marks = marks;
  }

  public int getRollno()
  {
      return rollno;
  }
  public String getName()
  {
      return name;
  }
  public double getMarks()
  {
      return marks;
  }

    @Override
    public int compareTo(Students other) {
        return Double.compare(this.marks, other.marks);
    }

    @Override
    public String toString()
    {
        return "Students{Roll no= "+rollno+ " Name= '" +name+ "' Marks = "+marks+"}";
    }
}
