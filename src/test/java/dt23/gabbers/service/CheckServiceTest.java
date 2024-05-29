package dt23.gabbers.service;

import dt23.gabbers.model.*;

import org.junit.jupiter.api.Test;


import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class CheckServiceTest {
    private CheckService checkService = new CheckService();

    Participant p1 = new Participant(1, "Tom", "van", "Beek", "tom@beek.nl", "0612345678", "7241EA", "2", "senioren", null);
    Participant p2 = new Participant(2, "T0m", null, "beek", "tombeek.nl", "06123456789", "7241E", "A", "seniore", null);
    Participant p3 = new Participant(3, "tom", null, "beek", "tom@beek", "6123456789", "0241EA", "A", "junioren", null);
    Bus b1 = new Bus("82-RLX-6", 8, null);
    Bus b2 = new Bus("82-R-6666", 0, null);
    Bus b3 = new Bus("82-RLX-66", 9, null);
    Bus b4 = new Bus("RLX", 9, null);
    Activity a1 = new Activity(1, "Kinderen koken", 4, 10, "7328EB", "143", 5.95, LocalDateTime.parse("2024-02-17T12:00:00"), LocalDateTime.parse("2024-02-17T15:00:00"), "onderbouw", null);
    Activity a2 = new Activity(2, "Ouderen koken", 0, -1, "7328EB", "143", 5.95, LocalDateTime.parse("2024-02-17T12:00:00"), LocalDateTime.parse("2024-02-17T15:00:00"), "onderbouw", null);

    @Test
    void checkFirstName() {
        Boolean expectedFirstName = true;
        System.out.println(p1.getFirstname());
        Boolean actual = checkService.checkFirstName(p1.getFirstname());

        assertEquals(expectedFirstName, actual);
    }

    @Test
    void checkFirstNameWrong() {
        Boolean expectedFirstNameWrong = true;
        System.out.println(p2.getFirstname());
        Boolean actual = checkService.checkFirstName(p2.getFirstname());

        assertEquals(expectedFirstNameWrong, actual);
    }
    @Test
    void checkFirstNameCapital() {
        Boolean expectedFirstNameCapital = false;
        System.out.println(p3.getFirstname());
        Boolean actual = checkService.checkFirstName(p3.getFirstname());

        assertEquals(expectedFirstNameCapital, actual);
    }

    @Test
    void checkPrefix() {
        Boolean expectedPrefix = true;
        System.out.println(p1.getPrefix());
        Boolean actual = checkService.checkPrefix(p1.getPrefix());

        assertEquals(expectedPrefix, actual);
    }

    @Test
    void checkPrefixNull() {
        Boolean expectedPrefix = true;
        System.out.println(p2.getPrefix());
        Boolean actual = checkService.checkPrefix(p2.getPrefix());

        assertEquals(expectedPrefix, actual);
    }

    @Test
    void checkSurname() {
        Boolean expectedSurname = true;
        System.out.println(p1.getSurname());
        Boolean actual = checkService.checkSurname(p1.getSurname());

        assertEquals(expectedSurname, actual);


    }

    @Test
    void checkSurnameCapital() {
        Boolean expectedSurname = false;
        System.out.println(p2.getSurname());
        Boolean actual = checkService.checkSurname(p2.getSurname());

        assertEquals(expectedSurname, actual);


    }

    @Test
    void checkEmail() {
        Boolean expectedEmail = true;
        System.out.println(p1.getEmail());
        Boolean actual = checkService.checkEmail(p1.getEmail());

        assertEquals(expectedEmail, actual);
    }

    @Test
    void checkPhoneNumber() {
        Boolean expectedPhoneNumber = true;
        System.out.println(p1.getPhoneNumber());
        Boolean actual = checkService.checkPhoneNumber(p1.getPhoneNumber());

        assertEquals(expectedPhoneNumber, actual);
    }

    @Test
    void checkZipCode() {
        Boolean expectedZipCode = true;
        System.out.println(p1.getZipCode());
        Boolean actual = checkService.checkZipCode(p1.getZipCode());

        assertEquals(expectedZipCode, actual);
    }

    @Test
    void checkZipCodeLetterWrong() {
        Boolean expectedZipCodeLetterWrong = false;
        System.out.println(p2.getZipCode());
        Boolean actualLetterWrong = checkService.checkZipCode(p2.getZipCode());

        assertEquals(expectedZipCodeLetterWrong, actualLetterWrong);
    }

    @Test
    void checkZipCodeFirstNumberWrong() {
        Boolean expectedZipCodeNumberWrong = false;
        System.out.println(p3.getZipCode());
        Boolean actualNumberWrong = checkService.checkZipCode(p3.getZipCode());

        assertEquals(expectedZipCodeNumberWrong, actualNumberWrong);
    }

    @Test
    void checkHouseNumber() {
        Boolean expectedHouseNumber = (p1.getHouseNumber().matches("[1-9]\\d*(\\s*[-/]\\s*[1-9]\\d*)?(\\s?[a-zA-Z])?"));
        System.out.println(p1.getHouseNumber());
        Boolean actual = checkService.checkHouseNumber(p1.getHouseNumber());

        assertEquals(expectedHouseNumber, actual);
    }

    @Test
    void checkAgeCategory() {
        Boolean expectedAgeCategory = true;
        System.out.println(p1.getAgeCategory());
        Boolean actual = checkService.checkAgeCategory(p1.getAgeCategory());

        assertEquals(expectedAgeCategory, actual);
    }

    @Test
    void checkNumberPlate() {
        Boolean expectedNumberPlate = true;
        System.out.println(b1.getNumberPlateBus());
        Boolean actual = checkService.checkNumberPlate(b1.getNumberPlateBus());

        assertEquals(expectedNumberPlate, actual);
    }

    @Test
    void checkNumberPlateWrong() {

        Boolean expectedNumberPlateWrong = false;
        System.out.println(b2.getNumberPlateBus());
        Boolean actualWrong = checkService.checkNumberPlate(b2.getNumberPlateBus());

        assertEquals(expectedNumberPlateWrong, actualWrong);
    }

    @Test
    void checkNumberPlateWrong2() {

        Boolean expectedNumberPlateWrong2 = false;
        System.out.println(b3.getNumberPlateBus());
        Boolean actualWrong2 = checkService.checkNumberPlate(b3.getNumberPlateBus());

        assertEquals(expectedNumberPlateWrong2, actualWrong2);
    }
    @Test
    void checkNumberPlateWrong3() {

        Boolean expectedNumberPlateWrong = false;
        System.out.println(b4.getNumberPlateBus());
        Boolean actualWrong = checkService.checkNumberPlate(b4.getNumberPlateBus());

        assertEquals(expectedNumberPlateWrong, actualWrong);
    }
    @Test
    void checkCapacity() {
        Boolean expectedCapacity = true;
        System.out.println(b1.getCapacity());
        Boolean actual = checkService.checkCapacity(b1.getCapacity());

        assertEquals(expectedCapacity, actual);
    }

    @Test
    void checkCapacityEmpty() {

        Boolean expectedCapacityEmpty = false;
        System.out.println(b2.getCapacity());
        Boolean actualEmpty = checkService.checkCapacity(b2.getCapacity());

        assertEquals(expectedCapacityEmpty, actualEmpty);
    }

    @Test
    void checkCapacityBig() {

        Boolean expectedCapacityBig = false;
        System.out.println(b3.getCapacity());
        Boolean actualBig = checkService.checkCapacity(b3.getCapacity());

        assertEquals(expectedCapacityBig, actualBig);
    }
    @Test
    void checkActivityMinAmount(){
        Boolean expectedActivityMinAmount = true;
        System.out.println(a1.getMinimumParticipants());
        Boolean actualActivityAmount = checkService.checkMinAmountParticipants(a1.getMinimumParticipants());
        assertEquals(expectedActivityMinAmount, actualActivityAmount);
    }
    @Test
    void checkActivityMinAmountLow(){
        Boolean expectedActivityMinAmount = false;
        System.out.println(a2.getMinimumParticipants());
        Boolean actualActivityAmount = checkService.checkMinAmountParticipants(a2.getMinimumParticipants());
        assertEquals(expectedActivityMinAmount, actualActivityAmount);
    }
    @Test
    void checkActivityMaxAmount(){
        Boolean expectedActivityMaxAmount = true;
        System.out.println(a1.getMaximumParticipants());
        Boolean actualActivityAmount = checkService.checkMaxAmountParticipants(a1.getMaximumParticipants(), a1.getMinimumParticipants());
        assertEquals(expectedActivityMaxAmount, actualActivityAmount);
    }
    @Test
    void checkActivityMaxAmountLow(){
        Boolean expectedActivityMaxAmount = false;
        System.out.println(a2.getMaximumParticipants());
        Boolean actualActivityAmount = checkService.checkMaxAmountParticipants(a2.getMaximumParticipants(), a2.getMinimumParticipants());
        assertEquals(expectedActivityMaxAmount, actualActivityAmount);
    }
}