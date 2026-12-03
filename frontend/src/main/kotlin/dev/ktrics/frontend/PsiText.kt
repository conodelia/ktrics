package dev.ktrics.frontend

import com.intellij.psi.PsiElement

/**
 * Safe PSI source text. [PsiElement.getText] is `@Nullable` for synthetic / light / stub nodes
 * (Java record accessors, compact constructors, compiled stubs). Kotlin's platform-type read
 * `element.text` throws `getText(...) must not be null` and aborts the whole analyze (sysexits 70).
 */
fun PsiElement.psiText(): String = text ?: ""
