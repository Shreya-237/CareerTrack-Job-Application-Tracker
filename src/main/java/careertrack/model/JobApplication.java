package careertrack.model;
public class JobApplication {
 private int id;
 private String company, role, location, salary, status, appliedDate, interviewDate, notes;
 public JobApplication() {}
 public JobApplication(int id,String company,String role,String location,String salary,String status,String appliedDate,String interviewDate,String notes)
 {
     
  this.id=id;this.company=company;this.role=role;this.location=location;
  this.salary=salary;this.status=status;this.appliedDate=appliedDate;
  this.interviewDate=interviewDate;this.notes=notes;
 }
 public int getId(){
     return id;
 } 
 public void setId(int v){
     id=v;
 }
 public String getCompany(){
     return company;
 } 
 public void setCompany(String v){
     company=v;
 }
 public String getRole(){
     return role;
 } public void setRole(String v){
     role=v;
 }
 public String getLocation(){
     return location;
 }
 public void setLocation(String v){
     location=v;
 }
 public String getSalary(){
     
     return salary;
 } 
 public void setSalary(String v){
     salary=v;
 }
 public String getStatus(){
     return status;
 }
 public void setStatus(String v){
     status=v;
 }
 public String getAppliedDate(){
     return appliedDate;
 } 
 public void setAppliedDate(String v){
     appliedDate=v;
 }
 public String getInterviewDate(){
     return interviewDate;
 } 
 public void setInterviewDate(String v){
     interviewDate=v;
 }
 public String getNotes(){
     return notes;
 } public void setNotes(String v){
     notes=v;
 }
}
