# Villager Trade Inspector

Villager Trade Inspector is a **client-side** Fabric mod that helps evaluate enchanted book trades with villagers. When you open the trading screen, it displays a price rating for the selected offer.

## Features

- Displays an arrow and a `MIN`, `OK`, or `HIGH` label next to an emerald.
- Marks max-level enchantments with a golden star.
- Adds the emerald price and rating to the book's tooltip.
- For books with multiple enchantments, uses the worst price rating; the star appears if at least one enchantment is at max level.

## How the Rating Is Calculated

The mod estimates a price range for each enchantment based on its level. For treasure enchantments, the thresholds are doubled, up to a maximum of 64 emeralds.

- `MIN`: the price is at or below the theoretical minimum threshold.
- `OK`: the price is within the first third of the range between the minimum and maximum thresholds.
- `HIGH`: the price exceeds that range.

The rating is informational and does not change trades or villager behavior.

## Installation

Install **Minecraft 26.3**, **Java 25 or later**, **Fabric Loader 0.20.1 or later**, and **Fabric API**. Copy the mod's `.jar` file into the `mods` folder of your Fabric profile and launch the game.

Since this is a client-side mod, install it on the client; no server changes are required.

## License

Released under the CC0-1.0 license; see `LICENSE` for details.
