<div align="center">

# Nimmerland Origins

An independent project by **Esmae** to bring Origins gameplay to Nimmerland SMP in a single NeoForge mod.

`Pre-alpha` · `Minecraft 1.21.1` · `NeoForge 21.1.265` · `Java 21`

[**Project vision**](#project-vision) · [**Compatibility targets**](#compatibility-targets) · [**Development status**](#development-status) · [**License and credits**](#license-and-credits)

</div>

> [!NOTE]
> **Planning and upstream review.** No playable release is available yet. The versions below are development targets.

## Project vision

Preserve the original Origins gameplay experience on modern NeoForge in one installable JAR, rather than replace it with a different race system.

- **Origins Core:** original origins, powers, drawbacks, selection interface and commands.
- **Classes:** independent class selection and profession-related abilities.
- **Accessibilities:** original tools and mechanics for managing origin limitations.
- **Expanded Foods:** dietary compatibility with additional food and drink.
- **Integrated resources:** textures, models, translations, recipes and datapack content bundled with the mod.

## Upstream references

| Project | Reference version | Attribution / source |
| --- | --- | --- |
| Origins (Forge) | 1.20.1-1.10.0.9 | Apace; Forge port by EdwinMindcraft, [upstream repository](https://github.com/EdwinMindcraft/origins-architectury) |
| Origins: Classes (Forge) | 1.2.1 | LimonBlaze; original work by Apace, [upstream repository](https://github.com/LimonBlaze/origins-classes-forge) |
| Origins: Accessibilities | 0.9991 (Minecraft 1.16.5) | LimonBlaze, [upstream repository](https://github.com/LimonBlaze/origins-accessibilities) |
| Origins Expanded Foods | 3.1 | Original author and distribution license pending verification |

These are reference inputs, not claims that their code has already been integrated. See [third-party notices](THIRD_PARTY_NOTICES.md) for attribution and licensing status.

## Compatibility targets

| Component | Target |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.265 |
| Java | 21 |
| Installation | Client and dedicated server |
| Cobblemon | 1.8.4 integration testing |
| MCA Reborn | 7.8.1 integration testing |

Preserving vanilla player skins and the server's configured spawn is a design requirement. Existing Origins identifiers, datapack schemas and gameplay semantics should be retained wherever technically feasible. External dependencies remain subject to audit.

## Development status

| Milestone | Status |
| --- | --- |
| Repository and documentation | Established |
| Upstream archive metadata review | Initial review complete |
| Source and license audit | Pending |
| NeoForge build foundation | Planned |
| Origins / Apoli / Calio migration | Planned |
| Classes integration | Planned |
| Accessibilities integration | Planned |
| Expanded Foods and resource migration | Planned |
| Client and dedicated server tests | Planned |
| Unified alpha JAR | Not available |

## Development and release policy

The planned distribution is a single JAR with built-in resources and data. A successful build alone will not establish gameplay compatibility. Releases will require testing origin selection, powers, class selection, food restrictions, persistence, multiplayer synchronization and interactions with the Nimmerland modpack.

No installation instructions or build artifacts are available yet. Do not install legacy reference JARs on NeoForge 1.21.1.

## Contributions

Use [Issues](https://github.com/eslithquinn-ux/NIMM-Origins/issues) for proposals and reproducible bug reports. Contributions should preserve upstream behavior, document intentional changes and respect third-party licenses.

## License and credits

Original Nimmerland contributions are intended to be MIT-licensed. Third-party components retain their applicable licenses and copyright notices. No unverified third-party assets are authorized for redistribution by this README.

Created by Esmae for Nimmerland SMP. This is an independent community port, not an official release of Origins or its add-ons.

Related project: [Project Nimmermore](https://github.com/eslithquinn-ux/Project-Nimmermore).


*One World. One Community. Endless Stories.*
