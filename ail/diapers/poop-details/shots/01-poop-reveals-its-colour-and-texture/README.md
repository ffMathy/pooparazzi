# PoopDetails · poop reveals its colour and texture

✅ **Holds.** it held when it was last performed

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: poop reveals its colour and texture
Given the Diaper sheet opened now
When the parent ticks Poop
Then "Colour" offers Yellow, Green, Brown, Black, Red and Pale, and "Texture" offers Watery, Seedy, Mushy, Formed and Hard
And none of them is picked, and no hint shows
```

**Test data**

- none: the scenario starts from the app as it opens

**Steps** (0)

The agent took no action: it judged the screen the app opened on.

**The screen it ended on**

<img src="final.png" width="585" alt="poop reveals its colour and texture: the final screen">
