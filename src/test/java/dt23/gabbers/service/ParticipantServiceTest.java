package dt23.gabbers.service;

import dt23.gabbers.model.Participant;
import dt23.gabbers.repository.JdbcParticipantDAO;
import dt23.gabbers.repository.ParticipantRepository;
import dt23.gabbers.repository.WorkshopRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class ParticipantServiceTest {
    private JdbcParticipantDAO participantDAO = Mockito.mock(JdbcParticipantDAO.class);
    private ParticipantRepository participantRepository = Mockito.mock(ParticipantRepository.class);
    private WorkshopRepository workshopRepository = Mockito.mock(WorkshopRepository.class);

    private ParticipantService participantService = new ParticipantService(participantDAO, participantRepository, workshopRepository);
    @Test
    void addParticipant() {
        Participant p2 = new Participant(32, "Tommie", "xxx", "Tom", null, "Horlepiep", "tom@gmail.com", "0612345679", "7328EB", "143", "senioren", null);

        String expected = "Deelnemer{persoonsinformatie: username = Tommie, voornaam = Tom, tussenvoegsel = null, achternaam = Horlepiep, email = tom@gmail.com, telefoonnummer = 0612345679, postcode = 7328EB, huisnummer = 143, leeftijdscategorie = senioren";

        String actual = p2.toString();
    assertEquals(expected, actual);
    }

    @Test
    void findParticipantById() {
        int id = 31;
        Participant p = new Participant(31, "Tom", "xxx", "Tom", "van", "Beek", "tom@beek.nl", "0612345678", "7241EA", "2", "senioren", null);
        Optional <Participant> expected2 = Optional.of(p);
        Mockito.when(participantService.findParticipantById(id)).thenReturn(Optional.of(p));
        Optional<Participant> actual2 = participantService.findParticipantById(id);
        assertEquals(expected2, actual2);
    }
    @Test
    void findParticipantBySurname() {
        String surname = "Tub";
        Participant p3 = new Participant(34, "Tompie", "xxx", "Tom", null, "Tub", "tom@gmail", "0612345679", "7328EB", "143", "senioren", null);
        List<Participant> expected3 = new ArrayList<>();
        expected3.add(p3);
        Mockito.when(participantRepository.findParticipantBySurname(surname)).thenReturn(expected3);

        List<Participant> actual3 = participantService.findParticipantBySurname(surname);

        assertEquals(expected3, actual3);

    }

    @Test
    void checkParticipant() {
    }
}