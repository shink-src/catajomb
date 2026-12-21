# Catajomb

**Catajomb** is a Java 21 + LWJGL 3 source port of **Catacomb 3-D** and the **Catacomb Adventure** series, derived from Arno Ansems's [CatacombGL](https://github.com/ArnoAnsems/CatacombGL).

## Supported Games

All four Catacomb 3-D games (7 versions) are supported:

- **Catacomb 3-D: The Descent** (v1.00 Big Box and v1.22 GOG Catacombs Pack) — includes the authentic framed control panel menu (extended with Catajomb video/ray-tracing options), persistent high scores (`CONFIG.C3D`), and the built-in *Skull 'n' Bones* minigame.
- **The Catacomb Abyss** (v1.12 shareware, v1.13 shareware, and v1.24 registered).
- **The Catacomb Armageddon** (v1.02).
- **The Catacomb Apocalypse** (v1.01).

## Features

- **Vulkan renderer (default)** with an `--opengl` fallback backend.
- **Optional hardware-assisted Vulkan Path Tracing** (Video Menu → `Path Tracing`, same Vulkan 1.2 ray-query requirements):
  - Multi-bounce Monte Carlo global illumination (2 SPP × 3 bounces per pixel) with diffuse color bleeding and GGX glossy reflections on water and stone (matte grass and dirt).
  - Soft area-light Next-Event Estimation shadows for the player lantern, dynamic projectiles/explosions, and emissive sky/lightning ceilings.
  - Albedo demodulation, temporal reprojection with variance clamping, multi-scale À-Trous wavelet spatial denoising (`RT Denoising`: `Off` / `Standard` / `High`), linear HDR volumetric fog with Interleaved Gradient Noise, ACES filmic tone mapping, and exact depth output for additive explosion effects.
- **Optional hardware-assisted Vulkan Ray Tracing** (`VK_KHR_ray_query` + `VK_KHR_acceleration_structure` + Vulkan 1.2 `bufferDeviceAddress`):
  - Configurable **RT Denoising** (`Off` / `Standard` / `High`) shared across both Ray Tracing and Path Tracing: temporally jittered ambient occlusion, variance-clamped temporal accumulation, multi-scale À-Trous wavelet filtering on demodulated lighting (keeping EGA / Scale2x / Scale4x textures sharp), and 16-/24-step IGN volumetric fog.
  - Ray-traced point-light shadows and hemisphere ambient occlusion.
  - Ray-traced floor reflections on water and stone surfaces.
  - Procedural 3×3 Sobel wall normal maps and surface relief specular lighting.
  - Organic matte grass and dirt floor rendering without tile seams or mirror glare.
  - Volumetric fog and light scattering halos with wall-occluded forward scattering.
- **Dynamic lighting & explosions**: Player shots, X-weapon projectiles, and exploding walls emit dynamic lights; projectile impacts trigger dramatic additive explosions and screen-space lens flares.
- **Visual & HUD options**:
  - Normal or Double wall height with vertical texture repetition (no stretching).
  - Pixel-scale texture upscaling (`Off`, `Scale2x`, `Scale4x`).
  - Resizable bottom-centered status bar (`Normal`, `Medium`, `Small`) showing the 3D view on both sides.
  - **Classic Mode** preset to match the original retro presentation.
- **Audio**: Nuked OPL3 AdLib music and sound-effect synthesis.
- **Widescreen & controls**: Configurable FOV, mouse/keyboard controls, multiple automap styles, and uncapped frame rate.

## Requirements

- **JDK 21+**
- **Maven 3.9+**
- **GPU / Drivers**:
  - Vulkan 1.1+ capable GPU/driver (Vulkan 1.2 with `VK_KHR_ray_query` and `VK_KHR_acceleration_structure` for hardware ray tracing), **or** OpenGL via `--opengl`.
