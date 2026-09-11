package com.nikkolesnikov.rosselhoz_case.domain

data class Reward(
    val id: Int,
    val name: String,
    val description: String,
    val partner: Partner,
    val promoCode: String
)

enum class Partner(
    val partnerName: String
) {
    TPU("Томский Политех"),
    YandexPlus("Плюс от Яндекса"),
    VkMusic("VK Музыка"),
    Paket("Пакет от Х5"),
    Whoosh("Whoosh")
}
