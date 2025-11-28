import ExpoModulesCore

public class ExpoQtAnalyticsExpoModule: Module {
  public func definition() -> ModuleDefinition {
    Name("ExpoQtAnalyticsExpo")

    Function("multiply") { (a: Double, b: Double) in
      return a * b
    }
  }
}
