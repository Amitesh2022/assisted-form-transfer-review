package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Library service request fields","East form reviewer","Service request","Draft","FORM-17",LocalDate.now().plusDays(2),"Review the first observation against the approved plan.",1,3));
  repo.insert("2",new DeskRecord.Input("Workshop registration form","Operations desk","Training registration","Comparing","FORM-18",LocalDate.now().plusDays(6),"The assigned reviewer has a follow-up check scheduled.",2,4));
  repo.insert("3",new DeskRecord.Input("Sports hall application","West review team","Facility application","Cleared","FORM-19",LocalDate.now().plusDays(10),"The team confirmed the result and kept a note of the evidence.",0,3));
  repo.insert("4",new DeskRecord.Input("Annex service desk request","East form reviewer","Service request","Draft","FORM-21",LocalDate.now().plusDays(14),"Ask the coordinator to review before completion.",1,2));
  repo.insert("5",new DeskRecord.Input("North evening course form","Operations desk","Training registration","Comparing","FORM-22",LocalDate.now().plusDays(18),"Compare the remaining work with the agreed reference.",2,3));
  repo.insert("6",new DeskRecord.Input("Market room application","West review team","Facility application","Cleared","FORM-23",LocalDate.now().plusDays(22),"The reviewer resolved the gap and recorded the outcome.",0,4));
  }};
 }
}
