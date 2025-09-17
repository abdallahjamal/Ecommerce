package com.abood.ecommerce.data.repository.ecommerce

import com.abood.ecommerce.data.remote.api.ApiService
import com.abood.ecommerce.data.remote.mapper.toDomain
import com.abood.ecommerce.domain.model.order.Order
import com.abood.ecommerce.domain.repository.ecommerce.OrdersRepository
import javax.inject.Inject


class OrdersRepositoryImpl @Inject constructor(
    private val api: ApiService
) : OrdersRepository {

    override suspend fun getOrders(token: String): Result<List<Order>> {
        return try {
            val response = api.getOrders("Bearer $token")
            if (response.success) {
                Result.success(response.data.map { it.toDomain() })
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getOrderById(orderId: String,token: String): Result<Order> {
        return try {
            val response = api.getOrderById(orderId,"Bearer $token")
            if (response.success) {
                Result.success(response.data.toDomain())
            } else {
                Result.failure(Exception(response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun createOrder(token: String): Result<Order> {
        return try {
            val response = api.createOrder("Bearer $token")
            if (response.success) {
                Result.success(response.data!!.toDomain())
            } else {
                Result.failure(Exception(response.errors?.error ?: response.message))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
