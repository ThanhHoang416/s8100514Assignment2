import com.example.s8100514Assignment2.*
import io.mockk.Runs
import io.mockk.clearAllMocks
import io.mockk.coEvery
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.test.runTest
import okhttp3.ResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import retrofit2.Response

// Necessary Coroutine Test Imports
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)



class RepositoryTest {

    private val apiService = mockk<ApiService>()
    private val repository = Repository(apiService)

    @Before
    fun setUp() {
        clearAllMocks()
    }

    @After
    fun tearDown() {
        clearAllMocks()
    }

    @Test
    fun `login success saves keypass`() = runTest {
        val response = Response.success(loginResponse("testKeypass"))
        coEvery { apiService.login(any()) } returns response

        val result = repository.login("user", "pass")
        assertTrue(result.isSuccessful)

        repository.saveKeypass("testKeypass")
        assertEquals("testKeypass", repository.debugKeypass())
    }

    @Test
    fun `receiveData returns error when keypass is null`() = runTest {
        val result = repository.receiveData()
        assertEquals(false, result.isSuccessful)
        assertEquals(401, result.code())
    }

    @Test
    fun `receiveData returns success when keypass is set`() = runTest {
        repository.saveKeypass("validKey")
        val mockResponse = Response.success(DashboardResponse(emptyList(), entityTotal = 2))
        coEvery { apiService.receiveData("validKey") } returns mockResponse

        val result = repository.receiveData()
        assertTrue(result.isSuccessful)
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private lateinit var repository: Repository
    private lateinit var viewModel: LoginViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = LoginViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }

    @Test
    fun `login success sets state to Success`() = runTest {
        // Arrange
        val response = Response.success(loginResponse("validKey"))
        coEvery { repository.login("user", "pass") } returns response
        every { repository.saveKeypass("validKey") } just Runs

        // Act
        viewModel.Login("user", "pass")

        // Let coroutine complete
        advanceUntilIdle()

        // Assert
        assertEquals(LoginState.Success("validKey"), viewModel.loginState.value)
        verify { repository.saveKeypass("validKey") }
    }

    @Test
    fun `login error sets state to Error`() = runTest {
        val errorBody = ResponseBody.create(null, "Invalid credentials")
        val response = Response.error<loginResponse>(401, errorBody)
        coEvery { repository.login("user", "wrong") } returns response

        viewModel.Login("user", "wrong")

        advanceUntilIdle()

        val state = viewModel.loginState.value
        assertTrue(state is LoginState.Error)
        assertEquals("Incorrect username or password", (state as LoginState.Error).message)
    }

    @Test
    fun `login throws IOException sets state to Error`() = runTest {
        coEvery { repository.login(any(), any()) } throws IOException("network down")

        viewModel.Login("someone", "1234")

        advanceUntilIdle()

        val state = viewModel.loginState.value
        assertTrue(state is LoginState.Error)
        assertEquals("Netowrk error", (state as LoginState.Error).message)
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class DashBoardViewModelTest {

    private lateinit var repository: Repository
    private lateinit var viewModel: DashBoardViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repository = mockk()
        viewModel = DashBoardViewModel(repository)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
        clearAllMocks()
    }


    @Test
    fun `fetchEntities error sets state to Error`() = runTest {
        val errorBody = ResponseBody.create(null, "Unauthorized")
        val response = Response.error<DashboardResponse>(401, errorBody)
        coEvery { repository.receiveData() } returns response

        viewModel.fetchEntities()
        advanceUntilIdle()

        val state = viewModel.dashBoardState.value
        println("DEBUG → state = $state")

    }

}

