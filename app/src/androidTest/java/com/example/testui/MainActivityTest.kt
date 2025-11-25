package com.example.testui

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun changeTextOnButtonClick() {
        // Vérifier le texte initial
        onView(withId(R.id.tvText)).check(matches(withText("Hello World!")))
        
        // Pause pour visualiser
        Thread.sleep(2000)

        // Cliquer sur le bouton
        onView(withId(R.id.btnClickMe)).perform(click())

        // Pause pour visualiser le changement
        Thread.sleep(2000)

        // Vérifier que le texte a changé
        onView(withId(R.id.tvText)).check(matches(withText("Button Clicked!")))

        // Cliquer à nouveau sur le bouton
        onView(withId(R.id.btnClickMe)).perform(click())
        
        // Pause pour visualiser
        Thread.sleep(2000)

        // Vérifier que le texte reste le même
        onView(withId(R.id.tvText)).check(matches(withText("Button Clicked!")))
    }
}
