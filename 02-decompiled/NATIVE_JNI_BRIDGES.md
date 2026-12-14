# تقرير المكتبات الأصلية وواجهات JNI وفحص الحماية الثنائية ELF — com.wooya.mobile

- **عدد ملفات `.so`**: 30
- **استدعاءات `System.loadLibrary`**: 3
- **دوال `native` المصرح بها في JADX**: 20

## 1. جدول الحماية الثنائية لمكتبات `.so` (NX / RELRO / PIE / Stack Canary)
| المكتبة | المعمارية | NX | RELRO | PIE | Stack Canary | الحجم |
| --- | --- | --- | --- | --- | --- | ---: |
| `lib/arm64-v8a/libBugly.so` | ELF64 | Yes | FULL | Yes | Yes | 186 KB |
| `lib/arm64-v8a/libBugly_Native.so` | ELF64 | Yes | FULL | Yes | Yes | 194 KB |
| `lib/arm64-v8a/libCNamaSDK.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 9212 KB |
| `lib/arm64-v8a/libagora-fdkaac.so` | ELF64 | Yes | FULL | Yes | Yes | 705 KB |
| `lib/arm64-v8a/libagora-ffmpeg.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 6793 KB |
| `lib/arm64-v8a/libagora-rtc-sdk.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 28749 KB |
| `lib/arm64-v8a/libagora-soundtouch.so` | ELF64 | Yes | FULL | Yes | Yes | 193 KB |
| `lib/arm64-v8a/libagora_ai_noise_suppression_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 2982 KB |
| `lib/arm64-v8a/libagora_audio_beauty_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 2040 KB |
| `lib/arm64-v8a/libagora_content_inspect_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 1675 KB |
| `lib/arm64-v8a/libagora_video_encoder_extension.so` | ELF64 | Yes | FULL | Yes | Yes | 578 KB |
| `lib/arm64-v8a/libandroidx.graphics.path.so` | ELF64 | Yes | FULL | Yes | Yes | 9 KB |
| `lib/arm64-v8a/libaosl.so` | ELF64 | Yes | FULL | Yes | Yes | 580 KB |
| `lib/arm64-v8a/libc++_shared.so` | ELF64 | Yes | FULL | Yes | Yes | 914 KB |
| `lib/arm64-v8a/libdatastore_shared_counter.so` | ELF64 | Yes | FULL | Yes | Yes | 6 KB |
| `lib/arm64-v8a/libfuai.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 7886 KB |
| `lib/arm64-v8a/libhigh_available_android.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 11342 KB |
| `lib/arm64-v8a/libhttpdns.so` | ELF64 | Yes | FULL | Yes | Yes | 255 KB |
| `lib/arm64-v8a/libimage_processing_util_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 31 KB |
| `lib/arm64-v8a/libligoandroid.so` | ELF64 | Yes | FULL | Yes | Yes | 98 KB |
| `lib/arm64-v8a/libmarsxlog.so` | ELF64 | Yes | FULL | Yes | Yes | 658 KB |
| `lib/arm64-v8a/libmmkv.so` | ELF64 | Yes | FULL | Yes | Yes | 583 KB |
| `lib/arm64-v8a/libndklib-common.so` | ELF64 | Yes | FULL | Yes | No | 9 KB |
| `lib/arm64-v8a/libne_audio.so` | ELF64 | Yes | FULL | Yes | Yes | 1570 KB |
| `lib/arm64-v8a/libsud.so` | ELF64 | Yes | PARTIAL | Yes | Yes | 21544 KB |
| `lib/arm64-v8a/libsurface_util_jni.so` | ELF64 | Yes | FULL | Yes | Yes | 4 KB |
| `lib/arm64-v8a/libtraceroute.so` | ELF64 | Yes | FULL | Yes | Yes | 91 KB |
| `lib/arm64-v8a/libturingpri_mini.so` | ELF64 | Yes | FULL | Yes | Yes | 302 KB |
| `lib/arm64-v8a/libvideo_dec.so` | ELF64 | Yes | FULL | Yes | Yes | 1183 KB |
| `lib/arm64-v8a/libvideo_enc.so` | ELF64 | Yes | FULL | Yes | Yes | 1366 KB |

## 2. تفاصيل مكتبات `.so` ورموز JNI
### `lib/arm64-v8a/libBugly.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libBugly_Native.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libCNamaSDK.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_com_faceunity_wrapper_faceunity_00024AvatarInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024RotatedImage_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_00024SplitViewInfo_initJniFiledIDs`, `Java_com_faceunity_wrapper_faceunity_fuAuthCountWithAPIName`, `Java_com_faceunity_wrapper_faceunity_fuAvatarBindItems`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToCurrentFBO`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToImage___3F_3F_3F_3F_3FIIII_3IIII_3B`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTextureWithTrans`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarToTexture___3F_3F_3F_3F_3FIIII_3II`, `Java_com_faceunity_wrapper_faceunity_fuAvatarUnbindItems`, `Java_com_faceunity_wrapper_faceunity_fuBeautifyImage`, `Java_com_faceunity_wrapper_faceunity_fuBindItems`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToInstance`, `Java_com_faceunity_wrapper_faceunity_fuBindItemsToScene`, `Java_com_faceunity_wrapper_faceunity_fuCheckDebugItem`, `Java_com_faceunity_wrapper_faceunity_fuCheckGLError`, `Java_com_faceunity_wrapper_faceunity_fuClearCacheResource`, `Java_com_faceunity_wrapper_faceunity_fuClearItemTriggerListener`, `Java_com_faceunity_wrapper_faceunity_fuClearReadbackRelated`, `Java_com_faceunity_wrapper_faceunity_fuCreateEGLContext`, `Java_com_faceunity_wrapper_faceunity_fuCreateInstance`, `Java_com_faceunity_wrapper_faceunity_fuCreateItemFromPackage`, `Java_com_faceunity_wrapper_faceunity_fuCreateScene`

