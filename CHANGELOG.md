# Changelog

## 0.5.7-SNAPSHOT — Catajomb

Initial standalone Java 21 / LWJGL 3 release renamed to **Catajomb** (ported from CatacombGL 0.5.7).

### Added
- Support for all remaining Catacomb games ported from CatacombGL:
  - *Catacomb 3-D: The Descent* (v1.00 Big Box and v1.22 GOG), including the authentic framed control panel menu (extended with Catajomb dynamic lighting, wall height, texture upscaling, and ray-tracing options), high scores persistence (`CONFIG.C3D`), and the *Skull 'n' Bones* minigame.
  - *The Catacomb Armageddon* (v1.02) including DOS save conversion and game detection.
  - *The Catacomb Apocalypse* (v1.01) including DOS save conversion and game detection.
- Quicksave (`F5`) and Quickload (`F6`) support using a dedicated `quicksave.sav` slot per game.
- Java 21 + Maven + LWJGL 3 port of CatacombGL supporting *The Catacomb Abyss* (v1.12, v1.13 shareware, v1.24).
- Vulkan 1.1+ default rendering backend with `--opengl` fallback.
- Optional hardware-assisted Vulkan **Path Tracing** rendering option (`pathtracing`, multi-pass `VK_KHR_ray_query` pipeline):
  - Multi-bounce Monte Carlo global illumination (2 SPP × 3 bounces) with soft area-light NEE shadows, sky/lightning ceiling emission, diffuse color bleeding, and GGX glossy reflections on water/stone (matte grass/dirt).
  - Temporal reprojection with disocclusion checks and 3×3 variance clamping into ping-pong history buffers.
  - Multi-scale 5×5 À-Trous wavelet spatial denoising, Interleaved Gradient Noise volumetric fog, ACES filmic tone mapping, and exact `gl_FragDepth` output for accurate explosion depth testing.
- Configurable **RT Denoising** option (`rtdenoising`: `Off` / `Standard` / `High`, reset to `Off` in Classic Mode) shared across both Ray Tracing and Path Tracing:
  - Golden-ratio temporally jittered hemisphere AO in the new 4-MRT ray-tracing pass (`catacomb_rt_mrt.frag`).
  - Multi-scale 5×5 À-Trous wavelet filter (`catacomb_pt_atrous.frag`) operating on demodulated lighting so EGA / Scale2x / Scale4x textures remain sharp.
  - Configurable temporal accumulation length (`12`–`24` frames) and 16-/24-step IGN volumetric fog.
- Optional hardware-assisted Vulkan Ray Tracing (`VK_KHR_ray_query` + `VK_KHR_acceleration_structure` + Vulkan 1.2 `bufferDeviceAddress`):
  - Ray-traced dynamic light shadows and hemisphere ambient occlusion.
  - Ray-traced water and damp stone floor reflections.
  - Procedural 3×3 Sobel wall normal maps and Blinn-Phong specular highlights.
  - Volumetric fog and wall-occluded light scattering halos.
  - Organic matte grass and dirt floor rendering without tile seams or wind animation.
- Dynamic lighting for standard shots, X-weapon projectiles, and exploding walls.
- Dramatic additive impact explosions with screen-space lens flares.
- Double wall height option with vertical texture repetition (no texture stretching).
- Pixel-scale texture upscaling (`Off`, `Scale2x`, `Scale4x`).
- Resizable bottom-centered status bar (`Normal`, `Medium`, `Small`).
- Nuked OPL3 AdLib audio synthesis.
- GitHub CI workflow, issue templates, PR template, and documentation.

### Fixed
- `ArrayIndexOutOfBoundsException` in `Level.isActorVisibleForPlayer` when actors or projectiles approach/leave level boundaries; clamped visibility and fog-of-war tile queries and stopped projectiles at map edges.
- Sprite transparency rendering as black rectangles in Classic Mode (fixed source-over / destination-preserving alpha blending in Vulkan, added alpha discard in `catacomb.frag`, and fixed OpenGL offscreen FBO blit alpha handling).
