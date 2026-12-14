# UI Layouts, Themes, Styles, Drawables & Design Tokens Digest — com.wooya.mobile

## Visual Design System Snapshot — com.wooya.mobile
- **UI Rendering Engine**: Jetpack Compose + Android XML Layouts (1110 files)
- **App Theme**: `@style/MyMaterialTheme` | **App Icon**: `@mipmap/ic_launcher_5th`
- **Dark Theme (`values-night`)**: Present
- **App XML Drawables (`<shape>/<vector>/<selector>`)**: 35 prioritized files included below

### Core Theme Palette & Typography Tokens
- `colorPrimary`: `@color/white`
- `colorPrimaryVariant`: `?attr/colorPrimary`
- `colorOnPrimary`: `@color/m3_sys_color_dark_on_primary`
- `colorSecondary`: `@color/m3_sys_color_dark_secondary`
- `colorSurface`: `@null`
- `android:windowBackground`: `@android:color/transparent`
- `android:statusBarColor`: `@android:color/transparent`
- `android:navigationBarColor`: `@android:color/transparent`
- `android:textColorPrimary`: `@color/black`
- `android:fontFamily`: `sans-serif-medium`
- `fontFamily`: `sans-serif-medium`


## res/values/colors.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <color name="GreyWhite">#FFF7F7F7</color>
  <color name="action_bar_black_title_1f1f1f">#FF1F1F1F</color>
  <color name="action_bar_black_title_color">#FF252525</color>
  <color name="appColor">#FFFED700</color>
  <color name="app_bg">#FFF0F0F0</color>
  <color name="back_font">#FF051B28</color>
  <color name="black">#FF000000</color>
  <color name="black_transparent_0">#00000000</color>
  <color name="black_transparent_10">#1A000000</color>
  <color name="black_transparent_14">#24000000</color>
  <color name="black_transparent_20">#33000000</color>
  <color name="black_transparent_30">#4D000000</color>
  <color name="black_transparent_40">#66000000</color>
  <color name="black_transparent_50">#80000000</color>
  <color name="black_transparent_60">#99000000</color>
  <color name="black_transparent_80">#CD000000</color>
  <color name="black_transparent_90">#E6000000</color>
  <color name="bright_foreground_disabled_material_dark">#80FFFFFF</color>
  <color name="bright_foreground_disabled_material_light">#80000000</color>
  <color name="button_material_dark">#FF5A595B</color>
  <color name="button_material_light">#FFD6D7D7</color>
  <color name="call_notification_answer_color">#FF1D873B</color>
  <color name="call_notification_decline_color">#FFD93025</color>
  <color name="cardview_dark_background">#FF424242</color>
  <color name="cardview_light_background">#FFFFFFFF</color>
  <color name="cardview_shadow_end_color">#03000000</color>
  <color name="cardview_shadow_start_color">#37000000</color>
  <color name="colorAccent">#FF000000</color>
  <color name="colorPrimaryDark">#FFFAFAFA</color>
  <color name="color_007AFF">#FF007AFF</color>
  <color name="color_05FFF6">#FF05FFF6</color>
  <color name="color_1A1A1A">#FF1A1A1A</color>
  <color name="color_1A555555">#1A555555</color>
  <color name="color_1afa5e70">#1AFA5E70</color>
  <color name="color_222222">#FF222222</color>
  <color name="color_252525">#FF252525</color>
  <color name="color_2f0d78">#FF2F0D78</color>
  <color name="color_333333">#FF333333</color>
  <color name="color_383950">#FF383950</color>
  <color name="color_41FE88">#FF41FE88</color>
  <color name="color_666666">#FF666666</color>
  <color name="color_66BCC0C3">#66BCC0C3</color>
  <color name="color_7c7d7f">#FF7C7D7F</color>
  <color name="color_80555555">#80555555</color>
  <color name="color_80828282">#80828282</color>
  <color name="color_843804">#FF843804</color>
  <color name="color_888F9F">#FF888F9F</color>
  <color name="color_974107">#FF974107</color>
  <color name="color_999999">#FF999999</color>
  <color name="color_A8A8A8">#FFA8A8A8</color>
  <color name="color_C5BCCC">#FFC5BCCC</color>
  <color name="color_CC333333">#CC333333</color>
  <color name="color_CCCCCC">#FFCCCCCC</color>
  <color name="color_D8281F">#FFD8281F</color>
  <color name="color_EEEEEE">#FFEEEEEE</color>
  <color name="color_EEF0F3">#FFEEF0F3</color>
  <color name="color_F6F6F6">#FFF6F6F6</color>
  <color name="color_F6F8FB">#FFF6F8FB</color>
  <color name="color_FA5D70">#FFFA5D70</color>
  <color name="color_FCC066">#FFFCC066</color>
  <color name="color_FEC018">#FFFEC018</color>
  <color name="color_FF00AC56">#FF00AC56</color>
  <color name="color_FF495C">#FFFF495C</color>
  <color name="color_FF69A4A9">#FF69A4A9</color>
  <color name="color_FFA8A8">#FFFFA8A8</color>
  <color name="color_FFD3B6">#FFFFD3B6</color>
  <color name="color_FFF9F9F9">#FFF9F9F9</color>
  <color name="color_FFFA3131">#FFFA3131</color>
  <color name="color_FFFAA800">#FFFAA800</color>
  <color name="color_FFFF5E54">#FFFF5E54</color>
  <color name="color_FFFF9162">#FFFF9162</color>
  <color name="color_FFFFEE01">#FFFFEE01</color>
  <color name="color_FFFFF600">#FFFFF600</color>
  <color name="color_FFFFFF90">#FFFFFF90</color>
  <color name="color_activity_blue_bg">#F7389FFF</color>
  <color name="color_b3b3b3">#FFB3B3B3</color>
  <color name="color_background">#FFECF1F5</color>
  <color name="color_black_333333">#FF333333</color>
  <color name="color_black_b3000000">#B3000000</color>
  <color name="color_black_ff333333">#FF333333</color>
  <color name="color_black_ff666666">#FF666666</color>
  <color name="color_black_ff999999">#FF999999</color>
  <color name="color_blue_0888ff">#FF0888FF</color>
  <color name="color_eb6715">#FFEB6715</color>
  <color name="color_f5f5f5">#FFF5F5F5</color>
  <color name="color_f7f7f7">#FFF7F7F7</color>
  <color name="color_f8f8f8">#FFF8F8F8</color>
  <color name="color_ff0e00b5">#FF0E00B5</color>
  <color name="color_ff28c2ff">#FF28C2FF</color>
  <color name="color_ff2D3A47">#FF2D3A47</color>
  <color name="color_ff2b2c40">#FF2B2C40</color>
  <color name="color_ff2e2e2e">#FF2E2E2E</color>
  <color name="color_ff383950">#FF383950</color>
  <color name="color_ff3a3a3a">#FF3A3A3A</color>
  <color name="color_ff555555">#FF555555</color>
  <color name="color_ff595957">#FF595957</color>
  <color name="color_ff717171">#FF717171</color>
  <color name="color_ff808080">#FF808080</color>
  <color name="color_ff8c8c8c">#FF8C8C8C</color>
  <color name="color_ff999999">#FF999999</color>
  <color name="color_ff9e9e9e">#FF9E9E9E</color>
  <color name="color_ffF15D49">#FFF15D49</color>
  <color name="color_ffF5F3F6">#FFF5F3F6</color>
  <color name="color_ffa19f9f">#FFA19F9F</color>
  <color name="color_ffabb4bc">#FFABB4BC</color>
  <color name="color_ffadadad">#FFADADAD</color>
  <color name="color_ffb0b0b0">#FFB0B0B0</color>
  <color name="color_ffb160f6">#FFB160F6</color>
  <color name="color_ffb1b1b1">#FFB1B1B1</color>
  <color name="color_ffc716fe">#FFC716FE</color>
  <color name="color_ffcecece">#FFCECECE</color>
  <color name="color_ffcf891b">#FFCF891B</color>
  <color name="color_ffd6d6d6">#FFD6D6D6</color>
  <color name="color_ffd8d8d8">#FFD8D8D8</color>
  <color name="color_ffe1efea">#FFE1E1EA</color>
  <color name="color_ffe2d1bb">#FFE2D1BB</color>
  <color name="color_ffebebeb">#FFEBEBEB</color>
  <color name="color_ffececec">#FFECECEC</color>
  <color name="color_ffeceeef">#FFECEEEF</color>
  <color name="color_fff1f1f1">#FFF1F1F1</color>
  <color name="color_fff2f2f2">#FFF2F2F2</color>
  <color name="color_fff52863">#FFF52863</color>
  <color name="color_fffa5a72">#FFFA5A72</color>
  <color name="color_fffa5e70">#FFFA5E70</color>
  <color name="color_fffb5971">#FFFB5971</color>
  <color name="color_fffc6dce">#FFFC6DCE</color>
  <color name="color_fffcfcfc">#FFFCFCFC</color>
  <color name="color_fffd6c59">#FFFD6C59</color>
  <color name="color_fffe525e">#FFFE525E</color>
  <color name="color_fffed700">#FFFED700</color>
  <color name="color_fffed803">#FFFED803</color>
  <color name="color_fffede32">#FFFEDE32</color>
  <color name="color_ffff1269">#FFFF1269</color>
  <color name="color_ffff3a5e">#FFFF3A5E</color>
  <color name="color_ffff4746">#FFFF4746</color>
  <color name="color_ffff497c">#FFFF497C</color>
  <color name="color_ffff4a72">#FFFF4A72</color>
  <color name="color_ffff4d61">#FFFF4D61</color>
  <color name="color_ffff5260">#FFFF5260</color>
  <color name="color_ffff5284">#FFFF5284</color>
  <color name="color_ffff5e54">#FFFF5E54</color>
  <color name="color_ffff6988">#FFFF6988</color>
  <color name="color_ffff6a06">#FFFF6A06</color>
  <color name="color_ffff6a8a">#FFFF6A8A</color>
  <color name="color_ffff6d51">#FFFF6D51</color>
  <color name="color_ffff7252">#FFFF7252</color>
  <color name="color_ffff7674">#FFFF7674</color>
  <color name="color_ffff7a7a">#FFFF7A7A</color>
  <color name="color_ffff7e73">#FFFF7E73</color>
  <color name="color_ffff9fab">#FFFF9FAB</color>
  <color name="color_ffffc824">#FFFFC824</color>
  <color name="color_ffffe9e5">#FFFFE9E5</color>
  <color name="color_ffffed49">#FFFFED49</color>
  <color name="color_ffffee45">#FFFFEE45</color>
  <color name="color_fffff7f2">#FFFFF7F2</color>
  <color name="color_gray_d9d9d9">#FFD9D9D9</color>
  <color name="color_green_00d3a9">#FF00D3A9</color>
  <color name="color_green_disable">#FFA2EFE0</color>
  <color name="color_grey_555555">#FF555555</color>
  <color name="color_grey_999999">#FF999999</color>
  <color name="color_grey_eaeaea">#FFEAEAEA</color>
  <color name="color_red_ccfa3c55">#CCFA3C55</color>
  <color name="color_split_line_cccccc">#FFCCCCCC</color>
  <color name="color_split_line_d9d9d9">#FFD9D9D9</color>
  <color name="color_theme">#FFFA5B72</color>
  <color name="color_white">#FFFFFFFF</color>
  <color name="color_yellow_796413">#FF796413</color>
  <color name="com_accountkit_default_skin_background">#FFF7F7F7</color>
  <color name="com_accountkit_whatsapp_disable_background">#FFF5F6F7</color>
  <color name="com_accountkit_whatsapp_disable_border">#FFEBEDF0</color>
  <color name="com_accountkit_whatsapp_disable_text">#FFBEC3C9</color>
  <color name="com_accountkit_whatsapp_enable_background">#FFFFFFFF</color>
  <color name="com_accountkit_whatsapp_enable_border">#FF444950</color>
  <color name="com_accountkit_whatsapp_enable_text">#FF455A64</color>
  <color name="com_accountkit_whatsapp_green">#FF25D366</color>
  <color name="com_smart_login_code">#FF3C6499</color>
  <color name="common_bg_color">#FFF1F1F1</color>
  <color name="common_color_11">#FFFFFFFF</color>
  <color name="common_color_14_transparent_87">#DE000000</color>
  <color name="common_color_2">#FFF7F7F7</color>
  <color name="common_color_9">#FF999999</color>
  <color name="common_divider_color">#FFF7F7F7</color>
  <color name="common_divider_color_1">#FFEEEEEE</color>
  <color name="contact_letter_idx_bg">#33000000</color>
  <color name="contact_list_hover">#FFD9D9D9</color>
  <color name="contact_search_hit">#FF02D3A9</color>
  <color name="crop__button_bar">#FFF3F3F3</color>
  <color name="crop__button_text">#FF666666</color>
  <color name="crop__selector_focused">#77000000</color>
  <color name="crop__selector_pressed">#FFAAAAAA</color>
  <color name="dim_foreground_disabled_material_dark">#80BEBEBE</color>
  <color name="dim_foreground_disabled_material_light">#80323232</color>
  <color name="dim_foreground_material_dark">#FFBEBEBE</color>
  <color name="dim_foreground_material_light">#FF323232</color>
  <color name="error_color_material_dark">#FFFF7043</color>
  <color name="error_color_material_light">#FFFF5722</color>
  <color name="fsm_mgp_btn_continue_wait">#FF000000</color>
  <color name="fsm_mgp_game_loading_test_view_square_stroke">#FF656565</color>
  <color name="fsm_mgp_loading_big_bg">#FFFFFFFF</color>
  <color name="fsm_mgp_loading_reload_game">#FFFFFFFF</color>
  <color name="fsm_mgp_loading_tip_fail">#FFFF3B2F</color>
  <color name="fsm_mgp_loading_tip_loading">#FFFFFFFF</color>
  <color name="fsm_mgp_open_setting_view_text_hint">#FF9B9B9B</color>
  <color name="fsm_mgp_text_black">#FF000000</color>
  <color name="gray7">#FFC5C4C4</color>
  <color name="gray_fafafa">#FFFAFAFA</color>
  <color name="gray_light_2">#FFE8E8E8</color>
  <color name="grey">#FF333333</color>
  <color name="highlighted_text_material_dark">#6680CBC4</color>
  <color name="highlighted_text_material_light">#66009688</color>
  <color name="im_list_select_hover">#FFDBDBDB</color>
  <color name="item_hover">#FFDBDBDB</color>
  <color name="ksw_md_ripple_checked">#33019285</color>
  <color name="ksw_md_ripple_normal">#1E000000</color>
  <color name="ksw_md_solid_checked">#FF019285</color>
  <color name="ksw_md_solid_checked_disable">#FFAAAAAA</color>
  <color name="ksw_md_solid_disable">#FFFFFFFF</color>
  <color name="ksw_md_solid_normal">#FFECECEC</color>
  <color name="ksw_md_solid_shadow">#33000000</color>
  <color name="line_color">#FFEEEEEE</color>
  <color name="m3_ref_palette_black">#FF000000</color>
  <color name="m3_ref_palette_blue0">#FF000000</color>
  <color name="m3_ref_palette_blue10">#FF001944</color>
  <color name="m3_ref_palette_blue100">#FFFFFFFF</color>
  <color name="m3_ref_palette_blue20">#FF012C6F</color>
  <color name="m3_ref_palette_blue30">#FF04409F</color>
  <color name="m3_ref_palette_blue40">#FF1157CE</color>
  <color name="m3_ref_palette_blue50">#FF3271EA</color>
  <color name="m3_ref_palette_blue60">#FF4E8FF8</color>
  <color name="m3_ref_palette_blue70">#FF76ACFF</color>
  <color name="m3_ref_palette_blue80">#FFA1C9FF</color>
  <color name="m3_ref_palette_blue90">#FFD0E4FF</color>
  <color name="m3_ref_palette_blue95">#FFE7F2FF</color>
  <color name="m3_ref_palette_blue98">#FFF5FAFF</color>
  <color name="m3_ref_palette_blue_variant0">#FF000000</color>
  <color name="m3_ref_palette_blue_variant10">#FF001F2D</color>
  <color name="m3_ref_palette_blue_variant100">#FFFFFFFF</color>
  <color name="m3_ref_palette_blue_variant20">#FF003549</color>
  <color name="m3_ref_palette_blue_variant30">#FF004D68</color>
  <color name="m3_ref_palette_blue_variant40">#FF006788</color>
  <color name="m3_ref_palette_blue_variant50">#FF0081A8</color>
  <color name="m3_ref_palette_blue_variant60">#FF009DC9</color>
  <color name="m3_ref_palette_blue_variant70">#FF00BBEA</color>
  <color name="m3_ref_palette_blue_variant80">#FF67D4FF</color>
  <color name="m3_ref_palette_blue_variant90">#FFBDE9FF</color>
  <color name="m3_ref_palette_blue_variant95">#FFE0F4FF</color>
  <color name="m3_ref_palette_blue_variant98">#FFF4FAFF</color>
  <color name="m3_ref_palette_cyan0">#FF000000</color>
  <color name="m3_ref_palette_cyan10">#FF001F26</color>
  <color name="m3_ref_palette_cyan100">#FFFFFFFF</color>
  <color name="m3_ref_palette_cyan20">#FF003641</color>
  <color name="m3_ref_palette_cyan30">#FF004E5D</color>
  <color name="m3_ref_palette_cyan40">#FF00687C</color>
  <color name="m3_ref_palette_cyan50">#FF00839B</color>
  <color name="m3_ref_palette_cyan60">#FF009EBB</color>
  <color name="m3_ref_palette_cyan70">#FF00BBDF</color>
  <color name="m3_ref_palette_cyan80">#FF60D5F3</color>
  <color name="m3_ref_palette_cyan90">#FFACEDFF</color>
  <color name="m3_ref_palette_cyan95">#FFD8F6FF</color>
  <color name="m3_ref_palette_cyan98">#FFF0FBFF</color>
  <color name="m3_ref_palette_error0">#FF000000</color>
  <color name="m3_ref_palette_error10">#FF410E0B</color>
  <color name="m3_ref_palette_error100">#FFFFFFFF</color>
  <color name="m3_ref_palette_error20">#FF601410</color>
  <color name="m3_ref_palette_error30">#FF8C1D18</color>
  <color name="m3_ref_palette_error40">#FFB3261E</color>
  <color name="m3_ref_palette_error50">#FFDC362E</color>
  <color name="m3_ref_palette_error60">#FFE46962</color>
  <color name="m3_ref_palette_error70">#FFEC928E</color>
  <color name="m3_ref_palette_error80">#FFF2B8B5</color>
  <color name="m3_ref_palette_error90">#FFF9DEDC</color>
  <color name="m3_ref_palette_error95">#FFFCEEEE</color>
  <color name="m3_ref_palette_error98">#FFFFF8F7</color>
  <color name="m3_ref_palette_error99">#FFFFFBF9</color>
  <color name="m3_ref_palette_green0">#FF000000</color>
  <color name="m3_ref_palette_green10">#FF002110</color>
  <color name="m3_ref_palette_green100">#FFFFFFFF</color>
  <color name="m3_ref_palette_green20">#FF00381F</color>
  <color name="m3_ref_palette_green30">#FF00522C</color>
  <colo
