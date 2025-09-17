package com.abood.ecommerce.data.remote.mapper

import com.abood.ecommerce.data.remote.dto.auth.UserDto
import com.abood.ecommerce.data.remote.dto.auth.login.TokenDto
import com.abood.ecommerce.domain.model.Token
import com.abood.ecommerce.domain.model.User

fun UserDto.toDomain(): User {
    return User(
        username = username,
        firstName = first_name,
        lastName = last_name,
        email = email,
        phoneNumber = phone_number,
        profilePic = profile_pic
    )
}

fun TokenDto.toDomain(): Token {
    return Token(access, refresh)
}
