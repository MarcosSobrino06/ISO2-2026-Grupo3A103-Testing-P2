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

    public Student(double GPA, int familyIncome, double distance2Campus, int nSiblings, double disabilityDegree) throws IllegalArgumentException{
        validateParameters(GPA, familyIncome, distance2Campus, nSiblings, disabilityDegree);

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

    public void assignScholarship(){
        if(isWorthInclusion()){
            scholarship = Scholarship.INCLUSION;
        }
        else if(isWorthExcellence()){
            scholarship = Scholarship.EXCELLENCE;
        }
        else if(isWorthResidence()){
            scholarship = Scholarship.RESIDENCE;
        }
        else if(isWorthLargeFamily()){
            scholarship = Scholarship.LARGEFAMILY;
        }
        else{
            scholarship = Scholarship.NONE;
        }
    }

    public boolean isWorthInclusion(){
        return GPA >= 5 && disabilityDegree >= 33;
    }

    public boolean isWorthExcellence(){
        return GPA >= 8.5 && familyIncome < 30000;
    }

    public boolean isWorthResidence(){
        return GPA >= 6.5 && GPA < 8.5 && familyIncome < 20000 && distance2Campus > 50;
    }

    public boolean isWorthLargeFamily(){
        return GPA >= 5 && familyIncome < 15000 && nSiblings >= 3;
    }

    public void validateParameters(double GPA, int familyIncome, double distance2Campus, int nSiblings, double disabilityDegree) throws IllegalArgumentException{
        validateGPA(GPA);
        validateFamilyIncome(familyIncome);
        validateDistance2Campus(distance2Campus);
        validateNSiblings(nSiblings);
        validateDisabilityDegree(disabilityDegree);
    }

    public void validateGPA(double GPA) throws IllegalArgumentException{
        if(Double.isNaN(GPA) || GPA < 0 || GPA > 10) throw new IllegalArgumentException("\nGPA must be between 0 and 10!");
    }

    public void validateFamilyIncome(int familyIncome) throws IllegalArgumentException{
        if(familyIncome < 0) throw new IllegalArgumentException("\nFamily income must be equal or greater than 0ª");
    }

    public void validateDistance2Campus(double distance2Campus) throws IllegalArgumentException{
        if(Double.isNaN(distance2Campus) || distance2Campus < 0) throw new IllegalArgumentException("\nDistance to the campus income must be equal or greater than 0!");
    }

    public void validateNSiblings(int nSiblings) throws IllegalArgumentException{
        if(nSiblings < 0) throw new IllegalArgumentException("\nNumber of siblings must be equal or greater than 0!");
    }

    public void validateDisabilityDegree(double disabilityDegree) throws IllegalArgumentException{
        if(Double.isNaN(disabilityDegree) || disabilityDegree < 0 || disabilityDegree > 100) throw new IllegalArgumentException("\nDisabilityDegree must be between 0 and 100!");
    }

    public String toString(){
        String res = "\n·GPA: " + GPA + "\n";
        res += "·Family income: " + familyIncome + "\n";
        res += "·Distance to the campus: " + distance2Campus + "\n";
        res += "·Number of siblings: " + nSiblings + "\n";
        res += "·Disability degree: " + disabilityDegree + "\n";
        return res + "·Scholarship received: " + scholarship + "\n";
    }
}
