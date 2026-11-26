# TVSRaider XConnect

An independent Android companion application for the TVS Raider 125 XConnect.

## Current status

**Starter scaffold — UI prototype only.** The dashboard is a first-pass sport-themed screen.
Bluetooth scanning, GATT connection, protocol frames, telemetry decoding, ride storage and
navigation are not implemented yet.

## Architecture

- `ui`: screens and presentation state
- `bike`: BLE connection boundary, telemetry model and protocol boundary
- `rides`: ride tracking and summaries (planned)
- `records`: fuel and service records (planned)
- `navigation`: Google Maps notification integration (planned)
- `alerts`: speed, RPM and fuel alerts (planned)
- `data`: local persistence and backup (planned)

## Build

Open this directory in Android Studio with JDK 17 and Android SDK 35 installed.
The project uses Android Gradle Plugin 8.7.3. Android Studio can generate the Gradle wrapper
for the installed Gradle distribution.

## Disha reference and licensing

The Disha repository is a useful technical reference:
https://github.com/sameeramperera/Disha

At the time this scaffold was prepared, GitHub reports no declared licence for that repository.
A public repository is not automatically permission to copy, modify or redistribute its source.
This starter therefore contains an independently written architecture and UI scaffold, not
copied Disha source. Before incorporating Disha code, obtain permission or a licence from its
author. Preserve attribution and comply with any terms they provide.

TVS Raider and SmartXonnect are trademarks of TVS Motor Company. This is an unofficial,
independent project and is not affiliated with TVS.
