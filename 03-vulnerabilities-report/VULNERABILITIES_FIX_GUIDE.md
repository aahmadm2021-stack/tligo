# البرفيسور (Professor) — دليل الثغرات وطرق إغلاقها (JADX Deep Audit)

## 1. [حرج] SQL Injection via String Concatenation
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part36.java.txt`
- **السطر والموقع**: السطر **663** (SQLite Query)
- **التصنيف**: CWE-89 · CVSS 9.8
- **الوصف**: Concatenating untrusted input into rawQuery/execSQL allows SQL injection attacks.
- **السطر المصاب**:
```java
sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
```
- **كيفية إغلاق الثغرة**: Use parameterized queries with '?' placeholders or Room DAO @Query methods.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: db.rawQuery("SELECT * FROM users WHERE id=" + uid, null)
// After:  db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 2. [حرج] SQL Injection via String Concatenation
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part36.java.txt`
- **السطر والموقع**: السطر **665** (SQLite Query)
- **التصنيف**: CWE-89 · CVSS 9.8
- **الوصف**: Concatenating untrusted input into rawQuery/execSQL allows SQL injection attacks.
- **السطر المصاب**:
```java
sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
```
- **كيفية إغلاق الثغرة**: Use parameterized queries with '?' placeholders or Room DAO @Query methods.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: db.rawQuery("SELECT * FROM users WHERE id=" + uid, null)
// After:  db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 3. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **1513** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
<string name="facebook_app_secret">1ae67b50983e0deee6a6b6f131f16297</string>
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 4. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **10** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN EC PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 5. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **11** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 6. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **12** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
ELF_HARDCODED_SECRET[libCNamaSDK.so]: -----BEGIN RSA PRIVATE KEY-----
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 7. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part33.java.txt`
- **السطر والموقع**: السطر **7370** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
if ("password".equals(jd4Var.getSignInMethod())) {
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 8. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **6402** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
bArrK = kb4Var2.k(macLength, kb4Var2.l(h8f.f(bArr6, bArrF2, "eae_prk".getBytes(charset), bArrJ), null), h8f.f(wxf.b(2, macLength), bArr6, bArrF2, "shared_secret".getBytes(charset), bArrF));
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 9. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **6412** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
bArrK = kb4Var3.k(macLength2, kb4Var3.l(h8f.f(bArr7, bArrF4, "eae_prk".getBytes(charset2), bArrB2), null), h8f.f(wxf.b(2, macLength2), bArr7, bArrF4, "shared_secret".getBytes(charset2), bArrF3));
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 10. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **6437** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
byte[] bArrL2 = kb4Var.l(h8f.f(bArr11, bArrF5, "secret".getBytes(charset3), bArr10), bArrK);
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 11. [حرج] Hardcoded Credential, Private Key, or Secret
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-27.java.txt`
- **السطر والموقع**: السطر **1723** (Config / String / Constant Literal)
- **التصنيف**: CWE-798 · CVSS 9.1
- **الوصف**: Hardcoded credentials and private keys embedded in the APK can be extracted trivially via JADX.
- **السطر المصاب**:
```java
private static final String GIFT_CAR_SECRET = "MIIBIjANBgkqhkiG9w0B";
```
- **كيفية إغلاق الثغرة**: Move secrets to backend APIs or store device-bound secrets in Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Never hardcode keys in Java/Kotlin:
val secret = keystore.getKey("alias", null)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 12. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-11.java.txt`
- **السطر والموقع**: السطر **3232** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public class HttpsUtils$MyTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 13. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-27.java.txt`
- **السطر والموقع**: السطر **1427** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
MyTrustManager myTrustManager = trustManagerArrPrepareTrustManager != null ? new MyTrustManager(chooseTrustManager(trustManagerArrPrepareTrustManager)) : new UnSafeTrustManager(0);
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 14. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-27.java.txt`
- **السطر والموقع**: السطر **1492** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public static class UnSafeTrustManager implements X509TrustManager {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 15. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-27.java.txt`
- **السطر والموقع**: السطر **1493** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
public /* synthetic */ UnSafeTrustManager(int i) {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 16. [حرج] Bypassed TLS Certificate or Hostname Verification
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-27.java.txt`
- **السطر والموقع**: السطر **1501** (TLS / X509TrustManager)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: Trusting all certificates or calling handler.proceed() in onReceivedSslError allows silent MitM attacks.
- **السطر المصاب**:
```java
private UnSafeTrustManager() {
```
- **كيفية إغلاق الثغرة**: Remove trust-all managers, call handler.cancel() on SSL errors, and enforce system CA + CertificatePinner.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 17. [حرج] Bypassed TLS Certificate or Hostname Verification in DEX
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX TLS / HostnameVerifier)
- **التصنيف**: CWE-295 · CVSS 9.0
- **الوصف**: DEX bytecode contains a custom trust-all TrustManager class, ALLOW_ALL_HOSTNAME_VERIFIER, or onReceivedSslError handler.
- **السطر المصاب**:
```java
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
```
- **كيفية إغلاق الثغرة**: Remove custom TrustAll implementations and call handler.cancel() in onReceivedSslError.
- **مثال الإصلاح الآمن**:
```kotlin
override fun onReceivedSslError(v: WebView, handler: SslErrorHandler, err: SslError) { handler.cancel() }
```
- **المرجع**: https://cwe.mitre.org/data/definitions/295.html

---

## 18. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/avroom/fragment/video/RoomGameDetailsFragment.java`
- **السطر والموقع**: السطر **267** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 19. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/avroom/fragment/video/RoomGameDetailsFragment.java`
- **السطر والموقع**: السطر **276** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
ukeVar2.addJavascriptInterface(new wke(ukeVar2), str2);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 20. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/dialog/RoomActivityDialog.java`
- **السطر والموقع**: السطر **166** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 21. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/dialog/RoomActivityDialog.java`
- **السطر والموقع**: السطر **170** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(activeJSInterface, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 22. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/dialog/RoomActivityDialog.java`
- **السطر والموقع**: السطر **171** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(activeJSInterface, "LigoLiveAndroid");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 23. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/youtube/VideoDetailWebFragment.java`
- **السطر والموقع**: السطر **434** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 24. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/room/youtube/VideoSearchWebDialog.java`
- **السطر والموقع**: السطر **1169** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 25. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/activity/BaseWebViewActivity.java`
- **السطر والموقع**: السطر **251** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webViewM2.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 26. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/activity/BaseWebViewActivity.java`
- **السطر والموقع**: السطر **256** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webViewM2.addJavascriptInterface(p2(), "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 27. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **150** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.getSettings().setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 28. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **167** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(ligoGameJsInterface, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 29. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **168** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(ligoGameJsInterface, "LigoLiveAndroid");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 30. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **172** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(activeJSInterface, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 31. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **173** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(activeJSInterface, "LigoLiveAndroid");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 32. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/dialog/WebViewStatusDialog.java`
- **السطر والموقع**: السطر **178** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
webview.addJavascriptInterface(ub5Var, "androidJsObj");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 33. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part54.java.txt`
- **السطر والموقع**: السطر **5549** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
settings.setJavaScriptEnabled(true);
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 34. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part54.java.txt`
- **السطر والموقع**: السطر **5552** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
jleVar.addJavascriptInterface(jleVar.f, "YouTubePlayerBridge");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 35. [عالي] Unsafe WebView JavaScript or JS Bridge Exposure
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part54.java.txt`
- **السطر والموقع**: السطر **5553** (WebView Configuration)
- **التصنيف**: CWE-749 · CVSS 8.1
- **الوصف**: Exposing @JavascriptInterface with untrusted web content enables XSS and arbitrary native method calls.
- **السطر المصاب**:
```java
jleVar.addJavascriptInterface(jleVar.b, "YouTubePlayerCallbacks");
```
- **كيفية إغلاق الثغرة**: Disable JS unless strictly needed and validate all loaded origins against an HTTPS allowlist.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 36. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-19.java.txt`
- **السطر والموقع**: السطر **6184** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name = ((ZipEntry) objectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 37. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-19.java.txt`
- **السطر والموقع**: السطر **6186** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
String name2 = ((ZipEntry) objectRef.element).getName();
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 38. [عالي] Potential Zip Slip Path Traversal
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-37.java.txt`
- **السطر والموقع**: السطر **494** (Zip Archive Extraction)
- **التصنيف**: CWE-22 · CVSS 8.0
- **الوصف**: Writing ZipEntry paths directly to File(dir, entry.name) without canonicalPath checks allows overwriting arbitrary files via '../'.
- **السطر المصاب**:
```java
zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
```
- **كيفية إغلاق الثغرة**: Validate canonicalPath starts with destination directory canonicalPath + File.separator.
- **مثال الإصلاح الآمن**:
```kotlin
val dest = File(outDir, entry.name)
require(dest.canonicalPath.startsWith(outDir.canonicalPath + File.separator))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/22.html

---

## 39. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.72)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **77** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (32 chars, Shannon entropy 3.72 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
put("getSDKToken", "8ae34dba26951ae65f9d0a0559debc10");
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 40. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.69)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **88** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (32 chars, Shannon entropy 3.69 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
put("getGateToken", "4a95f65dca1bcf23cfc0c4e257499764");
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 41. [عالي] High-Entropy Secret / Token Candidate (Shannon H=3.88)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part17.java.txt`
- **السطر والموقع**: السطر **9216** (Entropy Secret Detector)
- **التصنيف**: CWE-798 · CVSS 7.8
- **الوصف**: High-entropy literal (40 chars, Shannon entropy 3.88 bits/char) detected, indicating a potential hardcoded API secret or signing key.
- **السطر المصاب**:
```java
wqeVar.K("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
```
- **كيفية إغلاق الثغرة**: Move sensitive secrets out of APK constants/assets into server-side authentication or Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
// Store device secrets in AndroidKeyStore or fetch short-lived tokens at runtime.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

## 42. [عالي] OS Command Execution Call (Runtime.exec / ProcessBuilder)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-37.java.txt`
- **السطر والموقع**: السطر **828** (Process Execution)
- **التصنيف**: CWE-78 · CVSS 7.8
- **الوصف**: Spawning OS commands with unsanitized parameters can result in shell command injection.
- **السطر المصاب**:
```java
Process processStart = new ProcessBuilder(new String[0]).command(new String[]{"/system/bin/ping", "-c", String.valueOf(i), "-W", IAppInfoCore.BANNED_P2P, str}).redirectErrorStream(true).start();
```
- **كيفية إغلاق الثغرة**: Avoid shell execution; use native Android APIs or strict allowlisted argument arrays.
- **مثال الإصلاح الآمن**:
```kotlin
// Avoid shell calls; if mandatory use fixed ProcessBuilder(listOf("/system/bin/id")) without user input.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 43. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **124** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<application android:name="com.wooya.mobile.LigoLiveApplication" android:theme="@style/MyMaterialTheme" android:label="@string/app_name" android:icon="@mipmap/ic_launcher_5th" android:allowBackup="true" android:largeHeap
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 44. [عالي] Cleartext HTTP Traffic Permitted
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/network_security_config.xml`
- **السطر والموقع**: السطر **3** (<application> / network_security_config)
- **التصنيف**: CWE-319 · CVSS 7.5
- **الوصف**: Allows unencrypted HTTP traffic prone to MitM eavesdropping and tampering.
- **السطر المصاب**:
```java
<base-config cleartextTrafficPermitted="true" />
```
- **كيفية إغلاق الثغرة**: Set android:usesCleartextTraffic="false" and cleartextTrafficPermitted="false".
- **مثال الإصلاح الآمن**:
```kotlin
// After (network_security_config.xml):
<base-config cleartextTrafficPermitted="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 45. [عالي] WebView File / Universal Origin Access Enabled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/web/activity/CommonWebViewActivity.java`
- **السطر والموقع**: السطر **269** (WebSettings)
- **التصنيف**: CWE-200 · CVSS 7.5
- **الوصف**: Permitting universal/file URL access allows malicious scripts in WebView to read private app files.
- **السطر المصاب**:
```java
webview.getSettings().setAllowFileAccess(true);
```
- **كيفية إغلاق الثغرة**: Explicitly set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.apply {
  allowFileAccess = false
  allowFileAccessFromFileURLs = false
  allowUniversalAccessFromFileURLs = false
}
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 46. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part14.java.txt`
- **السطر والموقع**: السطر **1758** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 47. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part17.java.txt`
- **السطر والموقع**: السطر **1910** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKeyGeneratePublic.getEncoded());
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 48. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part20.java.txt`
- **السطر والموقع**: السطر **5360** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
strEncodeToString = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(py4Var2.b.getBytes()), 11);
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 49. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part34.java.txt`
- **السطر والموقع**: السطر **623** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
public static final MessageDigest a = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 50. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part40.java.txt`
- **السطر والموقع**: السطر **5533** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 51. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part45.java.txt`
- **السطر والموقع**: السطر **4932** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 52. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part45.java.txt`
- **السطر والموقع**: السطر **10360** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 53. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part45.java.txt`
- **السطر والموقع**: السطر **10445** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 54. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part47.java.txt`
- **السطر والموقع**: السطر **7682** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 55. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part51.java.txt`
- **السطر والموقع**: السطر **7525** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 56. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-20.java.txt`
- **السطر والموقع**: السطر **3073** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
return MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 57. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-20.java.txt`
- **السطر والموقع**: السطر **3122** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 58. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-43.java.txt`
- **السطر والموقع**: السطر **2255** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 59. [عالي] Weak Cryptography Mode or Hash (ECB / DES / RC4 / MD5 / SHA-1)
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-43.java.txt`
- **السطر والموقع**: السطر **2340** (Cipher / MessageDigest)
- **التصنيف**: CWE-327 · CVSS 7.5
- **الوصف**: ECB leaks plaintext patterns; DES, RC4, MD5, and SHA-1 are cryptographically broken.
- **السطر المصاب**:
```java
MessageDigest messageDigest = MessageDigest.getInstance("MD5");
```
- **كيفية إغلاق الثغرة**: Use AES/GCM/NoPadding with a random 12-byte IV and SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 60. [عالي] Weak Block / Stream Cipher Literal in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher Literal)
- **التصنيف**: CWE-327 · CVSS 7.4
- **الوصف**: Compiled DEX string pool contains an insecure AES/ECB cipher mode literal.
- **السطر المصاب**:
```java
AES/ECB/NoPadding
```
- **كيفية إغلاق الثغرة**: Replace ECB mode with AES/GCM/NoPadding using a random 12-byte IV.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 61. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **200** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.wooya.mobile.ui.RoomNotificationActivity" android:theme="@style/AppTheme.NoActionBar.Transparent" android:exported="true" android:launchMode="standard" android:configChanges="keyboardHidden|or
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 62. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **212** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.wooya.mobile.ui.launch.activity.SplashActivity" android:theme="@style/SplashTheme" android:label="@string/app_name" android:exported="true" android:screenOrientation="portrait">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 63. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **315** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<service android:name="com.wooya.mobile.service.DaemonService" android:enabled="true" android:exported="true" android:foregroundServiceType="0x2" />
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 64. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **476** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.wooya.mobile.room.activity.ADBTestActivity" android:theme="@style/RoomFrameMaterialTheme" android:exported="true" android:excludeFromRecents="true" android:screenOrientation="portrait" android
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 65. [عالي] Exported Component Without Permission Protection
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **764** (AndroidManifest Component)
- **التصنيف**: CWE-926 · CVSS 7.3
- **الوصف**: Exported non-launcher components without permissions can be invoked by arbitrary apps.
- **السطر المصاب**:
```java
<activity android:name="com.wooya.mobile.reciever.FcmJumpActivity" android:theme="@style/Transparent" android:exported="true" android:screenOrientation="portrait">
```
- **كيفية إغلاق الثغرة**: Set android:exported="false" or protect with signature-level android:permission.
- **مثال الإصلاح الآمن**:
```kotlin
<service android:name=".SyncService" android:exported="false" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/926.html

---

## 66. [عالي] Sensitive Data Stored in Plaintext SharedPreferences
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part18.java.txt`
- **السطر والموقع**: السطر **8298** (SharedPreferences.Editor)
- **التصنيف**: CWE-312 · CVSS 7.1
- **الوصف**: Standard SharedPreferences writes plaintext XML under /data/data/<pkg>/shared_prefs/.
- **السطر المصاب**:
```java
nt2.t().a.edit().putString("KEY_UDID", a).apply();
```
- **كيفية إغلاق الثغرة**: Use EncryptedSharedPreferences backed by Android Keystore.
- **مثال الإصلاح الآمن**:
```kotlin
val prefs = EncryptedSharedPreferences.create(ctx, "sec_prefs", masterKey, PrefKeyEncryptionScheme.AES256_SIV, PrefValueEncryptionScheme.AES256_GCM)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/312.html

---

## 67. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **14** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 68. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **18** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 69. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **13** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 70. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **31** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 71. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **22** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 72. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **33** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 73. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
addJavascriptInterface
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 74. [متوسط] WebView JavaScript / Bridge API Usage in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX WebView API Symbol)
- **التصنيف**: CWE-749 · CVSS 6.5
- **الوصف**: Bytecode invokes setJavaScriptEnabled or addJavascriptInterface; verify WebView only loads trusted HTTPS origins.
- **السطر المصاب**:
```java
setJavaScriptEnabled
```
- **كيفية إغلاق الثغرة**: Validate loaded URLs against a strict domain allowlist and minimize @JavascriptInterface surface.
- **مثال الإصلاح الآمن**:
```kotlin
if (uri.scheme == "https" && uri.host in allowedHosts) webView.loadUrl(uri.toString())
```
- **المرجع**: https://cwe.mitre.org/data/definitions/749.html

---

## 75. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **58** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM delete_message_record WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 76. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **64** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM friend_add_application WHERE
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 77. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **70** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM lstmsg where uid = '
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 78. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **71** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE session_id='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 79. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **72** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM msg_pin WHERE uuid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 80. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **77** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM super_tuser WHERE
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 81. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **78** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM super_tuser WHERE tid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 82. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **79** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM tuser WHERE
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 83. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **80** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
DELETE FROM tuser WHERE tid='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 84. [متوسط] Potentially Unparameterized SQL Query Prefix in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **128** (DEX SQL Literal (Review Parameters))
- **التصنيف**: CWE-89 · CVSS 6.3
- **الوصف**: Bytecode string pool contains a truncated SQL query prefix or format string ending before a value literal.
- **السطر المصاب**:
```java
SELECT COUNT(*) from team where valid_flag='1' and member_flag='1' and type='
```
- **كيفية إغلاق الثغرة**: Audit SQL builder calls in decompiled classes and use selectionArgs (?) placeholders or Room @Query.
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM users WHERE id=?", arrayOf(uid))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 85. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/file_paths.xml`
- **السطر والموقع**: السطر **4** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 86. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/provider_paths.xml`
- **السطر والموقع**: السطر **6** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="camera_photos" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 87. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **5** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-path name="external_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 88. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **6** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<external-files-path name="external_files_path" path="." />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 89. [متوسط] Broad Storage Path Exposed in FileProvider
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/xml/util_code_provider_paths.xml`
- **السطر والموقع**: السطر **9** (file_paths.xml)
- **التصنيف**: CWE-732 · CVSS 6.1
- **الوصف**: Sharing root or broad external storage via FileProvider can expose unintended files.
- **السطر المصاب**:
```java
<root-path name="root-path" path="" />
```
- **كيفية إغلاق الثغرة**: Scope paths to dedicated subdirectories inside <files-path> or <cache-path>.
- **مثال الإصلاح الآمن**:
```kotlin
<files-path name="shared_exports" path="exports/" />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/732.html

---

## 90. [متوسط] Unencrypted HTTP Endpoint URL
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **16** (Network URL)
- **التصنيف**: CWE-319 · CVSS 5.9
- **الوصف**: Communicating over unencrypted HTTP exposes payloads and tokens to interception.
- **السطر المصاب**:
```java
ELF_HTTP_URL[libagora-rtc-sdk.so]: http://agoratest
```
- **كيفية إغلاق الثغرة**: Migrate endpoint to HTTPS with valid TLS certificate verification.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: http://api.example.com
// After:  https://api.example.com
```
- **المرجع**: https://cwe.mitre.org/data/definitions/319.html

---

## 91. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/java/com/wooya/mobile/ui/dynamic/fragment/ExpressionFragment.java`
- **السطر والموقع**: السطر **38** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 92. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f.java.txt`
- **السطر والموقع**: السطر **4700** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 93. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part5.java.txt`
- **السطر والموقع**: السطر **2670** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 94. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part5.java.txt`
- **السطر والموقع**: السطر **6717** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 95. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part5.java.txt`
- **السطر والموقع**: السطر **6728** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public static final Random k = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 96. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part8.java.txt`
- **السطر والموقع**: السطر **7746** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 97. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part8.java.txt`
- **السطر والموقع**: السطر **7754** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
Math.abs(new Random().nextInt());
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 98. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part9.java.txt`
- **السطر والموقع**: السطر **6547** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 99. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part9.java.txt`
- **السطر والموقع**: السطر **6563** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public final Random g = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 100. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part10.java.txt`
- **السطر والموقع**: السطر **54** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 101. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part10.java.txt`
- **السطر والموقع**: السطر **923** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
jMax = Math.max(500L, ((((long) ((Integer) cof.w0.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - qrfVar3.k.elapsedRealtime());
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 102. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part10.java.txt`
- **السطر والموقع**: السطر **1141** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
jMax = Math.max(500L, ((((long) ((Integer) cof.w0.a(null)).intValue()) * 1000) + ((long) new Random().nextInt(5000))) - qrfVar3.k.elapsedRealtime());
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 103. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part12.java.txt`
- **السطر والموقع**: السطر **2845** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 104. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part12.java.txt`
- **السطر والموقع**: السطر **4898** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 105. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part12.java.txt`
- **السطر والموقع**: السطر **4908** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 106. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part14.java.txt`
- **السطر والموقع**: السطر **7927** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public abstract java.util.Random getImpl();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 107. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part17.java.txt`
- **السطر والموقع**: السطر **1301** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 108. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part18.java.txt`
- **السطر والموقع**: السطر **5823** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 109. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part19.java.txt`
- **السطر والموقع**: السطر **5593** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 110. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part21.java.txt`
- **السطر والموقع**: السطر **900** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 111. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part21.java.txt`
- **السطر والموقع**: السطر **1841** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 112. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part21.java.txt`
- **السطر والموقع**: السطر **7762** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 113. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part22.java.txt`
- **السطر والموقع**: السطر **8146** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 114. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part22.java.txt`
- **السطر والموقع**: السطر **8500** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
if (jAbs <= TimeUnit.SECONDS.toMillis(new Random().nextInt((i4 - i3) + 1) + i3)) {
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 115. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part22.java.txt`
- **السطر والموقع**: السطر **9337** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 116. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part23.java.txt`
- **السطر والموقع**: السطر **8705** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 117. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part26.java.txt`
- **السطر والموقع**: السطر **2800** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 118. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part26.java.txt`
- **السطر والموقع**: السطر **2846** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
long jNextLong = new Random().nextLong();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 119. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part26.java.txt`
- **السطر والموقع**: السطر **3194** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
long jNextLong = new Random().nextLong();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 120. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part28.java.txt`
- **السطر والموقع**: السطر **9875** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 121. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part33.java.txt`
- **السطر والموقع**: السطر **270** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 122. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part33.java.txt`
- **السطر والموقع**: السطر **2229** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 123. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part34.java.txt`
- **السطر والموقع**: السطر **3516** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 124. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part36.java.txt`
- **السطر والموقع**: السطر **3115** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 125. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part37.java.txt`
- **السطر والموقع**: السطر **3436** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 126. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part39.java.txt`
- **السطر والموقع**: السطر **926** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 127. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part39.java.txt`
- **السطر والموقع**: السطر **3458** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 128. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part40.java.txt`
- **السطر والموقع**: السطر **5487** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 129. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part40.java.txt`
- **السطر والموقع**: السطر **6914** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 130. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part41.java.txt`
- **السطر والموقع**: السطر **371** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 131. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part44.java.txt`
- **السطر والموقع**: السطر **259** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 132. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part44.java.txt`
- **السطر والموقع**: السطر **4125** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 133. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part44.java.txt`
- **السطر والموقع**: السطر **7613** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 134. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part45.java.txt`
- **السطر والموقع**: السطر **3525** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 135. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part46.java.txt`
- **السطر والموقع**: السطر **284** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 136. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part46.java.txt`
- **السطر والموقع**: السطر **6039** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 137. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **978** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 138. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **2653** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 139. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part48.java.txt`
- **السطر والموقع**: السطر **5459** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 140. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part50.java.txt`
- **السطر والموقع**: السطر **5763** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 141. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part50.java.txt`
- **السطر والموقع**: السطر **9544** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 142. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part54.java.txt`
- **السطر والموقع**: السطر **7243** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.RandomAccess;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 143. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part56.java.txt`
- **السطر والموقع**: السطر **6735** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 144. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/r8-obfuscated-bundles/r8-bucket-a-f-part56.java.txt`
- **السطر والموقع**: السطر **6740** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
public final Random a = new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 145. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-13.java.txt`
- **السطر والموقع**: السطر **2880** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 146. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-13.java.txt`
- **السطر والموقع**: السطر **2899** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 147. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **2929** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 148. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-16.java.txt`
- **السطر والموقع**: السطر **2958** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 149. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-25.java.txt`
- **السطر والموقع**: السطر **1483** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 150. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-25.java.txt`
- **السطر والموقع**: السطر **1562** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
int iNextInt = new Random().nextInt(1000) + Math.round(f / (fO / 3000.0f));
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 151. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-28.java.txt`
- **السطر والموقع**: السطر **1862** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 152. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-28.java.txt`
- **السطر والموقع**: السطر **2056** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
return new Random();
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 153. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-29.java.txt`
- **السطر والموقع**: السطر **5260** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
import java.util.Random;
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 154. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-29.java.txt`
- **السطر والموقع**: السطر **5597** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
localMusicInfo2 = (LocalMusicInfo) this.playerListMusicInfos.get((new Random().nextInt(size - 1) + i2) % size);
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 155. [متوسط] Predictable java.util.Random Used in Security Context
- **الملف**: `02-decompiled/merged-app-helpers/helpers-bundle-29.java.txt`
- **السطر والموقع**: السطر **5633** (Random Generator)
- **التصنيف**: CWE-338 · CVSS 5.9
- **الوصف**: java.util.Random uses a predictable linear congruential PRNG and is unsafe for tokens, nonces, or OTPs.
- **السطر المصاب**:
```java
localMusicInfo3 = (LocalMusicInfo) this.roomModeMusicList.get((new Random().nextInt(size2 - 1) + i2) % size2);
```
- **كيفية إغلاق الثغرة**: Replace java.util.Random with java.security.SecureRandom.
- **مثال الإصلاح الآمن**:
```kotlin
// Before: Random()
// After:  SecureRandom()
```
- **المرجع**: https://cwe.mitre.org/data/definitions/338.html

---

## 156. [متوسط] Application Backup Enabled (allowBackup)
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **124** (<application> / backup rules)
- **التصنيف**: CWE-921 · CVSS 5.5
- **الوصف**: Enables extracting private app data via adb backup or unrestricted cloud backups.
- **السطر المصاب**:
```java
<application android:name="com.wooya.mobile.LigoLiveApplication" android:theme="@style/MyMaterialTheme" android:label="@string/app_name" android:icon="@mipmap/ic_launcher_5th" android:allowBackup="true" android:largeHeap
```
- **كيفية إغلاق الثغرة**: Set android:allowBackup="false" and exclude sensitive databases/prefs in dataExtractionRules.
- **مثال الإصلاح الآمن**:
```kotlin
// After:
<application android:allowBackup="false" android:dataExtractionRules="@xml/data_extraction_rules" ... />
```
- **المرجع**: https://cwe.mitre.org/data/definitions/921.html

---

## 157. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **6** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 158. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 159. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 160. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 161. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **28** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 162. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 163. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **16** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 164. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **31** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccessFromFileURLs
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 165. [متوسط] WebView File Access API Referenced in DEX (Verify false Is Enforced)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes5.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX WebSettings Symbol)
- **التصنيف**: CWE-200 · CVSS 5.3
- **الوصف**: DEX bytecode references WebSettings file-access methods. Confirm all WebView instances enforce false.
- **السطر المصاب**:
```java
setAllowFileAccess
```
- **كيفية إغلاق الثغرة**: Set setAllowFileAccess(false), setAllowFileAccessFromFileURLs(false), and setAllowUniversalAccessFromFileURLs(false).
- **مثال الإصلاح الآمن**:
```kotlin
webView.settings.allowFileAccess = false
```
- **المرجع**: https://cwe.mitre.org/data/definitions/200.html

---

## 166. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes6.dex.summary.java`
- **السطر والموقع**: السطر **7** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
DES
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 167. [متوسط] Legacy Cipher Literal (DES / RC4) in DEX Bytecode (Verify Context)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes6.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Cipher String Pool)
- **التصنيف**: CWE-327 · CVSS 5.3
- **الوصف**: DEX string pool contains legacy cipher names (DES, 3DES, or RC4).
- **السطر المصاب**:
```java
RC4
```
- **كيفية إغلاق الثغرة**: Verify DES/RC4 is not used to encrypt sensitive data; prefer AES/GCM/NoPadding.
- **مثال الإصلاح الآمن**:
```kotlin
val cipher = Cipher.getInstance("AES/GCM/NoPadding")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/327.html

---

## 168. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 169. [منخفض] ProcessBuilder Class Reference in DEX (Verify No Untrusted Shell Input)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Bytecode Type Reference)
- **التصنيف**: CWE-78 · CVSS 3.8
- **الوصف**: DEX type pool references java.lang.ProcessBuilder. Confirm no user input is passed to commands.
- **السطر المصاب**:
```java
Ljava/lang/ProcessBuilder;
```
- **كيفية إغلاق الثغرة**: Audit ProcessBuilder call sites in decompiled classes.
- **مثال الإصلاح الآمن**:
```kotlin
// Use fixed allowlisted commands only.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/78.html

---

## 170. [منخفض] Native ELF Shared Library Missing Stack Canary (__stack_chk_fail)
- **الملف**: `02-decompiled/configs/BINARY_SECURITY_AUDIT.txt`
- **السطر والموقع**: السطر **34** (Native Shared Library (.so))
- **التصنيف**: CWE-120 · CVSS 3.7
- **الوصف**: No __stack_chk_fail protector symbol was found in this native .so library.
- **السطر المصاب**:
```java
ELF_NO_CANARY: lib/arm64-v8a/libndklib-common.so (No __stack_chk_fail stack protector symbol detected)
```
- **كيفية إغلاق الثغرة**: Add -fstack-protector-strong and -D_FORTIFY_SOURCE=2 to C/C++ compiler flags.
- **مثال الإصلاح الآمن**:
```kotlin
target_compile_options(native-lib PRIVATE "-fstack-protector-strong")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/120.html

---

## 171. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **428** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 172. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **97** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 173. [منخفض] Raw SQLite Execution APIs Present in DEX (Audit Binding Usage)
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **210** (DEX SQLite API Symbol)
- **التصنيف**: CWE-89 · CVSS 3.5
- **الوصف**: DEX bytecode references SQLiteDatabase.rawQuery or execSQL. Verify callers use bound arguments rather than concatenated user input.
- **السطر المصاب**:
```java
execSQL
```
- **كيفية إغلاق الثغرة**: Ensure all rawQuery/execSQL callers pass bound arguments via selectionArgs (?).
- **مثال الإصلاح الآمن**:
```kotlin
db.rawQuery("SELECT * FROM table WHERE col=?", arrayOf(arg))
```
- **المرجع**: https://cwe.mitre.org/data/definitions/89.html

---

## 174. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **64** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 175. [منخفض] Broad External Storage Permission Requested
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/AndroidManifest.xml`
- **السطر والموقع**: السطر **65** (<uses-permission>)
- **التصنيف**: CWE-276 · CVSS 3.3
- **الوصف**: External storage is shared across older Android versions.
- **السطر المصاب**:
```java
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="32" />
```
- **كيفية إغلاق الثغرة**: Use Scoped Storage (SAF / MediaStore) and app-private internal directories.
- **مثال الإصلاح الآمن**:
```kotlin
// Prefer OpenDocumentTree / CreateDocument SAF contracts instead of legacy storage permissions.
```
- **المرجع**: https://cwe.mitre.org/data/definitions/276.html

---

## 176. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 177. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 178. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **9** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 179. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes3.dex.summary.java`
- **السطر والموقع**: السطر **11** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 180. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **13** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 181. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes4.dex.summary.java`
- **السطر والموقع**: السطر **17** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA-1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 182. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes6.dex.summary.java`
- **السطر والموقع**: السطر **8** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
MD5
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 183. [منخفض] Legacy Hash Algorithm Literal (MD5 / SHA-1) in DEX Bytecode
- **الملف**: `02-decompiled/bytecode-summaries/com.wooya.mobile/classes6.dex.summary.java`
- **السطر والموقع**: السطر **10** (DEX Digest Literal)
- **التصنيف**: CWE-328 · CVSS 3.1
- **الوصف**: DEX bytecode contains MD5 or SHA-1 literals. Ensure they are not used for passwords, tokens, or signatures.
- **السطر المصاب**:
```java
SHA1
```
- **كيفية إغلاق الثغرة**: Migrate security-critical digests to SHA-256 or SHA-512.
- **مثال الإصلاح الآمن**:
```kotlin
val digest = MessageDigest.getInstance("SHA-256")
```
- **المرجع**: https://cwe.mitre.org/data/definitions/328.html

---

## 184. [منخفض] Public Google/Firebase Client API Key Bundled
- **الملف**: `02-decompiled/gradle-scaffold/app/src/main/res/values/strings.xml`
- **السطر والموقع**: السطر **1905** (strings.xml / Google Config)
- **التصنيف**: CWE-798 · CVSS 2.6
- **الوصف**: Google API client key is public by design but should be restricted to package + SHA-1 in Cloud Console.
- **السطر المصاب**:
```java
<string name="google_api_key">AIzaSyBZEXf-XKr8nIaCP8eXyuYzKQ5_YJjJ4Yg</string>
```
- **كيفية إغلاق الثغرة**: Restrict the API key in Google Cloud Console to your exact package name and release SHA-1.
- **مثال الإصلاح الآمن**:
```kotlin
// Google Cloud Console -> Credentials -> Android key restrictions (Package + SHA-1)
```
- **المرجع**: https://cwe.mitre.org/data/definitions/798.html

---

