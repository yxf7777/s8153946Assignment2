import com.example.s8153946assignment2.util.LoginValidator
import org.junit.Assert.*
import org.junit.Test

class LoginValidatorTest {

    @Test
    fun `login succeeds with valid credentials`() {
        val result = LoginValidator.validateLogin("rocky", "8153946")
        assertTrue(result)
    }

    @Test
    fun `login fails with empty username`() {
        val result = LoginValidator.validateLogin("", "8153946")
        assertFalse(result)
    }

    @Test
    fun `login fails with short password`() {
        val result = LoginValidator.validateLogin("rocky", "123")
        assertFalse(result)
    }
}

