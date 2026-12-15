package com.sparko.data

import com.sparko.matule.domain.DataResult
import com.sparko.matule.domain.ErrorType
import com.sparko.matule.domain.Product
import com.sparko.matule.domain.ProductRepository
import com.sparko.network.ProductApi
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import java.io.IOException
import kotlin.coroutines.cancellation.CancellationException

class NetworkProductRepository(private val api: ProductApi) : ProductRepository {
    override suspend fun getProducts(): DataResult<List<Product>> {
        return try {
            val list = api.getProducts()
            DataResult.Success(list.map { it.toDomain() })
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
}