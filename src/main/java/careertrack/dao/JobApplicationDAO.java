package careertrack.dao;
import careertrack.db.DBConnection;
import careertrack.model.JobApplication;
import java.sql.*;
import java.util.*;
public class JobApplicationDAO {
 public void add(JobApplication j) throws SQLException {
  String sql="INSERT INTO job_applications(company,role,location,salary,status,applied_date,interview_date,notes) VALUES(?,?,?,?,?,?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   fill(p,j);p.executeUpdate();
  }
 }
 public List<JobApplication> getAll(String filter,String search) throws SQLException {
  List<JobApplication> list=new ArrayList<JobApplication>();
  String sql="SELECT * FROM job_applications WHERE (?='ALL' OR status=?) AND (company LIKE ? OR role LIKE ?) ORDER BY id DESC";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   String q="%"+search+"%";p.setString(1,filter);p.setString(2,filter);p.setString(3,q);p.setString(4,q);
   try(ResultSet r=p.executeQuery()){while(r.next())list.add(read(r));}
  }return list;
 }
 public void update(JobApplication j) throws SQLException {
  String sql="UPDATE job_applications SET company=?,role=?,location=?,salary=?,status=?,applied_date=?,interview_date=?,notes=? WHERE id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
   fill(p,j);p.setInt(9,j.getId());p.executeUpdate();
  }
 }
 public void delete(int id) throws SQLException {
  try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM job_applications WHERE id=?")){
   p.setInt(1,id);p.executeUpdate();
  }
 }
 private void fill(PreparedStatement p,JobApplication j)throws SQLException{
  p.setString(1,j.getCompany());p.setString(2,j.getRole());p.setString(3,j.getLocation());p.setString(4,j.getSalary());p.setString(5,j.getStatus());
  p.setString(6,blankToNull(j.getAppliedDate()));p.setString(7,blankToNull(j.getInterviewDate()));p.setString(8,j.getNotes());
 }
 private String blankToNull(String s){return s==null||s.trim().isEmpty()?null:s;}
 private JobApplication read(ResultSet r)throws SQLException{
  return new JobApplication(r.getInt("id"),r.getString("company"),r.getString("role"),r.getString("location"),r.getString("salary"),r.getString("status"),r.getString("applied_date"),r.getString("interview_date"),r.getString("notes"));
 }
}
