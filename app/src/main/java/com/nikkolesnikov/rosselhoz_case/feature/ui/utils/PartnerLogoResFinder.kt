package com.nikkolesnikov.rosselhoz_case.feature.ui.utils

import com.nikkolesnikov.rosselhoz_case.R
import com.nikkolesnikov.rosselhoz_case.domain.Partner

fun Partner.logoRes(): Int {
    return when (this) {
        Partner.TPU -> R.drawable.tpu_logo
        Partner.YandexPlus -> R.drawable.yaplus_logo
        Partner.VkMusic -> R.drawable.vkmusic_logo
        Partner.Paket -> R.drawable.paket_logo
        Partner.Whoosh -> R.drawable.whoosh_logo
    }
}