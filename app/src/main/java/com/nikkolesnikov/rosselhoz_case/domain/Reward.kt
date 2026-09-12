package com.nikkolesnikov.rosselhoz_case.domain

import kotlinx.serialization.Serializable

@Serializable
data class Reward(
    val id: Int,
    val name: String,
    val description: String,
    val partner: Partner,
    val promoCode: String
)

@Serializable
enum class Partner(
) {
    TPU(),
    YandexPlus(),
    VkMusic(),
    Paket(),
    Whoosh()
}
