# coil-imagegetter

Loads images for Html rendering in Android using [Coil](https://coil-kt.github.io/coil/)

[![Build](https://github.com/Commit451/coil-imagegetter/actions/workflows/ci.yml/badge.svg)](https://github.com/Commit451/coil-imagegetter/actions/workflows/ci.yml)
[![Maven Central](https://img.shields.io/maven-central/v/com.commit451/coilimagegetter.svg?label=Maven%20Central)](https://central.sonatype.com/artifact/com.commit451/coilimagegetter)

## Dependency

Add `mavenCentral()` to your dependency repositories, then use the latest published version:

```kotlin
dependencies {
    implementation("com.commit451:coilimagegetter:3.0.1")
}
```

## Usage
When rendering HTML, you will need to provide an `Html.ImageGetter`, which you can use `CoilImageGetter` or a subclass in order to load image references:
```kotlin
val imageGetter = CoilImageGetter(textView)
val html = ...
val spanned = Html.fromHtml(this, Html.FROM_HTML_MODE_LEGACY, imageGetter)
textView.text = spanned
```
For advanced usage, you can also specify your own `ImageLoader` and source modifier. See the class docs for more.

License
--------

    Copyright 2022 Commit 451

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
