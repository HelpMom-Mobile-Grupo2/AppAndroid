package com.helpmom.mother.navigation

object Routes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val BODY = "body"
    const val ASSISTANT = "assistant"
    const val LEARNING = "learning"
    const val LOGIN = "login"
    const val TERMS = "terms"
    const val PREGNANCY_SETUP = "pregnancy_setup"
    const val PROFILE = "profile"
    const val INVITE_PARTNER = "invite_partner"
    const val SYMPTOM = "symptom"
    const val ALERT = "alert"
    const val SUCCESS = "success/{title}/{message}"

    fun success(title: String, message: String) =
        "success/${android.net.Uri.encode(title)}/${android.net.Uri.encode(message)}"
}