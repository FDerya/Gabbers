//package dt23.gabbers.service;
//
//import dt23.gabbers.DAO.JdbcParticipantDAO;
//import dt23.gabbers.model.Activity;
//import dt23.gabbers.model.Participant;
//import dt23.gabbers.DAO.JdbcActivityDAO;
//import dt23.gabbers.repository.ActivityRepository;
//import dt23.gabbers.repository.WorkshopRepository;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//import org.springframework.boot.test.context.SpringBootTest;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//@SpringBootTest
//class ActivityServiceTest {
//    private JdbcActivityDAO aDao = Mockito.mock(JdbcActivityDAO.class);
//    private JdbcParticipantDAO pDao = Mockito.mock(JdbcParticipantDAO.class);
//    private ActivityRepository aRepo = new ActivityRepository(aDao);
//    private WorkshopRepository workshopRepository = new WorkshopRepository(pDao, aDao);
//    private ActivityService activityService = new ActivityService(aRepo, workshopRepository);
//
//    @Test
//    void findActivityPerParticipant() {
//        // Arrange
//        List<Activity> mockingList = new ArrayList<>();
//        Participant testParticpant = new Participant(1, "Test", "Test", "T", null, "T", "T@T.nl", "06gaatjeniksaan", "1723CP", "16", "bovenbouw", null);
//        mockingList.add(new Activity(1, "Test", 1, 2, "1723CP", "16", 0.0, LocalDateTime.MIN, LocalDateTime.MAX, "bovenbouw", null));
//        mockingList.add(new Activity(2, "Test2", 1, 2, "9999AB", "1", 125.0, LocalDateTime.MIN, LocalDateTime.MAX, "bovenbouw", null));
//
//        Mockito.when(aDao.getActivityPerParticipant(1)).thenReturn(mockingList);
//
//        // Act
//        List<Activity> actual = activityService.findActivityPerParticipant(testParticpant);
//
//        // Assert
//        assertEquals(activityService.findActivityPerParticipant(testParticpant), actual);
//    }
//
//    @Test
//    void findParticipantsInActivity() {
//        // Arrange
//        List<Participant> mockingList = new ArrayList<>();
//        Activity testActivity = new Activity(1, "Test", 1, 2, "9999AB", "23", 0.0, LocalDateTime.MIN, LocalDateTime.MAX, "senioren", null);
//        mockingList.add(new Participant(1, "Test", "test", "test", "test", "test", "test", "test", "test", "test", "test", null));
//        mockingList.add(new Participant(2, "Test", "test", "test", "test", "test", "test", "test", "test", "test", "test", null));
//
//        Mockito.when(pDao.getParticipantByActivityId(1)).thenReturn(mockingList);
//
//        // Act
//        List<Participant> actual = activityService.findParticipantsInActivity(testActivity);
//
//        // Assert
//        assertEquals(activityService.findParticipantsInActivity(testActivity), actual);
//    }
//}