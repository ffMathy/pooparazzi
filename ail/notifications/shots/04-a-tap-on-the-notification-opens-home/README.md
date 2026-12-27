# Notifications · a tap on the notification opens Home

✅ **Holds.** With a sleep running and its "Asleep" notification (since 2:19 AM) in the shade, tapping the notification closed the shade and opened the app on Home, which reads "Asleep", 1 m, 2:19 AM, with the Woke up button.

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: a tap on the notification opens Home
Given a running sleep, and its notification in the shade
When the parent taps the notification
Then the app opens on Home, reading "Asleep"
```

**Test data**

- a running sleep since 2:19 AM, with its notification in the shade, left by the node's earlier scenario

**Steps** (1)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

**The screen it ended on**, after: click at 130,114

<img src="final.png" width="512" alt="a tap on the notification opens Home: the final screen">
