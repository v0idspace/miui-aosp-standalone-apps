# Full APK Decompilation & API / Network / Browser Attribute Report

Both APKs in this workspace—plus the **embedded `assets/analytics_core.apk`** discovered inside `com.mfashiongallery.emag`—have been fully decompiled using **JADX 1.5.6** (full Java/Kotlin source + decoded resources with `--show-bad-code`), **Apktool 3.0.3** (100% lossless Smali + decoded `AndroidManifest.xml` + resources), and raw archive extraction.

---

## 1. Decompilation Output Directory Map

| Target APK | Output Folder | JADX Output (Java + Res) | Apktool Output (Smali + Res) | Raw Extract | Notes |
|---|---|---|---|---|---|
| `com.mfashiongallery.emag_25100121-2025100121_minAPI28(arm64-v8a)(nodpi)_apkmirror.com.apk` | `emag_25100121/` | `emag_25100121/jadx/` (7,377 `.java`, 2,446 `.xml`, 11,726 files total) | `emag_25100121/apktool/` (17,146 `.smali`, 2,427 `.xml`, 21,477 files total) | `emag_25100121/raw_extract/` | 3 DEX files (`classes.dex`..`classes3.dex`), 1 `.so` (`libweibosdkcore.so`), 72 assets. JADX errors only in `kotlinx.coroutines` / `miuix` (0 errors in `com.mfashiongallery.*` or SDK network classes). |
| Embedded `assets/analytics_core.apk` (inside `emag`) | `emag_25100121/embedded_analytics_core/` | `emag_25100121/embedded_analytics_core/jadx/` (172 `.java`, 4 `.xml`, 0 errors) | `emag_25100121/embedded_analytics_core/apktool/` (308 `.smali`) | `emag_25100121/embedded_analytics_core/raw_extract/` | Embedded `com.miui.analytics` v2.7.3 (`versionCode: 2018080200`). |
| `com.miui.miwallpaper_7.1.9-ALPHA-10161709-500719000_minAPI33(arm64-v8a)(nodpi)_apkmirror.com.apk` | `miwallpaper_7.1.9/` | `miwallpaper_7.1.9/jadx/` (2,080 `.java`, 511 `.xml`, 2,789 files total) | `miwallpaper_7.1.9/apktool/` (3,695 `.smali`, 506 `.xml`, 4,400 files total) | `miwallpaper_7.1.9/raw_extract/` | 1 DEX file (`classes.dex`), 5 native `.so` libs, 3 assets. |

> **Windows NTFS Note:** Raw ZIP extraction has AAPT2 shortened resource name case-collisions (`res/1F.png` vs `res/1f.png`: 646 in `emag`, 18 in `miwallpaper`), which are **completely resolved without data loss** in both `jadx/resources/` and `apktool/res/` where AAPT2 paths are restored to full unique resource names.

---

## 2. Build Metadata & Version Information

### APK 1: `com.mfashiongallery.emag` (Xiaomi Wallpaper Carousel / Mi Fashion Gallery)
* **Package / Application ID:** `com.mfashiongallery.emag`
* **Version Name / Code:** `25100121` / `2025100121`
* **Build Type / Flavor:** `release` / `rom` (`ONLINE_VERSION = false`, `GLOBAL_VERSION = false`, `ENABLE_MIUI_FT = true`, `APP_CHANNEL = "system"`)
* **Packaging Timestamp:** `20250612093133181`
* **Feature Version (`_fver` / `_feaver`):** `20160831`
* **SDK Levels:** `minSdkVersion = 28`, `targetSdkVersion = 34`, `compileSdkVersion = 33`
* **Android Gradle Plugin:** `7.3.1`
* **App ID / App Key (MiPush/Carousel):** `APP_ID = "2882303761517415879"`, `APP_KEY = "5521741580879"`
* **OneTrack App IDs:** `APP_ID = "31000000333"`, `adEventAppId = "31000000893"`
* **Embedded SDK Versions:**
  * **OkHttp:** `okhttp/4.2.2` (`okhttp3/internal/Version.java`)
  * **Xiaomi Passport / Account SSO SDK:** `5.3.0.release.66` (`versionCode = 53066`)
  * **Xiaomi Account OAuth SDK:** `0.0.1` (`versionCode = 1`)
  * **Xiaomi OneTrack SDK:** `2.1.4` (`flavor = master`, `NoImei = false`)
  * **MiPush SDK:** `5_7_8-C` (`versionCode = 50708`)
  * **Xiaomi Market SDK:** `3.2.22` (`AndroidManifest.xml`)
  * **Weibo SDK:** `0041005000` (`libweibosdkcore.so` — native OAuth signature `calcOauthSignNative`)
  * **MiWallpaper Jar:** `3.13` (`versionCode = 313`)
  * **AndroidX WebKit:** `1.3.0`, **MIUIX Core/AppCompat:** `3.1.0-alpha22`
  * **Embedded `analytics_core.apk`:** `com.miui.analytics`, `versionName = 2.7.3`, `versionCode = 2018080200`

### APK 2: `com.miui.miwallpaper` (MIUI / HyperOS MiWallpaper)
* **Package / Application ID:** `com.miui.miwallpaper`
* **Version Name / Code:** `7.1.9-ALPHA-10161709` / `500719000`
* **SDK Levels:** `minSdkVersion = 33`, `targetSdkVersion = 37`, `compileSdkVersion = 36` (`platformBuildVersionName = 16`)
* **Android Gradle Plugin:** `8.7.3`
* **Git Revision (`META-INF/version-control-info.textproto`):** `2c1bcbb26d824798998bde5cf509044af892df7d`
* **OneTrack App ID:** `31000401776` (configured with `OneTrack.setUseSystemNetTrafficOnly()`)
* **Embedded SDK Versions:**
  * **Xiaomi OneTrack SDK:** `3.1.8` (`flavor = global`, `Channel = global`)
  * **MIUIX Core:** `3.1.0-beta01`, **Kotlinx Coroutines:** `1.10.0`
  * **Native `.so` Libraries (`arm64-v8a`):** `libfastplayer.so`, `libmiffmpeg_fastplayer.so`, `libMiMainColor.so`, `libmievent.so`, `libsurface_dataspace.so` (pure media/graphics/event native libs; no hardcoded API URLs).
