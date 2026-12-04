package careertrack;
import javax.swing.SwingUtilities;
import careertrack.ui.JobTrackerFrame;
public class Main {
 public static void main(String[] args) {
  SwingUtilities.invokeLater(() -> new JobTrackerFrame().setVisible(true));
 }
}
