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

// TEST PROCESSOR: JvmNameValueArgumentProcessor
// EXPECTED:
// MainKotlin: a = a
// MainJava: newA = a
// LibKotlin: a = a
// LibJava: newA = a
// END
// MODULE: annotations
// FILE: MyAnnotation.kt
annotation class MyAnnotation(@get:JvmName("newA") val a: String)

// MODULE: lib(annotations)
// FILE: LibKotlin.kt
@MyAnnotation(a = "a")
class LibKotlin

// FILE: LibJava.java
@MyAnnotation(newA = "a")
public class LibJava {}

// MODULE: main(lib, annotations)
// FILE: MainKotlin.kt
@MyAnnotation(a = "a")
class MainKotlin

// FILE: MainJava.java
@MyAnnotation(newA = "a")
public class MainJava {}