* **Network Permission Note:** `com.miui.miwallpaper` does **NOT** declare `android.permission.INTERNET` in `AndroidManifest.xml`. It relies on system IPC (`ContentProvider` calls to `com.mfashiongallery.emag` / `com.miui.android.fashiongallery` / `com.android.thememanager` / `com.miui.analytics.OneTrackProvider`), though it bundles both MAML's `WebViewScreenElement` and the full OneTrack 3.1.8 global HTTP client.

---

## 3. Complete API Endpoints & Hosts — `com.mfashiongallery.emag`

### 3.1 Core Wallpaper Carousel Hosts (`MiFGAppConfig.java` & `res/xml/network_debug.xml`)
| Environment | Hostname | Protocol | Source |
|---|---|---|---|
| Production (HTTPS, default) | `w.pandora.xiaomi.com` | `https://` | `MiFGAppConfig.java:36` |
| Production (HTTP fallback) | `wallpaper.pandora.xiaomi.com` | `http://` | `MiFGAppConfig.java:37` |
| Account Host | `w.pandora.xiaomi.com` | `https://` | `MiFGAppConfig.java:15` |
| Staging (cleartext allowed in `network_debug.xml`) | `staging.wallpaper.xiaomi.srv` | `http://` | `MiFGAppConfig.java:39`, `res/xml/network_debug.xml:10` |
| Preview | `mwallpaper.n.duokanbox.com` | `https://` | `MiFGAppConfig.java:35` |
| Image CDN | `wallpaper.cdn.pandora.xiaomi.com` | `https://` | `/thumbnail/{webp,jpeg,png}/{w320,w512,w720,w1080}/MiTv/{hash}` |
| Deep-link Web Host | `fashiongallery.mi.com` | `http://` & `mifg://fashiongallery/...` | `AndroidManifest.xml` |

> **Region Gate (`MiFGAppConfig.supportOnlineData()`):** `!miui.os.Build.IS_INTERNATIONAL_BUILD || Build.getRegion().equalsIgnoreCase("IN")`.

### 3.2 Core REST API Endpoints (`GalleryRequestUrl.java`, `AdServices.java`, & Callers)
Base URL: `https://w.pandora.xiaomi.com` (prefixes `/api/a1` .. `/api/a10`)

| Endpoint Path | HTTP Engine / Method | Specific Query / Body Parameters | Source Class |
|---|---|---|---|
| `/api/a1/lock/meta` | Volley GET | `is_frequency_modify` | `GalleryRequestUrl.getMiFGOnlineSettingUrl()` |
| `/api/a1/lock/lock_view` | Volley GET | `page_size`, `dat_ts`, `channel_id` | `GalleryRequestUrl.getMiFGWallpaperFetchUrl()` |
| `/api/a2/lock/lock_view` | Volley GET | `page_size` (tiny download mode aware), `dat_ts`, `channel_id` | `GalleryRequestUrl.getMiFGWallpaperFetchUrlV2()` |
| `/api/a1/lock/mvideo` | Volley GET | `page_size=10` | `GalleryRequestUrl.getMiFGVCCFetchUrl()` |
| `/api/a1/lock/rrec` | Volley GET | `page_size`, `channel_id` | `GalleryRequestUrl.getMiFGWallpaperForceFetchUrl()` |
| `/api/a1/lock/offline` | Volley GET | Common params | `GalleryRequestUrl.getMiFGOfflineItemsUrl()` |
| `/api/a1/lock/extpkg` | Volley GET | `_feaver=20160831` | `GalleryRequestUrl.getMiFGExtPkgUrl()` |
| `/api/a1/gallery/index` | Volley GET | Common params (subscribe channels) | `GalleryRequestUrl.getMiFGSubscribeItemsUrl()` |
| `/api/a1/gallery/gallery_recommend` | Volley GET | `channel_id` | `GalleryRequestUrl.getGalleryRecommUrl()` |
| `/api/a1/gallery/gallery_flow` | Volley GET | `refer_id`, `dislike_ids`, `like_ids`, `datasize`, `channel_id` | `GalleryRequestUrl.getFlowRecommUrl()` |
| `/api/a2/gallery/gallery_view` | Volley GET | `channel_id` | `HomeFragment2.java:193` |
| `/api/a2/gallery/album/search` | Volley GET | `channel_id` or `media_id` | `GalleryRequestUrl.getChannelListUrl()` / `getMediaListUrl()` |
| `/api/a3/gallery/last_page` | Volley GET (Deprecated) | `id`, `type`, `pageurl`, `bizid` | `GalleryRequestUrl.getRelatedRecommUrlForLastFeed()` |
| `/api/a4/gallery/related_recommend` | Volley GET | `id`, `type`, `title`, `tags`, `desc`, `pageurl`, `bizid` | `GalleryRequestUrl.getRelatedRecommUrlV4()` |
| `/api/a9/gallery/related_recommend` | Volley GET | Same as V4 + `refer_id`, `need_top_ad` | `GalleryRequestUrl.getRelatedRecommUrl()` |
| `/api/a1/gallery/search/seek` | Volley GET | `key`, `refer` (`0` or `1`) | `GalleryRequestUrl.getSearchKeywordUrl()`, `SearchFragment.java:415` |
| `/api/a1/gallery/search/suggest` | Volley GET | `key` | `SuggestAdapter.java:83` |
| `/api/a1/gallery/search/searchsuggest` | Volley GET | Common params | `SearchFragment.java:326` |
| `/api/a1/gallery/search/hotkeywords` | Volley GET | `page_size=20` | `HotkeyAdapter.java:120` |
| `/api/a3/gallery/tab?type=category` | Volley GET | `type=category` | `CategoryFragment2.java:85` |
| `/api/a2/gallery/tab?type=rank` | Volley GET | `type=rank` | `RankFragment.java:83` |
| `/api/a4/gallery/article` | Volley GET | `key`, `channel_id`, `tags` | `ArticleListActivity.java:102,115` |
| `/api/a1/gallery/gallery_morning` | Volley GET | Common params | `SettingVH.java:243`, `StandardModePresenter.java:291` |
| `/api/a2/gallery/gallery_morning` | Volley GET | Common params | `LaunchMorningUtil.java:59` |
| `/api/a1/gallery/gallery_morning_history` | Volley GET | Common params | `MorningGreetDetailRemoteFetcher.java:24` |
| `/api/a1/gallery/lock_history` | Volley GET | `rcm_info` | `HistoryWallpaperManager.java:36` |
| `/api/a2/gallery/collection` | Volley GET / `SimpleRequest` POST | `rcm_info` / favorite item body | `GalleryRequestUrl.getFavorPicUrl()`, `FavManager.java`, `FeedbackUtils.java:206` |
| `/api/a2/gallery/d_picture` | `SimpleRequest` POST | Dislike feedback body | `GalleryRequestUrl.getDislikePicUrl()`, `FeedbackUtils.java:616` |
| `/api/a3/gallery/user_settings` | Volley GET & POST | `setting` JSON (on POST) | `GalleryRequestUrl.getUserSettingUrl()`, `NewAccountManager.java:399,633` |
| `/api/a1/gallery/gallery_shield` | Volley POST | `tags`, `id`, `create=1` | `GalleryRequestUrl.getShieldTagUrl()`, `ShieldTagDlg.java:146` |
| `/api/a1/gallery/gallery_shields` | Volley GET | Common params | `ShieldTagDlg.java:183`, `ShieldTagActivity.java:122` |
| `/api/a2/gallery/shopping_cart` | Volley GET | Common params | `ShopEntrance.java:211` |
| `/api/a2/gallery/notify_express` | Volley GET | Common params | `express/Parser.java:271` |
| `/api/a3/gallery/notify_express` | Volley GET | `rcm_info` | `DetailDataLoader.java:104`, `EntranceVH.java:279`, `FavorListRequestManager.java:70` |
| `/api/a5/gallery/gallery_screen` | Volley GET | `subscription` (`1`/`0`), `channel_id` | `GalleryRequestUrl.getLeftLksUrl()` (non-full mode) |
| `/api/a10/gallery/left_lock_screen` | Volley GET | `count=7`, `n_dev` | `GalleryRequestUrl.getLeftLksUrl()` (full mode) |
| `/api/a10/gallery/pre/getABTestInfo` | Volley GET | Common params | `GalleryRequestUrl.getExpUrl()`, `ABTestUtils.java:117` |
| `/api/a10/gallery/user/clear` | Volley GET | Common params | `ApplicationDataRemoteCleaner.java:22` |
| `/api/a1/gallery/h5/jssdk` | Volley GET | `cp`, `eid`, optional `source_page=left_lock_screen` | `MiFGJsBridge.java:416` |
| `/api/a10/gallery/user_callback` | **Retrofit + OkHttp 4.2.2** GET | `biz`, `ad_id`, `item_type`, `op`, optional `xout_option` + Interceptor adds `_ioad`, `_miuiver`, `_andrver`, `appver` | `lks/okhttp/AdServices.java:16,19`, `lks/okhttp/NetWork.java:61-91` |