### `lib/arm64-v8a/libagora-fdkaac.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-ffmpeg.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora-rtc-sdk.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (60)**: `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `JNI_OnLoad`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyRecordingStateChanged`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioManager_nativeNotifyPlayoutVolumeChange`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioRecord_nativeDataIsRecorded`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeCacheDirectBufferAddress`, `Java_io_agora_base_internal_voiceengine_WebRtcAudioTrack_nativeGetPlayoutData`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpen`, `Java_io_agora_musiccontentcenter_internal_AgoraMusicPlayerImpl_nativeOpenWithUrl`

### `lib/arm64-v8a/libagora-soundtouch.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_ai_noise_suppression_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_audio_beauty_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_content_inspect_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libagora_video_encoder_extension.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (17)**: `JNI_OnLoad`, `Java_io_agora_utils_DnsParseRequest_rteNativeResolveDoneCallback`, `Java_io_agora_base_internal_Histogram_nativeCreateCounts`, `Java_io_agora_base_internal_Histogram_nativeCreateEnumeration`, `Java_io_agora_base_internal_Histogram_nativeAddSample`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyConnectionTypeChanged`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkConnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfNetworkDisconnect`, `Java_io_agora_base_internal_NetworkMonitor_nativeNotifyOfActiveNetworkList`, `Java_io_agora_base_internal_JniCommon_nativeAddRef`, `Java_io_agora_base_internal_JniCommon_nativeReleaseRef`, `Java_io_agora_base_internal_JniCommon_nativeAllocateByteBuffer`, `Java_io_agora_base_internal_JniCommon_nativeFreeByteBuffer`, `Java_io_agora_base_internal_Logging_nativeEnableLogToDebugOutput`, `Java_io_agora_base_internal_Logging_nativeEnableLogThreads`, `Java_io_agora_base_internal_Logging_nativeEnableLogTimeStamps`, `Java_io_agora_base_internal_Logging_nativeLog`

### `lib/arm64-v8a/libandroidx.graphics.path.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libaosl.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_aosl_lib_aosllog_setlogmethod`

