# SignInLink · the link in the email signs in

✅ **Holds.** With the Account screen reading "Check your email" for parent@example.com, opening the link in Mail on this phone brought up the consent "Back up to Google Firebase?" for parent@example.com. After "I agree", Home showed with its cloud icon spoken "Backed up · 11:11 AM" (the time of the backup, in the US phone's time format), and Settings › Account's row now reads "parent@example.com" over "Backed up · 11:11 AM".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: the link in the email signs in
Given the Account screen reading "Check your email" for parent@example.com
When the parent opens the link in the email on this phone
Then the consent asks "Back up to Google Firebase?" for parent@example.com
And after "I agree", Home, its cloud icon spoken "Backed up · 14:31" (the time of the backup), and Settings › Account's row reads "parent@example.com" over "Backed up · 14:31"
```

**Test data**

- typed “parent@example.com”
- the leftover session of parent@example.com, signed out from Settings › Account
- a new sign-in link requested for parent@example.com and opened from the phone's Mail
- consent to the backup given with "I agree"

**Steps** (13)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: click at 159,429<br>
   <img src="step-02.png" width="512" alt="step 2: after: click at 159,429">

3. after: click at 288,23<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 288,23">

4. after: click at 289,26<br>
   <img src="step-04.png" width="512" alt="step 4: after: click at 289,26">

5. after: click at 159,116<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 159,116">

6. after: click at 159,229<br>
   <img src="step-06.png" width="512" alt="step 6: after: click at 159,229">

7. after: type “parent@example.com” at 159,331<br>
   <img src="step-07.png" width="512" alt="step 7: after: type “parent@example.com” at 159,331">

8. after: click at 159,386<br>
   <img src="step-08.png" width="512" alt="step 8: after: click at 159,386">

9. after: click at 160,712<br>
   <img src="step-09.png" width="512" alt="step 9: after: click at 160,712">

10. after: click at 136,390<br>
   <img src="step-10.png" width="512" alt="step 10: after: click at 136,390">

11. after: click at 159,118<br>
   <img src="step-11.png" width="512" alt="step 11: after: click at 159,118">

12. after: click at 159,554<br>
   <img src="step-12.png" width="512" alt="step 12: after: click at 159,554">

13. after: click at 289,26<br>
   <img src="step-13.png" width="512" alt="step 13: after: click at 289,26">

**The screen it ended on**, after: wait 1.5 s

<img src="final.png" width="512" alt="the link in the email signs in: the final screen">
