# Watch · main shows how long since the last feed and diaper

✅ **Holds.** Back on Main at 11:42, the Feed row reads "1m" after the history icon, spoken "Feed. Last feed, food, 1 minute ago, at 11:41 AM" (the feed was logged at 11:41, so one clock minute is right). The Diaper row reads "just now" after the history icon, spoken "Diaper. Last diaper, pee, just now, at 11:42 AM". The title line reads "Pee just now", spoken "Last diaper, pee, just now".

_An agent performed this in the running app: it read the spec, set the scenario up through the app, and judged the screen it ended on. Nobody wrote a test for it._

**The scenario**

```gherkin
Scenario: main shows how long since the last feed and diaper
Given a food feed and then a pee logged on the watch a moment ago
When the parent is back on Main
Then the Feed row reads how long since the feed in clock minutes ("just now" within its minute) after the history icon, spoken "Feed. Last feed, food," that duration ", at" the feed's time
And the Diaper row reads how long since the pee the same way, spoken "Diaper. Last diaper, pee," that duration ", at" the pee's time
And the title line is the last diaper, spoken "Last diaper, pee, just now"
```

**Test data**

- a food feed logged on the watch at 11:39 AM
- a pee diaper logged on the watch at 11:39 AM
- a food feed logged on the watch at 11:40 AM
- a food feed logged on the watch at 11:41 AM (the last feed)
- a pee diaper logged on the watch at 11:42 AM (the last diaper)

**Steps** (36)

_Each screen is the app after what happened before it: the agent's action, or a moment while the agent watched._

1. at the start<br>
   <img src="step-01.png" width="512" alt="step 1: at the start">

2. after: wait 1.5 s<br>
   <img src="step-02.png" width="512" alt="step 2: after: wait 1.5 s">

3. after: click at 227,484<br>
   <img src="step-03.png" width="512" alt="step 3: after: click at 227,484">

4. after: wait 3 s<br>
   <img src="step-04.png" width="512" alt="step 4: after: wait 3 s">

5. after: click at 227,376<br>
   <img src="step-05.png" width="512" alt="step 5: after: click at 227,376">

6. after: wait 1 s<br>
   <img src="step-06.png" width="512" alt="step 6: after: wait 1 s">

7. after: click at 133,254<br>
   <img src="step-07.png" width="512" alt="step 7: after: click at 133,254">

8. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-08.png" width="512" alt="step 8: 👁 watched, 0.6 s after click at 227,496">

9. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-09.png" width="512" alt="step 9: 👁 watched, 1.1 s after click at 227,496">

10. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-10.png" width="512" alt="step 10: 👁 watched, 1.6 s after click at 227,496">

11. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-11.png" width="512" alt="step 11: 👁 watched, 2.1 s after click at 227,496">

12. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-12.png" width="512" alt="step 12: 👁 watched, 2.6 s after click at 227,496">

13. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-13.png" width="512" alt="step 13: 👁 watched, 3.1 s after click at 227,496">

14. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-14.png" width="512" alt="step 14: 👁 watched, 3.6 s after click at 227,496">

15. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-15.png" width="512" alt="step 15: 👁 watched, 4.1 s after click at 227,496">

16. after: click at 227,496<br>
   <img src="step-16.png" width="512" alt="step 16: after: click at 227,496">

17. after: click at 841,712<br>
   <img src="step-17.png" width="512" alt="step 17: after: click at 841,712">

18. after: click at 227,271<br>
   <img src="step-18.png" width="512" alt="step 18: after: click at 227,271">

19. after: wait 1 s<br>
   <img src="step-19.png" width="512" alt="step 19: after: wait 1 s">

20. after: click at 841,712<br>
   <img src="step-20.png" width="512" alt="step 20: after: click at 841,712">

21. after: click at 841,712<br>
   <img src="step-21.png" width="512" alt="step 21: after: click at 841,712">

22. after: wait 0.5 s<br>
   <img src="step-22.png" width="512" alt="step 22: after: wait 0.5 s">

23. after: click at 227,484<br>
   <img src="step-23.png" width="512" alt="step 23: after: click at 227,484">

24. after: wait 2.5 s<br>
   <img src="step-24.png" width="512" alt="step 24: after: wait 2.5 s">

25. after: click at 227,376<br>
   <img src="step-25.png" width="512" alt="step 25: after: click at 227,376">

26. after: click at 133,254<br>
   <img src="step-26.png" width="512" alt="step 26: after: click at 133,254">

27. 👁 watched, 0.6 s after click at 227,496<br>
   <img src="step-27.png" width="512" alt="step 27: 👁 watched, 0.6 s after click at 227,496">

28. 👁 watched, 1.1 s after click at 227,496<br>
   <img src="step-28.png" width="512" alt="step 28: 👁 watched, 1.1 s after click at 227,496">

29. 👁 watched, 1.6 s after click at 227,496<br>
   <img src="step-29.png" width="512" alt="step 29: 👁 watched, 1.6 s after click at 227,496">

30. 👁 watched, 2.1 s after click at 227,496<br>
   <img src="step-30.png" width="512" alt="step 30: 👁 watched, 2.1 s after click at 227,496">

31. 👁 watched, 2.6 s after click at 227,496<br>
   <img src="step-31.png" width="512" alt="step 31: 👁 watched, 2.6 s after click at 227,496">

32. 👁 watched, 3.1 s after click at 227,496<br>
   <img src="step-32.png" width="512" alt="step 32: 👁 watched, 3.1 s after click at 227,496">

33. 👁 watched, 3.6 s after click at 227,496<br>
   <img src="step-33.png" width="512" alt="step 33: 👁 watched, 3.6 s after click at 227,496">

34. 👁 watched, 4.1 s after click at 227,496<br>
   <img src="step-34.png" width="512" alt="step 34: 👁 watched, 4.1 s after click at 227,496">

35. 👁 watched, 4.6 s after click at 227,496<br>
   <img src="step-35.png" width="512" alt="step 35: 👁 watched, 4.6 s after click at 227,496">

36. 👁 watched, 5.1 s after click at 227,496<br>
   <img src="step-36.png" width="512" alt="step 36: 👁 watched, 5.1 s after click at 227,496">

**The screen it ended on**, after: click at 227,496

<img src="final.png" width="512" alt="main shows how long since the last feed and diaper: the final screen">
