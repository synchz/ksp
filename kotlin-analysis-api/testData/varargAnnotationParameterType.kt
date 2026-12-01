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

// The vararg parameter type is expected to be the element type (String) for both the source and the
// dependency declaration, matching vararg.kt where vararg function parameters resolve to String in both.
// The property type is expected to be Array<String> in both cases.
// TEST PROCESSOR: VarargAnnotationParameterTypeProcessor
// PROCESSOR INPUT: main.VarargAnnotation, lib.VarargAnnotation
// EXPECTED:
// source main.VarargAnnotation: parameter strings: String, isVararg: true
// source main.VarargAnnotation: property strings: Array<String>
// dependency lib.VarargAnnotation: parameter strings: String, isVararg: true
// dependency lib.VarargAnnotation: property strings: Array<String>
// END

// MODULE: lib
// FILE: lib/VarargAnnotation.kt
package lib

annotation class VarargAnnotation(vararg val strings: String)

// MODULE: main(lib)
// FILE: main/VarargAnnotation.kt
package main

annotation class VarargAnnotation(vararg val strings: String)
