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

// TEST PROCESSOR: JvmNameValueArgumentUnrenamedProcessor
// EXPECTED:
// MainExplicit: a = valueA, d = 1, v = [p, q]
// MainOmitted: a = valueA, d = 42, v = []
// LibExplicit: a = valueA, d = 1, v = [p, q]
// LibOmitted: a = valueA, d = 42, v = []
// END
// MODULE: annotations
// FILE: Plain.kt
annotation class Plain(val a: String, val d: Int = 42, vararg val v: String)

// MODULE: lib(annotations)
// FILE: Lib.kt
@Plain("valueA", 1, "p", "q")
class LibExplicit

@Plain("valueA")
class LibOmitted

// MODULE: main(lib, annotations)
// FILE: Main.kt
@Plain("valueA", 1, "p", "q")
class MainExplicit

@Plain("valueA")
class MainOmitted