```

## res/values/themes.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Themes extracted from resources.arsc (values: 454 entries) -->
<resources>
  <style name="AccountKit.ActionBar" parent="ThemeOverlay.AppCompat.ActionBar">
    <item name="android:background">?attr/com_accountkit_header_background_color</item>
    <item name="colorControlNormal">?attr/com_accountkit_header_text_color</item>
  </style>
  <style name="ActivityTranslucent" parent="Theme.AppCompat.Light.NoActionBar">
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowNoTitle">true</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowContentOverlay">@null</item>
    <item name="android:windowAnimationStyle">@null</item>
    <item name="android:background">@android:color/transparent</item>
    <item name="android:backgroundDimEnabled">false</item>
    <item name="android:windowDisablePreview">true</item>
    <item name="android:colorBackgroundCacheHint">@null</item>
    <item name="android:windowActionBar">false</item>
    <item name="android:statusBarColor">@android:color/transparent</item>
  </style>
  <style name="AppTheme" parent="Theme.AppCompat.Light.DarkActionBar">
    <item name="android:textColorPrimary">@color/black</item>
    <item name="actionBarSize">@dimen/action_bar_height</item>
    <item name="colorAccent">@color/color_blue_0888ff</item>
    <item name="colorOnSurface">@null</item>
    <item name="colorPrimary">@color/white</item>
    <item name="colorPrimaryDark">@color/color_gray_d9d9d9</item>
    <item name="colorSurface">@null</item>
    <item name="toolbarNavigationButtonStyle">@style/myToolbarNavigationButtonStyle</item>
  </style>
  <style name="AppTheme.AppBarOverlay" parent="ThemeOverlay.AppCompat.ActionBar">
    <item name="android:itemTextAppearance">?android:attr/actionMenuTextAppearance</item>
  </style>
  <style name="AppTheme.NewNoActionBar" parent="AppTheme">
    <item name="colorOnSurface">@null</item>
    <item name="colorSurface">@null</item>
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="AppTheme.NoActionBar" parent="MyMaterialTheme">
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="AppTheme.NoActionBar.Transparent" parent="AppTheme.NoActionBar">
    <item name="android:screenOrientation">portrait</item>
    <item name="android:configChanges">keyboardHidden|orientation|screenSize</item>
    <item name="android:windowBackground">@android:color/transparent</item>
    <item name="android:windowIsTranslucent">true</item>
    <item name="android:windowAnimationStyle">@android:style/Animation.Translucent</item>
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="Base.Theme.AccountKit" parent="Base.Theme.AppCompat">
    <item name="android:progressBarStyle">@style/AccountKit.ProgressBar</item>
    <item name="android:spinnerStyle">@style/AccountKit.Spinner</item>
    <item name="android:spinnerItemStyle">@style/AccountKit.SpinnerItem</item>
    <item name="colorControlNormal">?attr/com_accountkit_input_text_color</item>
    <item name="colorPrimaryDark">?attr/com_accountkit_status_bar_color</item>
    <item name="com_accountkit_background_color">@android:color/black</item>
    <item name="com_accountkit_border_button_background_color">@android:color/transparent</item>
    <item name="com_accountkit_border_button_disabled_text_color">?attr/com_accountkit_button_disabled_background_color</item>
    <item name="com_accountkit_border_button_text_color">?attr/com_accountkit_button_background_color</item>
    <item name="com_accountkit_button_background_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_button_border_color">?attr/com_accountkit_button_background_color</item>
    <item name="com_accountkit_button_disabled_background_color">?attr/com_accountkit_input_background_color</item>
    <item name="com_accountkit_button_disabled_border_color">?attr/com_accountkit_button_disabled_background_color</item>
    <item name="com_accountkit_button_disabled_text_color">?attr/com_accountkit_input_text_color</item>
    <item name="com_accountkit_button_pressed_background_color">?attr/com_accountkit_header_background_color</item>
    <item name="com_accountkit_button_pressed_border_color">?attr/com_accountkit_button_pressed_background_color</item>
    <item name="com_accountkit_button_pressed_text_color">?attr/com_accountkit_header_text_color</item>
    <item name="com_accountkit_button_text_color">?attr/com_accountkit_primary_text_color</item>
    <item name="com_accountkit_content_body_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_bottom_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_footer_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_header_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_layout_weight">0</item>
    <item name="com_accountkit_content_margin_end">@dimen/com_accountkit_content_margin_end</item>
    <item name="com_accountkit_content_margin_start">@dimen/com_accountkit_content_margin_start</item>
    <item name="com_accountkit_content_max_width">@dimen/com_accountkit_content_max_width</item>
    <item name="com_accountkit_content_min_height">@dimen/com_accountkit_content_min_height</item>
    <item name="com_accountkit_content_text_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_content_top_layout_weight">?attr/com_accountkit_content_layout_weight</item>
    <item name="com_accountkit_header_background_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_header_text_color">?attr/com_accountkit_primary_text_color</item>
    <item name="com_accountkit_icon_color">?attr/com_accountkit_primary_color</item>
    <item name="com_accountkit_input_accent_color">?attr/com_accountkit_input_text_color</item>
    <item name="com_accountkit_input_background_color">?attr/com_accountkit_secondary_color</item>
    <item name="com_accountkit_input_border_color">?attr/com_accountkit_input_background_color</item>
    <item name="com_accountkit_input_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_primary_color">?android:attr/colorPrimary</item>
    <item name="com_accountkit_primary_text_color">?android:attr/textColorPrimary</item>
    <item name="com_accountkit_secondary_color">?android:attr/colorAccent</item>
    <item name="com_accountkit_secondary_text_color">?android:attr/colorForeground</item>
    <item name="com_accountkit_status_bar_color">@android:color/darker_gray</item>
    <item name="com_accountkit_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_title_text_color">?attr/com_accountkit_secondary_text_color</item>
    <item name="com_accountkit_toolbar_elevation">0dp</item>
    <item name="toolbarStyle">@style/AccountKit.Toolbar</item>
    <item name="windowActionBar">false</item>
    <item name="windowNoTitle">true</item>
  </style>
  <style name="Base.Theme.AppCompat" parent="Base.V23.Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.CompactMenu">
    <item name="android:listViewStyle">@style/Widget.AppCompat.ListView.Menu</item>
    <item name="android:windowAnimationStyle">@style/Animation.AppCompat.DropDownUp</item>
    <item name="android:itemTextAppearance">?android:attr/textAppearanceMedium</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog" parent="Base.V21.Theme.AppCompat.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Dialog.Alert" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.FixedSize" parent="Base.Theme.AppCompat.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Dialog.MinWidth" parent="Base.Theme.AppCompat.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.DialogWhenLarge" parent="Theme.AppCompat">
  </style>
  <style name="Base.Theme.AppCompat.Light" parent="Base.V23.Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.AppCompat.Light.DarkActionBar" parent="Base.Theme.AppCompat.Light">
    <item name="actionBarPopupTheme">@style/ThemeOverlay.AppCompat.Light</item>
    <item name="actionBarTheme">@style/ThemeOverlay.AppCompat.Dark.ActionBar</item>
    <item name="actionBarWidgetTheme">@null</item>
    <item name="actionModeTheme">?attr/actionBarTheme</item>
    <item name="colorPrimary">@color/primary_material_dark</item>
    <item name="colorPrimaryDark">@color/primary_dark_material_dark</item>
    <item name="listChoiceBackgroundIndicator">@drawable/abc_list_selector_holo_dark</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog" parent="Base.V21.Theme.AppCompat.Light.Dialog">
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.Alert" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.FixedSize" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.Dialog.MinWidth" parent="Base.Theme.AppCompat.Light.Dialog">
    <item name="android:windowMinWidthMajor">@dimen/abc_dialog_min_width_major</item>
    <item name="android:windowMinWidthMinor">@dimen/abc_dialog_min_width_minor</item>
  </style>
  <style name="Base.Theme.AppCompat.Light.DialogWhenLarge" parent="Theme.AppCompat.Light">
  </style>
  <style name="Base.Theme.Material3.Dark" parent="Base.V24.Theme.Material3.Dark">
  </style>
  <style name="Base.Theme.Material3.Dark.BottomSheetDialog" parent="Base.V14.Theme.Material3.Dark.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Dark.Dialog" parent="Base.V24.Theme.Material3.Dark.Dialog">
  </style>
  <style name="Base.Theme.Material3.Dark.Dialog.FixedSize" parent="Base.Theme.Material3.Dark.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.Material3.Dark.DialogWhenLarge" parent="Base.Theme.Material3.Dark">
  </style>
  <style name="Base.Theme.Material3.Dark.SideSheetDialog" parent="Base.V14.Theme.Material3.Dark.SideSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Light" parent="Base.V24.Theme.Material3.Light">
  </style>
  <style name="Base.Theme.Material3.Light.BottomSheetDialog" parent="Base.V14.Theme.Material3.Light.BottomSheetDialog">
  </style>
  <style name="Base.Theme.Material3.Light.Dialog" parent="Base.V24.Theme.Material3.Light.Dialog">
  </style>
  <style name="Base.Theme.Material3.Light.Dialog.FixedSize" parent="Base.Theme.Material3.Light.Dialog">
    <item name="windowFixedHeightMajor">@dimen/abc_dialog_fixed_height_major</item>
    <item name="windowFixedHeightMinor">@dimen/abc_dialog_fixed_height_minor</item>
    <item name="windowFixedWidthMajor">@dimen/abc_dialog_fixed_width_major</item>
    <item name="windowFixedWidthMinor">@dimen/abc_dialog_fixed_width_minor</item>
  </style>
  <style name="Base.Theme.Material3.Light.DialogWhenLarge" parent="Base.Theme.Material3.Light">
  </style>
  <style name="Base.Theme.Material3.Light.SideSheetDialog" parent="Base.V14.Theme.Material3.Light.SideSheetDialog">
  </style>
  <style name="Base.Theme.Material3Expressive.Dark" parent="Base.Theme.Material3.Dark">
    <item name="actionBarSize">@dimen/m3_comp_app_bar_small_container_height</item>
    <item name="alertDialogTheme">@style/ThemeOverlay.Material3Expressive.Dialog.Alert</item>
    <item name="appBarLayoutStyle">@style/Widget.Material3Expressive.AppBarLayout</item>
    <item name="borderlessButtonStyle">@style/Widget.Material3Expressive.Button.TextButton</item>
    <item name="bottomNavigationStyle">@style/Widget.Material3Expressive.BottomNavigationView</item>
    <item name="buttonBarButtonStyle">@style/Widget.Material3Expressive.Button.TextButton.Dialog</item>
    <item name="circularProgressIndicatorStyle">@style/Widget.Material3Expressive.CircularProgressIndicator</item>
    <item name="collapsingToolbarLayoutLargeSize">@dimen/m3_comp_app_bar_large_flexible_container_height</item>
    <item name="collapsingToolbarLayoutLargeStyle">@style/Widget.Material3Expressive.CollapsingToolbar.Large</item>
    <item name="collapsingToolbarLayoutMediumSize">@dimen/m3_comp_app_bar_medium_flexible_container_height</item>
    <item name="collapsingToolbarLayoutMediumStyle">@style/Widget.Material3Expressive.CollapsingToolbar.Medium</item>
    <item name="collapsingToolbarLayoutStyle">@style/Widget.Material3Expressive.CollapsingToolbar</item>
    <item name="dynamicColorThemeOverlay">@style/ThemeOverlay.Material3Expressive.DynamicColors.Dark</item>
    <item name="extendedFloatingActionButtonLargeStyle">@style/Widget.Material3Expressive.ExtendedFloatingActionButton.Large</item>
    <item name="extendedFloatingActionButtonMediumStyle">@style/Widget.Material3Expressive.ExtendedFloatingActionButton.Medium</item>
    <item name="extendedFloatingActionButtonSmallStyle">@style/Widget.Material3Expressive.ExtendedFloatingActionButton.Small</item>
    <item name="floatingActionButtonLargeStyle">@style/Widget.Material3Expressive.FloatingActionButton.Large</item>
    <item name="floatingActionButtonMediumStyle">@style/Widget.Material3Expressive.FloatingActionButton.Medium</item>
    <item name="floatingActionButtonStyle">@style/Widget.Mat
```

## res/values/styles.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Styles extracted from resources.arsc (values: 1225 entries) -->
<resources>
  <style name="AccountKit.AgreementText" parent="Base.AccountKit.AgreementText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.BorderButton" parent="AccountKit.Button">
    <item name="android:textSize">14sp</item>
    <item name="android:gravity">center</item>
    <item name="android:paddingLeft">8dp</item>
    <item name="android:paddingTop">6dp</item>
    <item name="android:paddingRight">12dp</item>
    <item name="android:paddingBottom">6dp</item>
    <item name="android:minWidth">0dp</item>
    <item name="android:fontFamily">sans-serif-medium</item>
    <item name="android:paddingStart">8dp</item>
    <item name="android:paddingEnd">12dp</item>
  </style>
  <style name="AccountKit.Button" parent="Base.AccountKit.Button">
    <item name="android:fontFamily">Roboto-Medium</item>
    <item name="android:stateListAnimator">@null</item>
  </style>
  <style name="AccountKit.ButtonWithIcon" parent="AccountKit.Button">
    <item name="android:paddingLeft">@dimen/com_accountkit_icon_padding_left</item>
    <item name="android:paddingRight">@dimen/com_accountkit_icon_padding_right</item>
    <item name="android:drawablePadding">@dimen/com_accountkit_icon_padding</item>
  </style>
  <style name="AccountKit.Container" parent="Base.AccountKit.Container">
    <item name="android:layout_marginStart">?attr/com_accountkit_content_margin_start</item>
    <item name="android:layout_marginEnd">?attr/com_accountkit_content_margin_end</item>
  </style>
  <style name="AccountKit.FragmentContainer" parent="Base.AccountKit.FragmentContainer">
  </style>
  <style name="AccountKit.IconContainer" parent="Base.AccountKit.IconContainer">
  </style>
  <style name="AccountKit.InputText" parent="Base.AccountKit.InputText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.ProgressBar" parent="Base.AccountKit.ProgressBar">
  </style>
  <style name="AccountKit.Spinner" parent="Base.AccountKit.Spinner">
  </style>
  <style name="AccountKit.SpinnerItem" parent="Base.AccountKit.SpinnerItem">
  </style>
  <style name="AccountKit.Text" parent="Base.AccountKit.Text">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.TitleText" parent="Base.AccountKit.TitleText">
    <item name="android:breakStrategy">simple</item>
  </style>
  <style name="AccountKit.Toolbar" parent="Base.Widget.AppCompat.Toolbar">
    <item name="titleTextAppearance">@style/AccountKit.Toolbar.Title</item>
  </style>
  <style name="AccountKit.Toolbar.Title" parent="Base.AccountKit.Toolbar.Title">
  </style>
  <style name="AlertDialog.AppCompat" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat.Light">
  </style>
  <style name="Animation.AppCompat.Dialog" parent="Base.Animation.AppCompat.Dialog">
  </style>
  <style name="Animation.AppCompat.DropDownUp" parent="Base.Animation.AppCompat.DropDownUp">
  </style>
  <style name="Animation.AppCompat.Tooltip" parent="Base.Animation.AppCompat.Tooltip">
  </style>
  <style name="Animation.Design.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/design_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/design_bottom_sheet_slide_out</item>
  </style>
  <style name="Animation.Material3.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/m3_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/m3_bottom_sheet_slide_out</item>
  </style>
  <style name="Animation.Material3.SideSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/m3_side_sheet_enter_from_right</item>
    <item name="android:windowExitAnimation">@anim/m3_side_sheet_exit_to_right</item>
  </style>
  <style name="Animation.Material3.SideSheetDialog.Left" parent="Animation.Material3.SideSheetDialog">
    <item name="android:windowEnterAnimation">@anim/m3_side_sheet_enter_from_left</item>
    <item name="android:windowExitAnimation">@anim/m3_side_sheet_exit_to_left</item>
  </style>
  <style name="Animation.Material3.SideSheetDialog.Right" parent="Animation.Material3.SideSheetDialog">
  </style>
  <style name="Animation.MaterialComponents.BottomSheetDialog" parent="Animation.AppCompat.Dialog">
    <item name="android:windowEnterAnimation">@anim/mtrl_bottom_sheet_slide_in</item>
    <item name="android:windowExitAnimation">@anim/mtrl_bottom_sheet_slide_out</item>
  </style>
  <style name="AnimationPicker" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/slide_in_bottom</item>
    <item name="android:windowExitAnimation">@anim/slide_out_bottom</item>
  </style>
  <style name="AppToolBar_style">
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="hasLine">false</item>
    <item name="ivMarginLeft">12dp</item>
    <item name="ivPadding">3dp</item>
    <item name="leftImgRes">@drawable/arrow_left_black</item>
    <item name="titleColor">@color/color_252525</item>
    <item name="titleSize">@dimen/dp_18</item>
  </style>
  <style name="Base.AccountKit.AgreementText" parent="TextAppearance.AppCompat.Small">
    <item name="android:textSize">@dimen/com_accountkit_agreement_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_text_color</item>
    <item name="android:textColorLink">?attr/com_accountkit_text_color</item>
    <item name="android:layout_marginTop">@dimen/com_accountkit_agreement_text_margin_top</item>
    <item name="android:layout_marginBottom">@dimen/com_accountkit_agreement_text_margin_bottom</item>
  </style>
  <style name="Base.AccountKit.Button" parent="TextAppearance.AppCompat.Button">
    <item name="android:textSize">@dimen/com_accountkit_button_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:minHeight">48dp</item>
    <item name="android:textAllCaps">false</item>
  </style>
  <style name="Base.AccountKit.Container">
    <item name="android:gravity">center</item>
    <item name="android:layout_gravity">top|center_horizontal</item>
    <item name="android:orientation">vertical</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:layout_marginLeft">?attr/com_accountkit_content_margin_start</item>
    <item name="android:layout_marginRight">?attr/com_accountkit_content_margin_end</item>
    <item name="com_accountkit_max_width">?attr/com_accountkit_content_max_width</item>
  </style>
  <style name="Base.AccountKit.FragmentContainer">
    <item name="android:gravity">top|center_horizontal</item>
    <item name="android:layout_gravity">top|center_horizontal</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.AccountKit.IconContainer">
    <item name="android:paddingTop">@dimen/com_accountkit_icon_container_padding_top</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_icon_container_padding_bottom</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.AccountKit.InputText" parent="TextAppearance.AppCompat.Medium">
    <item name="android:textSize">@dimen/com_accountkit_input_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_input_text_color</item>
    <item name="android:paddingLeft">@dimen/com_accountkit_input_text_padding_start</item>
    <item name="android:paddingTop">@dimen/com_accountkit_input_text_padding_top</item>
    <item name="android:paddingRight">@dimen/com_accountkit_input_text_padding_end</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_input_text_padding_bottom</item>
  </style>
  <style name="Base.AccountKit.ProgressBar" parent="Widget.AppCompat.ProgressBar">
    <item name="android:indeterminateDrawable">@drawable/com_accountkit_progress_ring</item>
  </style>
  <style name="Base.AccountKit.Spinner" parent="Widget.AppCompat.Spinner">
    <item name="android:gravity">center</item>
    <item name="android:spinnerMode">0</item>
  </style>
  <style name="Base.AccountKit.SpinnerItem" parent="TextAppearance.AppCompat.Widget.TextView.SpinnerItem">
    <item name="android:paddingLeft">@dimen/com_accountkit_spinner_item_padding_start</item>
    <item name="android:paddingTop">@dimen/com_accountkit_spinner_item_padding_top</item>
    <item name="android:paddingRight">@dimen/com_accountkit_spinner_item_padding_end</item>
    <item name="android:paddingBottom">@dimen/com_accountkit_spinner_item_padding_bottom</item>
  </style>
  <style name="Base.AccountKit.Text" parent="TextAppearance.AppCompat.Medium">
    <item name="android:textSize">@dimen/com_accountkit_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_text_color</item>
  </style>
  <style name="Base.AccountKit.TitleText" parent="TextAppearance.AppCompat.Large">
    <item name="android:textSize">@dimen/com_accountkit_title_text_size</item>
    <item name="android:textStyle">normal</item>
    <item name="android:textColor">?attr/com_accountkit_title_text_color</item>
  </style>
  <style name="Base.AccountKit.Toolbar.Title" parent="TextAppearance.Widget.AppCompat.Toolbar.Title">
    <item name="android:textColor">?attr/com_accountkit_header_text_color</item>
  </style>
  <style name="Base.AlertDialog.AppCompat" parent="android:Widget">
    <item name="android:layout">@layout/abc_alert_dialog_material</item>
    <item name="buttonIconDimen">@dimen/abc_alert_dialog_button_dimen</item>
    <item name="listItemLayout">@layout/select_dialog_item_material</item>
    <item name="listLayout">@layout/abc_select_dialog_material</item>
    <item name="multiChoiceItemLayout">@layout/select_dialog_multichoice_material</item>
    <item name="singleChoiceItemLayout">@layout/select_dialog_singlechoice_material</item>
  </style>
  <style name="Base.AlertDialog.AppCompat.Light" parent="Base.AlertDialog.AppCompat">
  </style>
  <style name="Base.Animation.AppCompat.Dialog" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_popup_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_popup_exit</item>
  </style>
  <style name="Base.Animation.AppCompat.DropDownUp" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_grow_fade_in_from_bottom</item>
    <item name="android:windowExitAnimation">@anim/abc_shrink_fade_out_from_bottom</item>
  </style>
  <style name="Base.Animation.AppCompat.Tooltip" parent="android:Animation">
    <item name="android:windowEnterAnimation">@anim/abc_tooltip_enter</item>
    <item name="android:windowExitAnimation">@anim/abc_tooltip_exit</item>
  </style>
  <style name="Base.CardView" parent="android:Widget">
    <item name="cardCornerRadius">@dimen/cardview_default_radius</item>
    <item name="cardElevation">@dimen/cardview_default_elevation</item>
    <item name="cardMaxElevation">@dimen/cardview_default_elevation</item>
    <item name="cardPreventCornerOverlap">true</item>
    <item name="cardUseCompatPadding">false</item>
  </style>
  <style name="Base.DialogWindowTitle.AppCompat" parent="android:Widget">
    <item name="android:textAppearance">@style/TextAppearance.AppCompat.Title</item>
    <item name="android:maxLines">1</item>
    <item name="android:scrollHorizontally">true</item>
  </style>
  <style name="Base.DialogWindowTitleBackground.AppCompat" parent="android:Widget">
    <item name="android:background">@null</item>
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Icon" parent="android:Widget">
    <item name="android:layout_width">32dp</item>
    <item name="android:layout_height">32dp</item>
    <item name="android:src">@null</item>
    <item name="android:scaleType">fitStart</item>
    <item name="android:contentDescription">@null</item>
    <item name="android:importantForAccessibility">no</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Panel" parent="android:Widget">
    <item name="android:paddingLeft">?attr/dialogPreferredPadding</item>
    <item name="android:paddingTop">@dimen/abc_dialog_padding_top_material</item>
    <item name="android:paddingRight">?attr/dialogPreferredPadding</item>
    <item name="android:layout_width">match_parent</item>
    <item name="android:layout_height">wrap_content</item>
  </style>
  <style name="Base.MaterialAlertDialog.MaterialComponents.Title.Text" parent="RtlOverlay.DialogWindowTitle.AppCompat">
    <item name="android:textAppearance">?attr/textAppearanceSubtitle1</item>
    <item name="android:textColor">@color/material_on_surface_emphasis_high_type</item>
    <item name="android:ellipsize">end</item>
    <item name="android:layout_width">wrap_content</item>
    <item name="android:layout_height">wrap_content</item>
    <item name="android:singleLine">true</item>
  </style>
  <style name="Base.TextAppearance.AppCompat" parent="android:TextAppearance.Material">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body1" parent="android:TextAppearance.Material.Body1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Body2" parent="android:TextAppearance.Material.Body2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Button" parent="android:TextAppearance.Material.Button">
  </style>
  <style name="Base.TextAppearance.AppCompat.Caption" parent="android:TextAppearance.Material.Caption">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display1" parent="android:TextAppearance.Material.Display1">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display2" parent="android:TextAppearance.Material.Display2">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display3" parent="android:TextAppearance.Material.Display3">
  </style>
  <style name="Base.TextAppearance.AppCompat.Display4" parent="android:TextAppearance.Material.Display4">
  </style>
  <style name="Base.TextAppearance.AppCompat.Headline" parent="android:TextAppearance.Material.Headline">
  </style>
  <style name="Base.TextAppearance.AppCompat.Inverse" parent="android:TextAppearance.Material.Inverse">
  </style>
  <style name="Base.TextAppearance.AppCompat.Large" parent="android:Text
