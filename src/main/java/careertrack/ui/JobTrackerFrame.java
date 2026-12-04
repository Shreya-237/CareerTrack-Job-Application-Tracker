package careertrack.ui;
import careertrack.dao.JobApplicationDAO;
import careertrack.model.JobApplication;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;
public class JobTrackerFrame extends JFrame {
 private final JobApplicationDAO dao=new JobApplicationDAO();
 private final DefaultTableModel model=new DefaultTableModel(new String[]{"ID","Company","Role","Location","Salary","Status","Applied","Interview"},0){public boolean isCellEditable(int r,int c){return false;}};
 private final JTable table=new JTable(model);
 private final JTextField company=new JTextField(),role=new JTextField(),location=new JTextField(),salary=new JTextField(),applied=new JTextField(),interview=new JTextField(),search=new JTextField(14);
 private final JTextArea notes=new JTextArea(3,20);
 private final JComboBox<String> status=new JComboBox<>(new String[]{"APPLIED","INTERVIEW","SELECTED","REJECTED"});
 private final JComboBox<String> filter=new JComboBox<>(new String[]{"ALL","APPLIED","INTERVIEW","SELECTED","REJECTED"});
 private int selectedId=-1;
 public JobTrackerFrame(){
  setTitle("CareerTrack - Job Application Tracker");setSize(1000,650);setLocationRelativeTo(null);setDefaultCloseOperation(EXIT_ON_CLOSE);
  setLayout(new BorderLayout(10,10));
  JLabel heading=new JLabel("CareerTrack | Job Application Tracker",SwingConstants.CENTER);heading.setFont(new Font("Arial",Font.BOLD,24));heading.setBorder(BorderFactory.createEmptyBorder(15,0,5,0));add(heading,BorderLayout.NORTH);
  JPanel center=new JPanel(new BorderLayout(8,8));center.setBorder(BorderFactory.createEmptyBorder(0,15,0,15));
  table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);center.add(new JScrollPane(table),BorderLayout.CENTER);
  JPanel top=new JPanel(new FlowLayout(FlowLayout.LEFT));top.add(new JLabel("Status:"));top.add(filter);top.add(new JLabel("Search company/role:"));top.add(search);
  JButton find=new JButton("Search / Refresh");find.addActionListener(e->load());top.add(find);center.add(top,BorderLayout.NORTH);
  add(center,BorderLayout.CENTER);
  JPanel form=new JPanel(new GridLayout(0,4,8,5));form.setBorder(BorderFactory.createTitledBorder("Application details"));
  addField(form,"Company *",company);addField(form,"Role *",role);addField(form,"Location",location);addField(form,"Salary",salary);
  addField(form,"Applied date (YYYY-MM-DD)",applied);addField(form,"Interview date (YYYY-MM-DD)",interview);addField(form,"Status",status);
  form.add(new JLabel("Notes"));form.add(new JScrollPane(notes));
  JPanel buttons=new JPanel(new FlowLayout(FlowLayout.CENTER));JButton add=new JButton("Add"),update=new JButton("Update"),delete=new JButton("Delete"),clear=new JButton("Clear");
  add.addActionListener(e->save(false));update.addActionListener(e->save(true));delete.addActionListener(e->remove());clear.addActionListener(e->clearForm());
  buttons.add(add);buttons.add(update);buttons.add(delete);buttons.add(clear);
  JPanel south=new JPanel(new BorderLayout());south.setBorder(BorderFactory.createEmptyBorder(0,15,12,15));south.add(form,BorderLayout.CENTER);south.add(buttons,BorderLayout.SOUTH);add(south,BorderLayout.SOUTH);
  table.getSelectionModel().addListSelectionListener(e->{if(!e.getValueIsAdjusting()&&table.getSelectedRow()>=0)selectRow();});
  load();
 }
 private void addField(JPanel p,String label,Component c){p.add(new JLabel(label));p.add(c);}
 private void load(){model.setRowCount(0);try{List<JobApplication> list=dao.getAll((String)filter.getSelectedItem(),search.getText().trim());for(JobApplication j:list)model.addRow(new Object[]{j.getId(),j.getCompany(),j.getRole(),j.getLocation(),j.getSalary(),j.getStatus(),j.getAppliedDate(),j.getInterviewDate()});}catch(SQLException ex){error("Database connection failed. Check MySQL and DBConnection password.\n"+ex.getMessage());}}
 private JobApplication formData(){return new JobApplication(selectedId,company.getText().trim(),role.getText().trim(),location.getText().trim(),salary.getText().trim(),(String)status.getSelectedItem(),applied.getText().trim(),interview.getText().trim(),notes.getText().trim());}
 private void save(boolean update){if(company.getText().trim().isEmpty()||role.getText().trim().isEmpty()){error("Company and Role are required.");return;}try{JobApplication j=formData();if(update){if(selectedId<0){error("Select a row to update.");return;}dao.update(j);}else dao.add(j);clearForm();load();JOptionPane.showMessageDialog(this,"Application saved successfully.");}catch(SQLException ex){error("Could not save record: "+ex.getMessage());}}
 private void remove(){if(selectedId<0){error("Select a row to delete.");return;}if(JOptionPane.showConfirmDialog(this,"Delete selected application?","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION){try{dao.delete(selectedId);clearForm();load();}catch(SQLException ex){error(ex.getMessage());}}}
 private void selectRow(){int r=table.getSelectedRow();selectedId=Integer.parseInt(model.getValueAt(r,0).toString());company.setText(str(model.getValueAt(r,1)));role.setText(str(model.getValueAt(r,2)));location.setText(str(model.getValueAt(r,3)));salary.setText(str(model.getValueAt(r,4)));status.setSelectedItem(str(model.getValueAt(r,5)));applied.setText(str(model.getValueAt(r,6)));interview.setText(str(model.getValueAt(r,7)));try{notes.setText(dao.getAll("ALL","").stream().filter(j->j.getId()==selectedId).findFirst().get().getNotes());}catch(Exception ex){notes.setText("");}}
 private String str(Object o){return o==null?"":o.toString();}
 private void clearForm(){selectedId=-1;company.setText("");role.setText("");location.setText("");salary.setText("");applied.setText("");interview.setText("");notes.setText("");status.setSelectedItem("APPLIED");table.clearSelection();}
 private void error(String m){JOptionPane.showMessageDialog(this,m,"CareerTrack",JOptionPane.ERROR_MESSAGE);}
}
