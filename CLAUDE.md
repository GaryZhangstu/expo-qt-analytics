# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a React Native library for Qt analytics, built with `create-react-native-library`. It provides native analytics functionality for both iOS and Android platforms through a cross-platform native module architecture.

## Development Commands

### Library Development
```bash
# Install dependencies
yarn install

# Build the library
yarn prepare

# Run tests
yarn test

# Type checking
yarn typecheck

# Lint code
yarn lint

# Clean build artifacts
yarn clean

# Release new version
yarn release
```

### Example App Development
```bash
# Run example app on iOS
yarn example ios

# Run example app on Android
yarn example android

# Start Metro bundler for example app
yarn example start

# Build example app for iOS
yarn example build:ios

# Build example app for Android
yarn example build:android
```

## Architecture

### Cross-Platform Native Module Structure
The library uses a three-layer architecture:

1. **TypeScript Layer** (`src/index.tsx`): Provides the JavaScript API and handles native module linking with proper error messages
2. **iOS Native Layer** (`ios/`): Swift implementation with Objective-C++ bridge
3. **Android Native Layer** (`android/`): Kotlin implementation

### Key Files
- `src/index.tsx:20` - Main API entry point with native module proxy
- `ios/ExpoQtAnalytics.swift` - iOS Swift implementation
- `android/src/main/java/com/expoqtanalytics/ExpoQtAnalyticsModule.kt` - Android Kotlin implementation
- `example/src/App.tsx` - Example usage demonstrating the library

### Build System
- Uses `react-native-builder-bob` for library compilation
- Outputs to `lib/` directory with both ES modules and TypeScript definitions
- Turbo monorepo configuration for build orchestration
- Yarn workspaces for dependency management

## Development Workflow

### Adding New Native Methods
1. Add method signature to TypeScript layer in `src/index.tsx`
2. Implement iOS method in `ios/ExpoQtAnalytics.swift`
3. Implement Android method in `android/src/main/java/com/expoqtanalytics/ExpoQtAnalyticsModule.kt`
4. Update example app to demonstrate usage
5. Run tests and ensure builds pass

### Testing Changes
1. Make changes to library code
2. Run `yarn prepare` to rebuild library
3. Test in example app with `yarn example ios` or `yarn example android`
4. Run `yarn test` to ensure tests pass
5. Run `yarn lint` to check code style

### Release Process
The library uses `release-it` with conventional changelog:
- Commits should follow conventional format (feat:, fix:, chore:, etc.)
- Run `yarn release` to create a new release
- This will bump version, create git tag, and publish to npm

## Current State
Currently implements only a placeholder `multiply` method. The library is ready for implementing actual Qt analytics functionality.