### 3.3 Common Query Parameters Injected on Every `GalleryRequestUrl` (`RequestParamHelper.java`)
| Parameter | Source / Meaning |
|---|---|
| `_vcode` | App `versionCode` (`2025100121`) |
| `_vname` | App `versionName` (`25100121`) |
| `_fver` | Feature version (`20160831`) |
| `_locale` | Device locale (`zh_CN`, etc.) |
| `region` | `miui.os.Build.getRegion()` (fallback `"Error-CN"`) or country code |
| `_miuiver` | `android.os.Build.VERSION.INCREMENTAL` |
| `_mvname` | `ro.miui.ui.version.name` or `ro.mi.os.version.name` |
| `_miui_ver_t` | `"stable"`, `"alpha"`, `"dev"`, or `"non-miui"` |
| `_andrver` | `android.os.Build.VERSION.RELEASE` |
| `_andrid` | MD5 of `Settings.Secure.ANDROID_ID` |
| `_devid` | `ANDROID_ID` MD5 (fallback: OAID) |
| `_ioad` | OAID (`WLReflect.getOAID()`) |
| `_res` | Display resolution (`hd720`, `hd1080`, `hd1440`, `hd2160`, or `WxH`) |
| `_model` | `android.os.Build.MODEL` |
| `_dev` | `android.os.Build.DEVICE` |
| `_devtype` | `"1"` |
| `_net_type` | Network type int |
| `_nonce` | Random int seeded by `System.currentTimeMillis()` |
| `_ts` | Unix timestamp (seconds) |
| `urs` | Recommend switch status |
| `pas` | Personalized ad switch (`1`/`0`, if non-null) |
| `r_eimi` | `"true"` if `ro.miui.restrict_imei_p == "1"` else `"false"` |
| `_usertype` | Account user type from `NewAccountManager` |
| `opaque` | Signature field (currently `genSignature()` returns `null` in this build) |

*Note: Retrofit/OkHttp calls via `NetWork.CommonInterceptor` (`NetWork.java:61-91`) instead append `_ioad`, `_miuiver` (`ro.miui.ui.version.name` / `ro.mi.os.version.name`), `_andrver`, and `appver` (`versionCode`).*

### 3.4 All Other URLs & SDK Endpoints in `com.mfashiongallery.emag`

#### Web / Legal / Help / Deep Links
* **FAQ WebView:** `https://web.vip.miui.com/page/info/mio/mio/pictorial?app_version=dev.20037&isInApp=true&version=1` (`CommonQuestionClickAction.java`)
* **Wallpaper Carousel Privacy Policy:** `https://privacy.mi.com/Wallpaper-Carousel/{locale}/` (fallback `zh_CN/`) (`MiFGUtils.java:1717`)
* **MIUI Privacy Policy:** `http://www.miui.com/res/doc/privacy.html?region={region}&lang={locale}` (`MiFGUtils.java:1702`)
* **MIUI EULA:** `http://www.miui.com/res/doc/eula.html?lang={locale}` (`MiFGUtils.java:1729`)
* **Mi Account Privacy / Agreement:** `https://privacy.mi.com/miaccount/{locale}/` & `https://static.account.xiaomi.com/html/agreement/user/{locale}.html` (`MiFGUtils.java:1742,1754`)
* **ICP Filing:** `https://beian.miit.gov.cn` (`AboutActivity.java`)
* **MIUI Privacy Policy SDK (`com.miui.privacypolicy`):**
  * `https://data.sec.miui.com/privacy/agree/v1`
  * `https://data.sec.miui.com/privacy/get/v1`
  * `https://data.sec.miui.com/privacy/latestVersion`
  * `https://data.sec.miui.com/privacy/revoke/v1`
