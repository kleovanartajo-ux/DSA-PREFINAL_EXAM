/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package artajoqueuelinked;

/**
 *
 * @author User
 */
public class Student {
   private int ID;
   private String Name;
   private String Program;

    public Student(int ID, String Name, String Program) {
        this.ID = ID;
        this.Name = Name;
        this.Program = Program;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getProgram() {
        return Program;
    }

    public void setProgram(String Program) {
        this.Program = Program;
    }

    @Override
    public String toString() {
        return "Student{" + "ID=" + ID + ", Name=" + Name + ", Program=" + Program + '}';
    }

   
}