```

## res/values/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="abc_action_bar_content_inset_material">16dp</dimen>
  <dimen name="abc_action_bar_content_inset_with_nav">72dp</dimen>
  <dimen name="abc_action_bar_default_height_material">56dp</dimen>
  <dimen name="abc_action_bar_default_padding_end_material">0dp</dimen>
  <dimen name="abc_action_bar_default_padding_start_material">0dp</dimen>
  <dimen name="abc_action_bar_elevation_material">4dp</dimen>
  <dimen name="abc_action_bar_icon_vertical_padding_material">16dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_end_material">10dp</dimen>
  <dimen name="abc_action_bar_overflow_padding_start_material">6dp</dimen>
  <dimen name="abc_action_bar_stacked_max_height">48dp</dimen>
  <dimen name="abc_action_bar_stacked_tab_max_width">180dp</dimen>
  <dimen name="abc_action_bar_subtitle_bottom_margin_material">5dp</dimen>
  <dimen name="abc_action_bar_subtitle_top_margin_material">-3dp</dimen>
  <dimen name="abc_action_button_min_height_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_material">48dp</dimen>
  <dimen name="abc_action_button_min_width_overflow_material">36dp</dimen>
  <dimen name="abc_alert_dialog_button_bar_height">48dp</dimen>
  <dimen name="abc_alert_dialog_button_dimen">48dp</dimen>
  <dimen name="abc_button_inset_vertical_material">6dp</dimen>
  <dimen name="abc_button_padding_horizontal_material">8dp</dimen>
  <dimen name="abc_cascading_menus_min_smallest_width">720dp</dimen>
  <dimen name="abc_config_prefDialogWidth">320dp</dimen>
  <dimen name="abc_control_corner_material">2dp</dimen>
  <dimen name="abc_control_inset_material">4dp</dimen>
  <dimen name="abc_control_padding_material">4dp</dimen>
  <dimen name="abc_dialog_corner_radius_material">2dp</dimen>
  <dimen name="abc_dialog_fixed_width_major">320dp</dimen>
  <dimen name="abc_dialog_fixed_width_minor">320dp</dimen>
  <dimen name="abc_dialog_list_padding_bottom_no_buttons">8dp</dimen>
  <dimen name="abc_dialog_list_padding_top_no_title">8dp</dimen>
  <dimen name="abc_dialog_padding_material">24dp</dimen>
  <dimen name="abc_dialog_padding_top_material">18dp</dimen>
  <dimen name="abc_dialog_title_divider_material">8dp</dimen>
  <dimen name="abc_dropdownitem_icon_width">32dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_left">8dp</dimen>
  <dimen name="abc_dropdownitem_text_padding_right">8dp</dimen>
  <dimen name="abc_edit_text_inset_bottom_material">7dp</dimen>
  <dimen name="abc_edit_text_inset_horizontal_material">4dp</dimen>
  <dimen name="abc_edit_text_inset_top_material">10dp</dimen>
  <dimen name="abc_floating_window_z">16dp</dimen>
  <dimen name="abc_list_item_height_large_material">80dp</dimen>
  <dimen name="abc_list_item_height_material">64dp</dimen>
  <dimen name="abc_list_item_height_small_material">48dp</dimen>
  <dimen name="abc_panel_menu_list_width">296dp</dimen>
  <dimen name="abc_progress_bar_height_material">4dp</dimen>
  <dimen name="abc_search_view_preferred_height">48dp</dimen>
  <dimen name="abc_search_view_preferred_width">320dp</dimen>
  <dimen name="abc_seekbar_track_background_height_material">2dp</dimen>
  <dimen name="abc_seekbar_track_progress_height_material">2dp</dimen>
  <dimen name="abc_select_dialog_padding_start_material">20dp</dimen>
  <dimen name="abc_star_big">48dp</dimen>
  <dimen name="abc_star_medium">36dp</dimen>
  <dimen name="abc_star_small">16dp</dimen>
  <dimen name="abc_switch_padding">0px</dimen>
  <dimen name="abc_text_size_body_1_material">14sp</dimen>
  <dimen name="abc_text_size_body_2_material">14sp</dimen>
  <dimen name="abc_text_size_button_material">14sp</dimen>
  <dimen name="abc_text_size_caption_material">12sp</dimen>
  <dimen name="abc_text_size_display_1_material">34sp</dimen>
  <dimen name="abc_text_size_display_2_material">45sp</dimen>
  <dimen name="abc_text_size_display_3_material">56sp</dimen>
  <dimen name="abc_text_size_display_4_material">112sp</dimen>
  <dimen name="abc_text_size_headline_material">24sp</dimen>
  <dimen name="abc_text_size_large_material">22sp</dimen>
  <dimen name="abc_text_size_medium_material">18sp</dimen>
  <dimen name="abc_text_size_menu_header_material">14sp</dimen>
  <dimen name="abc_text_size_menu_material">16sp</dimen>
  <dimen name="abc_text_size_small_material">14sp</dimen>
  <dimen name="abc_text_size_subhead_material">16sp</dimen>
  <dimen name="abc_text_size_subtitle_material_toolbar">16dp</dimen>
  <dimen name="abc_text_size_title_material">20sp</dimen>
  <dimen name="abc_text_size_title_material_toolbar">20dp</dimen>
  <dimen name="action_bar_height">48dp</dimen>
  <dimen name="activity_horizontal_margin">16dp</dimen>
  <dimen name="activity_vertical_margin">16dp</dimen>
  <dimen name="album_dp_10">10dp</dimen>
  <dimen name="album_dp_4">4dp</dimen>
  <dimen name="appcompat_dialog_background_inset">16dp</dimen>
  <dimen name="avatar_max_size">60dp</dimen>
  <dimen name="avatar_notification_size">48dp</dimen>
  <dimen name="avatar_size_default">50dp</dimen>
  <dimen name="avatar_size_in_contact">30dp</dimen>
  <dimen name="avatar_size_in_session">40dp</dimen>
  <dimen name="avatar_size_robot">40dp</dimen>
  <dimen name="barrage_offset">73dp</dimen>
  <dimen name="barrage_offset_nick">45dp</dimen>
  <dimen name="barrage_top_margin_176">176dp</dimen>
  <dimen name="barrage_top_margin_261">261dp</dimen>
  <dimen name="big_text_size">17sp</dimen>
  <dimen name="bill_item_time">40dp</dimen>
  <dimen name="bottom_component_margin_horizontal">6dp</dimen>
  <dimen name="browser_actions_context_menu_max_width">500dp</dimen>
  <dimen name="browser_actions_context_menu_min_padding">20dp</dimen>
  <dimen name="bubble_head_margin_horizontal">8dp</dimen>
  <dimen name="bubble_layout_margin_side">6dp</dimen>
  <dimen name="bubble_margin_top">2dp</dimen>
  <dimen name="bubble_time_layout_margin_bottom">8dp</dimen>
  <dimen name="bubble_time_layout_margin_top">18dp</dimen>
  <dimen name="cardview_compat_inset_shadow">1dp</dimen>
  <dimen name="cardview_default_elevation">2dp</dimen>
  <dimen name="cardview_default_radius">2dp</dimen>
  <dimen name="clock_face_margin_start">64dp</dimen>
  <dimen name="com_accountkit_agreement_text_margin_bottom">10dp</dimen>
  <dimen name="com_accountkit_agreement_text_margin_top">5dp</dimen>
  <dimen name="com_accountkit_agreement_text_size">11sp</dimen>
  <dimen name="com_accountkit_button_text_size">15sp</dimen>
  <dimen name="com_accountkit_content_margin_bottom">8dp</dimen>
  <dimen name="com_accountkit_content_margin_end">24dp</dimen>
  <dimen name="com_accountkit_content_margin_start">24dp</dimen>
  <dimen name="com_accountkit_content_max_width">350dp</dimen>
  <dimen name="com_accountkit_content_min_height">-1dp</dimen>
  <dimen name="com_accountkit_country_code_text_size">18sp</dimen>
  <dimen name="com_accountkit_icon_container_padding_bottom">25dp</dimen>
  <dimen name="com_accountkit_icon_container_padding_top">25dp</dimen>
  <dimen name="com_accountkit_icon_padding">15dp</dimen>
  <dimen name="com_accountkit_icon_padding_left">10dp</dimen>
  <dimen name="com_accountkit_icon_padding_right">10dp</dimen>
  <dimen name="com_accountkit_input_border">1dp</dimen>
  <dimen name="com_accountkit_input_corner_radius">0dp</dimen>
  <dimen name="com_accountkit_input_text_padding_bottom">10dp</dimen>
  <dimen name="com_accountkit_input_text_padding_end">12dp</dimen>
  <dimen name="com_accountkit_input_text_padding_start">12dp</dimen>
  <dimen name="com_accountkit_input_text_padding_top">10dp</dimen>
  <dimen name="com_accountkit_input_text_size">16sp</dimen>
  <dimen name="com_accountkit_progress_bar_size">86dp</dimen>
  <dimen name="com_accountkit_space_large">30dp</dimen>
  <dimen name="com_accountkit_space_medium">16dp</dimen>
  <dimen name="com_accountkit_spacer_normal">8dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_bottom">3dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_end">23dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_start">23dp</dimen>
  <dimen name="com_accountkit_spinner_item_padding_top">3dp</dimen>
  <dimen name="com_accountkit_spinner_triangle_margin">2dp</dimen>
  <dimen name="com_accountkit_text_size">15sp</dimen>
  <dimen name="com_accountkit_title_min_height">46dp</dimen>
  <dimen name="com_accountkit_title_text_size">20sp</dimen>
  <dimen name="com_accountkit_vertical_spacer_large_height">12dp</dimen>
  <dimen name="com_accountkit_vertical_spacer_small_height">12dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius">2dp</dimen>
  <dimen name="com_facebook_auth_dialog_corner_radius_oversized">4dp</dimen>
  <dimen name="com_facebook_button_corner_radius">4dp</dimen>
  <dimen name="com_facebook_button_login_corner_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_radius">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_border_width">1dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_height">3dp</dimen>
  <dimen name="com_facebook_likeboxcountview_caret_width">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_padding">6dp</dimen>
  <dimen name="com_facebook_likeboxcountview_text_size">11sp</dimen>
  <dimen name="com_facebook_likeview_edge_padding">2dp</dimen>
  <dimen name="com_facebook_likeview_internal_padding">6dp</dimen>
  <dimen name="com_facebook_likeview_text_size">11sp</dimen>
  <dimen name="com_facebook_profilepictureview_preset_size_large">180dp</dimen>
  <dimen name="com_facebook_profilepictureview_preset_size_normal">100dp</dimen>
  <dimen name="com_facebook_profilepictureview_preset_size_small">50dp</dimen>
  <dimen name="common_cover_round_size">5dp</dimen>
  <dimen name="compat_button_inset_horizontal_material">4dp</dimen>
  <dimen name="compat_button_inset_vertical_material">6dp</dimen>
  <dimen name="compat_button_padding_horizontal_material">8dp</dimen>
  <dimen name="compat_button_padding_vertical_material">4dp</dimen>
  <dimen name="compat_control_corner_material">2dp</dimen>
  <dimen name="
```

## res/color/color_green_text_view_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="#fff0f3f7" />
  <item android:color="@android:color/black" />
</selector>
```

## res/color/color_picker_preview_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="true" android:color="#ff000000" />
  <item android:state_enabled="false" android:color="#66000000" />
</selector>
```

## res/color/common_google_signin_btn_text_dark.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="@color/common_google_signin_btn_text_dark_disabled" />
  <item android:state_pressed="true" android:color="@color/common_google_signin_btn_text_dark_pressed" />
  <item android:state_focused="true" android:color="@color/common_google_signin_btn_text_dark_focused" />
  <item android:color="@color/common_google_signin_btn_text_dark_default" />
</selector>
```

## res/color/common_google_signin_btn_text_light.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="@color/common_google_signin_btn_text_light_disabled" />
  <item android:state_pressed="true" android:color="@color/common_google_signin_btn_text_light_pressed" />
  <item android:state_focused="true" android:color="@color/common_google_signin_btn_text_light_focused" />
  <item android:color="@color/common_google_signin_btn_text_light_default" />
</selector>
```

## res/color/common_google_signin_btn_tint.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_pressed="true" android:color="#11000000" />
  <item android:color="@android:color/transparent" />
</selector>
```

## res/color/ksw_md_back_color.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_enabled="false" android:color="#ffa6a6a6" />
  <item android:state_checked="true" android:color="#ffa6d3cf" />
  <item android:state_checked="false" android:color="#ffa6a6a6" />
</selector>
```

## res/color/m3expressive_bottom_nav_item_label_tint.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="?attr/colorSecondary" />
  <item android:color="?attr/colorOnSurfaceVariant" />
</selector>
```

## res/color/m3expressive_button_outline_color_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="@android:color/transparent" />
  <item android:color="?attr/colorOutlineVariant" />
</selector>
```

## res/color/m3expressive_button_outlined_background_color_selector.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item
      android:state_enabled="false"
      android:state_checked="true"
      android:color="?attr/colorOnSurface"
      android:alpha="@dimen/material_emphasis_disabled_background" />
  <item
      android:state_checkable="true"
      android:state_checked="true"
      android:color="?attr/colorContainerChecked" />
  <item android:state_checkable="true" android:color="?attr/colorContainerUnchecked" />
  <item android:color="?attr/colorContainer" />
</selector>
```

## res/color/m3expressive_nav_rail_item_icon_tint.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_checked="true" android:color="?attr/colorOnSecondaryContainer" />
  <item android:color="?attr/colorOnSurfaceVariant" />
</selector>
```

## res/drawable-ar/shape_micro_apply_tips.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:topRightRadius="15dp" android:bottomRightRadius="15dp" />
  <gradient
      android:startColor="#ff922ce2"
      android:endColor="#ffc44dfa"
      android:angle="0" />
</shape>
```

## res/drawable-ar/shape_naming_gift_level1.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="10dp" />
  <gradient
      android:startColor="#fff9601f"
      android:endColor="#fff9fe70"
      android:angle="0" />
</shape>
```

## res/drawable-ar/shape_naming_gift_level2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="10dp" />
  <gradient
      android:startColor="#ff2d11ef"
      android:endColor="#ffcd16ff"
      android:angle="0" />
</shape>
```

## res/drawable-ar/shape_naming_gift_level3.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="10dp" />
  <gradient
      android:startColor="#ff1f40fd"
      android:endColor="#ff28ceff"
      android:angle="0" />
</shape>
```

## res/drawable-ar/shape_naming_gift_level_default.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="10dp" />
  <gradient
      android:startColor="#ffc6b7a5"
      android:endColor="#ffe2d1bb"
      android:angle="0" />
</shape>
```

## res/drawable-ar/shape_shop_car_item_activity.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#fffd5af8"
      android:endColor="#fffa7f62"
      android:angle="315" />
  <corners android:topRightRadius="10dp" android:bottomLeftRadius="10dp" />
</shape>
```

## res/drawable-ar/shape_shop_car_item_level.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#fff85cff"
      android:endColor="#ff63b0fa"
      android:angle="315" />
  <corners android:topRightRadius="10dp" android:bottomLeftRadius="10dp" />
</shape>
```

## res/drawable-ldrtl/bg_room_music_mini.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#1affffff" />
  <corners android:topRightRadius="@dimen/dp_22" android:bottomRightRadius="@dimen/dp_22" />
</shape>
```

## res/drawable/bg_33000000_c15.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#33000000" />
  <corners android:radius="15dp" />
</shape>
```

## res/drawable/bg_33000000_c7.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#33000000" />
  <corners android:radius="7dp" />
</shape>
```

## res/drawable/bg_88ccb4_c5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#e688ccb4" />
  <corners android:radius="5dp" />
</shape>
```

## res/drawable/bg_audio_mic_charm.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="@dimen/dp_7" />
  <solid android:color="#33000000" />
</shape>
```

## res/drawable/bg_b988cc_c5.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#e6b988cc" />
  <corners android:radius="5dp" />
</shape>
```

## res/drawable/bg_b_ff7252_r_21.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <corners android:radius="21dp" />
  <stroke android:width="1dp" android:color="#ffff7252" />
</shape>
```

## res/drawable/bg_barrage_message.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <solid android:color="@color/black_transparent_20" />
  <corners android:radius="13dp" />
</shape>
```

## res/drawable/bg_beauty_seek_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:id="@android:id/background">
    <shape>
      <corners android:radius="50dp" />
      <solid android:color="@color/transparent" />
    </shape>
  </item>
  <item
      android:id="@android:id/progress"
      android:paddingTop="30dp"
      android:paddingBottom="30dp">
    <clip>
      <shape>
        <corners android:radius="50dp" />
        <gradient
            android:startColor="#fffa5a72"
            android:endColor="#fffe8534"
            android:angle="0" />
      </shape>
    </clip>
  </item>
</layer-list>
```

## res/drawable/bg_common_touch_while.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<selector xmlns:android="http://schemas.android.com/apk/res/android">
  <item android:state_pressed="true" android:drawable="@color/item_hover" />
  <item android:state_focused="true" android:drawable="@color/item_hover" />
  <item android:drawable="@android:color/black" />
</selector>
```

## res/drawable/bg_f6f7f9_r8.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#fff6f7f9" />
  <corners android:radius="8dp" />
</shape>
```

## res/drawable/bg_f6f7f9_r8_a80.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#ccf6f7f9" />
  <corners android:radius="8dp" />
</shape>
```

## res/drawable/bg_fcde69_975305_c15.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#80fcde69"
      android:endColor="#80975305"
      android:angle="0"
      android:type="0" />
  <corners android:radius="15dp" />
</shape>
```

## res/drawable/bg_git_act_tab.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#1affffff" />
  <corners android:radius="14dp" />
</shape>
```

## res/drawable/bg_git_act_tab2.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <solid android:color="#1affffff" />
  <corners android:radius="14dp" />
</shape>
```

## res/drawable/bg_gradient_00000_4d000_h.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <gradient
      android:startColor="#00000000"
      android:endColor="#4d000000"
      android:angle="270"
      android:type="0" />
</shape>
```

## res/drawable/bg_gradient_4d000_00000_h.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android">
  <gradient
      android:startColor="#4d000000"
      android:endColor="#00000000"
      android:angle="270"
      android:type="0" />
</shape>
```

## res/drawable/bg_item_blind_box_rank_normal.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<shape xmlns:android="http://schemas.android.com/apk/res/android" android:shape="0">
  <gradient
      android:startColor="#ff023e4f"
      android:endColor="#ff790222"
      android:angle="180" />
  <corners android:radius="10dp" />
</shape>
```

## res/values-ar/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-ar: 4515 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">مبروك .أنك أصبحت مضيف للمغامرة</string>
  <string name="Team">فريق</string>
  <string name="abc_action_bar_home_description">التوجه إلى المنزل</string>
  <string name="abc_action_bar_up_description">التنقل إلى أعلى</string>
  <string name="abc_action_menu_overflow_description">خيارات أكثر</string>
  <string name="abc_action_mode_done">تم</string>
  <string name="abc_activity_chooser_view_see_all">عرض الكل</string>
  <string name="abc_activitychooserview_choose_application">اختيار تطبيق</string>
  <string name="abc_capital_off">إيقاف</string>
  <string name="abc_capital_on">مفعّلة</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">حذف</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">فضاء</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">القائمة+</string>
  <string name="abc_search_hint">بحث…</string>
  <string name="abc_searchview_description_clear">محو طلب البحث</string>
  <string name="abc_searchview_description_query">طلب بحث</string>
  <string name="abc_searchview_description_search">البحث</string>
  <string name="abc_searchview_description_submit">إرسال طلب البحث</string>
  <string name="abc_searchview_description_voice">بحث صوتي</string>
  <string name="abc_shareactionprovider_share_with">مشاركة مع</string>
  <string name="abc_shareactionprovider_share_with_application">مشاركة مع %s</string>
  <string name="abc_toolbar_collapse_description">تصغير</string>
  <string name="about_company_name">Time Online Information Technology Co.,Ltd</string>
  <string name="about_slogan">ليجو لايف بدردشة الفيديو ,يسر الأذنين.</string>
  <string name="about_slogan_separator">ليجو لايف</string>
  <string name="about_version_name">الإصدار %s</string>
  <string name="above_text">الأعلى</string>
  <string name="acc_block_success">تم حظر</string>
  <string name="access_users_home_pager">زيارة الصفحة الرئيسية</string>
  <string name="account_ban_tip">تم حظر حسابك حاليًا، إذا كان لديك أي أسئلة، فيرجى الاتصال بخدمة العملاء.</string>
  <string name="account_number_must_than_12_byte">حساب أطول من 12 رقمًا</string>
  <string name="account_text">حساب:</string>
  <string name="account_tip">غير رقم الهاتف</string>
  <string name="accumulative_division">حصة تراكمية</string>
  <string name="activity_bill_create">المنشئ:%s</string>
  <string name="activity_bill_get">دخل النشاط</string>
  <string name="activity_bill_put">مصاريف النشاط</string>
  <string name="activity_create_area1">GTM+3</string>
  <string name="activity_create_area2">GTM+5</string>
  <string name="activity_create_area3">GTM+7</string>
  <string name="activity_create_area4">GTM-3</string>
  <string name="activity_create_duration">%1s ساعة (%2s كنزات)</string>
  <string name="activity_create_duration2">%1s أسبوع (%2s كنزات)</string>
  <string name="activity_create_title1">بانر النشاط (750 بكسل * 228 بكسل)</string>
  <string name="activity_create_title2">رفع البانر</string>
  <string name="activity_create_title3">عنوان النشاط</string>
  <string name="activity_create_title4">وصف النشاط</string>
  <string name="activity_create_title5">وقت البدء</string>
  <string name="activity_create_title6">المدة</string>
  <string name="activity_create_title7">المنطقة</string>
  <string name="activity_detail">تفاصيل النشاط</string>
  <string name="activity_detail_get_top3">توب 3 متلقي هدايا</string>
  <string name="activity_detail_join_num">المشاركون(%s)</string>
  <string name="activity_detail_send_top3">توب 3 مقدمي هدايا</string>
  <string name="activity_detail_sub_num">المشتركون (%s)</string>
  <string name="activity_guide_tip1">تم إضافة وظيفة لتحميل الأنشطة ذاتيا\n تفضل بتجربتها~</string>
  <string name="activity_guide_tip2">انقر فوق إنشاء، واملأ التفاصيل\n ثم يمكنك تحميل النشاط بنفسك~</string>
  <string name="activity_guide_tip3">انقر فوق إرسال\nثم يمكنك الإنشاء بنجاح</string>
  <string name="activity_guide_tip4">المكافآت التي تمت ترقيتها حديثًا في انتظارك ~</string>
  <string name="activity_guide_tip5">تم إضافة مدخل اللعبة بشكل سريع~\nيمكنك ممارسة الألعاب دون دخول الغرفة</string>
  <string name="activity_guide_tip6">يمكن أن تبدأ الألعاب الموجودة أدناه بسرعة\nانقر فوق الألعاب وابدأ اللعب الآن</string>
  <string name="activity_list_empty_end">لا توجد أنشطة حاليا</string>
  <string name="activity_list_empty_no_create">لم يتم إنشاء أي نشاط</string>
  <string name="activity_list_empty_no_sub">لم يتم اشتراك اي نشاط</string>
  <string name="activity_list_tab_coming">جاري التنفيذ</string>
  <string name="activity_list_tab_end">قد انتهى</string>
  <string name="activity_list_tab_my">النشاط الخاص بي</string>
  <string name="activity_my_create_tab">الإنشاء الخاص بي</string>
  <string name="activity_recharge">إعادة شحن النشاط</string>
  <string name="activity_rule">قواعد النشاط</string>
  <string name="activity_rule1">1.ستعرض صفحة النشاط أنشطة الغرفة الأخيرة، مقسمة إلى رسمية وغير رسمية</string>
  <string name="activity_rule2">2. عندما يكون وقت النشاط ≥3 أيام، سيتم عرضه في صفحة التقدم/التقدم</string>
  <string name="activity_rule3">3. يمكنك أيضًا إنشاء نشاطك الخاص، وسيتم تغيير الرسوم وفقًا لمدة النشاط.</string>
  <string name="activity_rule4">4. تتمتع ليجو بالحق النهائي في تفسير النشاط، في حالة الاشتباه في استخدام طرق غير قانونية للحصول على مكافآت، يحق لشركة ليجو لايف مسح بيانات النشاط وإلغاء المؤهلات؛</string>
  <string name="activity_state_3_day">سيتم تفعيل النشاط قبل 3 أيام من بدايته</string>
  <string name="activity_state_awaiting_activation">ليتم تفعيلها</string>
  <string name="activity_state_enable">تم تفعيل</string>
  <string name="activity_state_end">قد انتهى</string>
  <string name="activity_state_has_sub">مشترك</string>
  <string name="activity_state_ing">في التَقَدم</string>
  <string name="activity_state_join">انضم</string>
  <string name="activity_state_reapply">إعادة التقديم</string>
  <string name="activity_state_repush">أرسل مرة أخرى</string>
  <string name="activity_state_sub">قم بالاشتراك</string>
  <string name="activity_state_under_review">قيد المراجعة</string>
  <string name="activity_state_unsuccessful">لم ينجح</string>
  <string name="activity_title">النشاط</string>
  <string name="activty_create_success_tip">أرسل للعرض بنجاح، وسوف نتحقق منها في أقرب وقت ممكن</string>
  <string name="activty_create_title">قم بإنشاء نشاط</string>
  <string name="activty_dialog_cancel_sub">تأكيد إلغاء الاشتراك</string>
  <string name="activty_join_error_not_live">المضيف غير متصل حتى الآن، يرجى التحقق لاحقًا</string>
  <string name="activty_list_empty">لم يتم إبداء أي نشاط</string>
  <string name="activty_modify_title">قم بإنشاء نشاط</string>
  <string name="activty_sub_success">تم الاشتراك بنجاح</string>
  <string name="ad_to_personal_black_list_success">إضافة القائمة السوداء الشخصية بنجاح ، فلن يتمكن من الدردشة معك بشكل خاص</string>
  <string name="add">زيادة</string>
  <string name="add_attention">تابع</string>
  <string name="add_beans_gold">الفاصوليا+%d</string>
  <string name="add_black_list">تم إدخالك في القائمة السوداء من قبل المشرف</string>
  <string name="add_music">إضافة موسيقى</string>
  <string name="add_room_blacklist">تم إضافة إلى القائمة السوداء</string>
  <string name="add_room_member">دخول</string>
  <string name="add_room_member_pay">هل تريد دفع %s كونزات لتصبح عضوا في الغرفة</string>
  <string name="add_to_black_list">إدخال في القائمة السوداء</string>
  <string name="add_to_black_list_tip">إدخال في القائمة السوداء؟ لن يتمكن من دخول هذه الغرفة بعد الإدخال</string>
  <string name="add_to_black_tip">هل أنت متأكد من إضافة %s إلى القائمة السوداء؟</string>
  <string name="add_to_personal_black_list">إضافة إلى القائمة السوداء الشخصية</string>
  <string name="add_to_personal_black_list_has_no_chat">هل تتأكد من إضافة إلى القائمة السوداء؟ لا يمكنه إرسال رسالة إليك بعد الإضافة</string>
  <string name="add_to_personal_black_list_has_no_enter_room">هل تتأكد من الإضافة إلى القائمة السوداء للغرف؟ لا يمكنه الدخول بعد الإضافة</string>
  <string name="add_to_room_black_list">ضافة إلى القائمة السوداء الغرفة</string>
  <string name="add_to_room_black_list_success">بنجاح إلى القائمة السوداء ، لن يكون قادرًا على الدخول</string>
  <string name="added_to_treasure_chest">أضف %d كونيزات إلى</string>
  <string name="admin_no_data">لا يوجد لديك غرفة لإدارة</string>
  <string name="admin_visible">حالة المشرف</string>
  <string name="admin_visible_close">تم التعطيل بنجاح: لن يظهر رمز حالة المشرف في ملفكم الشخصي.</string>
  <string name="admin_visible_open">تم التفعيل بنجاح: سيظهر رمز حالة المشرف في ملفكم الشخصي.</string>
  <string name="advanced_team">جروب فخام</string>
  <string name="after_second_receive">بعد %d ثوان انقرها</string>
  <string name="agency_title">بيانات الوكالة</string>
  <string name="agent">قائمة الوكيل</string>
  <string name="agent_recharge_title">وكيل الشحن</string>
  <string name="agree">يوافق</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">بالتسجيل ، فإنك توافق على…</string>
  <string name="airdop_open_title">[%1$s] أرسل [%2$s]</string>
  <string name="airdrop">التوزيع الجوي</string>
  <string name="airdrop_ban_tip">العائلة الحالية في فترة [الحظر/التحذير] ولا يمكنها استخدام هذه الوظيفة</string>
  <string name="airdrop_content">محتويات التوزيع الجوي</string>
  <string name="airdrop_content_refresh">تغيير الدفعة</string>
  <string name="airdrop_fly1">وصل متأخرًا جدًا</string>
  <string name="airdrop_fly2">انتهت عملية الإنزال الجوي</string>
  <string name="airdrop_get_no_people">لم يُطالب أحد</string>
```

