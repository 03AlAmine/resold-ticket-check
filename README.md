# resold-ticket-check — step-up check for attendees

Asks a attendee for a face check only when a risk rule fires, so most sessions are never interrupted.

Work in progress. Things move around between releases.

## Run it

The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`. Import the project in Android Studio. It builds with compileSdk 34 and minSdk 24. Plug in an arm64 phone and run the `app` configuration. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## Before you use this for real

- [ ] Get consent and write down how long you keep each attendee's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Gates peak in bursts. Throughput beats perfection, so keep the frame gap low and always have a manual lane.

## Credits

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.
