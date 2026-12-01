/*
 * Copyright 2026 Google LLC
 * Copyright 2010-2026 JetBrains s.r.o. and Kotlin Programming Language contributors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.devtools.ksp.processor

import com.google.devtools.ksp.ApiFeatures
import com.google.devtools.ksp.getClassDeclarationByName
import com.google.devtools.ksp.getDeclaredProperties
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSType
import com.google.devtools.ksp.symbol.Origin

/**
 * For each annotation class named in the processor input, logs the resolved type and `isVararg` of every
 * primary constructor parameter, and the resolved type of the property of the same name.
 *
 * Each line is labelled `source` or `dependency` based on the declaration's [Origin], so the same annotation
 * declared in the main module and in a compiled library module can be compared side by side.
 *
 * Types are rendered by declaration simple name and type arguments only; projection variance is omitted so the
 * output reflects whether a type is the vararg element type or an array of it.
 */
class VarargAnnotationParameterTypeProcessor(
    val classNames: List<String>,
    override val apiFeatures: ApiFeatures,
) : AbstractTestProcessor() {
    private val results = mutableListOf<String>()

    override fun toResult(): List<String> = results

    override fun process(resolver: Resolver): List<KSAnnotated> {
        classNames.forEach { className ->
            val decl = resolver.getClassDeclarationByName(className)!!
            val label = when (decl.origin) {
                Origin.KOTLIN -> "source"
                Origin.KOTLIN_LIB -> "dependency"
                else -> decl.origin.name
            }
            val properties = decl.getDeclaredProperties().associateBy { it.simpleName.asString() }
            decl.primaryConstructor!!.parameters.forEach { param ->
                val name = param.name!!.asString()
                results.add(
                    "$label $className: parameter $name: ${param.type.resolve().render()}, " +
                        "isVararg: ${param.isVararg}"
                )
                results.add("$label $className: property $name: ${properties[name]?.type?.resolve()?.render()}")
            }
        }
        return emptyList()
    }

    private fun KSType.render(): String = buildString {
        append(declaration.simpleName.asString())
        if (arguments.isNotEmpty()) {
            append(arguments.joinToString(", ", prefix = "<", postfix = ">") { it.type?.resolve()?.render() ?: "*" })
        }
        if (isMarkedNullable) {
            append("?")
        }
    }
}
