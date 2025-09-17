package com.abood.ecommerce.data.remote.dto.ecommerce

import kotlinx.serialization.Serializable

@Serializable
data class MetaDto(
    val pagination: PaginationDto
)