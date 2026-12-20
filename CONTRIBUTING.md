# Contributing to Catajomb

Thank you for your interest in contributing to **Catajomb**!

## Development Setup

1. Install **JDK 21+** and **Maven 3.9+**.
2. Clone the repository and run the test suite:
   ```bash
   mvn test
   ```
3. Run the game locally (requires original game data, not included in this repository):
   ```bash
   mvn exec:java
   ```
   Use `-Dexec.args="--opengl"` to test the OpenGL fallback backend.

## Shaders

If you modify any GLSL shader under `src/main/resources/shaders/`, recompile the corresponding `.spv` binary with `glslc` before submitting a pull request:

```bash
glslc -fshader-stage=vertex src/main/resources/shaders/catacomb.vert -o src/main/resources/shaders/catacomb.vert.spv
glslc -fshader-stage=fragment src/main/resources/shaders/catacomb.frag -o src/main/resources/shaders/catacomb.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=vertex src/main/resources/shaders/catacomb_rt.vert -o src/main/resources/shaders/catacomb_rt.vert.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_rt.frag -o src/main/resources/shaders/catacomb_rt.frag.spv
```

## Guidelines

- Keep changes focused and add or update JUnit 5 tests in `src/test/java/org/catajomb/` where practical.
- Never commit copyrighted DOS game data files (`*.ABS`, `*.EGA`, `*.AUD`, etc.), logs, or local config/save files.
- Ensure `mvn test` passes before opening a pull request.
- Test both Vulkan and `--opengl` rendering paths when changing renderer or UI code.

## Licensing

All new contributions must be licensed under the **GNU General Public License v3.0 or later** (see [LICENSE](LICENSE)). Any third-party code must use a GPL-compatible license.
