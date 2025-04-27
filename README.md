# handoff-receipts

## The problem

A courier confirms who they are when collecting a high-value parcel from a pickup point. Outdoor light and moving vehicles are the norm. Use a longer cooldown so one slow capture does not count as three attempts.

## What this does

Logs every decision for the couriers to an append-only file, with no images, and can purge by age.

`AuditLog` appends one JSON line per decision (time, person id, similarity, liveness, outcome) to the app's private storage, rotates the file by size, and offers `purgeOlderThan(days)`. Images are never written; the log stores numbers and ids only.

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

## Try it

1. `app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android.
2. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`.
3. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
4. Use a physical device; liveness needs a real camera.
5. Identify a few photos, then watch the history fill. *Purge* removes old entries.

## FAQ

**Does it need a backend?**
Not to decide. You only need one if you want the handoff recorded centrally, which is what the sync project does.

**Why no images in the log?**
You rarely need them to answer what happened, and you really do not want to store them if you can avoid it.

## More from FaceOnLive

When you outgrow a single on-device check, [idv-agent](https://github.com/faceonlive/idv-agent) is the FaceOnLive reference for the complete identity-verification flow. More on-device and server SDKs are at https://solutions.faceonlive.si.