## res/values-bn/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-bn: 4528 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">এক্সপ্লোর হোস্ট হওয়ার জন্য অভিনন্দন\n</string>
  <string name="Team">দল</string>
  <string name="abc_action_bar_home_description">হোমে নেভিগেট করুন</string>
  <string name="abc_action_bar_up_description">উপরে নেভিগেট করুন</string>
  <string name="abc_action_menu_overflow_description">আরও বিকল্প</string>
  <string name="abc_action_mode_done">হয়ে গেছে</string>
  <string name="abc_activity_chooser_view_see_all">সবগুলি দেখুন</string>
  <string name="abc_activitychooserview_choose_application">একটি অ্যাপ বেছে নিন</string>
  <string name="abc_capital_off">বন্ধ আছে</string>
  <string name="abc_capital_on">চালু করুন</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">মুছুন</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">সার্চ করুন…</string>
  <string name="abc_searchview_description_clear">কোয়েরি মুছে ফেলুন</string>
  <string name="abc_searchview_description_query">সার্চ কোয়েরি</string>
  <string name="abc_searchview_description_search">সার্চ করুন</string>
  <string name="abc_searchview_description_submit">কোয়েরি জমা দিন</string>
  <string name="abc_searchview_description_voice">ভয়েস সার্চ করুন</string>
  <string name="abc_shareactionprovider_share_with">শেয়ার করুন</string>
  <string name="abc_shareactionprovider_share_with_application">%s-এর সাথে শেয়ার করুন</string>
  <string name="abc_toolbar_collapse_description">সঙ্কুচিত করুন</string>
  <string name="about_company_name">সময় অনলাইন তথ্য প্রযুক্তি কোং, লিমিটেড</string>
  <string name="about_slogan">লিগো লাইভ ভয়েস চ্যাট, খুব সূক্ষ্ম ভয়েস</string>
  <string name="about_slogan_separator">লিগো লাইভ</string>
  <string name="about_version_name">সংস্করণ %1$s</string>
  <string name="above_text">উপরে</string>
  <string name="acc_block_success">সফলভাবে নিষিদ্ধ</string>
  <string name="access_users_home_pager">হোমপেজে যান</string>
  <string name="account_ban_tip">বর্তমানে আপনার অ্যাকাউন্ট নিষিদ্ধ করা হয়েছে, যদি আপনার কোন প্রশ্ন থাকে, অনুগ্রহ করে গ্রাহক পরিষেবার সাথে যোগাযোগ করুন।</string>
  <string name="account_number_must_than_12_byte">অ্যাকাউন্টের দৈর্ঘ্য 12 সংখ্যার বেশি</string>
  <string name="account_text">অ্যাকাউন্ট নম্বর:</string>
  <string name="account_tip">মোবাইল নম্বর পরিবর্তন করুন</string>
  <string name="accumulative_division">সঞ্চিত বিভাগ</string>
  <string name="activity_bill_create">স্রষ্টা: %1$s</string>
  <string name="activity_bill_get">কার্যকলাপ আয়</string>
  <string name="activity_bill_put">কার্যকলাপ খরচ</string>
  <string name="activity_create_area">GTM%1$s</string>
  <string name="activity_create_area1">GTM+3</string>
  <string name="activity_create_area2">GTM+7</string>
  <string name="activity_create_area3">GTM+5</string>
  <string name="activity_create_area4">GTM-3</string>
  <string name="activity_create_duration">%1$s ঘন্টা (%2$s কয়েন)</string>
  <string name="activity_create_duration2">%1$s সপ্তাহ (%2$s কয়েন)</string>
  <string name="activity_create_title1">কার্যকলাপ ব্যানার （750px*228px）</string>
  <string name="activity_create_title2">ব্যানার আপলোড করুন</string>
  <string name="activity_create_title3">শিরোনাম</string>
  <string name="activity_create_title4">বর্ণনা</string>
  <string name="activity_create_title5">সময় শুরু করুন</string>
  <string name="activity_create_title6">সময়কাল</string>
  <string name="activity_create_title7">সময় অঞ্চল</string>
  <string name="activity_detail">ইভেন্টের বিবরণ</string>
  <string name="activity_detail_get_top3">রিসিভার টপ৩</string>
  <string name="activity_detail_join_num">অংশগ্রহণকারী(%1$s)</string>
  <string name="activity_detail_send_top3">প্রেরক টপ৩</string>
  <string name="activity_detail_sub_num">গ্রাহক(%1$s)</string>
  <string name="activity_guide_tip1">নতুন স্ব-আপলোড কার্যকলাপ ফাংশন\nআসুন এবং এটির অভিজ্ঞতা নিন~</string>
  <string name="activity_guide_tip2">তৈরি করুন ক্লিক করুন, বিস্তারিত পূরণ করুন\nতারপর আপনি নিজে থেকে কার্যকলাপ আপলোড করতে পারবেন~</string>
  <string name="activity_guide_tip3">সাবমিট ক্লিক করুন\nতারপর আপনি সফলভাবে তৈরি করতে পারবেন</string>
  <string name="activity_guide_tip4">নতুন এবং আপগ্রেড করা পুরস্কার আপনার জন্য অপেক্ষা করছে~</string>
  <string name="activity_guide_tip5">নতুন যোগ করা হয়েছে দ্রুত গেমের প্রবেশদ্বার ~ গেম খেলতে রুমে প্রবেশ করার দরকার নেই৷</string>
  <string name="activity_guide_tip6">নীচের গেমগুলি দ্রুত শুরু করতে পারে\nগেমগুলিতে ক্লিক করুন এবং এখনই খেলতে শুরু করুন৷</string>
  <string name="activity_list_empty_end">বর্তমানে কোন ঘটনা নেই</string>
  <string name="activity_list_empty_no_create">কার্যকলাপ তৈরি করা হয়নি</string>
  <string name="activity_list_empty_no_sub">কার্যকলাপ সদস্যতা নেই</string>
  <string name="activity_list_tab_coming">চলমান</string>
  <string name="activity_list_tab_end">শেষ হয়েছে</string>
  <string name="activity_list_tab_my">আমার কার্যকলাপ</string>
  <string name="activity_my_create_tab">আমার সৃষ্টি</string>
  <string name="activity_recharge">কার্যকলাপ রিচার্জ</string>
  <string name="activity_rule">কার্যকলাপ নিয়ম</string>
  <string name="activity_rule1">1. কার্যকলাপ পৃষ্ঠাটি অফিসিয়াল এবং অনানুষ্ঠানিকভাবে বিভক্ত সাম্প্রতিক রুম কার্যকলাপ প্রদর্শন করবে</string>
  <string name="activity_rule2">2. যখন কার্যকলাপের সময় ≤3 দিন, এটি চালু/প্রগতি পৃষ্ঠায় দেখানো হবে</string>
  <string name="activity_rule3">3. আপনি আপনার নিজস্ব কার্যকলাপও তৈরি করতে পারেন, এবং কার্যকলাপের সময়কাল অনুযায়ী চার্জ পরিবর্তন করা হবে।</string>
  <string name="activity_rule4">Ligo Live এই কার্যকলাপের চূড়ান্ত ব্যাখ্যার অধিকার সংরক্ষণ করে। যদি কেউ অবৈধ উপায়ে ব্যবহার করতে দেখা যায় তবে কার্যকলাপের ডেটা এবং যোগ্যতা বাতিল করা হবে।</string>
  <string name="activity_state_3_day">কার্যক্রম শুরু হওয়ার 3 দিন আগে সক্রিয় করা হবে</string>
  <string name="activity_state_awaiting_activation">সক্রিয় করা</string>
  <string name="activity_state_enable">সক্রিয়</string>
  <string name="activity_state_end">শেষ হয়েছে</string>
  <string name="activity_state_has_sub">সদস্যতা</string>
  <string name="activity_state_ing">চলমান</string>
  <string name="activity_state_join">যোগদান করুন</string>
  <string name="activity_state_reapply">আবার আবেদন করুন</string>
  <string name="activity_state_repush">আবার জমা দিন</string>
  <string name="activity_state_sub">সদস্যতা</string>
  <string name="activity_state_under_review">ভিউ অধীনে</string>
  <string name="activity_state_unsuccessful">পাস না</string>
  <string name="activity_title">কার্যকলাপ</string>
  <string name="activty_create_success_tip">সফলভাবে দেখতে জমা দিন, আমরা যত তাড়াতাড়ি সম্ভব আপনার জন্য পরীক্ষা করব</string>
  <string name="activty_create_title">কার্যকলাপ তৈরি করুন</string>
  <string name="activty_dialog_cancel_sub">সদস্যতা বাতিল নিশ্চিত করুন</string>
  <string name="activty_join_error_not_live">হোস্ট এখনও অনলাইন নেই, পরে চেক করুন</string>
  <string name="activty_list_empty">কার্যক্রম চলমান নয়</string>
  <string name="activty_modify_title">কার্যকলাপ তৈরি করুন</string>
  <string name="activty_sub_success">সফলভাবে সদস্যতা</string>
  <string name="ad_to_personal_black_list_success">সফল, তিনি আপনাকে একটি বার্তা পাঠাতে পারবেন না</string>
  <string name="add">যোগ করুন</string>
  <string name="add_attention">নিম্নলিখিত যোগ করুন</string>
  <string name="add_beans_gold">মটরশুটি + %1$d</string>
  <string name="add_black_list">আপনাকে প্রশাসকের দ্বারা কালো তালিকাভুক্ত করা হয়েছে৷</string>
  <string name="add_music">সংগীত যোগ করুন</string>
  <string name="add_room_blacklist">সফলভাবে কালো তালিকায় যোগ করুন</string>
  <string name="add_room_member">যোগদান করুন</string>
  <string name="add_room_member_pay">রুম মেম্বার হওয়ার জন্য %1$s সোনার কয়েন দিতে হবে কিনা</string>
  <string name="add_to_black_list">কালো তালিকার তালিকায় যোগ করুন</string>
  <string name="add_to_black_list_tip">কালো তালিকায় যোগ করবেন? যোগদানের পর তিনি এই ঘরে প্রবেশ করতে পারবেন না</string>
  <string name="add_to_black_tip">আপনি কালো তালিকায় %1$s যোগ করার বিষয়ে নিশ্চিত?</string>
  <string name="add_to_personal_black_list">ব্যক্তিগত কালো তালিকায় যোগ করুন</string>
  <string name="add_to_personal_black_list_has_no_chat">আপনি কালো তালিকায় যোগ করার বিষয়ে নিশ্চিত? যোগ করার পর তিনি আপনাকে একটি বার্তা পাঠাতে পারবেন না</string>
  <string name="add_to_personal_black_list_has_no_enter_room">আপনি কি নিশ্চিত রুম ব্ল্যাকলিস্টে যোগ করবেন? তিনি যোগ করার পরে প্রবেশ করতে পারবেন না</string>
  <string name="add_to_room_black_list">রুম কালো তালিকা যোগ করুন</string>
  <string name="add_to_room_black_list_success">সফলতা, সে ঢুকতে পারবে না</string>
  <string name="added_to_treasure_chest">%1$d কয়েন যোগ করুন</string>
  <string name="admin_no_data">আপনার পরিচালনা করার কোন জায়গা নেই</string>
  <string name="admin_visible">অ্যাডমিন ব্যাজ</string>
  <string name="admin_visible_close">সফলভাবে বন্ধ হয়েছে, ব্যক্তিগত প্রোফাইলে অ্যাডমিন ব্যাজ দেখানো হবে না</string>
  <string name="admin_visible_open">সফলভাবে চালু হয়েছে, ব্যক্তিগত প্রোফাইলে অ্যাডমিন ব্যাজ দেখানো হবে</string>
  <string name="advanced_team">উন্নত দল</string>
  <string name="after_second_receive">%1$d সেকেন্ড পর এটিতে ক্লিক করুন</string>
  <string name="agency_title">এজেন্সি ডেটা</string>
  <string name="agent">এজেন্সি</string>
  <string name="agent_recharge_title">রিচার্জ এজেন্ট</string>
  <string name="agree">একমত</string>
  <string name="agreement_and_tips">এবং</string>
  <string name="agreement_start_tips">সাইন আপ করে, আপনি আমাদের সাথে সম্মত হন</string>
  <string name="airdop_open_title">[%1$s]
```

## res/values-es/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-es: 4505 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Felicitaciones por convertirse en un host de exploración\n</string>
  <string name="Team">Equipo</string>
  <string name="abc_action_bar_home_description">Ir a inicio</string>
  <string name="abc_action_bar_up_description">Desplazarse hacia arriba</string>
  <string name="abc_action_menu_overflow_description">Más opciones</string>
  <string name="abc_action_mode_done">Hecho</string>
  <string name="abc_activity_chooser_view_see_all">Ver todo</string>
  <string name="abc_activitychooserview_choose_application">Seleccionar una aplicación</string>
  <string name="abc_capital_off">DESACTIVADO</string>
  <string name="abc_capital_on">ACTIVADO</string>
  <string name="abc_menu_alt_shortcut_label">Alt +</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl +</string>
  <string name="abc_menu_delete_shortcut_label">Suprimir</string>
  <string name="abc_menu_enter_shortcut_label">Intro</string>
  <string name="abc_menu_function_shortcut_label">Función +</string>
  <string name="abc_menu_meta_shortcut_label">Meta +</string>
  <string name="abc_menu_shift_shortcut_label">Mayús +</string>
  <string name="abc_menu_space_shortcut_label">Espacio</string>
  <string name="abc_menu_sym_shortcut_label">Sym +</string>
  <string name="abc_prepend_shortcut_label">Menú +</string>
  <string name="abc_search_hint">Buscar…</string>
  <string name="abc_searchview_description_clear">Borrar consulta</string>
  <string name="abc_searchview_description_query">Consulta de búsqueda</string>
  <string name="abc_searchview_description_search">Buscar</string>
  <string name="abc_searchview_description_submit">Enviar consulta</string>
  <string name="abc_searchview_description_voice">Búsqueda por voz</string>
  <string name="abc_shareactionprovider_share_with">Compartir con</string>
  <string name="abc_shareactionprovider_share_with_application">Compartir con %s</string>
  <string name="abc_toolbar_collapse_description">Ocultar</string>
  <string name="about_company_name">Tiempo En Línea Tecnología de la Información Co., Ltd</string>
  <string name="about_slogan">Ligo Live chat de vídeo,voz muy delicada</string>
  <string name="about_slogan_separator">Ligo Live</string>
  <string name="about_version_name">Versión %s</string>
  <string name="above_text">Encima</string>
  <string name="acc_block_success">Prohibido con éxito</string>
  <string name="access_users_home_pager">Visite la página de inicio</string>
  <string name="account_ban_tip">Actualmente su cuenta ha sido bloqueada, si tiene alguna pregunta, comuníquese con el servicio al cliente.</string>
  <string name="account_number_must_than_12_byte">La longitud de la cuenta es mayor que 12 dígitos</string>
  <string name="account_text">Número de cuenta:</string>
  <string name="account_tip">Cambiar número de teléfono</string>
  <string name="accumulative_division">División acumulativa</string>
  <string name="activity_bill_create">Creado por: %s</string>
  <string name="activity_bill_get">Ingresos de actividad</string>
  <string name="activity_bill_put">gastos de actividad</string>
  <string name="activity_create_duration">%1s horas (%2s monedas de oro)</string>
  <string name="activity_create_duration2">%1s Semana (%2s monedas de oro)</string>
  <string name="activity_create_title1">Banner del evento (750 px*228 px)</string>
  <string name="activity_create_title2">Subir banner</string>
  <string name="activity_create_title3">tema de actividad</string>
  <string name="activity_create_title4">Descripción de la actividad</string>
  <string name="activity_create_title5">Tiempo de empezar</string>
  <string name="activity_create_title6">duración</string>
  <string name="activity_create_title7">área</string>
  <string name="activity_detail">Detalles del evento</string>
  <string name="activity_detail_get_top3">Los 3 mejores regalos</string>
  <string name="activity_detail_join_num">Participantes(%s)</string>
  <string name="activity_detail_send_top3">Los 3 mejores regalos</string>
  <string name="activity_detail_sub_num">Suscriptores(%s)</string>
  <string name="activity_guide_tip1">Se agregó la función de actividades de carga automática\nVen y experimentalo~</string>
  <string name="activity_guide_tip2">Haz clic en Crear, completa la información\n y sube el evento~</string>
  <string name="activity_guide_tip3">Haga clic en Enviar\nLa creación será exitosa</string>
  <string name="activity_guide_tip4">Te están esperando recompensas recientemente mejoradas ~</string>
  <string name="activity_guide_tip5">Nueva entrada rápida al juego~\nPuedes jugar sin entrar a la sala</string>
  <string name="activity_guide_tip6">Los siguientes juegos se pueden iniciar rápidamente\nHaz clic en el juego para comenzar a jugar inmediatamente</string>
  <string name="activity_list_empty_end">actualmente no hay eventos</string>
  <string name="activity_list_empty_no_create">Ninguna actividad creada</string>
  <string name="activity_list_empty_no_sub">Sin actividades de suscripción</string>
  <string name="activity_list_tab_coming">A punto de comenzar</string>
  <string name="activity_list_tab_end">encima</string>
  <string name="activity_list_tab_my">mis actividades</string>
  <string name="activity_my_create_tab">creado por mí</string>
  <string name="activity_recharge">Recarga de actividad</string>
  <string name="activity_rule">Reglas de actividad</string>
  <string name="activity_rule1">1. La página de actividades mostrará las actividades recientes de la sala, divididas en oficiales y no oficiales.</string>
  <string name="activity_rule2">2. Cuando el tiempo de la actividad sea ≤3 días, se mostrará en la página próxima/en progreso</string>
  <string name="activity_rule3">3. También puedes crear tus propias actividades, con diferentes duraciones de actividad y diferentes tarifas.</string>
  <string name="activity_rule4">4. El derecho de interpretación final de este evento pertenece al funcionario de Ligo Live. Si se descubre que se utilizan medios ilegales para operar, se borrarán todos los datos y se cancelará la clasificación del evento.</string>
  <string name="activity_state_3_day">El evento se activará 3 días antes de que comience el evento.</string>
  <string name="activity_state_awaiting_activation">Para ser activado</string>
  <string name="activity_state_enable">activado</string>
  <string name="activity_state_end">encima</string>
  <string name="activity_state_has_sub">suscrito</string>
  <string name="activity_state_ing">en curso</string>
  <string name="activity_state_join">Ingresar</string>
  <string name="activity_state_reapply">Aplicar de nuevo</string>
  <string name="activity_state_repush">Enviar de nuevo</string>
  <string name="activity_state_sub">suscripción</string>
  <string name="activity_state_under_review">bajo revisión</string>
  <string name="activity_state_unsuccessful">No pasó</string>
  <string name="activity_title">Actividad</string>
  <string name="activty_create_success_tip">El envío para revisión fue exitoso, lo procesaremos lo antes posible</string>
  <string name="activty_create_title">Crear evento</string>
  <string name="activty_dialog_cancel_sub">Confirmar para cancelar la suscripción</string>
  <string name="activty_join_error_not_live">El presentador aún no ha comenzado a transmitir, vuelva más tarde.</string>
  <string name="activty_list_empty">No hay eventos próximos</string>
  <string name="activty_modify_title">Crear evento</string>
  <string name="activty_sub_success">Suscripción exitosa</string>
  <string name="ad_to_personal_black_list_success">Éxito, él puede 't enviarle un mensaje</string>
  <string name="add">Agregar</string>
  <string name="add_attention">Añádase lo siguiente</string>
  <string name="add_beans_gold">Frijoles+%d</string>
  <string name="add_black_list">El administrador le ha puesto en la lista negra</string>
  <string name="add_music">Añadir música</string>
  <string name="add_room_blacklist">Agregar a la lista negra correctamente</string>
  <string name="add_room_member">Juntar</string>
  <string name="add_room_member_pay">Si pagar %s monedas de oro para convertirse en un miembro de la habitación</string>
  <string name="add_to_black_list">Añadir a la lista negra</string>
  <string name="add_to_black_list_tip">¿Añadir a la lista negra? No podrá entrar en esta sala después de unirse</string>
  <string name="add_to_black_tip">¿Está seguro de agregar %s a la lista negra?</string>
  <string name="add_to_personal_black_list">Añadir a la lista negra personal</string>
  <string name="add_to_personal_black_list_has_no_chat">¿Está seguro de añadir a la lista negra? Él no puede enviarle un mensaje después de agregar</string>
  <string name="add_to_personal_black_list_has_no_enter_room">¿Está seguro de agregar a la lista negra de la habitación? No puede entrar después de agregar</string>
  <string name="add_to_room_black_list">Agregar a la lista negra de la sala</string>
  <string name="add_to_room_black_list_success">Éxito, no podrá entrar</string>
  <string name="added_to_treasure_chest">agregar %d monedas en</string>
  <string name="admin_no_data">No tienes espacio para gestionar</string>
  <string name="admin_visible">Estado de administrador</string>
  <string name="admin_visible_close">Si se ha desactivado correctamente, tu perfil no mostrará el símbolo de administrador.</string>
  <string name="admin_visible_open">Si se ha activado correctamente, tu perfil mostrará el símbolo de administrador.</string>
  <string name="advanced_team">Equipo avanzado</string>
  <string name="after_second_receive">Después de %d segundos para hacer clic en él</string>
  <string name="agency_title">Datos de la agencia</string>
  <string name="agent">Agente</string>
  <string name="agent_recharge_title">Agente de recarga</string>
  <string name="agree">Convenir</string>
  <string n
```

