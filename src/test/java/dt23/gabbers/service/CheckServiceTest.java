package dt23.gabbers.service;

import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class CheckServiceTest {
        private CheckService checkService= new CheckService();

       Participant p1 = new Participant(1, "Tom", "van", "Beek", "tom@beek.nl", "0612345678", "7241EA", "2", "senioren", null);

    @Test
    void checkPerson() {

    }

    @Test
    void checkParticipant() {

    }

    @Test
    void checkPrefix() {
        Boolean expectedPrefix = (p1.getPrefix().matches("[a-zA-Z]*"));
        System.out.println(p1.getPrefix());
        Boolean actual = checkService.checkPrefix(p1.getPrefix());

        assertEquals(expectedPrefix, actual);
    }

    @Test
    void checkSurname() {
        Boolean expectedSurname = (p1.getSurname().matches("[A-Z][a-zA-Z]*"));
        System.out.println(p1.getSurname());
        Boolean actual = checkService.checkSurname(p1.getSurname());

        assertEquals(expectedSurname, actual);


    }

    @Test
    void checkEmail() {
        Boolean expectedEmail = (p1.getEmail().matches("[a-zA-Z0-9]{3,45}@[a-zA-Z0-9]{3,45}([.][a-zA-Z]{2,5}){1,2}"));
        System.out.println(p1.getEmail());
        Boolean actual = checkService.checkEmail(p1.getEmail());

        assertEquals(expectedEmail, actual);
    }

    @Test
    void checkPhoneNumber() {
        Boolean expectedPhoneNumber = (p1.getPhoneNumber().matches("[0]{1}[1-9]{1}[0-9]{8}"));
        System.out.println(p1.getPhoneNumber());
        Boolean actual = checkService.checkPhoneNumber(p1.getPhoneNumber());

        assertEquals(expectedPhoneNumber, actual);
    }

    @Test
    void checkZipCode() {
        Boolean expectedZipCode = (p1.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}"));
        System.out.println(p1.getZipCode());
        Boolean actual = checkService.checkZipCode(p1);

        assertEquals(expectedZipCode, actual);
    }

    @Test
    void checkHouseNumber() {
        Boolean expectedHouseNumber = (p1.getHouseNumber().matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?"));
        System.out.println(p1.getHouseNumber());
        Boolean actual = checkService.checkHouseNumber(p1);

        assertEquals(expectedHouseNumber, actual);
    }

    @Test
    void checkAgeCategory() {
        Boolean expectedAgeCategory = (p1.getAgeCategory().equals("senioren"));
        System.out.println(p1.getAgeCategory());
        Boolean actual = checkService.checkAgeCategory(p1);

        assertEquals(expectedAgeCategory, actual);
    }
}