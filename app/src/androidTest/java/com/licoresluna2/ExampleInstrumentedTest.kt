package com.licoresluna2

import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.licoresluna2.views.HomeActivity
import com.licoresluna2.views.LoginActivity
import org.hamcrest.CoreMatchers.containsString
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    @Before
    fun clearPreviousSession() {
        // Asegura que no haya una sesión guardada que salte LoginActivity automáticamente
        val app = ApplicationProvider.getApplicationContext<LicoresLunaApp>()
        app.sessionManager.clearSession()
    }

    @Test
    fun loginScreen_displaysRequiredFieldsAndButton() {
        ActivityScenario.launch(LoginActivity::class.java).use {
            onView(withId(R.id.ivLogo)).check(matches(isDisplayed()))
            onView(withId(R.id.etEmail)).check(matches(isDisplayed()))
            onView(withId(R.id.etPassword)).check(matches(isDisplayed()))
            onView(withId(R.id.btnLogin)).check(matches(isDisplayed()))
        }
    }

    @Test
    fun loginScreen_emptyEmailShowsValidationError() {
        ActivityScenario.launch(LoginActivity::class.java).use {
            onView(withId(R.id.btnLogin)).perform(click())

            onView(withId(R.id.tvMessage))
                .check(matches(isDisplayed()))
                .check(matches(withText(containsString("Por favor ingresa tu correo electrónico."))))
        }
    }

    @Test
    fun loginScreen_invalidEmailFormatShowsValidationError() {
        ActivityScenario.launch(LoginActivity::class.java).use {
            onView(withId(R.id.etEmail)).perform(replaceText("correo-invalido"), closeSoftKeyboard())
            onView(withId(R.id.etPassword)).perform(replaceText("123456"), closeSoftKeyboard())
            onView(withId(R.id.btnLogin)).perform(click())

            onView(withId(R.id.tvMessage))
                .check(matches(isDisplayed()))
                .check(matches(withText(containsString("El formato del correo electrónico no es válido."))))
        }
    }

    @Test
    fun homeScreen_displaysMenuCardsAndLogoutButton() {
        ActivityScenario.launch(HomeActivity::class.java).use {
            onView(withId(R.id.btnLogout)).check(matches(isDisplayed()))
            onView(withId(R.id.cardSale)).check(matches(isDisplayed()))
            onView(withId(R.id.cardProducts)).check(matches(isDisplayed()))
            onView(withId(R.id.cardQuickSale)).check(matches(isDisplayed()))
            onView(withId(R.id.cardSummary)).check(matches(isDisplayed()))
        }
    }
}