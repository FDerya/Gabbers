package dt23.gabbers.model;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
@RestController
@RequestMapping("/participant")
public class Participant extends Person {
    private Date birthDate;
    private String zipCode;
    private String ageCategory;
    private int idPerson;

    public Participant (int idPerson, Date birthDate, String zipCode, String ageCategory){
        this.idPerson = Person.getIdPerson();
        this.birthDate = birthDate;
        this.zipCode = zipCode;
        this.ageCategory = ageCategory;
    }
    public Participant(){
        this(0, null,null,null);
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public String getZipCode() {
        return zipCode;
    }

    public void setZipCode(String zipCode) {
        this.zipCode = zipCode;
    }

    public String getAgeCategory() {
        return ageCategory;
    }

    public void setAgeCategory(String ageCategory) {
        this.ageCategory = ageCategory;
    }
}
