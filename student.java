package jcf;

import java.util.Objects;

public class student implements Comparable<student> {
    String name;
    int rollno;
    public student(String name, int rollno){
        this.name=name;
        this.rollno=rollno;
    }
    @Override
    public String toString() {
        return "Student [name=" + name + ", rollno=" + rollno + "]";
    }
    @Override
    public int hashCode() {
        return Objects.hash(rollno);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        student other = (student) obj;
        if (rollno != other.rollno)
            return false;
        return true;
    }
    @Override
    public int compareTo(student that) {
        return this.rollno - that.rollno;
    }


    
}
