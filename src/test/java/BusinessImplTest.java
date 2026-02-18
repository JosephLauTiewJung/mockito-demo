import org.example.AccountRepository;
import org.example.BusinessImpl;
import org.example.UserRepository;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;
import java.util.logging.Logger;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class BusinessImplTest {
    private static Logger logger = Logger.getLogger(BusinessImplTest.class.getName());
    @InjectMocks
    BusinessImpl business;

    @Mock(name = "userRepository")
    UserRepository userRepository;

    @Mock
    AccountRepository accountRepository;

    @Before
    public void setup() {
        business.setUserRepository(userRepository);
    }
    // simple test case using JUnit
    @Test
    public void testDoBusiness() {
        assertEquals("test", business.doBusiness());
    }

    @Test
    public void testSum() {
        int[] numbers = {1, 2, 3, 4, 5};
        assertEquals(15, business.sum(numbers));
    }

    @Test
    public void testGetAllUser() {
        when(userRepository.getAllUser()).thenReturn(new String[] {"Alice", "Bob", "Charlie"});
        assertEquals(business.getAllUser(), new String[] {"Alice", "Bob", "Charlie"});
    }

    @Test
    public void testAccountTest() {
        when(accountRepository.testAccount()).thenReturn("Account is working");
        assertEquals(business.testAccountService(), "Account is working");
    }

    @Test
    public void testVerify() {
        // verify that the getAllUser method is called once
        business.getAllUser();
        // business is not a mock; verify the mock dependency instead
        verify(userRepository, times(1)).getAllUser();
    }

    @Test
    public void testVerifyInjectMock() {
        // create a spy that wraps the real injected business instance and call the method on the spy
        BusinessImpl spy = spy(business);
        spy.doBusiness();
        verify(spy, atLeastOnce()).doBusiness();
    }

    @Test
    public void testGetArgument() {
        // Spy on the real business object to verify calls to it
        BusinessImpl spy = spy(business);
        spy.sum(new int[] {1, 2, 3});
        ArgumentCaptor<int[]> argumentCaptor = ArgumentCaptor.forClass(int[].class);
        verify(spy).sum(argumentCaptor.capture());
        assertArrayEquals(new int[] {1, 2, 3}, argumentCaptor.getValue());
    }

    @Test
    public void testCaptureMultipleArguments() {
        BusinessImpl spy = spy(business);
        spy.sum(new int[] {1, 2, 3});
        spy.sum(new int[] {4, 5, 6});
        ArgumentCaptor<int[]> argumentCaptor = ArgumentCaptor.forClass(int[].class);
        verify(spy, times(2)).sum(argumentCaptor.capture());

        List<int[]> allValues = argumentCaptor.getAllValues();
        assertArrayEquals(new int[] {1, 2, 3}, allValues.get(0));
        assertArrayEquals(new int[] {4, 5, 6}, allValues.get(1));
    }
}
