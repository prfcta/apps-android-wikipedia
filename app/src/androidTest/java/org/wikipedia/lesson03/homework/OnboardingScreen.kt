package org.wikipedia.lesson03.homework

import androidx.appcompat.widget.AppCompatImageView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.google.android.material.tabs.TabLayout
import org.wikipedia.R

val mainLogo = listOf(
    AppCompatImageView::class.java,
    R.id.imageViewCentered,
)

val mainDescription = listOf(
    AppCompatImageView::class.java,
    R.id.primaryTextView,
)

val addOrEditLanguagesButton = listOf(
    MaterialButton::class.java,
    R.id.addLanguageButton,
    R.string.onboarding_multilingual_add_language_text,
)

val languagesList = listOf(
    RecyclerView::class.java,
    R.id.languagesList,
)

val pageIndicator = listOf(
    TabLayout::class.java,
    R.id.view_onboarding_page_indicator,
)

val skipButton = listOf(
    MaterialButton::class.java,
    R.id.fragment_onboarding_skip_button,
    R.string.onboarding_skip,
)

val continueButton = listOf(
    MaterialButton::class.java,
    R.id.fragment_onboarding_forward_button,
    R.string.onboarding_continue,
)

val getStartedButton = listOf(
    MaterialButton::class.java,
    R.id.fragment_onboarding_done_button,
    R.string.onboarding_get_started,
)