## res/values-fa/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-fa: 4400 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">تبریک می‌گوییم که میزبان کاوشگر هستید\n</string>
  <string name="Team">تیم</string>
  <string name="abc_action_bar_home_description">پیمایش به صفحه اصلی</string>
  <string name="abc_action_bar_up_description">رفتن به بالا</string>
  <string name="abc_action_menu_overflow_description">گزینه‌های بیشتر</string>
  <string name="abc_action_mode_done">تمام</string>
  <string name="abc_activity_chooser_view_see_all">دیدن همه</string>
  <string name="abc_activitychooserview_choose_application">انتخاب برنامه</string>
  <string name="abc_capital_off">خاموش</string>
  <string name="abc_capital_on">روشن</string>
  <string name="abc_menu_alt_shortcut_label">‎Alt+‎</string>
  <string name="abc_menu_ctrl_shortcut_label">‎Ctrl+‎</string>
  <string name="abc_menu_delete_shortcut_label">حذف</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">‎Function+‎</string>
  <string name="abc_menu_meta_shortcut_label">‎Meta+‎</string>
  <string name="abc_menu_shift_shortcut_label">‎Shift+‎</string>
  <string name="abc_menu_space_shortcut_label">فاصله</string>
  <string name="abc_menu_sym_shortcut_label">‎Sym+‎</string>
  <string name="abc_prepend_shortcut_label">منو+</string>
  <string name="abc_search_hint">جستجو…‏</string>
  <string name="abc_searchview_description_clear">پاک کردن پُرسمان</string>
  <string name="abc_searchview_description_query">درخواست جستجو</string>
  <string name="abc_searchview_description_search">جستجو</string>
  <string name="abc_searchview_description_submit">ارسال پُرسمان</string>
  <string name="abc_searchview_description_voice">جستجوی گفتاری</string>
  <string name="abc_shareactionprovider_share_with">هم‌رسانی با</string>
  <string name="abc_shareactionprovider_share_with_application">هم‌رسانی با %s</string>
  <string name="abc_toolbar_collapse_description">کوچک کردن</string>
  <string name="about_company_name">شرکت فناوری اطلاعات تایم آنلاین، با مسئولیت محدود</string>
  <string name="about_slogan">چت صوتی Ligo Live، صدای بسیار ظریف</string>
  <string name="about_slogan_separator">لیگو لایو</string>
  <string name="about_version_name">نسخه %s</string>
  <string name="above_text">در بالا</string>
  <string name="acc_block_success">با موفقیت ممنوع شد</string>
  <string name="access_users_home_pager">از صفحه اصلی بازدید کنید</string>
  <string name="account_ban_tip">در حال حاضر حساب شما مسدود شده است، اگر سوالی دارید، لطفا با خدمات مشتری تماس بگیرید.</string>
  <string name="account_number_must_than_12_byte">طول حساب بیشتر از 12 رقم است</string>
  <string name="account_text">شماره حساب:</string>
  <string name="account_tip">تغییر شماره موبایل</string>
  <string name="accumulative_division">بخش انباشته</string>
  <string name="activity_bill_create">سازندگان</string>
  <string name="activity_bill_get">درآمد فعالیت</string>
  <string name="activity_bill_put">هزینه فعالیت</string>
  <string name="activity_create_duration">%1s ساعت (%2s سکه)</string>
  <string name="activity_create_duration2">%1s هفته (%2s سکه)</string>
  <string name="activity_create_title1">بنر فعالیت (750px*228px)</string>
  <string name="activity_create_title2">آپلود بنر</string>
  <string name="activity_create_title3">عنوان</string>
  <string name="activity_create_title4">شرح</string>
  <string name="activity_create_title5">زمان شروع</string>
  <string name="activity_create_title6">مدت زمان</string>
  <string name="activity_create_title7">منطقه زمانی</string>
  <string name="activity_detail">جزئیات رویداد</string>
  <string name="activity_detail_get_top3">ReceiverTop3</string>
  <string name="activity_detail_join_num">شركت كنندگان)</string>
  <string name="activity_detail_send_top3">SenderTop3</string>
  <string name="activity_detail_sub_num">مشترک (%s)</string>
  <string name="activity_guide_tip1">عملکرد جدید خود بارگذاری فعالیت\nبیایید و آن را تجربه کنید~</string>
  <string name="activity_guide_tip2">روی ایجاد کلیک کنید، جزئیات را پر کنید\nسپس می‌توانید فعالیت را خودتان آپلود کنید~</string>
  <string name="activity_guide_tip3">روی ارسال کلیک کنید\nسپس می توانید با موفقیت ایجاد کنید</string>
  <string name="activity_guide_tip4">جوایز جدید و ارتقا یافته در انتظار شما هستند~</string>
  <string name="activity_guide_tip5">ورودی جدید بازی سریع اضافه شده~\nنیازی نیست برای انجام بازی وارد اتاق شوید</string>
  <string name="activity_guide_tip6">بازی‌های زیر می‌توانند به سرعت شروع شوند\nبازی‌ها را کلیک کنید و اکنون شروع به بازی کنید</string>
  <string name="activity_list_empty_end">در حال حاضر هیچ رویدادی وجود ندارد</string>
  <string name="activity_list_empty_no_create">فعالیت ایجاد نشد</string>
  <string name="activity_list_empty_no_sub">فعالیت مشترک نیست</string>
  <string name="activity_list_tab_coming">در دست اقدام</string>
  <string name="activity_list_tab_end">به پایان رسید</string>
  <string name="activity_list_tab_my">فعالیت من</string>
  <string name="activity_my_create_tab">ایجاد من</string>
  <string name="activity_recharge">شارژ مجدد فعالیت</string>
  <string name="activity_rule">قوانین فعالیت</string>
  <string name="activity_rule1">1.صفحه فعالیت فعالیت های اخیر اتاق را به دو دسته رسمی و غیر رسمی تقسیم می کند</string>
  <string name="activity_rule2">2. زمانی که زمان فعالیت ≤3 روز باشد، در صفحه onging/in progress نشان داده می شود</string>
  <string name="activity_rule3">3. شما همچنین می توانید فعالیت خود را ایجاد کنید و هزینه مطابق با مدت زمان فعالیت تغییر می کند.</string>
  <string name="activity_rule4">Ligo Live حق تفسیر نهایی این فعالیت را برای خود محفوظ می دارد. اگر مشخص شود که شخصی از وسایل غیرقانونی استفاده می کند، داده های فعالیت و صلاحیت ها لغو خواهند شد.</string>
  <string name="activity_state_3_day">فعالیت 3 روز قبل از شروع فعال می شود</string>
  <string name="activity_state_awaiting_activation">فعال شود</string>
  <string name="activity_state_enable">فعال شد</string>
  <string name="activity_state_end">به پایان رسید</string>
  <string name="activity_state_has_sub">مشترک شد</string>
  <string name="activity_state_ing">در دست اقدام</string>
  <string name="activity_state_join">پیوستن</string>
  <string name="activity_state_reapply">دوباره درخواست کنید</string>
  <string name="activity_state_repush">دوباره ارسال کنید</string>
  <string name="activity_state_sub">اشتراک در</string>
  <string name="activity_state_under_review">تحت نظر</string>
  <string name="activity_state_unsuccessful">عبور نمی کند</string>
  <string name="activity_title">فعالیت</string>
  <string name="activty_create_success_tip">برای مشاهده با موفقیت ارسال کنید، ما در اسرع وقت شما را بررسی خواهیم کرد</string>
  <string name="activty_create_title">فعالیت ایجاد کنید</string>
  <string name="activty_dialog_cancel_sub">برای لغو اشتراک تأیید کنید</string>
  <string name="activty_join_error_not_live">میزبان هنوز آنلاین نیست، لطفاً بعداً بررسی کنید</string>
  <string name="activty_list_empty">فعالیت ادامه ندارد</string>
  <string name="activty_modify_title">فعالیت ایجاد کنید</string>
  <string name="activty_sub_success">با موفقیت مشترک شوید</string>
  <string name="ad_to_personal_black_list_success">موفق باشید، او نمی تواند برای شما پیامی بفرستد</string>
  <string name="add">اضافه کردن</string>
  <string name="add_attention">موارد زیر را اضافه کنید</string>
  <string name="add_beans_gold">لوبیا + %d</string>
  <string name="add_black_list">شما توسط مدیر در لیست سیاه قرار گرفته اید</string>
  <string name="add_music">اضافه کردن موسیقی</string>
  <string name="add_room_blacklist">با موفقیت به لیست سیاه اضافه شد</string>
  <string name="add_room_member">پیوستن</string>
  <string name="add_room_member_pay">آیا برای عضویت در اتاق %s سکه طلا بپردازید یا خیر</string>
  <string name="add_to_black_list">به لیست سیاه اضافه کنید</string>
  <string name="add_to_black_list_tip">افزودن به لیست سیاه؟ او پس از عضویت نمی تواند وارد این اتاق شود</string>
  <string name="add_to_black_tip">آیا مطمئن هستید که %s را به لیست سیاه اضافه می کنید؟</string>
  <string name="add_to_personal_black_list">به لیست سیاه شخصی اضافه کنید</string>
  <string name="add_to_personal_black_list_has_no_chat">آیا مطمئن هستید که به لیست سیاه اضافه می کنید؟ او نمی تواند پس از افزودن پیامی برای شما ارسال کند</string>
  <string name="add_to_personal_black_list_has_no_enter_room">آیا مطمئن هستید که به لیست سیاه اتاق اضافه می کنید؟ او نمی تواند پس از افزودن وارد شود</string>
  <string name="add_to_room_black_list">به لیست سیاه اتاق اضافه کنید</string>
  <string name="add_to_room_black_list_success">موفقیت، او نمی تواند وارد شود</string>
  <string name="added_to_treasure_chest">%d سکه اضافه کنید</string>
  <string name="admin_no_data">شما جایی برای مدیریت ندارید</string>
  <string name="admin_visible">نماد وضعیت مدیر</string>
  <string name="admin_visible_close">بسته شدن موفقیت‌آمیز باشد، نماد هویت مدیر در صفحه اصلی شخصی نمایش داده نمی‌شود.</string>
  <string name="admin_visible_open">فعال‌سازی موفقیت‌آمیز باشد، صفحه اصلی شخصی نماد هویت مدیر را نمایش می‌دهد.</string>
  <string name="advanced_team">تیم پیشرفته</string>
  <string name="after_second_receive">بعد از %d ثانیه روی آن کلیک کنید</string>
  <string name="agency_title">داده های آژانس</string>
  <string name="agent">آژانس</string>
  <string name="agent_recharge_title">نمایندگی شارژ</string>
  <string name="agree">موافق</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">با ثبت نام، با ما موافقت می کنید</string>
  <string name="airdop_open_title">[%1$s] یک [%2$s] ارسال کرد</string>
  <string name="airdrop">ایردراپ</string>
  <string name="airdrop_ban_tip">خانواده فعلی در دوره [ممنوعیت/هشدار] است و نمی‌تواند از این عملکرد استفاده کند.</string>
  <string name="airdrop_content">محتوای ایردراپ</string>
  <string name="airdrop_content_refresh">تغییر یک دسته</string>
  <string name="airdrop_fly1">خیلی دیر شده</string>
  <string name="airdrop_fly2">ایردراپ پرواز کرد</st
```

## res/values-fr/strings.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values-fr: 4543 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Félicitations pour être devenu un hôte explorr  n</string>
  <string name="Team">Équipe</string>
  <string name="abc_action_bar_home_description">Revenir à l'accueil</string>
  <string name="abc_action_bar_up_description">Revenir en haut de la page</string>
  <string name="abc_action_menu_overflow_description">Autres options</string>
  <string name="abc_action_mode_done">OK</string>
  <string name="abc_activity_chooser_view_see_all">Tout afficher</string>
  <string name="abc_activitychooserview_choose_application">Sélectionner une application</string>
  <string name="abc_capital_off">NON</string>
  <string name="abc_capital_on">OUI</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">supprimer</string>
  <string name="abc_menu_enter_shortcut_label">entrée</string>
  <string name="abc_menu_function_shortcut_label">Fonction+</string>
  <string name="abc_menu_meta_shortcut_label">Méta+</string>
  <string name="abc_menu_shift_shortcut_label">Maj+</string>
  <string name="abc_menu_space_shortcut_label">espace</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Rechercher…</string>
  <string name="abc_searchview_description_clear">Effacer la requête</string>
  <string name="abc_searchview_description_query">Requête de recherche</string>
  <string name="abc_searchview_description_search">Rechercher</string>
  <string name="abc_searchview_description_submit">Envoyer la requête</string>
  <string name="abc_searchview_description_voice">Recherche vocale</string>
  <string name="abc_shareactionprovider_share_with">Partager avec</string>
  <string name="abc_shareactionprovider_share_with_application">Partager avec %s</string>
  <string name="abc_toolbar_collapse_description">Réduire</string>
  <string name="about_company_name">Temps en ligne Information Technology Co.,Ltd</string>
  <string name="about_slogan">Chat vocal Ligo Live, voix très délicate</string>
  <string name="about_slogan_separator">Ligo Live</string>
  <string name="about_version_name">Version %1$s</string>
  <string name="above_text">Ci-dessus</string>
  <string name="acc_block_success">Banni avec succès</string>
  <string name="access_users_home_pager">Visitez la page d'accueil</string>
  <string name="account_ban_tip">Actuellement, votre compte a été banni, si vous avez des questions, veuillez contacter le service clientèle.</string>
  <string name="account_number_must_than_12_byte">La longueur du compte est supérieure à 12 chiffres</string>
  <string name="account_text">Numéro de compte:</string>
  <string name="account_tip">Changer le numéro de mobile</string>
  <string name="accumulative_division">Division cumulative</string>
  <string name="activity_bill_create">Créateur: %1$s</string>
  <string name="activity_bill_get">Revenus d'activité</string>
  <string name="activity_bill_put">Coût de l'activité</string>
  <string name="activity_create_area">GTM%1$s</string>
  <string name="activity_create_area1">GTM 3</string>
  <string name="activity_create_area2">GTM 7</string>
  <string name="activity_create_area3">GTM 5</string>
  <string name="activity_create_area4">GTM-3</string>
  <string name="activity_create_duration">%1$s Heures (%2$s Pièces)</string>
  <string name="activity_create_duration2">%1$s Semaine (%2$s Pièces)</string>
  <string name="activity_create_title1">Bannière d'activité (750px * 228px)</string>
  <string name="activity_create_title2">Télécharger la bannière</string>
  <string name="activity_create_title3">Titre</string>
  <string name="activity_create_title4">Description</string>
  <string name="activity_create_title5">Commencer le temps</string>
  <string name="activity_create_title6">Durée</string>
  <string name="activity_create_title7">Fuseau horaire</string>
  <string name="activity_detail">Détails de l'événement</string>
  <string name="activity_detail_get_top3">Récepteur Top3</string>
  <string name="activity_detail_join_num">Participant(%1$s)</string>
  <string name="activity_detail_send_top3">SenderTop3</string>
  <string name="activity_detail_sub_num">Abonné (%1$s)</string>
  <string name="activity_guide_tip1">Nouvelle fonction d'activité d'auto-téléchargement  ncome et l'expérimenter ~</string>
  <string name="activity_guide_tip2">Cliquez sur créer, remplissez les détails  nalors vous pouvez télécharger l'activité par vous-même ~</string>
  <string name="activity_guide_tip3">Cliquez sur soumettre  nalors vous pouvez créer avec succès</string>
  <string name="activity_guide_tip4">Des récompenses nouvelles et améliorées vous attendent ~</string>
  <string name="activity_guide_tip5">Nouveau jeu rapide ajouté entrace ~  npas besoin d'entrer dans une pièce pour jouer à des jeux</string>
  <string name="activity_guide_tip6">Ci-dessous les jeux peuvent rapidement commencer  nclick les jeux et commencer à jouer maintenant</string>
  <string name="activity_list_empty_end">Il n'y a actuellement aucun événement</string>
  <string name="activity_list_empty_no_create">Activité non créée</string>
  <string name="activity_list_empty_no_sub">Activité non souscrite</string>
  <string name="activity_list_tab_coming">En cours</string>
  <string name="activity_list_tab_end">Fin</string>
  <string name="activity_list_tab_my">Mon activité</string>
  <string name="activity_my_create_tab">Mon Créer</string>
  <string name="activity_recharge">Activité Recharge</string>
  <string name="activity_rule">Règles d'activité</string>
  <string name="activity_rule1">1. La page d'activité affichera les activités récentes de la salle, divisées en activités officielles et non officielles</string>
  <string name="activity_rule2">2. lorsque le temps d'activité ≤ 3 jours, il sera affiché dans le onging/page en cours</string>
  <string name="activity_rule3">3. vous pouvez également créer votre propre activité, et la charge sera modifiée en conséquence à la durée de l'activité.</string>
  <string name="activity_rule4">Ligo Live se réserve le droit d'interprétation finale de cette activité. Les données d'activité et les qualifications seront annulées si quelqu'un est trouvé à ues moyens illégaux.</string>
  <string name="activity_state_3_day">L'activité sera activée 3 jours avant son début</string>
  <string name="activity_state_awaiting_activation">Pour être activé</string>
  <string name="activity_state_enable">Activé</string>
  <string name="activity_state_end">Fin</string>
  <string name="activity_state_has_sub">Souscrit</string>
  <string name="activity_state_ing">En cours</string>
  <string name="activity_state_join">Rejoindre</string>
  <string name="activity_state_reapply">Appliquer à nouveau</string>
  <string name="activity_state_repush">Soumettre à nouveau</string>
  <string name="activity_state_sub">S'abonner</string>
  <string name="activity_state_under_review">Sous la vue</string>
  <string name="activity_state_unsuccessful">Ne passe pas</string>
  <string name="activity_title">Activité</string>
  <string name="activty_create_success_tip">Soumettre à voir avec succès, nous allons vérifier pour vous dès que possible</string>
  <string name="activty_create_title">Créer une activité</string>
  <string name="activty_dialog_cancel_sub">Confirmer l'annulation de l'abonnement</string>
  <string name="activty_join_error_not_live">L'hôte n'est toujours pas en ligne, veuillez vérifier plus tard</string>
  <string name="activty_list_empty">Activité non continue</string>
  <string name="activty_modify_title">Créer une activité</string>
  <string name="activty_sub_success">Abonnez-vous avec succès</string>
  <string name="ad_to_personal_black_list_success">Succès, il ne peut pas vous envoyer un message</string>
  <string name="add">Ajouter</string>
  <string name="add_attention">Ajouter suivant</string>
  <string name="add_beans_gold">Haricots %1$d</string>
  <string name="add_black_list">Vous avez été blacklisté par l'administrateur</string>
  <string name="add_music">Ajouter de la musique</string>
  <string name="add_room_blacklist">Ajouter à la liste noire avec succès</string>
  <string name="add_room_member">Rejoindre</string>
  <string name="add_room_member_pay">S'il faut payer des pièces d'or %1$s pour devenir membre de la salle</string>
  <string name="add_to_black_list">Ajouter à la liste noire</string>
  <string name="add_to_black_list_tip">Ajouter à la liste noire? Il ne pourra pas entrer dans cette pièce après avoir rejoint</string>
  <string name="add_to_black_tip">Êtes-vous sûr d'ajouter %1$s dans la liste noire?</string>
  <string name="add_to_personal_black_list">Ajouter à la liste noire personnelle</string>
  <string name="add_to_personal_black_list_has_no_chat">Êtes-vous sûr de l'ajouter à la liste noire? Il ne peut pas vous envoyer un message après l'ajout</string>
  <string name="add_to_personal_black_list_has_no_enter_room">Êtes-vous sûr d'ajouter à la liste noire de la chambre? Il ne peut pas entrer après avoir ajouté</string>
  <string name="add_to_room_black_list">Ajouter à la liste noire des chambres</string>
  <string name="add_to_room_black_list_success">Succès, il ne pourra pas entrer</string>
  <string name="added_to_treasure_chest">Ajouter des pièces %1$d dans</string>
  <string name="admin_no_data">Vous n'avez pas de place pour gérer</string>
  <string name="admin_visible">Insigne d’administrateur</string>
  <string name="admin_visible_close">Désactivé : l’insigne ne sera pas affiché sur la page personnelle</string>
  <string name="admin_visible_open">Activé : l’insigne sera affiché sur la page personnelle</string>
  <string name="advanced_team">Équipe avancée</string>
  <string name="after_second_receive">Après %
```

## res/values-h320dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="material_clock_face_margin_bottom">8dp</dimen>
</resources>

```

## res/values-h360dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="mtrl_calendar_bottom_padding">4dp</dimen>
  <dimen name="mtrl_calendar_day_corner">18dp</dimen>
  <dimen name="mtrl_calendar_day_height">40dp</dimen>
  <dimen name="mtrl_calendar_day_horizontal_padding">2dp</dimen>
  <dimen name="mtrl_calendar_day_vertical_padding">2dp</dimen>
  <dimen name="mtrl_calendar_day_width">40dp</dimen>
  <dimen name="mtrl_calendar_days_of_week_height">20dp</dimen>
  <dimen name="mtrl_calendar_landscape_header_width">128dp</dimen>
  <dimen name="mtrl_calendar_month_horizontal_padding">4dp</dimen>
</resources>

```

## res/values-h480dp/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="mtrl_alert_dialog_background_inset_bottom">80dp</dimen>
  <dimen name="mtrl_alert_dialog_background_inset_end">24dp</dimen>
  <dimen name="mtrl_alert_dialog_background_inset_start">24dp</dimen>
  <dimen name="mtrl_alert_dialog_background_inset_top">80dp</dimen>
</resources>

```

## res/values-h480dp-land/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="mtrl_calendar_bottom_padding">0dp</dimen>
  <dimen name="mtrl_calendar_day_corner">22dp</dimen>
  <dimen name="mtrl_calendar_day_height">48dp</dimen>
  <dimen name="mtrl_calendar_day_width">48dp</dimen>
  <dimen name="mtrl_calendar_landscape_header_width">168dp</dimen>
  <dimen name="mtrl_calendar_month_horizontal_padding">0dp</dimen>
</resources>

```

## res/values-h550dp-port/dimens.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
  <dimen name="material_clock_face_margin_bottom">24dp</dimen>
</resources>

