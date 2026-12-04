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
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.symbol.KSAnnotated

class JvmNameValueArgumentCasesProcessor(override val apiFeatures: ApiFeatures) : AbstractTestProcessor() {
    private val results = mutableListOf<String>()

    override fun process(resolver: Resolver): List<KSAnnotated> {
        listOf("MainKotlin", "LibKotlin").forEach { className ->
            val annotated = resolver.getClassDeclarationByName(className)!!
            listOf("WithOrdinary", "ExplicitVararg", "OmittedVararg", "ExplicitDefault").forEach { annotationName ->
                val annotation = annotated.annotations.single { it.shortName.asString() == annotationName }
                // Sorted by name so that the result does not depend on the order of the arguments.
                val arguments = annotation.arguments
                    .sortedBy { it.name?.asString() }
                    .joinToString { "${it.name?.asString()} = ${it.value}" }
                results.add("$className @$annotationName: $arguments")
            }
        }
        return emptyList()
    }

    override fun toResult(): List<String> {
        return results
    }
}
