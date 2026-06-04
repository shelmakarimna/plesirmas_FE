package com.banyumas.tourism.utils

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.Rule
import org.junit.rules.TestRule

/**
 * Base class untuk semua unit tests
 */
@ExperimentalCoroutinesApi
abstract class BaseUnitTest {
    @get:Rule
    val instantExecutorRule: TestRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    protected fun setupCoroutineDispatchers() {
        Dispatchers.setMain(testDispatcher)
    }

    protected fun resetCoroutineDispatchers() {
        Dispatchers.resetMain()
    }
}

/**
 * Sample test untuk Repository
 */
class RepositoryTest : BaseUnitTest() {
    // Test cases akan ditulis di sini
}

/**
 * Sample test untuk ViewModel
 */
class ViewModelTest : BaseUnitTest() {
    // Test cases akan ditulis di sini
}

/**
 * Test data factory
 */
object TestDataFactory {
    fun createDummyWisata(id: Int = 1) = com.banyumas.tourism.model.Wisata(
        id = id,
        name = "Test Wisata",
        category = "Hutan",
        description = "Test description",
        longDescription = "Test long description",
        location = "Test Location",
        ticketPrice = 50000,
        rating = 4.5f,
        reviewCount = 100,
        imageUrl = "https://test.com/image.jpg",
        galleryImages = listOf("https://test.com/image1.jpg"),
        facilities = listOf("Toilet", "Parkir"),
        latitude = -7.0,
        longitude = 109.2
    )

    fun createDummyCategory(id: Int = 1) = com.banyumas.tourism.model.Category(
        id = id,
        name = "Test Category",
        icon = "🏔️"
    )

    fun createDummyPromo(id: Int = 1) = com.banyumas.tourism.model.Promo(
        id = id,
        title = "Test Promo",
        subtitle = "Test subtitle",
        imageUrl = "https://test.com/promo.jpg",
        discount = "50%"
    )

    fun createDummyUser(id: Int = 1) = com.banyumas.tourism.model.User(
        id = id,
        name = "Test User",
        email = "test@example.com",
        photoUrl = null
    )
}
