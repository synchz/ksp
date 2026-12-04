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

// TEST PROCESSOR: JvmNameValueArgumentCasesProcessor
// EXPECTED:
// MainKotlin @WithOrdinary: a = valueA, b = 1
// MainKotlin @ExplicitVararg: v = [p, q]
// MainKotlin @OmittedVararg: n = 1, v = []
// MainKotlin @ExplicitDefault: d = explicit
// LibKotlin @WithOrdinary: a = valueA, b = 1
// LibKotlin @ExplicitVararg: v = [p, q]
// LibKotlin @OmittedVararg: n = 1, v = []
// LibKotlin @ExplicitDefault: d = explicit
// END
// MODULE: annotations
// FILE: Annotations.kt
annotation class WithOrdinary(@get:JvmName("newA") val a: String, val b: Int)

annotation class ExplicitVararg(@get:JvmName("newV") vararg val v: String)

annotation class OmittedVararg(val n: Int, @get:JvmName("newV") vararg val v: String)

annotation class ExplicitDefault(@get:JvmName("newD") val d: String = "default")

// MODULE: lib(annotations)
// FILE: LibKotlin.kt
@WithOrdinary(a = "valueA", b = 1)
@ExplicitVararg("p", "q")
@OmittedVararg(n = 1)
@ExplicitDefault(d = "explicit")
class LibKotlin

// MODULE: main(lib, annotations)
// FILE: MainKotlin.kt
@WithOrdinary(a = "valueA", b = 1)
@ExplicitVararg("p", "q")
@OmittedVararg(n = 1)
@ExplicitDefault(d = "explicit")
class MainKotlin
