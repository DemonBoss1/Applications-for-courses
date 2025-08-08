// 1. Объявление пакета и импорты
package com.example.core_network

// 2. Импорт необходимых классов и библиотек
import com.example.core_network.api.CourseApi
import com.squareup.moshi.Moshi
//import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.test.runTest
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import kotlin.test.assertTrue
import kotlin.test.assertEquals

// 3. Указываем, что тест будет запускаться с JUnit4
@RunWith(JUnit4::class)
class CourseApiTest {
    // 4. Объявляем MockWebServer для имитации API
    private lateinit var mockWebServer: MockWebServer

    // 5. Объявляем интерфейс API, который будем тестировать
    private lateinit var api: CourseApi

    // 6. Компаньон-объект для констант
    companion object {
        // 7. Тестовые данные в формате JSON
        private const val MOCK_COURSES_JSON = """
        {
            "courses": [
                {
                    "id": 100,
                    "title": "Java-разработчик с нуля",
                    "text": "Освойте backend-разработку...",
                    "price": "999",
                    "rate": "4.9",
                    "startDate": "2024-05-22",
                    "hasLike": false,
                    "publishDate": "2024-02-02"
                }
            ]
        }
        """
    }

    // 8. Метод, выполняемый перед каждым тестом
    @Before
    fun setup() {
        // 9. Инициализируем MockWebServer
        mockWebServer = MockWebServer()

        // 10. Создаем Moshi с поддержкой Kotlin-классов
        val moshi = Moshi.Builder()
//            .add(KotlinJsonAdapterFactory()) // 11. Добавляем адаптер для Kotlin
            .build()

        // 12. Создаем Retrofit клиент для тестов
        api = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/")) // 13. Базовый URL мок-сервера
            .addConverterFactory(MoshiConverterFactory.create(moshi)) // 14. Конвертер Moshi
            .build()
            .create(CourseApi::class.java) // 15. Создаем реализацию API
    }

    // 16. Сам тестовый метод
    @Test
    fun `test getCourses returns valid data`() = runTest {
        // 17. Настраиваем мок-ответ сервера
        mockWebServer.enqueue(
            MockResponse()
                .setBody(MOCK_COURSES_JSON) // 18. Устанавливаем тестовые данные
                .setResponseCode(200) // 19. Устанавливаем код ответа 200 (OK)
        )

        // 20. Вызываем тестируемый метод API
        val response = api.getCourses()

        // 21. Проверяем, что ответ успешный
        assertTrue(response.isSuccessful)

        // 22. Проверяем количество курсов в ответе
        assertEquals(1, response.body()?.courses?.size)

        // 23. Проверяем название первого курса
        assertEquals("Java-разработчик с нуля", response.body()?.courses?.first()?.title)
    }

    // 24. Метод, выполняемый после каждого теста
    @After
    fun tearDown() {
        // 25. Останавливаем мок-сервер
        mockWebServer.shutdown()
    }
}