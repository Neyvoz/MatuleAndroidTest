package com.sparko.data

import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Order
import com.sparko.matule.domain.OrderRepository
import com.sparko.network.OrderApi
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class NetworkOrderRepository(private val api: OrderApi) : OrderRepository {
    override suspend fun createOrder(order: Order): DataResult<Unit> {
        return try {
            api.createOrder(order.toDto(), PREFER_RETURN_MINIMAL)
            DataResult.Success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: IOException) {
            DataResult.Error(ErrorType.NETWORK)
        } catch (e: HttpException) {
            val type = if (e.code() == 401 || e.code() == 403) {
                ErrorType.UNAUTHORIZED
            } else {
                ErrorType.SERVER
            }
            DataResult.Error(type)
        } catch (e: SerializationException) {
            DataResult.Error(ErrorType.UNKNOWN)
        } catch (e: Exception) {
            DataResult.Error(ErrorType.UNKNOWN)
        }
    }

    companion object {
        const val PREFER_RETURN_MINIMAL = "return=minimal"
    }
}