* **Custom App Deep Links (`mifg://` & `http://fashiongallery.mi.com`):**
  * `/h5`, `/html5`, `/story`, `/article_detail`, `/landing_page_h5`, `/web_view`, `/main`, `/lockcontent`, `/content`, `/fav_list`, `/wallpaper_history`, `/search`, `/enable_provider`, `/player_preview`, `/detail`, `/preview`, `/lock_detail`, `/express_preview`, `/jump_setting`, `/ssetting`, `/addcw`, `/lks`, `/morning_list`, `/lks_morning_list`, `/morning_greet`, `/article_list`, `/about`, `/privacy`, `/permission`, `/channel_list`, `/wploop`
* **Market / App Store Schemes:** `market://details?id=...`, `mimarket://details`, `mimarket://details/detailcard`, `mimarket://details/detailmini`, `mimarket://comments?id=com.mfashiongallery.emag&back=true`, `mimarket://search?q=`, `http://home.mi.com/main`

#### Xiaomi OneTrack 2.1.4 & Analytics SDK (including ASCII `byte[]`-encoded domains)
* **Decoded `byte[]` Tracking Hosts (`com/xiaomi/onetrack/util/x.java`):**
  * CN: `https://tracking.miui.com`
  * INTL: `https://tracking.intl.miui.com`
  * IN: `https://tracking.india.miui.com`
  * RU: `https://tracking.rus.miui.com`
  * Paths: `/track/v4`, `/track/key_get`
* **Decoded `byte[]` Config Hosts (`com/xiaomi/onetrack/util/x.java`):**
  * CN: `https://sdkconfig.ad.xiaomi.com`
  * INTL: `https://sdkconfig.ad.intl.xiaomi.com`
  * IN: `https://sdkconfig.ad.india.xiaomi.com`
  * RU: `https://sdkconfig.ad.rus.xiaomi.com`
  * Paths: `/api/v4/detail/config`, `/api/v4/detail/config_common`
* **OneTrack Device WriteBack:** `/api/open/device/writeBack` (`com/xiaomi/onetrack/util/d.java`)
* **Ad / Monitor Domains:** `api.ad.xiaomi.com`, `monitor-check.ad.xiaomi.com`
* **Analytics Core Updater (`com/xiaomi/analytics/internal/UpdateManager.java`):**
  * `https://sdkconfig.ad.xiaomi.com/api/checkupdate/lastusefulversion2?`
  * `https://sdkconfig.ad.intl.xiaomi.com/api/checkupdate/lastusefulversion2?`

#### Embedded `assets/analytics_core.apk` (`com.miui.analytics` v2.7.3)
* `http://tracking.miui.com/track/v1` (dynamically rewritten via `DomainManager` to `tracking.india.miui.com` for `IN` or `intl.` prefix for global)
* `https://miuiboot.tracking.miui.com/bootlog` (`collection/c.java`)
* `https://mds.mistat.xiaomi.com/api/query/list/range` (`service/f.java`)
* `https://storeconfig.mistat.xiaomi.com/api/store/location_config` (`collection/h.java`)
* `https://sdkconfig.ad.xiaomi.com/api/detail/` (`service/a.java`)
* `https://sdkconfig.ad.xiaomi.com/api/checkupdate/lastusefulversion2?` & `https://sdkconfig.ad.intl.xiaomi.com/api/checkupdate/lastusefulversion2?` (`m.java`)
* `http://api.ad.xiaomi.com/video/uploadLog?appKey=PHONE_VIDEO` (`d/c.java`)

#### Xiaomi Passport / Account / Verification / Push / Market / Social SDKs (bundled in `emag`)
* **Passport / Account (`com/xiaomi/accountsdk/account/URLs.java`):**
  * Prod: `https://account.xiaomi.com` (`/pass`, `/pass2`, `/oauth2/`, `/helpcenter`, `/fe/family`, `/about/protocol/agreement?_locale=%s`), `https://api.account.xiaomi.com/pass` (`/v2`, `/v2/safe`, `/v3`, `/notice/config`), `https://open.account.xiaomi.com/third/`, `https://api.device.xiaomi.net` (`/modelinfos`, `/api/user/device/setting`, `/api/user/devices/setting`), `https://api.g.micloud.xiaomi.net/micAnonymous/mic/account/config`, `https://act.account.xiaomi.com/pass/activator`, `https://v.id.mi.com/visitor/{login,register}`, `https://tz.sec.xiaomi.com/session`
  * Preview/Staging: `http://account.preview.n.xiaomi.net`, `http://api.account.preview.n.xiaomi.net`, `http://open.account.preview.n.xiaomi.net`, `http://api.device.preview.n.xiaomi.net`, `http://api.micloud.preview.n.xiaomi.net`, `http://act.preview.account.xiaomi.com`, `http://visitor.preview.n.xiaomi.net`
* **Verification / Captcha SDK (`com/xiaomi/verificationsdk/internal/Constants.java`):**
  * Prod: `https://verify.sec.xiaomi.com` (`/captcha/v2/config`, `/captcha/status`, `/captcha/v2/data?`)
  * Staging: `https://infosec-captcha-staging.pt.xiaomi.com`
* **MiPush 5.7.8-C (`com/xiaomi/push/`):**
  * `app.chat.xiaomi.net`, `cn.app.chat.xiaomi.net`, `sandbox.xmpush.xiaomi.com`, `https://cn.register.xmpush.xiaomi.com` (`/pass/v2/register`, `/pass/v2/register/encrypt`), `https://resolver.msg.xiaomi.net/psc/?t=a`, `https://%1$s/gslb/?ver=5.0`, debug/internal `http://10.38.162.35:9085`
* **Market Auto-Update SDK (`com/market/sdk/ServerType.java`):**
  * CN: `https://api.developer.xiaomi.com/autoupdate/` (`/autoupdate/updateself`)
  * Global: `https://global.developer.xiaomi.com/autoupdate/`
* **Third-Party Social Auth/Share SDKs:**
  * **Weibo:** `https://api.weibo.com/oauth2/access_token`, `https://api.weibo.com/oauth2/default.html`, `https://open.weibo.cn/oauth2/authorize?`, `https://service.weibo.com/share/mobilesdk.php`, `https://service.weibo.com/share/mobilesdk_uppic.php`
  * **WeChat:** `https://open.weixin.qq.com/connect/sdk/qrconnect?...`, `https://long.open.weixin.qq.com/connect/l/qrconnect?f=json&uuid=%s`
  * **QQ:** `https://graph.qq.com/oauth2.0/authorize?response_type=code&display=wap&redirect_uri=https://account.xiaomi.com/pass/sns/login/load&client_id=`

