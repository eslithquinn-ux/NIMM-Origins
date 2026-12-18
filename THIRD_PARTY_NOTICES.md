# Third-party notices

Nimmerland Origins' own code and data are MIT-licensed (see [LICENSE](LICENSE)). The components below keep their own licenses and copyright notices. Full license texts are in [licenses/](licenses/) and are packaged into the JAR.

## Bundled

| Component | Used for | License | Source |
| --- | --- | --- | --- |
| NeoOrigins by CyberDay1 (includes work by apace100) | Origins engine, origin/class selection, Orb of Origin, original origins and classes (classic mode). Bundled unmodified inside our JAR with NeoForge Jar-in-Jar. | MIT, [licenses/NeoOrigins-LICENSE.txt](licenses/NeoOrigins-LICENSE.txt) | https://github.com/CyberDay1/NeoOrigins |
| Origins: Accessibilities by LimonBlaze | Umbrella, Diving/Landwalking Helmets, Chainmembrane armor, chainmail recipes, Flying Protection: textures, umbrella model, recipes and gameplay values. Code rewritten for NeoForge 1.21.1. | MIT, [licenses/origins-accessibilities-LICENSE.txt](licenses/origins-accessibilities-LICENSE.txt) | https://github.com/LimonBlaze/origins-accessibilities (branch 1.19.2, commit 24d9e62) |

### Changes to Origins: Accessibilities

- Ported from Forge 1.19.2 to NeoForge 1.21.1 (data components, armor-material registry, data-driven enchantment).
- Umbrella and Landwalking Helmet hook into NeoOrigins through its `neoorigins:umbrellas` tag and the air supply instead of Apoli powers.
- Umbrella: any colour keeps out both rain and sun (the original needed a dark dye for sun). A fully soaked umbrella turns into a Soaked Umbrella that stops working until it dries.
- Chainmembrane armor toughness is 2 (the original's 4 beat netherite).
- Dropped: Water Resistance / Sunscreen / Fresh Air effects and potions, the strict-diet option, Create goggles support (planned for later).

## Reference only (nothing copied)

| Project | Notes |
| --- | --- |
| Origins (Forge) 1.20.1 by Apace / EdwinMindcraft | Superseded by NeoOrigins' classic mode. |
| Origins: Classes by LimonBlaze | Covered by NeoOrigins' classic mode. |
| Origins Expanded Foods 3.1 | Author and license unverified. Nothing from it may be redistributed until permission is confirmed. |
| Cisco's Fantasy Medieval RPG origins (e.g. Bird of Paradise) | Gameplay ideas only. NIMM versions are written from scratch with our own JSON, text and art. |