```

## res/values/strings.xml (preview)
```xml
<?xml version="1.0" encoding="utf-8"?>
<!-- Extracted from resources.arsc (values: 5204 strings, 20320 R.* symbols mapped) -->
<resources>
  <string name="Congratulations_becoming_an_anchor">Congratulations on becoming an explor host\n</string>
  <string name="Team">Team</string>
  <string name="abc_action_bar_home_description">Navigate home</string>
  <string name="abc_action_bar_up_description">Navigate up</string>
  <string name="abc_action_menu_overflow_description">More options</string>
  <string name="abc_action_mode_done">Done</string>
  <string name="abc_activity_chooser_view_see_all">See all</string>
  <string name="abc_activitychooserview_choose_application">Choose an app</string>
  <string name="abc_capital_off">OFF</string>
  <string name="abc_capital_on">ON</string>
  <string name="abc_menu_alt_shortcut_label">Alt+</string>
  <string name="abc_menu_ctrl_shortcut_label">Ctrl+</string>
  <string name="abc_menu_delete_shortcut_label">delete</string>
  <string name="abc_menu_enter_shortcut_label">enter</string>
  <string name="abc_menu_function_shortcut_label">Function+</string>
  <string name="abc_menu_meta_shortcut_label">Meta+</string>
  <string name="abc_menu_shift_shortcut_label">Shift+</string>
  <string name="abc_menu_space_shortcut_label">space</string>
  <string name="abc_menu_sym_shortcut_label">Sym+</string>
  <string name="abc_prepend_shortcut_label">Menu+</string>
  <string name="abc_search_hint">Search…</string>
  <string name="abc_searchview_description_clear">Clear query</string>
  <string name="abc_searchview_description_query">Search query</string>
  <string name="abc_searchview_description_search">Search</string>
  <string name="abc_searchview_description_submit">Submit query</string>
  <string name="abc_searchview_description_voice">Voice search</string>
  <string name="abc_shareactionprovider_share_with">Share with</string>
  <string name="abc_shareactionprovider_share_with_application">Share with %s</string>
  <string name="abc_toolbar_collapse_description">Collapse</string>
  <string name="about_company_name">Time Online Information Technology Co.,Ltd</string>
  <string name="about_slogan">Ligo Live voice chat，very delicate voice</string>
  <string name="about_slogan_separator">Ligo Live</string>
  <string name="about_version_name">Version %s</string>
  <string name="above_text">Above</string>
  <string name="acc_block_success">Successfully banned</string>
  <string name="access_users_home_pager">Visit homepage</string>
  <string name="account_ban_tip">Currently your account has been banned, if you have any questions, please contact customer service.</string>
  <string name="account_number_must_than_12_byte">Account length is greater than 12 digits</string>
  <string name="account_text">account number:</string>
  <string name="account_tip">Change mobile number</string>
  <string name="accumulative_division">Accumulative Division</string>
  <string name="activity_bill_create">Creator:%s</string>
  <string name="activity_bill_get">Activity income</string>
  <string name="activity_bill_put">Activity cost</string>
  <string name="activity_create_area">GTM%s</string>
  <string name="activity_create_area1">GTM+3</string>
  <string name="activity_create_area2">GTM+7</string>
  <string name="activity_create_area3">GTM+5</string>
  <string name="activity_create_area4">GTM-3</string>
  <string name="activity_create_duration">%1s Hours（%2s Coins）</string>
  <string name="activity_create_duration2">%1s Week（%2s Coins）</string>
  <string name="activity_create_title1">Activity banner （750px*228px）</string>
  <string name="activity_create_title2">Upload banner</string>
  <string name="activity_create_title3">Title</string>
  <string name="activity_create_title4">Description</string>
  <string name="activity_create_title5">Begin time</string>
  <string name="activity_create_title6">Duration</string>
  <string name="activity_create_title7">Time zone</string>
  <string name="activity_detail">Event Details</string>
  <string name="activity_detail_get_top3">ReceiverTop3</string>
  <string name="activity_detail_join_num">Participant(%s)</string>
  <string name="activity_detail_send_top3">SenderTop3</string>
  <string name="activity_detail_sub_num">Subscriber(%s)</string>
  <string name="activity_guide_tip1">New self-uploading activity function\ncome and experience it~</string>
  <string name="activity_guide_tip2">click create, fill in details\nthen you can upload activity by yourself~</string>
  <string name="activity_guide_tip3">Click submit\nthen you can create successfully</string>
  <string name="activity_guide_tip4">New and upgraded rewards are waiting for you~</string>
  <string name="activity_guide_tip5">New added quick game entrace~\nno need to enter a room to play games</string>
  <string name="activity_guide_tip6">Below games can quickly start\nclick the games and start to play now</string>
  <string name="activity_list_empty_end">There are currently no events</string>
  <string name="activity_list_empty_no_create">Activity not created</string>
  <string name="activity_list_empty_no_sub">Activity not subscribed</string>
  <string name="activity_list_tab_coming">Ongoing</string>
  <string name="activity_list_tab_end">Ended</string>
  <string name="activity_list_tab_my">My activity</string>
  <string name="activity_my_create_tab">My Create</string>
  <string name="activity_recharge">Activity Recharge</string>
  <string name="activity_rule">Activity Rules</string>
  <string name="activity_rule1">1.The activity page will display recent room activities, divided into official and unofficial</string>
  <string name="activity_rule2">2. When the activity time ≤3 days, it will be shown in the onging/in progress page</string>
  <string name="activity_rule3">3. You can also create your own activity, and the charge will be changed accordingly to the activity duration.</string>
  <string name="activity_rule4">Ligo Live reserves the right of final interpretation of this activity. Activity data and qualifications will be canceled if someone is found to ues illegal means.</string>
  <string name="activity_state_3_day">Activity will be activated 3 days before its start</string>
  <string name="activity_state_awaiting_activation">To be activated</string>
  <string name="activity_state_enable">Activated</string>
  <string name="activity_state_end">Ended</string>
  <string name="activity_state_has_sub">Subscribed</string>
  <string name="activity_state_ing">Ongoing</string>
  <string name="activity_state_join">Join</string>
  <string name="activity_state_reapply">Apply again</string>
  <string name="activity_state_repush">Submit again</string>
  <string name="activity_state_sub">Subscribe</string>
  <string name="activity_state_under_review">Under view</string>
  <string name="activity_state_unsuccessful">Not pass</string>
  <string name="activity_title">Activity</string>
  <string name="activty_create_success_tip">Submit to view successfully, we will check for you as soon as possible</string>
  <string name="activty_create_title">Create activity</string>
  <string name="activty_dialog_cancel_sub">Confirm to cancel subscription</string>
  <string name="activty_join_error_not_live">The host is still not online, please check later</string>
  <string name="activty_list_empty">Activity not ongoing</string>
  <string name="activty_modify_title">Create activity</string>
  <string name="activty_sub_success">Subscribe successfully</string>
  <string name="ad_to_personal_black_list_success">Success, he can't send you a message</string>
  <string name="add">Add</string>
  <string name="add_attention">Add following</string>
  <string name="add_beans_gold">Beans+%d</string>
  <string name="add_black_list">You have been blacklisted by the administrator</string>
  <string name="add_music">Add Music</string>
  <string name="add_room_blacklist">Add to blacklist successfully</string>
  <string name="add_room_member">Join</string>
  <string name="add_room_member_pay">Whether to pay %s gold coins to become a room member</string>
  <string name="add_to_black_list">Add to blacklist list</string>
  <string name="add_to_black_list_tip">Add to blacklist? He will not be able to enter this room after joining</string>
  <string name="add_to_black_tip">Are you sure to add %s into blacklist?</string>
  <string name="add_to_personal_black_list">Add to personal blacklist</string>
  <string name="add_to_personal_black_list_has_no_chat">Are you sure to add to the blacklist? He can't send you a message after adding</string>
  <string name="add_to_personal_black_list_has_no_enter_room">Are you sure add to room blacklist?He can not enter after adding</string>
  <string name="add_to_room_black_list">Add to the room blacklist</string>
  <string name="add_to_room_black_list_success">Success, he will not be able to enter</string>
  <string name="added_to_treasure_chest">add %d coins into</string>
  <string name="admin_no_data">You have no room to manage</string>
  <string name="admin_visible">Administrator Status</string>
  <string name="admin_visible_close">Successfully disabled, the administrator status symbol will not be displayed on your profile.</string>
  <string name="admin_visible_open">Successfully enabled, the administrator status symbol will be displayed on your profile.</string>
  <string name="advanced_team">Advanced team</string>
  <string name="after_second_receive">After %d seconds to click on it</string>
  <string name="agency_title">Agency data</string>
  <string name="agent">Agency</string>
  <string name="agent_recharge_title">Recharge Agent</string>
  <string name="agree">Agree</string>
  <string name="agreement_and_tips">&amp;</string>
  <string name="agreement_start_tips">By signing up, you agree to our</string>
  <string name="ai_face_processor_v140">ai_face_processor_android_v140</string>
  <string name="airdop_open_title">[%1$s] sent a [%2$s]</string>
  <string name="airdrop">Airdrop</string>
  <string name="airdrop_ban_tip">The family is currently in the [ban/warning] period, cannot use this function</string>
  <string name="airdrop_content">Airdrop Content</string>
  <string name="airdrop_content_refresh">Change Batch</string>
  <string name="airdrop_fly1">Too late</string>
  <string name="airdrop_fly2">Airdrop gone</string>
  <string name="airdrop_get_no_people">No one claimed</string>
  <string name="airdrop_get_title">claim status</string>
  <string name="airdrop_go_list">Check other people's claim status &gt;&gt;</string>
  <string name="airdrop_help">Airdrop Rules</string>
  <string name="airdrop_help1">1. Airdrop content auto-set by system</string>
  <string name="airdrop_help2">2. After an airdrop is sent, a notification will appear in the group chat.</string>
  <string name="airdrop_help3">3. If an airdrop is not claimed within 60 minutes, the remaining coins will be automatically returned to the sender's wallet.</string>
  <string name="airdrop_help4">4. If there are multiple airdrops in a group, the airdrops will be displayed in a carousel.</string>
  <string name="airdrop_help5">5. Airdrops received by ordinary users will be converted into coins; airdrops received by hosts will be converted into diamonds.</string>
  <string name="airdrop_join_filter">Participation Requirements</string>
  <string name="airdrop_send">Send Airdrops</string>
  <string name="airdrop_send_success">Sent successfully</string>
  <string name="airdrop_type">Airdrop Types</string>
  <string name="airdrop_type1">Happy Airdrop</string>
  <string name="airdrop_type2">Deluxe Airdrop</string>
  <string name="airdrop_type3">Super Airdrop</string>
  <string name="ait_me">Me </string>
  <string name="album">Album</string>
  <string name="album_empty">This guy is lazy and hasn't uploaded photos yet!</string>
  <string name="all_broadcast">Broadcast</string>
  <string name="all_country">ALL</string>
  <string name="all_friends">All friends</string>
  <string name="all_in_the_room">All In The Room</string>
  <string name="all_micro">All mic</string>
  <string name="all_micro_select">All</string>
  <string name="all_room">All Room User</string>
  <string name="all_user">All</string>
  <string name="already_live_current_room">You have started broadcasting this type of live room.</string>
  <string name="already_live_should_close_check_result">You currently have a audio room is broadcasting. Are you sure you want to close the audio room and start the video room?</string>
  <string name="already_live_should_close_check_result2">The PK you initiated in the room is still in progress. Are you sure to close the PK and start a new live broadcast?</string>
  <string name="already_live_should_close_check_result3">Ludo game is opened, confirm to close the voice room and ludo game, and then open the video room?</string>
  <string name="already_on_blacklist">This user has turned on friend verification and only friends can send message.</string>
  <string name="already_owned">Received</string>
  <string name="already_received">Already received</string>
  <string name="already_registered_bind_phone">Already registered with Facebook, now bind phone number</string>
  <string name="am">AM </string>
  <string name="anchor_not_started">The host you like hasn’t been broadcast live yet,\n go see other host first</string>
  <string name="anchor_record">Live Record</string>
  <string name="anchor_reject_connect_line">Host does not accept guest living</string>
  <string name="anchor_switch_background_tips">Host will come back soon</string>
  <string name="and_give_it_to">and give it to</string>
  <string name="android.credentials.TYPE_PASSWORD_CREDENTIAL">Password</string>
  <string name="androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL">Passkey</string>
  <string name="androidx_compose_foundation_autofill">Autofill</string>
  <string name="androidx_compose_ui_autofill">Autofill</string>
  <string name="androidx_startup">androidx.startup</string>
  <string name="app_error_will_exit">Sorry, the program is error and will close.</string>
  <string name="app_facebook">Facebook</string>
  <string name="app_line">Line</string>
  <string name="app_name">Ligo Live</string>
  <string name="app_update_btn">update</string>
  <string name="app_update_remind">Detected if the latest version is updated</string>
  <string name="app_user_agreement">Sign in to agree 《Ligo Live Agreement》</string>
  <string name="app_whatsapp">WhatsApp</string>
  <string name="appbar_scrolling_view_behavior">com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior</string>
  <string name="apply_ban_input_success">Submission successful, we will review your request as soon as possible.</string>
  <string name="apply_connecting_audio">Applying</string>
  <string name="apply_connecting_micro">%s is applying</string>
  <string name="apply_state1">Invalid</string>
  <string name="apply_state2">Approved</string>
  <string name="apply_state3">Rejected</string>
  <string name="apply_success">Application successful</string>
  <string name="apply_time">Application time: %1$s</string>
  <string name="approved">Approved</string>
  <string name="ask_again">Please give the necessary permissions to make the program work.</string>
  <string name="ask_camera">Please give the app album permission so that it can be used normally.</string>
  <string name="at_user_send_error">The chat area is closed and the feature is not available</string>
  <string name="at_user_text">&lt;font color=#28FFC4&gt;%s &lt;/font&gt;</string>
  <string name="at_username_share">@%1$s:@%2$s</string>
  <string name="attention">Follow</string>
  <string name="attention_fail">Following failed</string>
  <string name="attention_success_tip">Follow success，Both following each other!</string>
  <string name="attention_you">Followed you</string>
  <string name="auction_again">Initiate an auction</string>
  <string name="auction_cannot_less_start_price">Your price cannot be less than the minimum starting price</string>
  <string name="auction_current_highest_price">Current highest bid price</string>
  <string name="auction_has_give_price">You have already bid</string>
  <string name="auction_need_give_price">You also need to bid</string>
  <string name="auction_no_desc">No auction description</string>
  <string name="auction_over_highest_price">To exceed the maximum bid price</string>
  <string name="auction_price_too_low">Your price cannot be less than the current maximum price</string>
  <string name="auction_settings">Current round of auction settings</string>
  <string name="auction_start">Start bidding</string>
  <string name="auction_start_price">Starting price:</string>
  <string name="auction_start_price_current">Current starting price</string>
  <string name="audio_micro_left_state_tip">Offline</string>
  <string name="audio_minimize_open_live_preview_tips">Do you want to exit the current room and enter the live page?</string>
  <string name="audio_new_pk">A new team PK has started</string>
  <string name="audio_pk_prop_msg">%1$s used %2$s to attack team %3$s’s %4$s, causing team %5$s’s score to decrease by %6$s.</string>
  <string name="audio_pk_prop_rule1">1. Battle items can only be used during the PK process.</string>
  <string name="audio_pk_prop_rule2">2. Sending items can make the opponent's score decrease, stopping at 0</string>
  <string name="audio_pk_prop_rule3">3. 1 coin battle item = 1 point.</string>
  <string name="audio_pk_prop_rule4">4. Using items will not increase the room's revenue and will not increase the user's wealth level.</string>
  <string name="audio_pk_prop_select_tip">Cheer for your camp! You can use items to hit the opponent</string>
  <string name="audio_pk_quiz">Prediction</string>
  <string name="audio_pk_quiz_all_money_title">Current total prize pool:</string>
  <string name="audio_pk_quiz_not_time_tip">It is not betting time now</string>
  <string name="audio_pk_quiz_pool">Prize Pool: %1$s</string>
  <string name="audio_pk_quiz_rank_draw_tip">This PK is a draw, the bet coins are automatically refunded, please check your wallet.</string>
  <string name="audio_pk_quiz_rank_empty">No one has placed a bet in this round</string>
  <string name="audio_pk_quiz_rank_tip">Guess which team will win?</string>
  <string name="audio_pk_quiz_rank_title">Betting leaderboard.</string>
  <string name="audio_pk_quiz_rank_title2">Who will be the final winner?</string>
  <string name="audio_pk_quiz_result">Prediction results</string>
  <string name="audio_pk_quiz_result_item1">Total prize pool: %1$s</string>
  <string name="audio_pk_quiz_result_item2">Input: %1$s</string>
  <string name="audio_pk_quiz_result_item3">You received: %1$s.</string>
  <string name="audio_pk_quiz_result_see">View the prediction results</string>
  <string name="audio_pk_quiz_result_tip1">The team you supported won!</string>
  <string name="audio_pk_quiz_result_tip2">The team you supported lost!</string>
  <string name="audio_pk_quiz_result_tip3">The result of this PK is a draw</string>
  <string name="audio_pk_quiz_result_tip33">You have bet: %1$s, returned to your account.</string>
  <string name="audio_pk_quiz_select_tip">Guess which team will win?</string>
  <string name="audio_pk_quiz_select_tip2">If your guess is correct, you can win more coins!</string>
  <string name="audio_pk_quiz_success_tip">Bet placed successfully.</string>
  <string name="audio_pk_quiz_tip">Come and guess which team wins~</string>
  <string name="audio_pk_quiz_user_result_item2">User</string>
  <string name="audio_pk_quiz_user_result_item3">Bet coins</string>
  <string name="audio_pk_quiz_user_result_item4">Received coins</string>
  <string name="audio_record">Recording</string>
  <string name="audio_record_text">RECORD</string>
  <string name="auto_close_time">Close (%1$s)</string>
  <string name="automatically_connect">Automatically Connect</string>
  <string name="avatar">Avatar</string>
  <string name="avatar_error">Error, please try again</string>
  <string name="back_to_homepage">Back to home</string>
  <string name="back_will_not_save">Exit the page; this operation will not be saved</string>
  <string name="background_service_tip">Minimizing the live broadcast room will continue to play audio in the background</string>
  <string name="balloon">Balloon</string>
  <string name="ban_device">Ban Device</string>
  <string name="ban_duration">Ban duration</string>
  <string name="ban_id">Ban ID</string>
  <string name="ban_ip">Ban IP</string>
  <string name="ban_item_black">Black-screen/No show</string>
  <string name="ban_item_child">Child safety</string>
  <string name="ban_item_inviter">Inviter</string>
  <string name="ban_item_other">Other reason</string>
  <string name="ban_item_personal">Personal abuse</string>
  <string name="ban_item_politically">Politically sensitive issue</string>
  <string name="ban_item_sexual">Sexual harassment</string>
  <string name="ban_reason">Ban Reason</string>
  <string name="ban_record_id">Ban Record ID</string>
  <string name="ban_time">Ban Time</string>
  <string name="ban_time_day">%1$s days</string>
  <string name="ban_time_forever">Permanently blocked</string>
  <string name="ban_time_tip">Block time: %1$s</string>
  <string name="ban_type">Ban Type</string>
  <string name="banner_pk">&lt;font color=#F7FF17&gt;%s&lt;/font&gt;won in PK by received</string>
  <string name="barrage">Bullet screen style</string>
  <string name="barrage_more_than_max">The current barrage text length %1d has exceeded the maximum 40 limit</string>
  <string name="barrage_normal">Ordinary bullet screen</string>
  <string name="barrage_not_have">Not yet owned, can be purchased</string>
  <string name="barrage_not_support_ait_msg">Barrage does not support @ message</string>
  <string name="barrage_room_msg">%1$s(id:%2$s): %3$s</string>
  <string name="basic_information">Basic information</string>
  <string name="batter">Hit</string>
  <string name="battle">Battle</string>
  <string name="beauty_big_eyes">Big eyes</string>
  <string name="beauty_dawn">Dawn</string>
  <string name="beauty_elegant">Cool</string>
  <string name="beauty_face_lift">Thin face</string>
  <string name="beauty_filter">Filter</string>
  <string name="beauty_matte">Blush</string>
  <string name="beauty_microdermabrasion">Buffing</string>
  <string name="beauty_midsummer">Midsummer</string>
  <string name="beauty_natural">Natural</string>
  <string name="beauty_orign">Orign</string>
  <string name="beauty_oxygen">Oxygen</string>
  <string name="beauty_refreshing">Fresh</string>
  <string name="beauty_shimmer">Shimmer</string>
  <string name="beauty_sticker">Sticker</string>
  <string name="beauty_vitality">Vitality</string>
  <string name="beauty_warm_air">Warm</string>
  <string name="beauty_whitening">Whitering</string>
  <string name="become_couple_rule_content">Send the Proposal ring gift to the beloved to bind the CP, go and bind the CP~</string>
  <string name="become_cp_title">How to become CP</string>
  <string name="become_vip">Become VIP</string>
  <string name="becoming_an_explorer">%s is the explorer</string>
  <string name="behind">Behind</string>
  <string name="benefactor">benefactor:</string>
  <string name="bg_room_audio_default6">bg_room_audio_default6</string>
  <string name="bill_charge">Recharge record</string>
  <string name="bill_charge_record">Recharge record</string>
  <string name="bill_details">Payment Details</string>
  <string name="bill_dress_other">Other</string>
  <string name="bill_dress_record">Mall payout</string>
  <string name="bill_expenditure">expenditure: %s</string>
  <string name="bill_expenses_gift">Spending Gift</string>
  <string name="bill_game_record">Game record</string>
  <string name="bill_gift_expend">Expense gift record</string>
  <string name="bill_gift_income">Income gift record</string>
  <string name="bill_income_gift">Incoming Gift</string>
  <string name="bill_invite_record">Invitation record</string>
  <string name="bill_no_data_text">You don't have any bill recorded</string>
  <string name="bill_red">Invitation record</string>
  <string name="bill_title">Bill</string>
  <string name="bill_type_agent_lucky_gift">Lucky gift</string>
  <string name="bill_type_agent_recharge">Agent recharge</string>
  <string name="bill_type_all">All</string>
  <string name="bill_type_official">Official</string>
  <string name="bill_type_pk">PK rewards</string>
  <string name="bill_type_rebate">Rebate</string>
  <string name="bill_type_recharge">Recharge</string>
  <string name="bill_withdraw">Withdrawal record</string>
  <string name="bind">Binding</string>
  <string name="bind_complete">Confirm</string>
  <string name="bind_ed">Bound</string>
  <string name="bind_facebook_msg">Ligo Live wants to log in using Facebook.com</string>
  <string name="bind_google_msg">Ligo Live wants to log in using Google.com</string>
  <string name="bind_now">Bind Now</string>
  <string name="bind_phone">Binding mobile number</string>
  <string name="bind_phone_applying"
```

## res/menu/contacts_search_menu.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<menu xmlns:android="http://schemas.android.com/apk/res/android" xmlns:app="http://schemas.android.com/apk/res-auto">
  <item
      android:id="@id/action_search"
      android:icon="@res/0x7f0802b6"
      android:title="@string/search"
      app:actionViewClass="androidx.appcompat.widget.SearchView"
      app:showAsAction="always" />
</menu>
```

## res/layout/abc_action_bar_title_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.ActionBar.TitleItem"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/action_bar_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:singleLine="true" />
  <TextView
      android:id="@id/action_bar_subtitle"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:visibility="gone"
      android:layout_marginTop="@dimen/abc_action_bar_subtitle_top_margin_material"
      android:singleLine="true" />
</LinearLayout>
```

## res/layout/abc_action_bar_up_container.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:enabled="false"
    android:gravity="center_vertical"
    android:background="?attr/actionBarItemBackground" />
```

## res/layout/abc_action_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ActionMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:textAppearance="?attr/actionMenuTextAppearance"
    android:textColor="?attr/actionMenuTextColor"
    android:gravity="center"
    android:layout_gravity="center"
    android:paddingLeft="8dp"
    android:paddingTop="4dp"
    android:paddingRight="8dp"
    android:paddingBottom="4dp"
    android:focusable="true" />
```

## res/layout/abc_action_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:gravity="center_vertical"
    app:divider="?attr/actionBarDivider"
    app:dividerPadding="12dp" />
```

## res/layout/abc_action_mode_bar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarContextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="?attr/actionModeStyle"
    android:theme="?attr/actionModeTheme"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:visibility="gone" />
```

## res/layout/abc_action_mode_close_item_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/action_mode_close_button"
    style="?attr/actionModeCloseButtonStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:paddingLeft="12dp"
    android:focusable="true"
    android:clickable="true"
    android:layout_marginRight="16dp"
    android:contentDescription="?attr/actionModeCloseContentDescription"
    android:paddingStart="12dp"
    android:layout_marginEnd="16dp"
    app:srcCompat="?attr/actionModeCloseDrawable" />
```

## res/layout/abc_activity_chooser_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/activity_chooser_view_content"
    style="?attr/activityChooserViewStyle"
    android:layout_width="wrap_content"
    android:layout_height="match_parent"
    android:layout_gravity="center"
    class="androidx.appcompat.widget.ActivityChooserView$InnerLayout">
  <FrameLayout
      android:id="@id/expand_activities_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitStart"
        android:adjustViewBounds="true" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/default_activity_button"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center"
      android:background="?attr/actionBarItemBackground"
      android:paddingLeft="12dp"
      android:paddingTop="2dp"
      android:paddingRight="12dp"
      android:paddingBottom="2dp"
      android:focusable="true"
      android:addStatesFromChildren="true">
    <ImageView
        android:id="@id/image"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center"
        android:scaleType="fitStart"
        android:adjustViewBounds="true" />
  </FrameLayout>
</view>
```

## res/layout/abc_activity_chooser_view_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/list_item"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:orientation="vertical"
    android:background="?attr/selectableItemBackground"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:duplicateParentState="true">
    <ImageView
        android:id="@id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_marginRight="8dp" />
    <TextView
        android:id="@id/title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:ellipsize="marquee"
        android:layout_gravity="center_vertical"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true" />
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_alert_dialog_button_bar_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ScrollView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/buttonPanel"
    style="?attr/buttonBarStyle"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:fillViewport="true"
    android:scrollIndicators="0x3">
  <androidx.appcompat.widget.ButtonBarLayout
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="bottom"
      android:orientation="horizontal"
      android:paddingLeft="12dp"
      android:paddingTop="4dp"
      android:paddingRight="12dp"
      android:paddingBottom="4dp"
      android:layoutDirection="3">
    <Button
        android:id="@android:id/button3"
        style="?attr/buttonBarNeutralButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <android.widget.Space
        android:id="@id/spacer"
        android:layout_width="0dp"
        android:layout_height="0dp"
        android:visibility="invisible"
        android:layout_weight="1" />
    <Button
        android:id="@android:id/button2"
        style="?attr/buttonBarNegativeButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
    <Button
        android:id="@android:id/button1"
        style="?attr/buttonBarPositiveButtonStyle"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content" />
  </androidx.appcompat.widget.ButtonBarLayout>
</ScrollView>
```