---

## 4. Complete API Endpoints, IPC & Hosts — `com.miui.miwallpaper`

### 4.1 Xiaomi OneTrack 3.1.8 Global SDK (including EU & Google Pub/Sub `byte[]` endpoints)
*Even though `MiWallpaper` lacks `INTERNET` permission and calls `OneTrack.setUseSystemNetTrafficOnly()`, the full OneTrack 3.1.8 Global networking stack is compiled into `classes.dex`:*

* **Decoded `byte[]` Tracking Hosts (`com/xiaomi/onetrack/util/aa.java`):**
  * CN: `https://tracking.miui.com`
  * **EU (EEA + UK — 33 country codes in `util/a.java:54`):** `https://tracking.eu.miui.com`
  * INTL: `https://tracking.intl.miui.com`
  * IN: `https://tracking.india.miui.com`
  * RU: `https://tracking.rus.miui.com`
  * Paths: `/track/v4`, `/track/key_get`
* **Decoded `byte[]` Config Hosts (`com/xiaomi/onetrack/util/aa.java`):**
  * CN: `https://sdkconfig.xiaomi.com`
  * **EU:** `https://sdkconfig.eu.xiaomi.com`
  * INTL: `https://sdkconfig.intl.xiaomi.com`
  * IN: `https://sdkconfig.india.xiaomi.com`
  * RU: `https://sdkconfig.rus.xiaomi.com`
  * Paths: `/api/v4/detail/config`, `/api/v4/detail/config_common`, `/api/v1/token`, `/api/ex/lastUseful`
* **Decoded `byte[]` Google Cloud Pub/Sub Upload Endpoint (`com/xiaomi/onetrack/c/s.java:17,23,214`):**
  * `https://pubsub.googleapis.com/v1/projects/{projectID}/topics/{topic}:publish`
* **Other OneTrack Paths:** `api.ad.xiaomi.com`, `/api/open/device/writeBack`
* **EU Country Routing Set (`com/xiaomi/onetrack/util/a.java:54`):** `AT, BE, BG, HR, CY, CZ, DK, EE, FI, FR, DE, EL, GR, HU, IS, IE, IT, LV, LI, LT, LU, MT, NL, NO, PL, PT, RO, SK, SI, ES, SE, UK, GB`

### 4.2 Inter-App IPC / ContentProvider APIs (Connecting `miwallpaper` ↔ `emag` / ThemeManager / System)
* **`WallpaperAuthorityUtil.java:23`:**
  * CN builds (`!IS_INTERNATIONAL_BUILD`): `content://com.xiaomi.tv.gallerylockscreen.lockscreen_magazine_provider` (handled by `com.mfashiongallery.emag.LockscreenMagazineProvider`)
  * Global/International builds (`IS_INTERNATIONAL_BUILD`): `content://com.miui.android.fashiongallery.lockscreen_magazine_provider`
  * Calls invoked by `miwallpaper`: `updateLockWallpaper`, `getNextLockWallpaperUri`, `dataCallback`
* **`miwallpaper` Exported Providers:**
  * `content://com.miui.miwallpaper.keyguard.wallpaper` (`WallpaperProvider.java`, caller whitelist: `com.android.systemui`, `com.android.thememanager`, gallery pkg, `com.miui.home`, `com.android.incallui`, `com.miui.gallery`; methods: `setLockWallpaperAuthority`, `getMiuiWallpaperPreview`, `getLockWallpaper`, `setLockWallpaperUpdateMinute`, `SET_LOCK_SCREEN_MAGAZINE_STATUS`, `getLockScreenPath`, `getLockWallpaperInfo`)
  * `content://com.miui.miwallpaper.wallpaper` (`com.miui.superwallpaper.WallpaperProvider`)
  * `content://com.miui.miwallpaper.resource.wallpaper` (`SuperWallpaperResourceProvider`)
  * `content://com.miui.superwallpaper.SuperWPSettingsSearchProvider`
  * `content://com.miui.miwallpaper.provider.bugreport` (`DumpLogProvider`)
* **Other ContentProvider URIs Accessed by `miwallpaper`:**
  * `content://com.android.thememanager.theme_provider`, `content://com.android.thememanager.check_miui_version`, `content://com.android.thememanager.notify_theme_superwallpaper_restore_default`, `content://com.android.thememanager.otaupdate.provider`, `content://com.android.thememanager.theme_auto_change_wallpaper`, `content://com.miui.aod.superwallpaper`, `content://com.miui.maml.provider`, `content://com.miui.analytics.OneTrackProvider/{insId,monitorConfig,traceId}`

---

## 5. Browser / WebView Attributes, User-Agents & JS Bridges (Both APKs)

### 5.1 Complete User-Agent Catalog

