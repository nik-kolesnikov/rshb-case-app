package com.nikkolesnikov.rosselhoz_case.data

import com.nikkolesnikov.rosselhoz_case.domain.Game
import com.nikkolesnikov.rosselhoz_case.domain.Partner
import com.nikkolesnikov.rosselhoz_case.domain.Reward
import com.nikkolesnikov.rosselhoz_case.repos.GameRepository

class MockGameRepositoryImpl: GameRepository {
    override suspend fun getGame(): Game {
        return Game(
            listOf(
                Reward(
                    id = 1,
                    name = "Промокод на месяц подписки",
                    description = "Пользуйтесь сервисами Плюса бесплатно 1 месяц, затем - за 399₽ в месяц",
                    partner = Partner.YandexPlus,
                    promoCode = "PROMOID1YAPL",
                ),
                Reward(
                    id = 2,
                    name = "Промокод на 3 месяца подписки",
                    description = "Пользуйтесь сервисами Плюса бесплатно 3 месяца, затем - за 399₽ в месяц",
                    partner = Partner.YandexPlus,
                    promoCode = "PROMOID2YAPL",
                ),
                Reward(
                    id = 3,
                    name = "Промокод на 6 месяцев подписки",
                    description = "Слушайте Музыку 6 месяцев бесплатно, затем - за 299₽ в месяц",
                    partner = Partner.VkMusic,
                    promoCode = "PROMOID3VKMU",
                ),
                Reward(
                    id = 4,
                    name = "Промокод на 9 месяцев подписки",
                    description = "Слушайте Музыку 9 месяцев бесплатно, затем - за 299₽ в месяц",
                    partner = Partner.VkMusic,
                    promoCode = "PROMOID4VKMU",
                ),
                Reward(
                    id = 5,
                    name = "Абонемент на спорткомплекс \"Политехник\" на полгода",
                    description = "Вы получили возможность бесплатно заниматься спортом в лучшем зале Томска в течение полугода!",
                    partner = Partner.TPU,
                    promoCode = "PROMOID5TPU",
                ),
                Reward(
                    id = 6,
                    name = "Бесплатное проживание в общежитии 3 месяца",
                    description = "Вы освобождаетесь от платы за общагу на 3 месяца! Редкая удача!",
                    partner = Partner.TPU,
                    promoCode = "PROMOID6TPU",
                ),
                Reward(
                    id = 7,
                    name = "Бесплатная подписка Пакет и 300 баллов",
                    description = "Получите бесплатную подписку на 3 месяца и 300 баллов на карту лояльности",
                    partner = Partner.Paket,
                    promoCode = "PROMOID7PAKE",
                ),
                Reward(
                    id = 8,
                    name = "60 минут бесплатных поездок",
                    description = "Катайтесь на самокатах бесплатно первую половину часа. Активируйте в приложении",
                    partner = Partner.Whoosh,
                    promoCode = "PROMOID9WHOOSH",
                ),
                Reward(
                    id = 9,
                    name = "Брендированный свитшот ТПУ",
                    description = "Заберите стильный мерч в главном корпусе университета при предъявлении промокода",
                    partner = Partner.TPU,
                    promoCode = "PROMOID9TPUMERCH",
                ),
            )
        )
    }
}