# DOODLE DON — Phone se APK kaise banayein

ZIP ke andar source code hai, APK nahi. Is project mein GitHub Actions workflow add kiya gaya hai jo cloud computer par APK build karega.

## Android phone se build karne ka tareeqa

1. ZIP ko extract karein. Android Files app mein ZIP par tap karke Extract karein.
2. Browser mein https://github.com/new kholein aur ek naya **Public** ya **Private** repository banayein, naam `DOODLE-DON-Android` rakh sakte hain.
3. Repository ke andar **Add file → Upload files** use karke extracted project ke andar ki files/folders upload karein. `.github/workflows/build-apk.yml` ko bhi upload karna zaroori hai. `app`, `.github`, Gradle files aur README project root mein hon.
4. Upload ke baad **Commit changes** karein.
5. Repository mein **Actions** tab kholein. `Build DOODLE DON APK` workflow select karein.
6. **Run workflow** dabayein. Agar push par workflow pehle hi chala hai, us run ko bhi khol sakte hain.
7. Build complete hone par run page ke neeche **Artifacts** mein `doodle-don-debug-apk` download karein.
8. ZIP artifact extract karein. `app-debug.apk` par tap karke install karein. Android pooche toh browser/files app ko is source se install karne ki permission dein. Sirf apne banaye hue project ka APK install karein.

## Important
- Yeh debug APK hai, Play Store release nahi.
- First build fail ho toh Actions run ka red error/log share karein; uske hisaab se project fix karenge.
- App abhi foundation UI hai. Online multiplayer aur complete gameplay abhi implemented nahi hain.
- GitHub repository mein kabhi passwords, signing keys, API secrets ya private credentials upload na karein.