| Component / SDK | APK | Exact User-Agent Construction / Value | Source File & Line |
|---|---|---|---|
| **OkHttp 4.2.2 (Retrofit `AdServices`)** | `emag` | `okhttp/4.2.2` (injected by `BridgeInterceptor` if header unset) | `okhttp3/internal/Version.java:9`, `BridgeInterceptor.java:71` |
| **Volley / `HttpURLConnection` (`GalleryRequestUrl`, `CheckUrlTask`, `HttpGetTicker`, `HttpPostTicker`)** | `emag` | Default Android `Dalvik/2.1.0 (Linux; U; Android ...)` (`System.getProperty("http.agent")`); no custom UA override in `VolleyHelper` or `GalleryRequestUrl` | `VolleyHelper.java`, `HttpGetTicker.java`, `HttpPostTicker.java`, `CheckUrlTask.java` |
| **Glide Image Loader** | `emag` | Sanitized `System.getProperty("http.agent")` via `LazyHeaders.getSanitizedUserAgent()` | `com/bumptech/glide/load/model/LazyHeaders.java:74-85,152` |
| **`CustomWebView` (`LockWallpaperHtml5Activity`, `LockWallpaperHtml5ActivityNew`, `WebViewActivity`)** | `emag` | Default Android System WebView UA (no `setUserAgentString` override) | `com/mfashiongallery/emag/ui/webview/CustomWebView.java:88-101` |
| **MAML `WebViewScreenElement`** | **Both** (`emag` & `miwallpaper`) | Dynamically set from MAML XML attribute `userAgent` (`element.getAttribute("userAgent")`); defaults to System WebView UA if omitted | `com/miui/maml/elements/WebViewScreenElement.java:136-139` (`miwallpaper`), `:141-143` (`emag`) |
| **Xiaomi Passport HTTP (`XMPassportUserAgent`)** | `emag` | `<http.agent> APP/<strippedPkg> APPV/<versionCode> MK/<Base64(ro.product.marketname or Build.MODEL, NO_WRAP)> SDKV/5.3.0.release.66 PassportSDK/5.3.0.release.66 passport-ui/5.3.0.release.66 XiaomiAccountSSO/5.3.0.release.66 [CPN/<callingPkg>] [RSR/<bool>]` | `com/xiaomi/accountsdk/account/XMPassportUserAgent.java:20-195`, `PassportSDK.java:63-65` |
| **Xiaomi Passport WebView (`PassportJsbWebView`)** | `emag` | `<defaultWebViewUA> APP/<strippedPkg> APPV/<versionCode> XiaoMi/HybridView/ MK/<Base64(marketname)> SDKV/5.3.0.release.66 PassportSDK/5.3.0.release.66 passport-ui/5.3.0.release.66 XiaomiAccountSSO/5.3.0.release.66 WebViewType/PassportJSBWebView` *(also echoed Base64-encoded in `NativeUserAgent` cookie!)* | `com/xiaomi/passport/webview/PassportJsbWebView.java:140`, `XMPassportUserAgent.java:144-146`, `CookieFillAccountDeviceParamsULPT.java:53` |
| **Passport File Transfer WebView** | `emag` | `<existingWebViewUA> SupportFileTransfer/1.0 ` | `com/xiaomi/accountsdk/account/utils/WebViewFileTransferUtils.java:46-47` |
| **Xiaomi OAuth SDK (`WebViewOauth` & `AuthorizeActivityBase`)** | `emag` | `<http.agent or WebViewUA> Passport/OAuthSDK/0.0.1 mi/OAuthSDK/VersionCode/1` | `WebViewOauth.java:112`, `AuthorizeActivityBase.java:267` |
| **Passport SNS SDK (`SNSManager` / `SNSRequest`)** | `emag` | WebView: `<WebViewUA> AndroidSnsSDK/5.3.0.release.66` / HTTP: `<http.agent> AndroidSnsSDK/5.3.0.release.66 [extra]` | `SNSManager.java:280`, `SNSRequest.java:51,69,109,132,201` |
| **Xiaomi Verification / Captcha SDK (`VerificationManager`, `SensorHelper`, `VerifyRequest`)** | `emag` | WebView: `<WebViewUA> androidVerifySDK/5.3.0.release.66 androidVerifySDK/VersionCode/53066 AppPackageName/com.mfashiongallery.emag` / HTTP: `<http.agent> AndroidVerifySDK/5.3.0.release.66` | `VerificationManager.java:321,817-824`, `SensorHelper.java:182`, `VerifyRequest.java:23` |
| **MiPush Notification Image Fetcher** | `emag` | `Mozilla/5.0 (Linux; U;) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/71.0.3578.141 Mobile Safari/537.36 XiaoMi/MiuiBrowser` (header key lowercase `User-agent`) | `com/xiaomi/push/service/aw.java:116` |
| **Weibo SDK WebView** | `emag` | `<Build.MANUFACTURER>-<Build.MODEL>_<Build.VERSION.RELEASE>_weibosdk_0041005000_android` | `com/sina/weibo/sdk/web/WebActivity.java:163`, `com/sina/weibo/sdk/b/e.java:140-151` |

### 5.2 WebView Configuration & Browser Attributes

#### 1. `CustomWebView` (`emag` — used by `WebViewActivity`, `LockWallpaperHtml5Activity`, `LockWallpaperHtml5ActivityNew`)
* `WebView.setWebContentsDebuggingEnabled(false)`
* `CookieManager.getInstance().removeAllCookie()` on init
* `JavaScriptEnabled = true`, `DomStorageEnabled = true`, `LoadWithOverviewMode = true`, `UseWideViewPort = true`, `LoadsImagesAutomatically = true`, `PluginState = ON`, `DefaultTextEncodingName = "utf-8"`, `TextZoom = 100`
* `MixedContentMode = 0` (`MIXED_CONTENT_ALWAYS_ALLOW` on API >= 21)
* `AllowFileAccess = false`, `AllowFileAccessFromFileURLs = false`, `AllowUniversalAccessFromFileURLs = false`, `AllowContentAccess = false`, `GeolocationEnabled = false`, `SaveFormData = false`, `SavePassword = false`
* Force dark mode in `WebViewActivity`: `WebSettingsCompat.setForceDark(settings, FORCE_DARK_ON)` when dark mode is active
* Lockscreen security behavior: clears clipboard and disables long-click/haptics when `keyguardManager.isKeyguardLocked()`
* SSL errors: `CustomWebViewClient.onReceivedSslError()` calls `sslErrorHandler.cancel()` for all primary errors (`0..5`); ignores resource errors for `https://www.google-analytics.com` and `127.0.0.1`
* **URL Whitelist for JS Bridge Injection (`MiFGUtils.isUrlInWhitelist()` + `MiFGSettingUtils.getWhiteListUrl()`):**
  * Requires `https://` scheme AND exact host match against remote setting `whitelist_url`, defaulting to:
    `yiyouliao.com`, `w.pandora.xiaomi.com`, `s1.mi.comweb.vip.miui.com` *(literal typo in APK missing comma)*, `lite.a.market.xiaomi.com`, `t6.a.market.xiaomi.com`, `site.e.mi.com`, `staging.site.e.mi.com`, `staging-site.e.mi.com`, `cnbj1.fds.api.xiaomi.com`
* **JavaScript Interfaces (`@JavascriptInterface`):**
  * **`window.mifgJsBridge`** (`MiFGJsBridge.java`, injected in `WebViewActivity` on whitelisted HTTPS URLs): `getPageFrom`, `getExpIdList`, `getRefType`, `isDarkModeEnabled`, `getApkVersion`, `adExposeEvent`, `adClickEvent`, `adDownloadButtonClickEvent`, `adPrivacyEvent`, `adIntroductionEvent`, `adPermissionEvent`, `adCloseEvent`, `getAppStatus`, `getAppDownloadState`, `requestAd` (calls `/api/a1/gallery/h5/jssdk`)
  * **`window.miui`** (`MiuiJsBridge.java`, injected in `LockWallpaperHtml5Activity*` on whitelisted HTTPS URLs): `isFeatureSupport`, `startInstallAppDirectly`, `startInstallAppDirectly1`, `getAppDownloadState`, `pauseDownloadAppDirectly`, `resumeDownloadAppDirectly`, `setCallbackForNotifyAppLaunch`, `getApkVersion`

