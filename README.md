# Nimmerland Origins

> One World. One Community. Endless Stories.

An independent, unified Origins port by **Esmae**, developed for Nimmerland SMP.

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-green) ![NeoForge](https://img.shields.io/badge/NeoForge-21.1.265-orange) ![Java](https://img.shields.io/badge/Java-21-blue) ![Status](https://img.shields.io/badge/Status-Pre--alpha-yellow)

**Development status:** Alpha. Not tested in game yet; do not put it on the live server until it has been.

## What it is

Nimmerland Origins is one JAR that gives the server the full Origins experience on NeoForge 1.21.1:

- **Origins core and classes:** provided by [NeoOrigins](https://github.com/CyberDay1/NeoOrigins) (MIT), bundled inside our JAR. Turn on `classic_mode` in `config/neoorigins/content.toml` for exactly the original Origins origins and Origins: Classes classes, or leave it off for NeoOrigins' larger set. Origins can be re-picked with the **Orb of Origin** / **Orb of Class**.
- **Accessibilities:** Umbrella, Diving and Landwalking Helmets, Chainmembrane armor, craftable chainmail and the Flying Protection enchantment, ported from Origins: Accessibilities.
- **Nimmerland origins:** our own origins. First up: **Bird of Paradise**.

### Accessibilities items

| Item | Recipe | What it does |
| --- | --- | --- |
| Umbrella | Phantom membranes around a stick | Hold it to keep rain and sun off (Blazeborn, Enderian, Phantom...). Soaks up rain; a Soaked Umbrella dries on its own. Dye it like leather. |
| Diving Helmet | Copper, glass, dried kelp | Water Breathing underwater. Slowly fills and turns into a Landwalking Helmet. |
| Landwalking Helmet | Fill a Diving Helmet (or use a full water cauldron) | Lets water-breathers (Merling) breathe on land. Slowly drains back into a Diving Helmet, or empty it into a cauldron. |
| Chainmembrane armor | Chains and phantom membranes | Chainmail protection with extra toughness. Counts as light armor, so Elytrians can wear it. |
| Chainmail armor | Chains and iron nuggets | Vanilla chainmail becomes craftable. |
| Flying Protection | Treasure enchantment for helmets | Less damage from flying into walls. |

### Bird of Paradise

Lord of the skies and ancestor of the Avians. Flaps its wings (jump in mid-air, 3 flaps per landing) and glides without an elytra, takes no fall or crash damage, hits 50% harder while gliding, walks a bit faster and is immune to Slowness. Can't swim, and can't fly in water or rain (an umbrella keeps the rain off).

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
| Source and license audit | Done (see notices) |
| NeoForge build foundation | Done |
| Origins engine | Provided by bundled NeoOrigins |
| Classes | Provided by NeoOrigins (classic mode) |
| Accessibilities | Ported, untested in game |
| Bird of Paradise | Done, untested in game |
| More NIMM origins, Blessings, Cobblemon tie-ins | Planned |
| Expanded Foods | Blocked: license unverified |
| Client and dedicated server tests | Planned |
| Unified alpha JAR | Built by CI, untested |

## Development and release policy

The planned distribution is a single JAR with built-in resources and data. A successful build alone will not establish gameplay compatibility. Releases will require testing origin selection, powers, class selection, food restrictions, persistence, multiplayer synchronization and interactions with the Nimmerland modpack.

Builds come from GitHub Actions (the `nimmerland-origins` artifact of each run). The JAR already contains NeoOrigins, so do not install NeoOrigins separately. Do not install legacy reference JARs on NeoForge 1.21.1.

To build locally: `gradle build`. Without access to the Modrinth maven, use `gradle build -PbundleNeoOrigins=false` and put NeoOrigins next to the JAR yourself.

## Contributions

Use [Issues](https://github.com/eslithquinn-ux/Nimmerland-Origins/issues) for proposals and reproducible bug reports. Contributions should preserve upstream behavior, document intentional changes and respect third-party licenses.

## License and credits

Original Nimmerland contributions are intended to be MIT-licensed. Third-party components retain their applicable licenses and copyright notices. No unverified third-party assets are authorized for redistribution by this README.

Created by Esmae for Nimmerland SMP. This is an independent community port, not an official release of Origins or its add-ons.

Related project: [Project Nimmermore](https://github.com/eslithquinn-ux/Project-Nimmermore).
