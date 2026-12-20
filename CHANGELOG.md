# Changelog

## 0.5.7-SNAPSHOT — Catajomb

Initial standalone Java 21 / LWJGL 3 release renamed to **Catajomb** (ported from CatacombGL 0.5.7).

### Added
- Java 21 + Maven + LWJGL 3 port of CatacombGL supporting *The Catacomb Abyss* (v1.12, v1.13 shareware, v1.24).
- Vulkan 1.1+ default rendering backend with `--opengl` fallback.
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
- Sprite transparency rendering as black rectangles in Classic Mode (fixed source-over / destination-preserving alpha blending in Vulkan, added alpha discard in `catacomb.frag`, and fixed OpenGL offscreen FBO blit alpha handling).