#### 2. `PassportJsbWebView` (`emag` — Xiaomi Account login/WebView)
* `JavaScriptEnabled = true`, `DomStorageEnabled = true`, `DatabaseEnabled = true`, `AllowContentAccess = false`, `AllowFileAccess = false`, `SavePassword = false`, `SaveFormData = false`, `SupportZoom = false`
* Removes legacy dangerous interfaces: `searchBoxJavaBridge_`, `accessibility`, `accessibilityTraversal`
* Injects `PassportJsbMethodInvoker` (`isMethodSupported`, `invokeMethod`)
* **Injected Cookies on `https://.account.xiaomi.com` (`CookieFillAccountDeviceParamsULPT.java` & `HttpCookies.java`):**
  * `deviceId` (hashed device ID), `userSpaceId`, `fidNonce`, `fidNonceSign`, `userId`, `passToken`, `NativeUserAgent` (Base64 NO_WRAP of WebView User-Agent)

#### 3. `WebViewScreenElement` (MAML — present in **BOTH** `emag` & `miwallpaper`)
* `JavaScriptEnabled = true`, `AllowContentAccess = false`, `InitialScale = 100`
* Blocks `http://` cleartext URLs in `loadUrl()` (`Cleartext HTTP traffic not permitted`)
* Optional `userAgent`, `uri`, `uriExp`, `cachePage`, `useNetwork` (`all` / `wifi`) attributes from MAML manifest XML
* **JavaScript Interface (`window.maml`):** `MamlInterface` — `doAction`, `getDouble`, `getObj`, `getString`, `putDouble`, `putInt`, `putObj`, `putString`, `registerDoubleVariable`, `registerVariable`

#### 4. Analytics / OneTrack WebView Bridges
* `emag`: `com.xiaomi.analytics.Analytics` (`trackCustomAction`, `trackEventAction`, `trackAdAction`) & `com.xiaomi.onetrack.AppWebViewInterface` (`track`)
* `miwallpaper`: `com.xiaomi.onetrack.AppWebViewInterface` (`track`)

---

## 6. Complete HTTP Headers & Cookies Inventory (Both APKs)

| Component / Class | APK | HTTP Request Headers & Values |
|---|---|---|
| **`GalleryRequestUrl` (`VolleyGsonRequest`)** | `emag` | `Cookie: serviceToken=<token>` (injected via `getHeaders()` when Xiaomi account token exists) |
| **`Downloader` / `AccessoryDownloadWorker` / `URLConnectionWorker`** | `emag` | `Range: bytes=<start>-` or `bytes=<start>-<end>` |
| **`HttpPostTicker`** | `emag` | `Accept-Encoding: gzip` |
| **`com.miui.privacypolicy.NetUtils`** | `emag` | `Content-Type: application/json; charset=UTF-8`, `sign: <HMAC/hash with SALT>`, `timestamp: <ts>`, `source: sdk` |
| **`com.xiaomi.onetrack.g.b` (OneTrack 2.1.4 & 3.1.8)** | **Both** | `Content-Type: application/octet-stream` (track upload) / `application/x-www-form-urlencoded` (config/token) / `application/json` (Pub/Sub), `OT_SID: <sid>`, `OT_ts: <millis>`, `OT_net: <netType>`, `OT_sender: <pkg>`, `OT_protocol: 3.0`, plus in `miwallpaper` OneTrack 3.1.8: `Connection: <custom>`, `accept: */*`, `connection: Keep-Alive`, `Authorization: Bearer <token>` (or raw token for Pub/Sub) |
| **`com.xiaomi.accountsdk.request.SimpleRequest`** | `emag` | `Content-Type: application/x-www-form-urlencoded` (or custom), `User-Agent: <XMPassportUserAgent>`, `Cookie: <joined cookies>`, plus dynamic `host` header override |
| **`com.xiaomi.accountsdk.request.UploadFileRequest`** | `emag` | `Connection: Keep-Alive`, `Content-Type: multipart/form-data;boundary=<b64>`, `Cache-Control: no-cache` |
| **`com.xiaomi.account.auth.AuthorizeHelper` / `WebViewOauth`** | `emag` | `Authorization: <MAC/Bearer>`, `Cookie: <joined>`, `User-Agent: <Passport/OAuthSDK/0.0.1 ...>` |
| **`com.xiaomi.push.bf` / `aw`** | `emag` | `User-Agent` / `User-agent`, `Cookie`, `Connection: Keep-Alive`, `Content-Type: multipart/form-data;boundary=*****`, `Content-Encoding: gzip` |
| **`com.sina.weibo.sdk.net.b`** | `emag` | `Connection: Keep-Alive`, `Charset: UTF-8` + bundle headers |
| **Embedded `analytics_core.apk` (`service/a.java`, `f.java`, `l.java`)** | `emag` | `Accept-Encoding: gzip, deflate` |



additional content form another attempt 

# Complete Decompilation Report — Mi Wallpaper Carousel (`25100260-CAROUSEL`)

## 1. Source APK Metadata

- **Source file:** `C:\Users\debas\Downloads\Mi Wallpaper Carousel_25100260-CAROUSEL.apk`
- **Size:** 24,364,499 bytes (~23.2 MB)
- **Package:** `com.mfashiongallery.emag`
- **Application class:** `com.mfashiongallery.emag.MiFashionGalleryApp`
- **Version:** `25100260-CAROUSEL` (`versionCode: 2025100260`)
- **SDK:** `minSdkVersion: 28`, `targetSdkVersion: 35`
- **DEX files:** `classes.dex` (7,696 classes), `classes2.dex` (7,633 classes), `classes3.dex` (3,037 classes) — **18,366 classes total** (123,344 methods, 3,381,055 bytecode instructions)
- **Native libraries (arm64-v8a):** `libRSSupport.so`, `librs.darken.so`, `librsjni.so`, `librsjni_androidx.so`, `libweibosdkcore.so`

---

