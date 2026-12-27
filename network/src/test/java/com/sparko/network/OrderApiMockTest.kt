package com.sparko.network

import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

class OrderApiMockTest {
    private lateinit var server: MockWebServer
    private lateinit var api: OrderApi

    @Before
    fun setUp() {
        server = MockWebServer()
        server.start()
        val json = Json { ignoreUnknownKeys = true }
        api = Retrofit.Builder()
            .baseUrl(server.url("/rest/v1/"))
            .client(OkHttpClient())
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(OrderApi::class.java)
    }

    @After
    fun tearDown() {
        server.shutdown()
    }

    @Test
    fun createOrderSendsPostWithMinimalPreferAndReturns201() = kotlinx.coroutines.runBlocking {
        server.enqueue(MockResponse().setResponseCode(201))

        api.createOrder(
            OrderRequestDto(total = 1000, items = listOf(OrderItemDto(id = 1, qty = 2))),
            "return=minimal",
        )

        val request = server.takeRequest()
        assertEquals("POST", request.method)
        assertEquals("/rest/v1/orders", request.path)
        assertEquals("return=minimal", request.getHeader("Prefer"))
    }

    @Test
    fun createOrderWithServerErrorThrowsHttpException() = kotlinx.coroutines.runBlocking {
        server.enqueue(
            MockResponse()
                .setResponseCode(400)
                .setBody("""{"code":400,"error_code":"invalid_request"}""")
        )

        try {
            api.createOrder(
                OrderRequestDto(total = 1000, items = listOf(OrderItemDto(id = 1, qty = 2))),
                "return=minimal",
            )
            throw AssertionError("ожидали HttpException")
        } catch (e: retrofit2.HttpException) {
            assertEquals(400, e.code())
        }
    }
}