package com.trendinggithubrepo.utils

import androidx.compose.ui.graphics.Color
import com.trendinggithubrepo.ui.theme.CppColor
import com.trendinggithubrepo.ui.theme.GoColor
import com.trendinggithubrepo.ui.theme.JavaColor
import com.trendinggithubrepo.ui.theme.JavaScriptColor
import com.trendinggithubrepo.ui.theme.KotlinColor
import com.trendinggithubrepo.ui.theme.OtherLanguageColor
import com.trendinggithubrepo.ui.theme.PythonColor
import com.trendinggithubrepo.ui.theme.RustColor
import com.trendinggithubrepo.ui.theme.SwiftColor
import com.trendinggithubrepo.ui.theme.TypeScriptColor


object LanguageMapper {
    fun languageColor(language: String?): Color {
        return when (language?.lowercase()) {
            "kotlin" -> KotlinColor
            "java" -> JavaColor
            "swift" -> SwiftColor
            "javascript" -> JavaScriptColor
            "typescript" -> TypeScriptColor
            "python" -> PythonColor
            "go" -> GoColor
            "rust" -> RustColor
            "c++" -> CppColor
            else -> OtherLanguageColor
        }
    }

}