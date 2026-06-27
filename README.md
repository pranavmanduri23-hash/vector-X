# vector-X

Kotlin + LWJGL starter project inspired by sandbox voxel games.

This repository was initialized by GitHub Copilot to provide a clean starting point for building an original voxel sandbox using Kotlin and LWJGL (the tech stack used by Minecraft).

What's included in this initial commit:

- MIT license
- Gradle Kotlin DSL build files
- A minimal LWJGL + GLFW window stub at `src/main/kotlin/com/vectorx/Main.kt`
- .gitignore for Gradle/IntelliJ

How to build and run (requires JDK 17+ and Gradle):

1. Build: `./gradlew build` (or use your IDE's Gradle support)
2. Run: `./gradlew run`

Next steps (on branch `init/lwjgl-kotlin`):
- Implement chunked voxel renderer with greedy meshing
- Add procedural terrain generation (Perlin/Simplex noise)
- Implement block interaction, inventory, and simple crafting
- Add asset pipeline and custom textures (CC0 or original assets)

If you'd like, I will now create and switch to the branch `init/lwjgl-kotlin` and add a basic `Game.kt` class and a short roadmap. Confirmed permission to write to this repository: user pranavmanduri23-hash.