## res/layout/abc_alert_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.AlertDialogLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/parentPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:gravity="start|top"
    android:orientation="vertical">
  <include layout="@layout/abc_alert_dialog_title_material" />
  <FrameLayout
      android:id="@id/contentPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <ImageView
        android:id="@id/scrollIndicatorUp"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="top"
        android:background="#1f000000"
        android:visibility="gone"
        app:backgroundTint="?android:attr/colorForeground" />
    <androidx.core.widget.NestedScrollView
        android:id="@id/scrollView"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:clipToPadding="false">
      <LinearLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:orientation="vertical">
        <android.widget.Space
            android:id="@id/textSpacerNoTitle"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
        <TextView
            android:id="@android:id/message"
            style="@style/TextAppearance.AppCompat.Subhead"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:paddingLeft="?attr/dialogPreferredPadding"
            android:paddingRight="?attr/dialogPreferredPadding" />
        <android.widget.Space
            android:id="@id/textSpacerNoButtons"
            android:layout_width="match_parent"
            android:layout_height="@dimen/abc_dialog_padding_top_material"
            android:visibility="gone" />
      </LinearLayout>
    </androidx.core.widget.NestedScrollView>
    <ImageView
        android:id="@id/scrollIndicatorDown"
        android:layout_width="match_parent"
        android:layout_height="1dp"
        android:layout_gravity="bottom"
        android:background="#1f000000"
        android:visibility="gone"
        app:backgroundTint="?android:attr/colorForeground" />
  </FrameLayout>
  <FrameLayout
      android:id="@id/customPanel"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:minHeight="48dp">
    <FrameLayout
        android:id="@id/custom"
        android:layout_width="match_parent"
        android:layout_height="wrap_content" />
  </FrameLayout>
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      layout="@layout/abc_alert_dialog_button_bar_material" />
</androidx.appcompat.widget.AlertDialogLayout>
```

## res/layout/abc_alert_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/topPanel"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <LinearLayout
      android:id="@id/title_template"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="start|center_vertical"
      android:orientation="horizontal"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding">
    <ImageView
        android:id="@android:id/icon"
        android:layout_width="32dp"
        android:layout_height="32dp"
        android:layout_marginRight="8dp"
        android:src="@null"
        android:scaleType="fitStart"
        android:layout_marginEnd="8dp" />
    <androidx.appcompat.widget.DialogTitle
        android:id="@id/alertTitle"
        style="?android:attr/windowTitleStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:ellipsize="end"
        android:layout_gravity="start"
        android:singleLine="true"
        android:textAlignment="viewStart" />
  </LinearLayout>
  <android.widget.Space
      android:id="@id/titleDividerNoCustom"
      android:layout_width="match_parent"
      android:layout_height="@dimen/abc_dialog_title_divider_material"
      android:visibility="gone" />
</LinearLayout>
```

## res/layout/abc_cascading_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <TextView
        android:id="@id/title"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceLargePopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <Space
        android:layout_width="0dp"
        android:layout_height="1dp"
        android:layout_weight="1" />
    <TextView
        android:id="@id/shortcut"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceSmallPopupMenu"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:singleLine="true" />
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="fitEnd" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_dialog_title_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <TextView
      android:id="@id/title"
      style="?android:attr/windowTitleStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:ellipsize="end"
      android:layout_gravity="start"
      android:paddingLeft="?attr/dialogPreferredPadding"
      android:paddingTop="@dimen/abc_dialog_padding_top_material"
      android:paddingRight="?attr/dialogPreferredPadding"
      android:singleLine="true"
      android:textAlignment="viewStart" />
  <include
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_weight="1"
      layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_expanded_menu_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ExpandedMenuView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/expanded_menu"
    android:layout_width="?attr/panelMenuListWidth"
    android:layout_height="wrap_content" />
```

## res/layout/abc_list_menu_item_checkbox.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<CheckBox
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/checkbox"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_list_menu_item_icon.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<ImageView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/icon"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:duplicateParentState="true"
    android:layout_marginLeft="8dp"
    android:layout_marginTop="8dp"
    android:layout_marginRight="-8dp"
    android:layout_marginBottom="8dp"
    android:scaleType="centerInside"
    android:layout_marginStart="8dp"
    android:layout_marginEnd="-8dp" />
```

## res/layout/abc_list_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/listPreferredItemHeightSmall">
  <RelativeLayout
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:layout_gravity="center_vertical"
      android:duplicateParentState="true"
      android:layout_marginLeft="?attr/listPreferredItemPaddingLeft"
      android:layout_marginRight="?attr/listPreferredItemPaddingRight"
      android:layout_weight="1">
    <TextView
        android:id="@id/title"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:textAppearance="?attr/textAppearanceListItemSmall"
        android:ellipsize="marquee"
        android:fadingEdge="0x1000"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_alignParentLeft="true"
        android:layout_alignParentTop="true" />
    <TextView
        android:id="@id/shortcut"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textAppearance="?android:attr/textAppearanceSmall"
        android:duplicateParentState="true"
        android:singleLine="true"
        android:layout_below="@id/title"
        android:layout_alignParentLeft="true" />
  </RelativeLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_list_menu_item_radio.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RadioButton
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/radio"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center_vertical"
    android:focusable="false"
    android:clickable="false"
    android:duplicateParentState="true" />
```

## res/layout/abc_popup_menu_header_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="?attr/dropdownListPreferredItemHeight"
    android:paddingLeft="16dp"
    android:paddingRight="16dp"
    android:minWidth="196dp">
  <TextView
      android:id="@android:id/title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearancePopupMenuHeader"
      android:ellipsize="marquee"
      android:layout_gravity="center_vertical"
      android:fadingEdge="0x1000"
      android:singleLine="true"
      android:textAlignment="viewStart" />
</FrameLayout>
```

## res/layout/abc_popup_menu_item_layout.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.view.menu.ListMenuItemView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:orientation="vertical"
    android:minWidth="196dp">
  <ImageView
      android:id="@id/group_divider"
      android:layout_width="match_parent"
      android:layout_height="1dp"
      android:background="@drawable/abc_list_divider_material"
      android:layout_marginTop="4dp"
      android:layout_marginBottom="4dp" />
  <LinearLayout
      android:id="@id/content"
      style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem"
      android:layout_width="match_parent"
      android:layout_height="?attr/dropdownListPreferredItemHeight"
      android:duplicateParentState="true">
    <RelativeLayout
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.InternalGroup"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:duplicateParentState="true"
        android:layout_weight="1">
      <TextView
          android:id="@id/title"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceLargePopupMenu"
          android:ellipsize="marquee"
          android:fadingEdge="0x1000"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_alignParentTop="true" />
      <TextView
          android:id="@id/shortcut"
          style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.Text"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textAppearance="?attr/textAppearanceSmallPopupMenu"
          android:duplicateParentState="true"
          android:singleLine="true"
          android:layout_below="@id/title" />
    </RelativeLayout>
    <ImageView
        android:id="@id/submenuarrow"
        style="@style/RtlOverlay.Widget.AppCompat.PopupMenuItem.SubmenuArrow"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="center"
        android:visibility="gone"
        android:scaleType="fitEnd" />
  </LinearLayout>
</androidx.appcompat.view.menu.ListMenuItemView>
```

## res/layout/abc_screen_content_include.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge xmlns:android="http://schemas.android.com/apk/res/android">
  <androidx.appcompat.widget.ContentFrameLayout
      android:id="@id/action_bar_activity_content"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:foreground="?android:attr/windowContentOverlay"
      android:foregroundGravity="top|fill_horizontal" />
</merge>
```

## res/layout/abc_screen_simple.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsLinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:fitsSystemWindows="true">
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
  <include layout="@layout/abc_screen_content_include" />
</androidx.appcompat.widget.FitWindowsLinearLayout>
```

## res/layout/abc_screen_simple_overlay_action_mode.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.FitWindowsFrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/action_bar_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ViewStubCompat
      android:id="@id/action_mode_bar_stub"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/abc_action_mode_bar"
      android:inflatedId="@id/action_mode_bar" />
</androidx.appcompat.widget.FitWindowsFrameLayout>
```

## res/layout/abc_screen_toolbar.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.appcompat.widget.ActionBarOverlayLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/decor_content_parent"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:fitsSystemWindows="true">
  <include layout="@layout/abc_screen_content_include" />
  <androidx.appcompat.widget.ActionBarContainer
      android:id="@id/action_bar_container"
      style="?attr/actionBarStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:gravity="top"
      android:layout_alignParentTop="true"
      android:touchscreenBlocksFocus="true">
    <androidx.appcompat.widget.Toolbar
        android:id="@id/action_bar"
        style="?attr/toolbarStyle"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:navigationContentDescription="@string/abc_action_bar_up_description" />
    <androidx.appcompat.widget.ActionBarContextView
        android:id="@id/action_context_bar"
        style="?attr/actionModeStyle"
        android:theme="?attr/actionModeTheme"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:visibility="gone" />
  </androidx.appcompat.widget.ActionBarContainer>
</androidx.appcompat.widget.ActionBarOverlayLayout>
```

## res/layout/abc_search_dropdown_item_icons_2line.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown"
    android:layout_width="match_parent"
    android:layout_height="58dp">
  <ImageView
      android:id="@android:id/icon1"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon1"
      android:layout_width="@dimen/abc_dropdownitem_icon_width"
      android:layout_height="48dp"
      android:visibility="invisible"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@id/edit_query"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Query"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:background="?attr/selectableItemBackground"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true" />
  <ImageView
      android:id="@android:id/icon2"
      style="@style/RtlOverlay.Widget.AppCompat.Search.DropDown.Icon2"
      android:layout_width="48dp"
      android:layout_height="48dp"
      android:visibility="gone"
      android:scaleType="centerInside"
      android:layout_alignParentTop="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text2"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="29dp"
      android:textAppearance="?attr/textAppearanceSearchResultSubtitle"
      android:gravity="top"
      android:paddingBottom="4dp"
      android:visibility="gone"
      android:singleLine="true"
      android:layout_alignParentBottom="true"
      android:layout_alignWithParentIfMissing="true" />
  <TextView
      android:id="@android:id/text1"
      style="?android:attr/dropDownItemStyle"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textAppearance="?attr/textAppearanceSearchResultTitle"
      android:singleLine="true"
      android:layout_above="@android:id/text2"
      android:layout_centerVertical="true" />
</RelativeLayout>
```

## res/layout/abc_search_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@id/search_bar"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="horizontal">
  <TextView
      android:id="@id/search_badge"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:textAppearance="?android:attr/textAppearanceMedium"
      android:textColor="?android:attr/textColorPrimary"
      android:gravity="center_vertical"
      android:visibility="gone"
      android:layout_marginBottom="2dp"
      android:drawablePadding="0dp" />
  <ImageView
      android:id="@id/search_button"
      style="?attr/actionButtonStyle"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:layout_gravity="center_vertical"
      android:focusable="true"
      android:contentDescription="@string/abc_searchview_description_search" />
  <LinearLayout
      android:id="@id/search_edit_frame"
      android:layout_width="wrap_content"
      android:layout_height="match_parent"
      android:orientation="horizontal"
      android:layout_marginLeft="8dp"
      android:layout_marginRight="8dp"
      android:layout_weight="1"
      android:layoutDirection="3">
    <ImageView
        android:id="@id/search_mag_icon"
        style="@style/RtlOverlay.Widget.AppCompat.SearchView.MagIcon"
        android:layout_width="@dimen/abc_dropdownitem_icon_width"
        android:layout_height="wrap_content"
        android:layout_gravity="center_vertical"
        android:visibility="gone"
        android:scaleType="centerInside" />
    <LinearLayout
        android:id="@id/search_plate"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:layout_gravity="center_vertical"
        android:orientation="horizontal"
        android:layout_weight="1">
      <view
          android:id="@id/search_src_text"
          android:layout_width="0dp"
          android:layout_height="36dp"
          android:ellipsize="end"
          android:layout_gravity="center_vertical"
          android:background="@null"
          android:paddingLeft="@dimen/abc_dropdownitem_text_padding_left"
          android:paddingRight="@dimen/abc_dropdownitem_text_padding_right"
          android:singleLine="true"
          android:layout_weight="1"
          android:inputType="text|textAutoComplete|textNoSuggestions"
          android:dropDownAnchor="@id/search_edit_frame"
          android:imeOptions="actionSearch"
          android:dropDownHeight="-2"
          android:dropDownHorizontalOffset="0dp"
          android:dropDownVerticalOffset="0dp"
          class="androidx.appcompat.widget.SearchView$SearchAutoComplete" />
      <ImageView
          android:id="@id/search_close_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="8dp"
          android:paddingRight="8dp"
          android:focusable="true"
          android:contentDescription="@string/abc_searchview_description_clear" />
    </LinearLayout>
    <LinearLayout
        android:id="@id/submit_area"
        android:layout_width="wrap_content"
        android:layout_height="match_parent"
        android:orientation="horizontal">
      <ImageView
          android:id="@id/search_go_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_submit" />
      <ImageView
          android:id="@id/search_voice_btn"
          android:layout_width="wrap_content"
          android:layout_height="match_parent"
          android:layout_gravity="center_vertical"
          android:background="?attr/selectableItemBackgroundBorderless"
          android:paddingLeft="16dp"
          android:paddingRight="16dp"
          android:focusable="true"
          android:visibility="gone"
          android:contentDescription="@string/abc_searchview_description_voice" />
    </LinearLayout>
  </LinearLayout>
</LinearLayout>
```

## res/layout/abc_select_dialog_material.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<view
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/select_dialog_listview"
    style="@style/Widget.AppCompat.ListView"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:layout_gravity="start"
    android:scrollbars="0x200"
    android:fadingEdge="0x0"
    android:clipToPadding="false"
    android:cacheColorHint="@null"
    android:divider="?attr/listDividerAlertDialog"
    android:overScrollMode="ifContentScrolls"
    android:textAlignment="viewStart"
    app:paddingBottomNoButtons="@dimen/abc_dialog_list_padding_bottom_no_buttons"
    app:paddingTopNoTitle="@dimen/abc_dialog_list_padding_top_no_title"
    class="androidx.appcompat.app.AlertController$RecycleListView" />
```

## res/layout/abc_tooltip.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:orientation="vertical">
  <TextView
      android:id="@id/message"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textAppearance="@style/TextAppearance.AppCompat.Tooltip"
      android:textColor="?attr/tooltipForegroundColor"
      android:ellipsize="end"
      android:background="?attr/tooltipFrameBackground"
      android:paddingLeft="@dimen/tooltip_horizontal_padding"
      android:paddingTop="@dimen/tooltip_vertical_padding"
      android:paddingRight="@dimen/tooltip_horizontal_padding"
      android:paddingBottom="@dimen/tooltip_vertical_padding"
      android:layout_margin="@dimen/tooltip_margin"
      android:maxWidth="256dp"
      android:maxLines="3"
      android:paddingStart="@dimen/tooltip_horizontal_padding"
      android:paddingEnd="@dimen/tooltip_horizontal_padding" />
</LinearLayout>
```

## res/layout/acitivty_room_contribution.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/acitivty_room_contribution_0"
    android:background="#ff1b1b1d">
  <com.tongdaxing.erban.libcommon.common.widget.TopCropImageView
      android:id="@id/iv_bg"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:adjustViewBounds="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/sb_view"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.viewpager2.widget.ViewPager2
      android:id="@id/vp"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_back"
      android:layout_width="@dimen/dp_48"
      android:layout_height="@dimen/dp_48"
      android:padding="@dimen/dp_11"
      android:src="@drawable/arrow_left_black"
      android:tint="@color/white"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sb_view"
      app:tint="@color/white" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_18"
      android:textColor="@color/white"
      android:text="@string/room_contribution_user"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_help"
      android:layout_width="@dimen/dp_28"
      android:layout_height="@dimen/dp_28"
      android:padding="@dimen/dp_6"
      android:src="@mipmap/ic_title_help_black"
      android:tint="@color/white"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintStart_toEndOf="@id/tv_title"
      app:layout_constraintTop_toBottomOf="@id/sb_view"
      app:tint="@color/white" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bt_change"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_24"
      android:textColor="@color/white"
      android:gravity="center"
      android:text="@string/room_contribution_last_rank"
      android:paddingStart="@dimen/dp_10"
      android:paddingEnd="@dimen/dp_7"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_back"
      app:leftBottomRadius="@dimen/dp_12"
      app:leftTopRadius="@dimen/dp_12"
      app:solidColor="#4dffffff" />
  <androidx.cardview.widget.CardView
      android:id="@id/tv_indicator_background"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_34"
      android:layout_marginLeft="@dimen/dp_40"
      android:layout_marginTop="@dimen/dp_12"
      android:layout_marginRight="@dimen/dp_40"
      android:layout_marginBottom="@dimen/dp_2"
      android:elevation="@dimen/dp_0"
      android:layout_marginHorizontal="@dimen/dp_40"
      app:cardBackgroundColor="#33ffffff"
      app:cardCornerRadius="@dimen/dp_17"
      app:cardElevation="@dimen/dp_0"
      app:layout_constraintTop_toBottomOf="@id/bt_change">
    <FrameLayout android:layout_width="match_parent" android:layout_height="match_parent">
      <com.wooya.mobile.ui.widget.magicindicator.MagicIndicator
          android:id="@id/magic_indicator"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_32"
          android:layout_gravity="center"
          android:layout_marginLeft="@dimen/dp_1"
          android:layout_marginRight="@dimen/dp_1"
          android:layout_marginHorizontal="@dimen/dp_1" />
    </FrameLayout>
  </androidx.cardview.widget.CardView>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_about.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_about_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:title="@string/title_about_text" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
      android:id="@id/bt_update_help"
      android:layout_width="@dimen/dp_100"
      android:layout_height="48dp"
      android:textSize="@dimen/dp_14"
      android:textColor="@color/color_ffff5e54"
      android:ellipsize="marquee"
      android:gravity="center"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:visibility="gone"
      android:text="@string/update_info"
      android:lines="1"
      android:singleLine="true"
      android:layout_alignBottom="@id/toolbar"
      android:marqueeRepeatLimit="-1"
      android:layout_marginEnd="@dimen/dp_16"
      android:layout_alignParentEnd="true" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/img_about_logo"
      android:layout_width="@dimen/dp_100"
      android:layout_height="@dimen/dp_100"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="131dp"
      android:src="@mipmap/ic_launcher"
      android:layout_below="@id/toolbar"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/about_slogan"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_17"
      android:textColor="#ff363537"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/dp_20"
      android:text="Ligo Live"
      android:layout_below="@id/img_about_logo"
      android:layout_centerHorizontal="true" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/versions"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_14"
      android:textColor="#ffaeadb0"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/dp_14"
      android:layout_below="@id/about_slogan"
      android:layout_centerHorizontal="true" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/bt_update"
      android:layout_width="282dp"
      android:layout_height="@dimen/dp_44"
      android:textSize="@dimen/dp_15"
      android:textColor="@color/white"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_48"
      android:text="@string/update_go_update"
      android:layout_below="@id/versions"
      android:layout_centerHorizontal="true"
      app:d_radius="@dimen/dp_23"
      app:drawableType="gradient"
      app:endColor="#ffff5284"
      app:startColor="#ffff7e73" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_15"
      android:textColor="#ff363537"
      android:gravity="center_horizontal"
      android:layout_gravity="bottom|center_horizontal"
      android:layout_marginLeft="@dimen/dp_20"
      android:layout_marginRight="@dimen/dp_20"
      android:layout_marginBottom="@dimen/dp_20"
      android:text="@string/about_company_name"
      android:layout_alignParentBottom="true"
      android:layout_centerHorizontal="true"
      android:layout_marginHorizontal="@dimen/dp_20" />
</RelativeLayout>
```

## res/layout/activity_add_music_list_item.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_70">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/music_name"
      android:layout_width="@dimen/dp_0"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16"
      android:textStyle="bold"
      android:textColor="@color/white"
      android:ellipsize="end"
      android:gravity="start"
      android:lines="1"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      android:layout_marginEnd="@dimen/dp_80"
      app:layout_constraintBottom_toTopOf="@id/artist_name"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/artist_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_13"
      android:textColor="#4dffffff"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/dp_6"
      android:maxWidth="@dimen/dp_150"
      android:lines="1"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/music_name" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_duration"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/text_size_13"
      android:textColor="#4dffffff"
      android:includeFontPadding="false"
      android:layout_marginStart="@dimen/dp_5"
      app:layout_constraintBottom_toBottomOf="@id/artist_name"
      app:layout_constraintStart_toEndOf="@id/artist_name"
      app:layout_constraintTop_toTopOf="@id/artist_name" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ivState"
      android:layout_width="40dp"
      android:layout_height="40dp"
      android:padding="@dimen/dp_10"
      android:src="@mipmap/icon_music_pause_small"
      android:scaleType="centerCrop"
      android:layout_marginEnd="@dimen/dp_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ivCheck"
      android:layout_width="40dp"
      android:layout_height="40dp"
      android:padding="@dimen/dp_10"
      android:visibility="gone"
      android:src="@drawable/icon_ok_music"
      android:scaleType="centerCrop"
      android:layout_marginEnd="@dimen/dp_10"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/white_alpha_10"
      android:layout_alignParentBottom="true"
      android:layout_marginStart="20dp"
      app:layout_constraintBottom_toBottomOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_bill.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_bill_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:title="@string/bill_title" />
  <com.wooya.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/mi_bill_indicator"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_40" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half"
      android:background="@color/color_f5f5f5" />
  <com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed
      android:id="@id/vp_bill"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

