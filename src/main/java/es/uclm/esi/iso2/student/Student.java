package es.uclm.esi.iso2.student;

// Álvaro Desdentado Fernández & Marcos Sobrino García-Villaraco

public class Student {

    /*
    * NO STUDENT WILL RECEIVE MORE THAN A SINGLE SCHOLARSHIP
    * IF A STUDENT MEETS THE REQUIREMENTS OF MORE THAN ONE SCHOLARSHIP, THE ONE THAT
    * WILL BE ASSIGNED TO THEM WILL BE CHOSEN ACCORDING TO THE FOLLOWING HIERARCHY:
    * INCLUSION > EXCELLENCE > RESIDENCE > LARGEFAMILY
    */

    private Scholarship scholarship;

    private double GPA;
    private int familyIncome;
    private double distance2Campus;
    private int nSiblings;
    private double disabilityDegree; // 0 => 0%, 100 => 100%

    public Student(double GPA, int familyIncome, double distance2Campus, int nSiblings, double disabilityDegree){
        validateParameters();

        this.GPA = GPA;
        this.familyIncome = familyIncome;
        this.distance2Campus = distance2Campus;
        this.nSiblings = nSiblings;
        this.disabilityDegree = disabilityDegree;
        
        assignScholarship();
    }

    public double getGPA(){
        return GPA;
    }

    public int getFamilyIncome(){
        return familyIncome;
    }

    public double getDistance2Campus(){
        return distance2Campus;
    }

    public int getNSiblings(){
        return nSiblings;
    }

    public double getDisabilityDegree(){
        return disabilityDegree;
    }

    public Scholarship getScholarship(){
        return scholarship;
    }

    public void assignScholarship() throws IllegalArgumentException{
        if(GPA >= 5){
            if(disabilityDegree >= 33){
                scholarship = Scholarship.INCLUSION;
            }
            else if(GPA >= 8.5 && familyIncome < 30000){
                scholarship = Scholarship.EXCELLENCE;
            }
            else if(GPA >= 6.5 && GPA < 8.5 && familyIncome < 20000 && distance2Campus > 50){
                scholarship = Scholarship.RESIDENCE;
            }
            else if(familyIncome < 15000 && nSiblings >= 3){
                scholarship = Scholarship.LARGEFAMILY;
            }
            else{
                scholarship = Scholarship.NONE;
            }
        }
        else {
            scholarship = Scholarship.NONE;
        }
    }

    private void validateParameters() throws IllegalArgumentException{
        if(GPA < 0 || GPA > 10) throw new IllegalArgumentException("GPA must be between 0 and 10");
        if(familyIncome < 0) throw new IllegalArgumentException("Family income must be equal or greater than 0");
        if(distance2Campus < 0) throw new IllegalArgumentException("Distance to the campus income must be equal or greater than 0");
        if(nSiblings < 0) throw new IllegalArgumentException("Number of siblings must be equal or greater than 0");
        if(disabilityDegree < 0 || disabilityDegree > 100) throw new IllegalArgumentException("DisabilityDegree must be between 0 and 100");
    }
}