### `lib/arm64-v8a/libc++_shared.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libdatastore_shared_counter.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (4)**: `Java_androidx_datastore_core_NativeSharedCounter_nativeTruncateFile`, `Java_androidx_datastore_core_NativeSharedCounter_nativeCreateSharedCounter`, `Java_androidx_datastore_core_NativeSharedCounter_nativeGetCounterValue`, `Java_androidx_datastore_core_NativeSharedCounter_nativeIncrementAndGetCounterValue`

### `lib/arm64-v8a/libfuai.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libhigh_available_android.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (49)**: `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetCurrentLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetDesc`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLBSResponse`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddress`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkAddressEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCount`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetLinkCountEx`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDL`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSDLList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetNOSList`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeGetName`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeInit`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeNotifyAddressSucceed`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeRegisterCallback`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdate`, `Java_com_netease_nim_highavailable_HighAvailableLBSService_nativeUpdateEx`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeNotifyConnectionTypeChanged`, `Java_com_netease_nim_highavailable_HighAvailableNetworkCommunicator_nativeSetConnectionTypeQuery`, `JNI_OnLoad`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeCreateHAvailableObject`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeExitHAvailableEnvironment`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetBusinessService`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableNetworkCommunicator`, `Java_com_netease_nim_highavailable_HighAvailableObject_nativeGetHAvailableObject`

### `lib/arm64-v8a/libhttpdns.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `Java_com_tencent_msdk_dns_base_jni_Jni_getNetworkStack`, `Java_com_tencent_msdk_dns_base_jni_Jni_sendToUnity`

### `lib/arm64-v8a/libimage_processing_util_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (8)**: `Java_androidx_camera_core_ImageProcessingUtil_nativeCopyBetweenByteBufferAndBitmap`, `Java_androidx_camera_core_ImageProcessingUtil_nativeShiftPixel`, `Java_androidx_camera_core_ImageProcessingUtil_nativeWriteJpegToSurface`, `Java_androidx_camera_core_ImageProcessingUtil_nativeConvertAndroid420ToABGR`, `Java_androidx_camera_core_ImageProcessingUtil_nativeConvertAndroid420ToBitmap`, `Java_androidx_camera_core_ImageProcessingUtil_nativeRotateYUV`, `Java_androidx_camera_core_ImageProcessingUtil_nativeGetYUVImageVUOff`, `Java_androidx_camera_core_ImageProcessingUtil_nativeNewDirectByteBuffer`

### `lib/arm64-v8a/libligoandroid.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libmarsxlog.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (15)**: `JNI_OnLoad`, `Java_com_tencent_mars_xlog_Xlog_appenderClose`, `Java_com_tencent_mars_xlog_Xlog_appenderFlush`, `Java_com_tencent_mars_xlog_Xlog_appenderOpen`, `Java_com_tencent_mars_xlog_Xlog_getLogLevel`, `Java_com_tencent_mars_xlog_Xlog_getXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_logWrite`, `Java_com_tencent_mars_xlog_Xlog_logWrite2`, `Java_com_tencent_mars_xlog_Xlog_newXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_releaseXlogInstance`, `Java_com_tencent_mars_xlog_Xlog_setAppenderMode`, `Java_com_tencent_mars_xlog_Xlog_setConsoleLogOpen`, `Java_com_tencent_mars_xlog_Xlog_setLogLevel`, `Java_com_tencent_mars_xlog_Xlog_setMaxAliveTime`, `Java_com_tencent_mars_xlog_Xlog_setMaxFileSize`

### `lib/arm64-v8a/libmmkv.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libndklib-common.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=false)
- **JNI Exports (6)**: `Java_com_juxiao_jni_JniUtils_getAgoraKey`, `Java_com_juxiao_jni_JniUtils_getAk`, `Java_com_juxiao_jni_JniUtils_getAkIv`, `Java_com_juxiao_jni_JniUtils_getDk`, `Java_com_juxiao_jni_JniUtils_getEk`, `Java_com_juxiao_jni_JniUtils_getNetEaseKey`

### `lib/arm64-v8a/libne_audio.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (3)**: `Java_com_netease_share_media_internal_audio_AudioProcessModule_Create`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Free`, `Java_com_netease_share_media_internal_audio_AudioProcessModule_Process`

