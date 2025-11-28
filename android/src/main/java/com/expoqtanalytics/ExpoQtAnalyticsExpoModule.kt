package com.expoqtanalytics

import expo.modules.kotlin.modules.Module
import expo.modules.kotlin.modules.ModuleDefinition

class ExpoQtAnalyticsExpoModule : Module() {
  override fun definition() = ModuleDefinition {
    Name("ExpoQtAnalyticsExpo")

    Function("multiply") { a: Double, b: Double ->
      a * b
    }
  }
}
