GAME HINDI TRANSLATOR — ANDROID SOURCE PROJECT (Prototype 0.1)

Yeh Android Studio project/source code hai; yeh ready-made APK nahi hai.

Banane ke liye:
1. Computer par Android Studio install karein.
2. Is ZIP ko extract karein.
3. Android Studio > Open > extracted GameHindiTranslator_Android folder.
4. Gradle sync hone dein (internet chahiye).
5. Build > Build Bundle(s) / APK(s) > Build APK(s).
6. APK app/build/outputs/apk/debug/app-debug.apk mein milega.

Phone par:
- APK install karein.
- App khol kar overlay permission allow karein.
- START TRANSLATION dabayein aur Android screen capture prompt allow karein.
- Game kholein; neeche Hindi translation overlay dikhega.
- App mein STOP dabakar capture band karein.

Prototype ki seemayein:
- Yeh sirf screen par dikhne wale text ko OCR se read karta hai; game files ko modify nahi karta.
- Is pehle prototype mein English-to-Hindi translation hai.
- Text pehchan/translation game ke font, animation, contrast aur screen layout par depend karega.
- Kuch games screen capture ko block kar sakte hain.
- Android ke security prompts ko bypass nahi kiya ja sakta.
- Android 14+ par screen capture har session mein user approval se hi start hota hai.
- Is source project ko build/test karke release se pehle device par verify karna zaroori hai.

Privacy:
Screen frames device par OCR ke liye process hote hain. ML Kit translation model device par download hota hai. Is prototype mein screen recordings save nahi ki jaati.
