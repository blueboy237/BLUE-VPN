# BLUE VPN

An original Android VPN app starter with a privacy-focused dashboard and server-location picker.

## Current status

This is a UI preview, not a working VPN. It does not create a VPN connection, encrypt traffic, or contact the sample server locations. The Connect button explains that no connection is started. A production VPN requires a configured VPN protocol/tunnel engine, operated server endpoints, and secure provisioning of user credentials and keys.

## Android project

Open this repository in Android Studio and sync the Gradle project. The app uses the Android SDK and Android Gradle Plugin; no third-party runtime libraries are currently used.

## Next implementation steps

1. Choose and operate the VPN protocol and server infrastructure.
2. Integrate a mobile tunnel engine and Android's VPN consent/service lifecycle.
3. Replace the preview locations with authenticated, real server configuration.
4. Add privacy, account, and connection-error flows before public release.
