package dt23.gabbers.service;

import dt23.gabbers.model.Bus;
import dt23.gabbers.model.Participant;
import dt23.gabbers.model.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class CheckServiceTest {
    private CheckService checkService = new CheckService();

    Participant p1 = new Participant(1, "Tom", "van", "Beek", "tom@beek.nl", "0612345678", "7241EA", "2", "senioren", null);
    Participant p2 = new Participant(2, "tom", null, "beek", "tombeek.nl", "06123456789", "7241E", "A", "seniore", null);
    Participant p3 = new Participant(3, "tom", null, "beek", "tom@beek", "6123456789", "0241EA", "A", "junioren", null);
    Bus b1 = new Bus("82-RLX-6", 9, null);
    Bus b2 = new Bus("82-R-6666", 0, null);
    Bus b3 = new Bus("82-RLX-66", 9, null);


    @Test
    void checkPrefix() {
        Boolean expectedPrefix = (p1.getPrefix().matches("[a-zA-Z]*"));
        System.out.println(p1.getPrefix());
        Boolean actual = checkService.checkPrefix(p1.getPrefix());

        assertEquals(expectedPrefix, actual);
    }

    @Test
    void checkPrefixLeeg() {
        Boolean expectedPrefix = (p2.getPrefix().matches("[a-zA-Z]*"));
        System.out.println(p2.getPrefix());
        Boolean actual = checkService.checkPrefix(p2.getPrefix());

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
    void checkSurnameCapital() {
        Boolean expectedSurname = (p2.getSurname().matches("[A-Z][a-zA-Z]*"));
        System.out.println(p2.getSurname());
        Boolean actual = checkService.checkSurname(p2.getSurname());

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

        Boolean expectedZipCodeLetterWrong = (p2.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}"));
        System.out.println(p2.getZipCode());
        Boolean actualLetterWrong = checkService.checkZipCode(p2);

        assertEquals(expectedZipCodeLetterWrong, actualLetterWrong);

        Boolean expectedZipCodeNumberWrong = (p3.getZipCode().matches("[1-9]{1}[0-9]{3}[a-zA-Z]{2}"));
        System.out.println(p3.getZipCode());
        Boolean actualNumberWrong = checkService.checkZipCode(p3);

        assertEquals(expectedZipCodeNumberWrong, actualNumberWrong);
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

    @Test
    void checkNumberPlate() {
        Boolean expectedNumberPlate = (b1.getNumberPlateBus().matches("(?i)[A-Z0-9]{1,3}-[A-Z0-9]{2,3}-[A-Z0-9]{1,3}"));
        System.out.println(b1.getNumberPlateBus());
        Boolean actual = checkService.checkNumberPlate(b1);

        assertEquals(expectedNumberPlate, actual);

        Boolean expectedNumberPlateWrong = (b2.getNumberPlateBus().matches("(?i)[A-Z0-9]{1,3}-[A-Z0-9]{2,3}-[A-Z0-9]{1,3}"));
        System.out.println(b2.getNumberPlateBus());
        Boolean actualWrong = checkService.checkNumberPlate(b2);

        assertEquals(expectedNumberPlateWrong, actualWrong);

        Boolean expectedNumberPlateWrong2 = (b3.getNumberPlateBus().matches("(?i)[A-Z0-9]{1,3}-[A-Z0-9]{2,3}-[A-Z0-9]{1,3}"));
        System.out.println(b3.getNumberPlateBus());
        Boolean actualWrong2 = checkService.checkNumberPlate(b3);

        assertEquals(expectedNumberPlateWrong2, actualWrong2);
    }

    @Test
    void checkCapacity() {
        Boolean expectedCapacity = (b1.getCapacity() < 10 && b1.getCapacity() > 0);
        System.out.println(b1.getCapacity());
        Boolean actual = checkService.checkCapacity(b1);

        assertEquals(expectedCapacity, actual);

        Boolean expectedCapacityEmpty = (b2.getCapacity() < 10 && b2.getCapacity() > 0);
        System.out.println(b2.getCapacity());
        Boolean actualEmpty = checkService.checkCapacity(b2);

        assertEquals(expectedCapacityEmpty, actualEmpty);

        Boolean expectedCapacityBig = (b3.getCapacity() < 8 && b3.getCapacity() > 0);
        System.out.println(b3.getCapacity());
        Boolean actualBig = checkService.checkCapacity(b3);

        assertEquals(expectedCapacityBig, actualBig);
    }
}