## 2. Output Directory Layout (3-Layer Lossless Pipeline)

All outputs are stored in `c:\Users\debas\Downloads\Antigravity\Decomile regular Carousel APK\`:

| Folder / File | Tool & Flags | Purpose |
|---|---|---|
| `raw/` | Python `zipfile` extract | Byte-for-byte unmodified extraction of all **4,185 / 4,185** APK archive entries (`classes*.dex`, `resources.arsc`, `AndroidManifest.xml`, `assets/`, `res/`, `lib/`, `com/`, `okhttp3/`, `kotlin/`, `META-INF/`). |
| `apktool/` | `apktool 3.0.3` (`d -f -a --keep-broken-res`) | Lossless Smali disassembly of all 3 DEX files (`smali/`, `smali_classes2/`, `smali_classes3/`), decoded `AndroidManifest.xml`, decoded `res/` XMLs (`strings.xml`, `xml/network_debug.xml`, etc.), `assets/`, `lib/`, `original/`, `unknown/`, and `apktool.yml`. |
| `jadx/` | `jadx 1.5.6` (`--show-bad-code --respect-bytecode-access-modifiers --comments-level info`) | Full readable Java source (`jadx/sources/`, 7,941 `.java` files) + decoded resources (`jadx/resources/`, 4,543 files). Original identifiers preserved (no `--deobf` renaming) so class, field, method, and reflection/serialization names match Smali 1:1. |
| `apktool_decompile.log` | `apktool` stdout/stderr | Complete Apktool decode log (0 errors, 0 warnings). |
| `jadx_decompile.log` | `jadx` stdout/stderr | Complete JADX decompilation log with all info/warning/error entries. |

---

## 3. Completeness & Integrity Verification

### File & Class Counts
- **Raw archive extraction:** 4,185 / 4,185 files verified (0 archive case-insensitive collisions).
- **Apktool Smali disassembly:** 18,366 / 18,366 classes verified (100% lossless):
  - `apktool/smali/`: **7,696 / 7,696** `.smali` files
  - `apktool/smali_classes2/`: **7,633 / 7,633** `.smali` files
  - `apktool/smali_classes3/`: **3,037 / 3,037** `.smali` files
- **JADX Java decompilation:** Loaded all **18,366** classes (123,344 methods) into **7,941** `.java` compilation units (inner/anonymous classes merged into enclosing `.java` files) and **4,543** resource files.

### Windows Case-Insensitive Filesystem Audit
- Audited all 18,366 DEX class descriptors for case collisions on NTFS.
- Found **exactly 1 collision**: `Lcom/xiaomi/push/R;` vs `Lcom/xiaomi/push/r;` (in `classes2.dex`).
- **Both are safely preserved without overwriting:**
  - In `apktool/smali_classes2/com/xiaomi/push/`: `R.smali` and `r.1.smali`
  - In `jadx/sources/com/xiaomi/push/`: `R.java` and `C0117r.java` (tagged `/* JADX INFO: renamed from: com.xiaomi.push.r, reason: case insensitive filesystem */`)

### JADX Method-Level Warnings/Errors
- Out of **123,344 methods**, only **68 nodes** logged JADX decompilation errors (99.94% clean high-level Java):
  - **67** are in standard/third-party libraries (`kotlinx.coroutines`: 52, `kotlin.*`: 7, `androidx.*`: 6, `com.google.*`: 1, `miuix.pickerwidget`: 1).
  - **1** is in app code: `com.mfashiongallery.emag.app.detail.InnerDetailActivity.CloseReceiver.onReceive(Context, Intent)`.
- Because `--show-bad-code` was enabled, partial/fallback instructions are still emitted in `jadx/sources/`, and 100% exact bytecode is preserved in `apktool/smali*/`.

---

## 4. Key Structural Map for Inspecting Networking, URLs, Configs & WebViews

### Manifest & Resource Configs
- `apktool/AndroidManifest.xml` & `jadx/resources/AndroidManifest.xml` (`usesCleartextTraffic="true"`, `networkSecurityConfig="@xml/network_debug"`)
- `apktool/res/xml/network_debug.xml`
- `apktool/res/values/strings.xml` & `jadx/resources/res/values/strings.xml`

### Core App Networking, URLs, Config & WebView Packages (`jadx/sources/com/mfashiongallery/emag/`)
- **Top-level config & URLs:**
  - `GalleryRequestUrl.java`
  - `MiFGAppConfig.java`
  - `FeatureConfigPolicy.java`
  - `SettingConfig.java`
  - `BuildConfig.java`
  - `APIActivity.java`
- **Networking stack (`network/` — 19 files):**
  - `RequestUrl.java`, `MiFGNetConstants.java`, `RequestParamHelper.java`, `UrlEncodeUtils.java`
  - `MiFGCookiesManager.java`, `BaseRequest.java`, `BodyRequest.java`, `GeneralRequest.java`, `GsonRequest.java`, `MiFGRequest.java`, `OffsetRequest.java`, `OneTimeRequest.java`, `PagedRequest.java`
  - `NetworkRequestEngine.java`, `VolleyHelper.java`, `VolleyGsonRequest.java`, `VolleyNetWorkRequestEngine.java`
- **Lockscreen & OkHttp networking (`lks/` & `express/`):**
  - `lks/okhttp/NetWork.java`, `lks/network/LksPagedRequest.java`, `lks/WallpaperConfig.java`
  - `express/URLConnectionWorker.java`, `express/URLConnectionPayload.java`
- **WebView / Browser components:**
  - `ui/webview/CustomWebView.java`, `ui/webview/CustomWebViewClient.java`, `ui/webview/CustomWebChromeClient.java`
  - `app/story/WebViewActivity.java`
  - `lks/ad/LandingWebController.java`
- **Account & Telemetry/Tracking (`account/`, `newaccount/`, `statistics/`):**
  - `account/LoginManager.java`, `account/UserAccountManager.java`, `newaccount/NewAccountManager.java`
  - `statistics/CommonParamCache.java`, `statistics/StatParamsBuilder.java`, `statistics/tracker/HttpGetTicker.java`, `statistics/tracker/HttpPostTicker.java`
- **Bundled Xiaomi / MIUI SDKs:**
  - `jadx/sources/com/xiaomi/` (1,464 files)
  - `jadx/sources/com/miui/` (317 files)
  - `jadx/sources/okhttp3/` (OkHttp stack)