## res/layout/activity_bind_phone_or_reset_psw.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/sbv"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_back"
      android:layout_width="@dimen/dp_44"
      android:layout_height="@dimen/dp_44"
      android:padding="@dimen/dp_12"
      android:src="@mipmap/ic_title_back_arrow_white"
      android:tint="@color/white"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv"
      app:tint="@color/color_black_ff333333" />
  <TextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="18sp"
      android:textColor="#ff333333"
      android:text="@string/login_set"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <com.wooya.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/magicIndicator"
      android:layout_width="0dp"
      android:layout_height="40dp"
      android:layout_marginTop="@dimen/dp_21"
      android:layout_marginStart="@dimen/dp_20"
      android:layout_marginEnd="@dimen/dp_20"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_back" />
  <androidx.viewpager2.widget.ViewPager2
      android:id="@id/vp"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0"
      android:layout_marginTop="@dimen/dp_8"
      android:layout_marginBottom="@dimen/sp_12"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/magicIndicator" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ivBindEnter"
      android:layout_width="@dimen/dp_56"
      android:layout_height="@dimen/dp_56"
      android:visibility="gone"
      android:layout_marginBottom="154dp"
      android:src="@mipmap/ic_bind_phone_enter"
      android:layout_marginEnd="@dimen/dp_14"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/tvBindEnter"
      android:layout_width="54dp"
      android:layout_height="18dp"
      android:textSize="10sp"
      android:textColor="@color/white"
      android:gravity="center"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_44"
      android:text="@string/bind_phone_applying"
      android:includeFontPadding="false"
      app:d_radius="@dimen/text_size_9"
      app:drawableType="gradient"
      app:endColor="#fffe525e"
      app:layout_constraintBottom_toBottomOf="@id/ivBindEnter"
      app:layout_constraintEnd_toEndOf="@id/ivBindEnter"
      app:layout_constraintStart_toStartOf="@id/ivBindEnter"
      app:layout_constraintTop_toBottomOf="@id/ivBindEnter"
      app:startColor="#ffff7252" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_binder_phone_number.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_binder_phone_number_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/bind_phone" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_country_item"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_60"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="@dimen/dp_44"
      android:layout_marginRight="@dimen/dp_33"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:d_radius="@dimen/dp_30"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar"
      app:solidColor="@color/color_FFF9F9F9" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_national_flag"
      android:layout_width="@dimen/dp_36"
      android:layout_height="@dimen/dp_24"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintBottom_toBottomOf="@id/dt_country_item"
      app:layout_constraintStart_toStartOf="@id/dt_country_item"
      app:layout_constraintTop_toTopOf="@id/dt_country_item" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_country"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/color_A8A8A8"
      android:includeFontPadding="false"
      android:layout_centerVertical="true"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10"
      android:layout_toEndOf="@id/iv_national_flag"
      app:layout_constraintBottom_toBottomOf="@id/dt_country_item"
      app:layout_constraintStart_toEndOf="@id/iv_national_flag"
      app:layout_constraintTop_toTopOf="@id/dt_country_item" />
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:src="@drawable/bitmap_ic_login_country_next"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_20"
      android:layout_alignParentEnd="true"
      app:layout_constraintBottom_toBottomOf="@id/dt_country_item"
      app:layout_constraintEnd_toEndOf="@id/dt_country_item"
      app:layout_constraintTop_toTopOf="@id/dt_country_item" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_phone_item"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_60"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="@dimen/dp_18"
      android:layout_marginRight="@dimen/dp_33"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:d_radius="@dimen/dp_30"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_country_item"
      app:solidColor="@color/color_FFF9F9F9" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_phone_county_code"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/color_333333"
      android:gravity="center_vertical"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintStart_toStartOf="@id/dt_phone_item"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <View
      android:id="@id/view_line"
      android:layout_width="@dimen/dp_1"
      android:layout_height="@dimen/dp_10"
      android:background="@color/color_ffcecece"
      android:layout_marginStart="@dimen/dp_5"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintStart_toEndOf="@id/tv_phone_county_code"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/phone_edt"
      android:layout_width="@dimen/dp_0"
      android:layout_height="@dimen/dp_0"
      android:textSize="14sp"
      android:textColorHint="@color/color_A8A8A8"
      android:background="@null"
      android:hint="@string/input_phone"
      android:maxLines="1"
      android:maxLength="20"
      android:inputType="phone"
      android:imeOptions="actionNext"
      android:textDirection="locale"
      android:textAlignment="viewStart"
      android:layout_marginStart="@dimen/dp_4"
      android:autofillHints="@string/input_phone"
      app:layout_constraintBottom_toBottomOf="@id/dt_phone_item"
      app:layout_constraintEnd_toEndOf="@id/dt_phone_item"
      app:layout_constraintStart_toEndOf="@id/view_line"
      app:layout_constraintTop_toTopOf="@id/dt_phone_item" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_verify_item"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_60"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="@dimen/dp_18"
      android:layout_marginRight="@dimen/dp_33"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:d_radius="@dimen/dp_30"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_phone_item"
      app:solidColor="@color/color_FFF9F9F9" />
  <androidx.appcompat.widget.AppCompatEditText
      android:id="@id/code_edt"
      android:layout_width="@dimen/dp_0"
      android:layout_height="@dimen/dp_0"
      android:textSize="@dimen/dp_14"
      android:textColorHint="@color/color_A8A8A8"
      android:gravity="center_vertical"
      android:background="@null"
      android:hint="@string/please_input_verify_code"
      android:maxLines="1"
      android:singleLine="true"
      android:maxLength="6"
      android:digits="@string/edit_password_selectable"
      android:inputType="number"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20"
      android:layout_marginEnd="@dimen/dp_10"
      android:autofillHints="@string/please_input_verify_code"
      app:layout_constraintBottom_toBottomOf="@id/dt_verify_item"
      app:layout_constraintEnd_toStartOf="@id/code_get_tv"
      app:layout_constraintStart_toStartOf="@id/dt_verify_item"
      app:layout_constraintTop_toTopOf="@id/dt_verify_item" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/code_get_tv"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_36"
      android:textColor="@color/color_ffff6988"
      android:gravity="center"
      android:layout_gravity="end|center_vertical"
      android:background="@drawable/shape_t50_ff495c"
      android:paddingLeft="@dimen/dp_8"
      android:paddingRight="@dimen/dp_8"
      android:minWidth="@dimen/dp_50"
      android:text="@string/register_verify_code"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_20"
      android:paddingHorizontal="@dimen/dp_8"
      app:layout_constraintBottom_toBottomOf="@id/dt_verify_item"
      app:layout_constraintEnd_toEndOf="@id/dt_verify_item"
      app:layout_constraintTop_toTopOf="@id/dt_verify_item" />
  <androidx.appcompat.widget.AppCompatButton
      android:id="@id/btn_binder_request"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_45"
      android:enabled="false"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/colorPrimaryDark"
      android:background="@drawable/selector_next_enable"
      android:layout_marginLeft="@dimen/dp_33"
      android:layout_marginTop="80dp"
      android:layout_marginRight="@dimen/dp_33"
      android:text="@string/ensure_bind"
      android:textAllCaps="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_33"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_verify_item" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_broad_cast.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_broad_cast_0">
  <androidx.viewpager2.widget.ViewPager2
      android:id="@id/vp"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/sbv"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_back"
      android:layout_width="@dimen/dp_48"
      android:layout_height="@dimen/dp_48"
      android:padding="@dimen/dp_12"
      android:src="@drawable/uilib_arrow_left"
      android:tint="@color/color_white"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv"
      app:tint="@color/color_white" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_pag"
      android:layout_width="@dimen/dp_48"
      android:layout_height="@dimen/dp_48"
      android:padding="@dimen/dp_12"
      android:src="@mipmap/ic_broadcast_backpag"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="48dp"
      android:textSize="@dimen/dp_18"
      android:textStyle="bold"
      android:textColor="@color/white"
      android:gravity="center"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv" />
  <com.wooya.mobile.ui.widget.magicindicator.MagicIndicator
      android:id="@id/indicator"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_40"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_celebirty_gift.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="#ffffffff">
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/sbv"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/ivBg1"
      android:layout_width="match_parent"
      android:layout_height="232dp"
      app:angle="TOP_BOTTOM"
      app:drawableType="gradient"
      app:endColor="#80ffffff"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="#80ffb8b1" />
  <com.tongdaxing.xchat_core.view.OnlineImageView
      android:id="@id/ivBg2"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:adjustViewBounds="true"
      app:layout_constraintTop_toTopOf="parent"
      app:oiv_id="@string/ic_cb_gift_tab_bg2" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_back"
      android:layout_width="@dimen/dp_44"
      android:layout_height="@dimen/dp_44"
      android:padding="@dimen/dp_12"
      android:src="@mipmap/ic_title_back_arrow_white"
      android:tint="@color/color_black_ff333333"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sbv"
      app:tint="@color/color_black_ff333333" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ivApply"
      android:layout_width="@dimen/dp_40"
      android:layout_height="@dimen/dp_40"
      android:padding="8dp"
      android:visibility="gone"
      android:src="@mipmap/ic_cb_gift_item_apply"
      android:tint="@color/color_black_ff333333"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toStartOf="@id/ivHelp"
      app:layout_constraintTop_toTopOf="@id/iv_back"
      app:tint="@color/color_black_ff333333" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/ivHelp"
      android:layout_width="@dimen/dp_40"
      android:layout_height="@dimen/dp_40"
      android:padding="8dp"
      android:src="@mipmap/ic_cb_gift_item_help"
      android:tint="@color/color_black_ff333333"
      android:layout_marginEnd="@dimen/dp_8"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back"
      app:tint="@color/color_black_ff333333" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="18sp"
      android:textColor="@color/color_333333"
      android:gravity="center"
      android:layout_marginLeft="96dp"
      android:layout_marginRight="96dp"
      android:text="@string/cb_gift"
      android:layout_marginHorizontal="96dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_back"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_back" />
  <androidx.constraintlayout.motion.widget.MotionLayout
      android:id="@id/ml"
      android:layout_width="343dp"
      android:layout_height="44dp"
      android:layout_marginTop="@dimen/dp_11"
      app:layoutDescription="@xml/activity_celebirty_gift_scene"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_back">
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/ivTabBg"
        android:layout_width="match_parent"
        android:layout_height="44dp"
        app:d_radius="@dimen/dp_22"
        app:drawableType="shape"
        app:layout_constraintTop_toTopOf="parent"
        app:solidColor="@color/white" />
    <androidx.constraintlayout.widget.Guideline
        android:id="@id/glCenter"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:orientation="vertical"
        app:layout_constraintGuide_percent="0.5" />
    <androidx.constraintlayout.utils.widget.ImageFilterView
        android:id="@id/ivIndicator"
        android:layout_width="@dimen/dp_170"
        android:layout_height="@dimen/dp_40"
        android:src="@mipmap/ic_cb_gift_tab_select_bg1"
        android:scaleType="fillCenter"
        android:layout_marginStart="2dp"
        app:altSrc="@mipmap/ic_cb_gift_tab_select_bg2"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <TextView
        android:id="@id/tvTab1"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp"
        android:textColor="#ffffffff"
        android:text="@string/cb_gift_tab1"
        app:layout_constraintBottom_toTopOf="@id/tvUnlock1"
        app:layout_constraintEnd_toEndOf="@id/glCenter"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_chainStyle="packed" />
    <TextView
        android:id="@id/tvUnlock1"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="#ffffffff"
        android:text="@string/cb_gift_unlock_level"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="@id/glCenter"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tvTab1" />
    <TextView
        android:id="@id/tvTab2"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp"
        android:textColor="#ffb3b3b3"
        android:text="@string/cb_gift_tab2"
        app:layout_constraintBottom_toTopOf="@id/tvUnlock2"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="@id/glCenter"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintVertical_chainStyle="packed" />
    <TextView
        android:id="@id/tvUnlock2"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="#ffcccccc"
        android:text="@string/cb_gift_unlock_level"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="@id/glCenter"
        app:layout_constraintTop_toBottomOf="@id/tvTab2" />
    <View
        android:id="@id/btTab1"
        android:layout_width="@dimen/dp_170"
        android:layout_height="@dimen/dp_40"
        android:src="@mipmap/ic_cb_gift_tab_select_bg1"
        android:scaleType="fillCenter"
        android:layout_marginStart="2dp"
        app:altSrc="@mipmap/ic_cb_gift_tab_select_bg2"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <View
        android:id="@id/btTab2"
        android:layout_width="@dimen/dp_170"
        android:layout_height="@dimen/dp_40"
        android:src="@mipmap/ic_cb_gift_tab_select_bg1"
        android:scaleType="fillCenter"
        android:layout_marginStart="2dp"
        app:altSrc="@mipmap/ic_cb_gift_tab_select_bg2"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
  </androidx.constraintlayout.motion.widget.MotionLayout>
  <androidx.viewpager2.widget.ViewPager2
      android:id="@id/vp"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/ml" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_chat_seelct_background.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/chat_bg_title" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_custom"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_12"
      android:textColor="@color/white"
      android:paddingLeft="@dimen/dp_15"
      android:paddingTop="@dimen/dp_6"
      android:paddingRight="@dimen/dp_15"
      android:paddingBottom="@dimen/dp_6"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_8"
      android:text="@string/save"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_11"
      android:paddingHorizontal="@dimen/dp_15"
      android:paddingVertical="@dimen/dp_6"
      app:d_radius="@dimen/dp_20"
      app:drawableType="shape"
      app:endColor="@color/color_ffff5284"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="parent"
      app:startColor="@color/color_ffff7e73" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
    <com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout
        android:id="@id/srl_base_refresh"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.recyclerview.widget.RecyclerView
          android:id="@id/rv_base_list"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:padding="@dimen/dp_6"
          android:overScrollMode="never" />
    </com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

## res/layout/activity_chat_setting.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_chat_setting_0"
    android:background="@color/white">
  <View
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/color_fffcfcfc" />
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasRightTitle="false"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:rightTitleColor="@color/color_FF495C"
      app:rightTitleSize="@dimen/dp_18"
      app:title="@string/user_message_setting" />
  <View
      android:id="@id/view_info"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_80"
      android:background="@color/white"
      android:layout_marginTop="@dimen/dp_14"
      app:layout_constraintTop_toBottomOf="@id/toolbar" />
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_48"
      android:layout_height="@dimen/dp_48"
      android:layout_marginStart="@dimen/dp_20"
      app:layout_constraintBottom_toBottomOf="@id/view_info"
      app:layout_constraintStart_toStartOf="@id/view_info"
      app:layout_constraintTop_toTopOf="@id/view_info"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="@null" />
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/dp_13"
      android:layout_height="@dimen/dp_13"
      android:src="@mipmap/ic_item_arrow_right"
      android:layout_marginEnd="@dimen/dp_16"
      app:layout_constraintBottom_toBottomOf="@id/view_info"
      app:layout_constraintEnd_toEndOf="@id/view_info"
      app:layout_constraintTop_toTopOf="@id/view_info" />
  <TextView
      android:id="@id/tv_name"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16"
      android:textColor="@color/color_333333"
      android:ellipsize="end"
      android:layout_marginTop="@dimen/dp_4"
      android:lines="1"
      android:includeFontPadding="false"
      android:layout_marginStart="@dimen/dp_16"
      android:layout_marginEnd="@dimen/dp_64"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_exper_level"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_3"
      android:scaleType="fitStart"
      android:adjustViewBounds="true"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toStartOf="@id/tv_name" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_charm_level"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_3"
      android:scaleType="fitStart"
      android:adjustViewBounds="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_8"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_exper_level"
      app:layout_goneMarginStart="@dimen/dp_0" />
  <LinearLayout
      android:id="@id/ll_item"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      android:layout_marginTop="@dimen/dp_14"
      app:layout_constraintTop_toBottomOf="@id/view_info">
    <RelativeLayout
        android:id="@id/ll_sticky_top"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_60"
        android:background="@color/white">
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textColor="@color/text_color_primary"
          android:text="@string/chat_sticky_on_top"
          android:layout_centerVertical="true"
          android:layout_marginStart="15dp" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_sticky_top"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16"
          android:textColor="#ffffffff"
          android:clickable="false"
          android:checked="false"
          android:layout_centerVertical="true"
          android:layout_alignParentEnd="true"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="8dp"
          app:kswTextOff="@string/close_room_effect"
          app:kswTextOn="@string/open_room_effect"
          app:kswThumbColor="@color/white" />
    </RelativeLayout>
    <View
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_half"
        android:background="@color/line_color"
        android:layout_marginLeft="@dimen/dp_15"
        android:layout_marginRight="@dimen/dp_15"
        android:layout_marginHorizontal="@dimen/dp_15" />
    <RelativeLayout
        android:id="@id/ll_disturb_message"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_60"
        android:background="@color/white">
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textColor="@color/text_color_primary"
          android:text="@string/chat_not_disturb_message"
          android:layout_centerVertical="true"
          android:layout_marginStart="15dp" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_disturb_message"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16"
          android:textColor="#ffffffff"
          android:clickable="false"
          android:checked="false"
          android:layout_centerVertical="true"
          android:layout_alignParentEnd="true"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="8dp"
          app:kswTextOff="@string/close_room_effect"
          app:kswTextOn="@string/open_room_effect"
          app:kswThumbColor="@color/white" />
    </RelativeLayout>
    <View
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_half"
        android:background="@color/line_color"
        android:layout_marginLeft="@dimen/dp_15"
        android:layout_marginRight="@dimen/dp_15"
        android:layout_marginHorizontal="@dimen/dp_15" />
    <RelativeLayout
        android:id="@id/ll_block_chat"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_60"
        android:background="@color/white">
      <androidx.appcompat.widget.AppCompatTextView
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textColor="@color/text_color_primary"
          android:text="@string/add_to_black_list"
          android:layout_centerVertical="true"
          android:layout_marginStart="15dp" />
      <com.kyleduo.switchbutton.SwitchButton
          android:id="@id/sb_block_chat"
          style="@style/SwitchButtonStyle"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_16"
          android:textColor="#ffffffff"
          android:clickable="false"
          android:checked="false"
          android:layout_centerVertical="true"
          android:layout_alignParentEnd="true"
          app:kswBackColor="@color/selector_room_settings"
          app:kswTextAdjust="-2dp"
          app:kswTextExtra="8dp"
          app:kswTextOff="@string/close_room_effect"
          app:kswTextOn="@string/open_room_effect"
          app:kswThumbColor="@color/white" />
    </RelativeLayout>
    <View
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_half"
        android:background="@color/line_color"
        android:layout_marginLeft="@dimen/dp_15"
        android:layout_marginRight="@dimen/dp_15"
        android:layout_marginHorizontal="@dimen/dp_15" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/sb_bg"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_60"
        android:textColor="@color/text_color_primary"
        android:gravity="center_vertical"
        android:background="@color/white"
        android:paddingLeft="@dimen/dp_15"
        android:paddingRight="@dimen/dp_15"
        android:text="@string/chat_bg_set"
        android:drawableEnd="@mipmap/ic_item_arrow_right"
        android:paddingHorizontal="@dimen/dp_15" />
    <View
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_half"
        android:background="@color/line_color"
        android:layout_marginLeft="@dimen/dp_15"
        android:layout_marginRight="@dimen/dp_15"
        android:layout_marginHorizontal="@dimen/dp_15" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/sb_report"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_6
```

## res/layout/activity_comment_detail.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/cl_dynamic_detail"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/activity_comment_detail_0"
    android:background="@color/white">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="false"
      app:hasRightImg="true"
      app:ivRightImgRes="@mipmap/ic_dynamic_more"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/comment_detail_title" />
  <androidx.coordinatorlayout.widget.CoordinatorLayout
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/cl_bottom_review"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
    <com.google.android.material.appbar.AppBarLayout
        android:theme="@style/AppTheme.AppBarOverlay"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:elevation="@dimen/dp_0">
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          app:layout_scrollFlags="scroll|enterAlways|enterAlwaysCollapsed">
        <com.wooya.mobile.ui.widget.view.CircleImageView
            android:id="@id/iv_publisher_avatar"
            android:layout_width="@dimen/dp_50"
            android:layout_height="@dimen/dp_50"
            android:layout_marginTop="@dimen/dp_24"
            android:src="@drawable/nim_avatar_default"
            android:layout_centerVertical="true"
            android:contentDescription="@null"
            android:layout_marginStart="@dimen/dp_14"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent"
            app:strokeColor="@null" />
        <androidx.cardview.widget.CardView
            android:id="@id/online_state_fl"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:visibility="gone"
            android:elevation="@dimen/dp_1"
            app:cardCornerRadius="@dimen/dp_8"
            app:cardElevation="@dimen/dp_1"
            app:layout_constraintBottom_toBottomOf="@id/iv_publisher_avatar"
            app:layout_constraintEnd_toEndOf="@id/iv_publisher_avatar"
            app:layout_constraintStart_toStartOf="@id/iv_publisher_avatar">
          <com.tongdaxing.xchat_core.view.DynamicView
              android:id="@id/dv"
              android:layout_width="wrap_content"
              android:layout_height="@dimen/dp_14"
              app:dynamic_background_resource="@drawable/shape_white_r_8"
              app:dynamic_text_color="#fff2475c" />
        </androidx.cardview.widget.CardView>
        <com.tongdaxing.xchat_core.view.VipNameView
            android:id="@id/tv_nick"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/text_size_14"
            android:textColor="@color/black"
            android:ellipsize="end"
            android:layout_marginTop="@dimen/dp_4"
            android:maxWidth="@dimen/dp_120"
            android:lines="1"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_8"
            app:layout_constraintStart_toEndOf="@id/iv_publisher_avatar"
            app:layout_constraintTop_toTopOf="@id/iv_publisher_avatar" />
        <TextView
            android:id="@id/tv_time"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="12sp"
            android:textColor="#ff888f9f"
            android:layout_marginTop="@dimen/dp_12"
            android:includeFontPadding="false"
            app:layout_constraintBottom_toBottomOf="@id/iv_publisher_avatar"
            app:layout_constraintStart_toStartOf="@id/tv_nick"
            app:layout_constraintTop_toBottomOf="@id/tv_nick" />
        <androidx.appcompat.widget.AppCompatImageView
            android:id="@id/iv_national_flag"
            android:layout_width="@dimen/dp_21"
            android:layout_height="@dimen/dp_14"
            android:layout_centerVertical="true"
            android:contentDescription="@null"
            app:layout_constraintBottom_toBottomOf="@id/tv_nick"
            app:layout_constraintStart_toEndOf="@id/tv_nick"
            app:layout_constraintTop_toTopOf="@id/tv_nick" />
        <androidx.appcompat.widget.AppCompatImageView
            android:id="@id/iv_gender"
            android:layout_width="@dimen/dp_18"
            android:layout_height="@dimen/dp_18"
            android:contentDescription="@null"
            android:layout_marginStart="@dimen/dp_4"
            app:layout_constraintBottom_toBottomOf="@id/tv_nick"
            app:layout_constraintStart_toEndOf="@id/iv_national_flag"
            app:layout_constraintTop_toTopOf="@id/tv_nick" />
        <androidx.appcompat.widget.AppCompatImageView
            android:id="@id/iv_header_like"
            android:layout_width="@dimen/dp_60"
            android:layout_height="@dimen/dp_28"
            android:paddingLeft="@dimen/dp_18"
            android:paddingRight="@dimen/dp_18"
            android:paddingBottom="@dimen/dp_4"
            android:src="@mipmap/ic_dynamic_like"
            android:paddingHorizontal="@dimen/dp_18"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/tv_nick" />
        <TextView
            android:id="@id/tv_header_like_count"
            android:layout_width="40dp"
            android:layout_height="wrap_content"
            android:textSize="@dimen/sp_12"
            android:textColor="#ff878fa1"
            android:gravity="center"
            android:text="99+"
            android:includeFontPadding="false"
            app:layout_constraintEnd_toEndOf="@id/iv_header_like"
            app:layout_constraintStart_toStartOf="@id/iv_header_like"
            app:layout_constraintTop_toBottomOf="@id/iv_header_like" />
        <com.wooya.mobile.ui.dynamic.view.DynamicTextView
            android:id="@id/tv_text"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14"
            android:layout_marginLeft="@dimen/dp_12"
            android:layout_marginTop="@dimen/dp_14"
            android:layout_marginRight="@dimen/dp_12"
            android:layout_marginHorizontal="@dimen/dp_12"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/iv_publisher_avatar" />
        <com.wooya.mobile.ui.dynamic.view.DynamicImageGridView
            android:id="@id/grid_imgs"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_marginLeft="@dimen/dp_12"
            android:layout_marginTop="@dimen/dp_10"
            android:layout_marginRight="@dimen/dp_12"
            android:layout_marginHorizontal="@dimen/dp_12"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_text" />
        <com.wooya.mobile.room.face.view.LocalFaceImageView
            android:id="@id/iv_comment_expression"
            android:layout_width="@dimen/dp_100"
            android:layout_height="@dimen/dp_100"
            android:visibility="gone"
            android:layout_marginStart="@dimen/dp_30"
            app:layout_constraintStart_toStartOf="@id/tv_text"
            app:layout_constraintTop_toBottomOf="@id/grid_imgs" />
        <View
            android:layout_width="match_parent"
            android:layout_height="@dimen/dp_4"
            android:background="@color/color_EEF0F3"
            android:layout_marginTop="@dimen/dp_12"
            app:layout_constraintTop_toBottomOf="@id/iv_comment_expression" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_6">
        <TextView
            android:id="@id/tv_comment_size"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/sp_14"
            android:textColor="@color/black"
            android:layout_marginTop="@dimen/dp_14"
            android:text="@string/dynamic_comment_size"
            android:layout_marginStart="@dimen/dp_14"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
      </androidx.constraintlayout.widget.ConstraintLayout>
    </com.google.android.material.appbar.AppBarLayout>
    <com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout
        android:id="@id/srl_base_refresh"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        app:layout_behavior="com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior">
      <FrameLayout android:layout_width="match_parent" android:layout_height="wrap_content">
        <androidx.recyclerview.widget.RecyclerView
            android:id="@id/rv_base_list"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:overScrollMode="never" />
        <LinearLayout
            android:id="@id/ll_comment_e
```

## res/layout/activity_common_web_view.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_common_web_view_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasRightImg="true"
      app:ivRightImgRes="@drawable/ic_share"
      app:rightImageState="gone"
      app:title="@string/app_name" />
  <ProgressBar
      android:id="@id/progress_bar"
      style="@style/Widget.AppCompat.ProgressBar.Horizontal"
      android:layout_width="match_parent"
      android:layout_height="2dp"
      android:max="100"
      android:progress="0"
      android:progressDrawable="@drawable/progress_drawable" />
  <com.wooya.mobile.ui.widget.view.DynamicWebview
      android:id="@id/webview"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</LinearLayout>
```