- **Optional**: `glslc` (shaderc) if you modify the GLSL shaders under `src/main/resources/shaders/`.
- **Original game data** (not included):
  - *The Catacomb Abyss* shareware v1.13 (freely available online, e.g. via the Internet Archive), or
  - *Catacombs Pack* from [GOG.com](https://www.gog.com/game/catacombs_pack).

## Build & Run

Run unit tests:

```bash
mvn test
```

Package the JAR:

```bash
mvn package
```

Run with Vulkan (default):

```bash
mvn exec:java
```

Run with OpenGL fallback:

```bash
mvn exec:java -Dexec.args="--opengl"
```

Pass additional game arguments via `-Dexec.args`, for example:

```bash
mvn exec:java -Dexec.args="--abyss_sw13"
```

### Recompiling Shaders

Precompiled SPIR-V shaders are included in `src/main/resources/shaders/`. After editing any `.vert` or `.frag` source, recompile them with `glslc`:

```bash
glslc -fshader-stage=vertex src/main/resources/shaders/catacomb.vert -o src/main/resources/shaders/catacomb.vert.spv
glslc -fshader-stage=fragment src/main/resources/shaders/catacomb.frag -o src/main/resources/shaders/catacomb.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=vertex src/main/resources/shaders/catacomb_rt.vert -o src/main/resources/shaders/catacomb_rt.vert.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_rt.frag -o src/main/resources/shaders/catacomb_rt.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_pt.frag -o src/main/resources/shaders/catacomb_pt.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_rt_mrt.frag -o src/main/resources/shaders/catacomb_rt_mrt.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=vertex src/main/resources/shaders/catacomb_pt_post.vert -o src/main/resources/shaders/catacomb_pt_post.vert.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_pt_temporal.frag -o src/main/resources/shaders/catacomb_pt_temporal.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_pt_atrous.frag -o src/main/resources/shaders/catacomb_pt_atrous.frag.spv
glslc --target-env=vulkan1.2 -fshader-stage=fragment src/main/resources/shaders/catacomb_pt_display.frag -o src/main/resources/shaders/catacomb_pt_display.frag.spv
```

## Command-Line Options

| Option | Description |
| --- | --- |
| `--abyss` | Skip the selector and launch *Catacomb Abyss* v1.24 (registered) |
| `--abyss_sw12` | Launch *Catacomb Abyss* v1.12 (shareware) |
| `--abyss_sw13` | Launch *Catacomb Abyss* v1.13 (shareware) |
| `--descent` | Skip the selector and launch *Catacomb 3-D: The Descent* v1.22 |
| `--cat3d_100` | Launch *Catacomb 3-D* v1.00 |
| `--armageddon` | Launch *Catacomb Armageddon* v1.02 |
| `--apocalypse` | Launch *Catacomb Apocalypse* v1.01 |
| `--opengl` | Use the OpenGL backend instead of Vulkan |
| `--ini <file>` | Load/store configuration from `<file>` |
| `--log <file>` | Write log output to `<file>` |
| `--savedir <dir>` | Store saved games in `<dir>` |

## Configuration & Controls

- Configuration and Catacomb 3-D high score (`CONFIG.C3D`) paths:
  - **Linux**: `~/.config/Catajomb/` (`Catajomb.ini`, `CONFIG.C3D`)
  - **Windows**: `%APPDATA%\Catajomb\` (`Catajomb.ini`, `CONFIG.C3D`)
  - **macOS**: `~/Library/Application Support/Catajomb/` (`Catajomb.ini`, `CONFIG.C3D`)
- Movement, turning, and action keys can be customized in the in-game menu.
- Reserved keys: `ESC` (menu), `F1`–`F10` (shortcuts such as `F3` save / `F4` load / `F5` quicksave / `F6` quickload), number keys (scrolls), `Backspace` (cheats), and `~` (log).
- Default automap key: `O`.

## License

Catajomb is licensed under the **GNU General Public License v3.0 or later** — see [LICENSE](LICENSE) and [doc/licenses/](doc/licenses/) for details.

## Credits

- **Arno Ansems** — creator of [CatacombGL](https://github.com/ArnoAnsems/CatacombGL), from which this port is derived.
- **Id Software** & **Softdisk Publishing** — original developers of *Catacomb 3-D* and the *Catacomb Adventure* series.
- **Flatrock Software** — released the original Catacomb game sources under GPLv2.
- **NY00123** — [ReflectionHLE](https://github.com/ReflectionHLE/ReflectionHLE) audio/music design.
- **Nuke.YKT** & **Tony Gies** — Nuked OPL3 emulator.
- **LWJGL** — Lightweight Java Game Library 3.
