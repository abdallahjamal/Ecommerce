package com.abood.ecommerce.data.remote.mapper

import com.abood.ecommerce.data.remote.dto.ecommerce.cart.CartDataWrapperDto
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.CartItemDto
import com.abood.ecommerce.data.remote.dto.ecommerce.cart.TotalPriceDto
import com.abood.ecommerce.data.remote.dto.ecommerce.category.CategoryDto
import com.abood.ecommerce.data.remote.dto.ecommerce.coupon.AppliedCouponDto
import com.abood.ecommerce.data.remote.dto.ecommerce.coupon.CouponData
import com.abood.ecommerce.data.remote.dto.ecommerce.order.OrderDto
import com.abood.ecommerce.data.remote.dto.ecommerce.order.OrderItemDto
import com.abood.ecommerce.data.remote.dto.ecommerce.product.ProductDto
import com.abood.ecommerce.data.remote.dto.ecommerce.product.RatingDto
import com.abood.ecommerce.data.remote.dto.ecommerce.review.ReviewDto
import com.abood.ecommerce.domain.model.cart.Cart
import com.abood.ecommerce.domain.model.cart.CartItem
import com.abood.ecommerce.domain.model.cart.TotalPrice
import com.abood.ecommerce.domain.model.category.Category
import com.abood.ecommerce.domain.model.coupon.Coupon
import com.abood.ecommerce.domain.model.order.Order
import com.abood.ecommerce.domain.model.order.OrderItem
import com.abood.ecommerce.domain.model.order.OrderUi
import com.abood.ecommerce.domain.model.product.Product
import com.abood.ecommerce.domain.model.product.Rating
import com.abood.ecommerce.domain.model.review.Review

fun CategoryDto.toDomain() = Category(
    name = name,
    slug = slug
)

fun ProductDto.toDomain() = Product(
    id = product_id,
    name = name,
    slug = slug,
    description = description,
    price = price.toDouble(),
    stock = stock,
    thumbnail = thumbnail,
    category = category_detail.toDomain(),
    tags = tags,
    detailUrl = detail_url,
    rating = rating.toDomain()
)

fun RatingDto.toDomain() = Rating(
    average = average,
    count = count
)

fun CartItemDto.toDomain(): CartItem {
    return CartItem(
        product = product.toDomain(),
        quantity = quantity,
        totalPrice  = total_price
    )
}


// Mapper
fun CouponData.toDomain(): Coupon {
    return Coupon(
        detail = this.detail,
        discount = this.discount
    )
}

fun AppliedCouponDto.toDomain(): Coupon {
    return Coupon(
        detail = code,
        discount = discount.toDouble()
    )
}

fun TotalPriceDto.toDomain(): TotalPrice {
    return TotalPrice(
        withoutDiscount = without_discount,
        withDiscount = with_discount
    )
}


fun CartDataWrapperDto.toDomain(): Cart {
    return Cart(
        items = items?.map { it.toDomain() } ?: emptyList(),
        coupon = coupon?.toDomain(),
        totalPrice = total_price?.toDomain()
            ?: TotalPrice(0.0, 0.0)
    )
}


fun OrderDto.toDomain(): Order {
    return Order(
        orderId = order_id,
        user = user,
        quantity = quantity,
        orderDate = order_date,
        items = order_items.map { it.toDomain() },
        originalPrice = original_price.toDoubleOrNull() ?: 0.0,
        totalPrice = total_price.toDoubleOrNull() ?: 0.0,
        coupon = coupon,
        discount = discount.toDoubleOrNull() ?: 0.0,
        status = status
    )
}


fun OrderItemDto.toDomain(): OrderItem {
    return OrderItem(
        product = product.toDomain(),
        quantity = quantity,
        price = price.toDoubleOrNull() ?: 0.0
    )
}


fun OrderDto.toUi(): OrderUi {
    return OrderUi(
        id = order_id,
        date = order_date.substring(0, 10), // "2025-08-26"
        status = status,
        total = total_price.toDoubleOrNull() ?: 0.0
    )
}

fun ReviewDto.toDomain(): Review {
    return Review(
        id = id,
        user = user,
        rating = rating,
        comment = comment,
        created = created
    )
}