### `lib/arm64-v8a/libsud.so` (arm64-v8a · ELF64 · NX=true · RELRO=partial · PIE=true · Canary=true)
- **JNI Exports (25)**: `JNI_OnLoad`, `Java_tech_sud_runtime_component_websocket_WebSocket_onopen`, `Java_tech_sud_runtime_component_websocket_WebSocket_ontextmessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onbinarymessage`, `Java_tech_sud_runtime_component_websocket_WebSocket_onclose`, `Java_tech_sud_runtime_component_websocket_WebSocket_onerror`, `Java_tech_sud_runtime_core_JNIShell_create`, `Java_tech_sud_runtime_core_JNIShell_destroy`, `Java_tech_sud_runtime_core_JNIShell_setScreenSize`, `Java_tech_sud_runtime_core_JNIShell_setNotchInfo`, `Java_tech_sud_runtime_core_JNIShell_call`, `Java_tech_sud_runtime_core_JNIShell_onTouch`, `Java_tech_sud_runtime_core_JNIShell_setOption`, `Java_tech_sud_runtime_core_JNIShell_setJNIContext`, `Java_tech_sud_runtime_core_JNIShell_profileStart`, `Java_tech_sud_runtime_core_JNIShell_profileEnd`, `Java_tech_sud_runtime_core_JNIShell_deviceIs64Bit`, `Java_tech_sud_runtime_core_JNIShell_version`, `Java_tech_sud_runtime_core_JNIShell_gInitOrResize`, `Java_tech_sud_runtime_core_JNIShell_gRender`, `Java_tech_sud_runtime_core_JNIShell_gPause`, `Java_tech_sud_runtime_core_JNIShell_gResume`, `Java_tech_sud_runtime_core_JNIShell_gDestroy`, `Java_tech_sud_runtime_core_JNIShell_gTextBitmap`, `Java_tech_sud_runtime_core_JNIShell_setLogCallback`

### `lib/arm64-v8a/libsurface_util_jni.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `Java_androidx_camera_core_impl_utils_SurfaceUtil_nativeGetSurfaceInfo`

### `lib/arm64-v8a/libtraceroute.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (2)**: `JNI_OnLoad`, `Java_com_netease_nimlib_net_trace_TraceRoute_execute`

### `lib/arm64-v8a/libturingpri_mini.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- **JNI Exports (1)**: `JNI_OnLoad`

### `lib/arm64-v8a/libvideo_dec.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

### `lib/arm64-v8a/libvideo_enc.so` (arm64-v8a · ELF64 · NX=true · RELRO=full · PIE=true · Canary=true)
- لا توجد رموز `Java_*` ظاهرة في المقطع المفحوص

## 3. نقاط التحميل (`System.loadLibrary`)
- `com.juxiao.jni.JniUtils calls System.loadLibrary("ligoandroid")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("c++_shared")`
- `com.juxiao.library_utils.log.XLogProxy calls System.loadLibrary("marsxlog")`

## 4. الدوال الأصلية (`native`)
- `com.juxiao.jni.JniUtils -> native String getAk(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getAkIv(Object obj)`
- `com.juxiao.jni.JniUtils -> native String getDk(Object obj)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> a209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Map<Integer, String> map2, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> b209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> c209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> d209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> e209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> f209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> g209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> h209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, int i)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> i209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map, Object obj, Object obj2, Object obj3)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native String j209201_D0143CA805D77A12()`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native byte[] k209201_D0143CA805D77A12(byte[] bArr)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void l209201_D0143CA805D77A12(InvocationHandler invocationHandler, AtomicReference<Object> atomicReference, ClassLoader classLoader)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> m209201_D0143CA805D77A12(SparseArray<Object> sparseArray, Context context, Map<String, String> map)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native SparseArray<Object> n209201_D0143CA805D77A12(SparseArray<Object> sparseArray, byte[] bArr, int i, String str, long j)`
- `com.turingfd.sdk.pri_mini.TNative$aa -> native void onServiceConnected(ComponentName componentName, IBinder iBinder)`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m1()`
- `com.turingfd.sdk.pri_mini.TNative$bb -> native void m2()`
