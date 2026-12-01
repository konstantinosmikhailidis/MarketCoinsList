package com.example.marketcoinslist.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline

// Gemini Dark Theme Colors
val Primary = Color(0xFF0B0A1C)
val BackgroundDark = Color(0xFF0B0A1A)         // Глубокий темно-синий/графитовый холст экрана
val SurfaceDark = Color(0xFF1A172C)            // Фон карточек монет и контейнера Market Stats
val SurfaceHighlightDark = Color(0xFF272240)   // Подсветка активных чипов (7D), табов и рамок
val BorderSubtleDark = Color(0xFF6366F1) // Тонкие разделители и обводки карточек

val Secondary = Color(0xFF475569)

// Акценты и бренд
val PrimaryNeon = Color(0xFF4E75FF)            // Основной акцент: активные кнопки, градиентные переходы
val SecondaryNeon = Color(0xFF22D3EE)          // Неоновый циан: верхняя граница графика, акцентный glow

// Текст и контраст
val OnPrimary = Color(0xFFF4F4F2)
val TextSurface = Color(0xFF9592A5)        // Главные заголовки, тикеры, крупные цены ($75,738.00)
val TextSurfaceVariant = Color(0xFF8679C1)      // Второстепенный текст: названия сетей, подписи лейблов
val TextTertiaryDark = Color(0xFF64748B)       // Неактивные табы таймфреймов (24H, 30D, 1Y), иконки поиска
val Outline = Color(0xFF252237)       // Неактивные табы таймфреймов (24H, 30D, 1Y), иконки поиска

// Трейдинговые индикаторы (Green / Red)
val ProfitGreen = Color(0xFF10B981)            // Рост цен, положительные бейджи (+0.05%), восходящий график
val ProfitGreenContainer = Color(0xFF063726)   // Полупрозрачный/приглушенный фон бейджа процента роста
val LossRed = Color(0xFFEF4444)                // Падение цен, отрицательный процент, спарклайны падения
val LossRedContainer = Color(0xFF381519)       // Фон бейджа процента падения

// Рейтинги и закладки
val StarActive = Color(0xFFFBBF24)             // Активная звезда в Watchlist (Tether, избранное)
val StarInactive = Color(0xFF475569)           // Контур неактивной звезды