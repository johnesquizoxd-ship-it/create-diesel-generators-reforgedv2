# Phase 8 — Remote build pipeline

Added a GitHub Actions workflow that runs the Gradle build on an Ubuntu runner with
Temurin Java 21. It supports manual runs (`workflow_dispatch`), pushes to `main`/`master`,
and pull requests. Build JARs, reports, and test results are uploaded as an artifact.

This phase does not claim a successful build. The local environment could not download
Gradle 8.14.3 because `services.gradle.org` was unreachable (`UnknownHostException`).
The workflow is intended to obtain the first real build result in an online CI environment.

After the first run:
1. If successful, download the artifact and inspect the produced JAR.
2. If failed, use the first meaningful compiler or dependency-resolution error to fix
   the project before adding more gameplay systems.
3. Only after a clean build should the JAR be smoke-tested in a separate Minecraft instance.
