# Equipment Hover Stats

A RuneLite plugin that shows what you lose by removing a worn item. Hover any item in the
equipment tab (or the bank's worn-equipment tab) and a tooltip lists the bonus changes from
taking it off, in the same style as the Item Stats plugin.

- Removing a weapon compares against fighting unarmed, so attack speed changes are shown.
- Weight shows as a reduction (configurable).
- Optional "show current value" mode: `Stab: 14 (-14)`.

Item Stats still adds its own weight-only tooltip on worn items; turn off its **Show weight**
option if you don't want both.

## Developing

```
./gradlew run     # launches RuneLite with the plugin loaded (developer mode)
./gradlew test
```

Hover detection and tooltip formatting are adapted from RuneLite's built-in Item Stats plugin
(BSD 2-Clause).
