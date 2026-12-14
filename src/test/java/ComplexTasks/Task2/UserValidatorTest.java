package ComplexTasks.Task2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class UserValidatorTest {
    User user;
    UserValidator validator;
    @BeforeEach
    void setup(){
        validator = new UserValidator();
        validator.setValidationEnabled(true);
    }

    //name tests
    @Test
    void testNullName(){
        user = new User(null,44,"asd@mail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid name"));
    }
    @Test
    void testEmptyName(){
        user = new User("",32,"valid@mail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid name"));
    }
    @Test
    void testLowerCaseName(){
        user = new User("danil",42,"valid1@mail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid name"));
    }
    @Test
    void testDigitFirstLetterName(){
        user = new User("1danil",42,"valid1@mail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid name"));
    }
    @Test
    void testEmptySpaceFirstLetterName(){
        user = new User(" danil",42,"valid1@mail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid name"));
    }
    @Test
    void testValidName(){
        user = new User("Nick",22,"twt@gmail.com");
        assertTrue(validator.validateUser(user));
    }

    //age tests
    @Test
    void testBelowAge(){
        user = new User("Nick",17,"twt@gmail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid age"));
    }
    @Test
    void testBottomRangeAge(){
        user = new User("Nick",18,"twt@gmail.com");
        assertTrue(validator.validateUser(user));
    }
    @Test
    void testMiddleRangeAge(){
        user = new User("Nick",65,"twt@gmail.com");
        assertTrue(validator.validateUser(user));
    }
    @Test
    void testTopRangeAge(){
        user = new User("Nick",100,"twt@gmail.com");
        assertTrue(validator.validateUser(user));
    }
    @Test
    void testHigherAge(){
        user = new User("Nick",101,"twt@gmail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid age"));

    }
    //email tests
    @Test
    void testNullEmail() {
        user = new User("Nick", 50, null);
        InvalidUserException ex = assertThrows(InvalidUserException.class, () -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid email"));
    }
    @Test
    void testInvalidEmail1(){
        user = new User("Nick",50,"twt@@gmail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid email"));

    }
    @Test
    void testInvalidEmail2(){
        user = new User("Nick",50,"twtgmail.com");
        InvalidUserException ex = assertThrows(InvalidUserException.class,() -> validator.validateUser(user));
        assertTrue(ex.getMessage().contains("Invalid email"));

    }
    @Test
    void testValidEmail(){
        user = new User("Nick",50,"twt@gmail.com");
        assertTrue(validator.validateUser(user));

    }

    //test flag is disabled
    @Test
    void testDisabledFlag(){
        validator.setValidationEnabled(false);
        user = new User("nick",10,"bad");
        assertTrue(validator.validateUser(user));

    }
}
