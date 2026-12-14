# المخطط التفصيلي الكامل للغرفة الصوتية (Audio / Voice Room 1:1 Blueprint) — com.wooya.mobile

> يحتوي هذا الملف على كل **شاشات وحوارات الغرفة الصوتية**، **طوبولوجيا مقاعد المايك**، **جميع الإعدادات والمؤثرات الصوتية**، **كل الأيقونات والـ Drawables موزعة حسب مكانها في الواجهة**، مع **ملفات XML الكاملة بعد فك الرموز**.

- **إجمالي شاشات ومكونات الغرفة الصوتية**: 134 | **ملفات XML الخاصة بالغرفة**: 104
- **إجمالي الأيقونات والرسوميات المستخدمة في الغرفة**: 254 | **عناصر الإعدادات والتحكم بالصوت**: 29

---

## 1. شاشات، تبويبات، وحوارات الغرفة الصوتية (Screen-by-Screen & Role Map)
| الكلاس | المنطقة داخل الغرفة الصوتية | الدور / الصلاحية | ملف الـ XML المرتبط | عناصر النقر / IDs |
| --- | --- | --- | --- | --- |
| `AppViewModel` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomDetailPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomDetailsFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | Dual Role (Host/Admin vs On-Mic vs Listener) | `res/layout/layout_ok_cancel_dialog.xml` | ivBg |
| `AudioRoomPKMsgAttachment` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkContributeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkEndTipDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_end_tip.xml` | - |
| `AudioRoomPkInvateWaitTimeDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_start_match.xml` | - |
| `AudioRoomPkInviteDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_invite.xml` | - |
| `AudioRoomPkKeepCountDownDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_invite.xml` | - |
| `AudioRoomPkModeSelectDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkMsgActionStrategy` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `AudioRoomPkMvpDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkOkCancelDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_ok_cancel.xml` | - |
| `AudioRoomPkOkCancelDialog2` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_ok_cancel2.xml` | - |
| `AudioRoomPkOperationBaseDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkPiazzaDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_piazza.xml` | - |
| `AudioRoomPkPresenter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkProgressBarView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/layout_audio_pk_progress_bar.xml` | - |
| `AudioRoomPkPropHelpDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkPropLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkPropSelectDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkQuizRankListFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/fragment_audio_pk_quiz_no_data.xml` | - |
| `AudioRoomPkQuizResultDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_quiz_result.xml` | - |
| `AudioRoomPkQuizTipView` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkQuizUserListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_audio_room_pk_quizuser.xml` | - |
| `AudioRoomPkRecommandListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_audio_room_pk_recommend.xml` | - |
| `AudioRoomPkRecordDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_record.xml` | - |
| `AudioRoomPkRecordListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_audio_pk_record.xml` | - |
| `AudioRoomPkResultDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkRewardDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPkRuleDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_audio_room_pk_rule.xml` | - |
| `AudioRoomPkSenderListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_audio_room_pk_sender.xml` | - |
| `AudioRoomPkSenderListFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `AudioRoomPkSenderListTabDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_sender_tab.xml` | - |
| `AudioRoomPkStartMatchDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_start_match.xml` | - |
| `AudioRoomPkUserListAdapter` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/item_audio_room_pk_recommend.xml` | - |
| `AudioRoomPkUserListFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `-` | - |
| `AudioRoomPkUserListTabDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_user_tab.xml` | - |
| `AudioRoomPkUserSearchDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_search.xml` | - |
| `AudioRoomPropItemBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPropLayout` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomPropListBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomQuizConfigBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomQuizConfigItemBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `AudioRoomQuizRankListTabDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_party_room_pk_sender_tab.xml` | - |
| `BaseFragmentPageActivity` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/activity_fragment.xml` | - |
| `CustomMicSelectDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_custom_mic_select.xml` | - |
| `DominoStartConfigDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `DominoWaitConfigDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `DynamicFaceDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `ExitRecommendRoomDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_exit_recommend_room.xml` | - |
| `HonorThroneActionDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IMAudioRoomPropNotifyBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IMAudioRoomQuizBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IMAudioRoomQuizResultBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IMVoiceRoomAwardItemBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `IMVoiceRoomPkAwardBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `ImVoiceRoomPkScoreBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `ImVoiceRoomResultBean` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `ImagePreviewDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_layout_image_preview.xml` | - |
| `InputPwdDialogFragment` | 1) الشاشة الرئيسية للغرفة الصوتية (Main Voice Room Shell) | All Room Participants | `res/layout/layout_pic_login_dialog.xml` | - |
| `LackOfCandyDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `res/layout/dialog_lack_of_candy.xml` | - |
| `LudoPlayerLobbyDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | Dual Role (Host/Admin vs On-Mic vs Listener) | `-` | - |
| `LudoResultViewDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |
| `LudoStartConfigDialog` | 1) مكون/حوار غرفة صوتية (Voice Room Component) | All Room Participants | `-` | - |

---

## 2. طوبولوجيا مقاعد المايك وآلية التفاعل (Mic Grid & Seat States)
- Layout `fragment_room_error_finish.xml` -> Grid columns `spanCount = 3`
- Class `PartyModeSelectDialog` -> `GridLayoutManager(span = 3)`
- Class `RoomFinishFragment` -> `GridLayoutManager(span = 3)`
- **حالات المقعد القياسية**: `Empty (+)` (فارغ/انضم للمايك) | `Locked` (مقفل من المالك/المشرف) | `Host / Boss Seat (#0)` (كرسي المضيف بتاج/إطار خاص) | `Occupied + Avatar Frame` (مستخدم على المايك + إطار) | `Speaking Wave/Ripple` (حلقة نبض صوتي) | `Muted` (أيقونة كتم المايك).

---

## 3. إعدادات الغرفة الصوتية وإعدادات الـ Audio SDK
| المعرف / الحقل | المصدر / النوع | النص أو الوظيفة | الملف |
| --- | --- | --- | --- |
| `tv_tip` | XML <TextView> | 输入密码啊啊啊啊啊  | `fragment_room_error_password.xml` |
| `et_password` | XML <EditText> | - | `fragment_room_error_password.xml` |
| `tv_title` | XML <TextView> | Personal effects | `activity_room_settings_by_audience.xml` |
| `tv_price` | XML <TextView> | - | `item_view_store_theme.xml` |
| `tv_expiry_time` | XML <TextView> | - | `item_view_store_theme.xml` |
| `tv_price` | XML <TextView> | - | `item_view_store_room_bg.xml` |
| `tv_expiry_time` | XML <TextView> | - | `item_view_store_room_bg.xml` |
| `tvChangeAvatar` | XML <TextView> | Room Cover Display | `activity_room_setting.xml` |
| `tv_title` | XML <TextView> | Sound Effects | `activity_room_settings_audio_effect.xml` |
| `tv_room_lian_micro_online_num` | XML <TextView> | - | `dialog_lian_micro_apply.xml` |
| `btn_room_lian_micro_video` | XML <TextView> | Video Living | `dialog_lian_micro_apply.xml` |
| `btn_room_lian_micro_audio` | XML <TextView> | Voice Living | `dialog_lian_micro_apply.xml` |
| `switch_micro` | XML <SwitchCompat> | - | `dialog_micro_apply_list.xml` |
| `music_voice_seek` | XML <SeekBar> | - | `dialog_voice_seek.xml` |
| `music_voice_number` | XML <TextView> | 100% | `dialog_voice_seek.xml` |
| `voice_seek` | XML <SeekBar> | - | `dialog_voice_seek.xml` |
| `voice_number` | XML <TextView> | 50% | `dialog_voice_seek.xml` |
| `tv_quiz_time` | XML <TextView> | 60s | `layout_audio_mic_pk.xml` |
| `tv_room_video_micro_guest_name` | XML <TextView> | - | `layout_video_micro_guest.xml` |
| `tv_room_video_micro_guest_name_tips` | XML <TextView> | - | `layout_video_micro_guest.xml` |
| `tv_id` | XML <TextView> | - | `layout_widget_multi_audio_micro.xml` |
| `voice_trans_text` | XML <TextView> | - | `nim_voice_trans_layout.xml` |
| `tvVoiceAdd` | XML <TextView> | Record Voice | `view_user_modify_mini_voice.xml` |
| `tvVoiceTime` | XML <TextView> | 00“ | `view_user_modify_mini_voice.xml` |
| `roomPwd` | Java Room Config | - | `RoomSettingsModel` |
| `roomNotice` | Java Room Config | - | `RoomSettingsModel` |
| `roomPwd` | Java Room Config | - | `RoomSettingsActivity` |
| `roomPwd` | Java Room Config | - | `AudioRoomDetailsFragment` |
| `roomPwd` | Java Room Config | - | `RoomSelectBackgroundDialog` |

- **واجهات API الغرفة الصوتية (3)**: `[POST] /room/attention/attentions -> com.tongdaxing.xchat_core.mvi.api.ServerApi.doAttentionRoom() : hxb<ServiceResult<Object>>`, `[GET] /search/roomV2 -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getAllList() : Object`, `[GET] /room/user/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getRoomUserList() : Object`
- **نصوص الغرفة الصوتية والإعدادات (`strings.xml`)**: `abc_searchview_description_voice`: "Voice search" | `about_slogan`: "Ligo Live voice chat，very delicate voice" | `acc_block_success`: "Successfully banned" | `activity_guide_tip5`: "New added quick game entrace~\nno need to enter a room to play games" | `activity_rule1`: "1.The activity page will display recent room activities, divided into official and unofficial" | `activity_state_reapply`: "Apply again" | `add_room_blacklist`: "Add to blacklist successfully" | `add_room_member`: "Join" | `add_room_member_pay`: "Whether to pay %s gold coins to become a room member" | `add_to_black_list_tip`: "Add to blacklist? He will not be able to enter this room after joining" | `add_to_personal_black_list_has_no_enter_room`: "Are you sure add to room blacklist?He can not enter after adding" | `add_to_room_black_list`: "Add to the room blacklist" | `add_to_room_black_list_success`: "Success, he will not be able to enter" | `admin_no_data`: "You have no room to manage" | `all_in_the_room`: "All In The Room" | `all_micro`: "All mic" | `all_micro_select`: "All" | `all_room`: "All Room User" | `already_live_current_room`: "You have started broadcasting this type of live room." | `already_live_should_close_check_result3`: "Ludo game is opened, confirm to close the voice room and ludo game, and then open the video room?" | `android.credentials.TYPE_PASSWORD_CREDENTIAL`: "Password" | `apply_ban_input_success`: "Submission successful, we will review your request as soon as possible." | `apply_connecting_audio`: "Applying" | `apply_connecting_micro`: "%s is applying" | `apply_state1`: "Invalid" | `apply_state2`: "Approved" | `apply_state3`: "Rejected" | `apply_success`: "Application successful" | `apply_time`: "Application time: %1$s" | `audio_micro_left_state_tip`: "Offline" | `audio_minimize_open_live_preview_tips`: "Do you want to exit the current room and enter the live page?" | `audio_pk_prop_rule4`: "4. Using items will not increase the room's revenue and will not increase the user's wealth level." | `background_service_tip`: "Minimizing the live broadcast room will continue to play audio in the background" | `ban_time_forever`: "Permanently blocked" | `ban_time_tip`: "Block time: %1$s" | `barrage_room_msg`: "%1$s(id:%2$s): %3$s" | `beauty_microdermabrasion`: "Buffing" | `bg_room_audio_default6`: "bg_room_audio_default6" | `bind_phone_applying`: "Applying" | `bind_phone_tip5`: "After approval, you will be able to log in using this phone number and password."

---

## 4. فهرس أيقونات الغرفة الصوتية موزعة حسب المكان (Icons & Drawables by UI Slot)
| المرجع (`@drawable`/`@mipmap`) | المكان داخل الغرفة | النوع / المواصفات | المسار على القرص | مستخدم في |
| --- | --- | --- | --- | --- |
| `@drawable/bg_33000000_c15` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #33000000 · r=15dp | res/drawable/bg_33000000_c15.xml | layout_widget_multi_audio_micro.xml |
| `@drawable/bg_audio_mic_charm` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #33000000 · r=@dimen/dp_7 | res/drawable/bg_audio_mic_charm.xml | list_item_guest_micro.xml |
| `@mipmap/bg_lian_micro_dialog_apply` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_apply.webp | dialog_lian_micro_apply.xml |
| `@mipmap/bg_lian_micro_dialog_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_close.webp | dialog_lian_micro_close.xml |
| `@mipmap/bg_lian_micro_dialog_wait` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_wait.webp | dialog_lian_micro_wait.xml |
| `@drawable/bg_micro_apply_list` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML | res/drawable/bg_micro_apply_list.xml | dialog_micro_apply_list.xml |
| `@drawable/bg_micro_apply_list_header` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/drawable-xxhdpi-v4/bg_micro_apply_list_header.webp | dialog_micro_apply_list.xml |
| `@drawable/bg_micro_connecting_tips` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ff10d631 | res/drawable/bg_micro_connecting_tips.xml | item_micro_apply_connecting.xml |
| `@mipmap/bg_movie_fullscreen_mic_position` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/bg_movie_fullscreen_mic_position.png | item_movie_fullscreen_mic.xml |
| `@drawable/bg_movie_fullscreen_mic_ring` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ffff9800 | res/drawable/bg_movie_fullscreen_mic_ring.xml | item_movie_fullscreen_mic.xml |
| `@drawable/bg_room_audio_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/drawable-xhdpi-v4/bg_room_audio_default.webp | layout_widget_room_game_micro.xml, AudioRoomDetailsFragment.java, RoomBgFragment.java |
| `@drawable/bg_room_audio_owner_head` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_24 | res/drawable/bg_room_audio_owner_head.xml | layout_widget_multi_audio_micro.xml |
| `@mipmap/bg_video_micro_guest_disable_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/bg_video_micro_guest_disable_mic.webp | layout_video_micro_guest.xml |
| `@mipmap/bg_video_micro_guest_down_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/bg_video_micro_guest_down_mic.png | layout_video_micro_guest.xml |
| `@drawable/bitmap_ic_room_video_contribute` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable/bitmap_ic_room_video_contribute.xml | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic__audio_room_hour` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic__audio_room_hour.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_audio_pk_green_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_green_bg.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_prop_enter_left` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_prop_enter_left.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_quiz_center_bt` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_center_bt.9.png | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_quiz_head` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_head.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_quiz_left_bt` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_left_bt.9.png | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_quiz_right_bt` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_right_bt.9.png | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_quiz_time_bt` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_time_bt.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_red_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_red_bg.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_room_countdown_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_room_countdown_bg.9.png | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_room_rank` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_room_rank.webp | dialog_party_room_pk_piazza.xml, layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_room_rule` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_room_rule.webp | dialog_party_room_pk_piazza.xml, layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_pk_room_title` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_pk_room_title.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audio_room_custom_bg_effect_open` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_room_custom_bg_effect_open.png | view_custom_bg_mic_preview.xml |
| `@mipmap/ic_audio_room_diamond` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audio_room_diamond.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_audio_room_notice` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_room_notice.png | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_audo_room_pk_result_bt_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_result_bt_bg.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_avatar1` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_avatar1.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_avatar2` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_avatar2.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_avatar3` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_avatar3.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_left_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_left_bg.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_left_head1` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_left_head1.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_left_head2` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_left_head2.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_left_head3` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_left_head3.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_right_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_right_bg.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_right_head1` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_right_head1.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_right_head2` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_right_head2.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_send_right_head3` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_send_right_head3.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_audo_room_pk_white_flag` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_audo_room_pk_white_flag.webp | layout_audio_mic_pk.xml |
| `@mipmap/ic_default_avatar` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xhdpi-v4/ic_default_avatar.png | dialog_lian_micro_wait.xml, item_micro_apply_normal.xml |
| `@mipmap/ic_dress_mall_gold` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_dress_mall_gold.webp | dialog_audio_room_pk_quiz_result.xml, item_view_store_theme.xml, item_view_store_room_bg.xml, item_view_store_product.xml |
| `@mipmap/ic_gift_avatar_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_gift_avatar_default.webp | item_movie_fullscreen_mic.xml |
| `@mipmap/ic_lian_micro_dialog_apply` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_apply.webp | dialog_lian_micro_apply.xml |
| `@mipmap/ic_lian_micro_dialog_apply_btn_audio` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_apply_btn_audio.webp | dialog_lian_micro_apply.xml |
| `@mipmap/ic_lian_micro_dialog_apply_btn_video` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_apply_btn_video.webp | dialog_lian_micro_apply.xml |
| `@mipmap/ic_lian_micro_dialog_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_close.png | dialog_lian_micro_close.xml |
| `@mipmap/ic_lian_micro_dialog_wait_btn` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_lian_micro_dialog_wait_btn.webp | dialog_lian_micro_wait.xml |
| `@mipmap/ic_mic_gaming` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_mic_gaming.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_mic_leader` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_mic_leader.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_movie_fullscreen_speaking_0` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_movie_fullscreen_speaking_0.webp | item_movie_fullscreen_mic.xml |
| `@mipmap/ic_multi_free_micro_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_close.png | layout_dialog_multi_micro_settings.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_free_micro_open` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_open.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_free_micro_window_close` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_free_micro_window_close.webp | layout_dialog_multi_micro_settings.xml |
| `@mipmap/ic_multi_micro_apply_setting` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_apply_setting.webp | layout_dialog_multi_micro_apply.xml |
| `@mipmap/ic_multi_micro_apply_title` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_apply_title.webp | dialog_layout_multi_micro_apply_list.xml, layout_dialog_multi_micro_apply.xml, layout_dialog_multi_micro_settings.xml |
| `@mipmap/ic_multi_micro_item_close_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_item_close_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_multi_micro_item_mask` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_item_mask.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_multi_micro_seat_four_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_four_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_four_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_four_normal.webp | layout_dialog_multi_micro_settings.xml |
| `@mipmap/ic_multi_micro_seat_nine_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_nine_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_normal.webp | layout_dialog_multi_micro_settings.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_nine_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_nine_select.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_invalid` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_invalid.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_normal` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_normal.webp | layout_dialog_multi_micro_settings.xml, MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_micro_seat_six_select` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_micro_seat_six_select.webp | MultiMicroApplySettingsDialog.java |
| `@mipmap/ic_multi_video_no_people_apply` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_multi_video_no_people_apply.webp | MultiMicroApplyListDialog.java, MultiMicroApplyListFragment.java |
| `@mipmap/ic_owner_offline_state` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_owner_offline_state.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_rank_list_item_diamond` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_rank_list_item_diamond.webp | view_audio_room_rank_head.xml, layout_widget_rank_room_top.xml, multi_normal_micro_item.xml |
| `@mipmap/ic_room_custom_mic_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_custom_mic_bg.webp | item_room_custom_mic.xml |
| `@mipmap/ic_room_custom_mic_dialog_bg` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_custom_mic_dialog_bg.webp | dialog_custom_mic_select.xml |
| `@mipmap/ic_room_lock_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_lock_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_room_mic_charm_clean` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_mic_charm_clean.webp | activity_room_setting.xml |
| `@mipmap/ic_room_network_quality3` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_network_quality3.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/ic_room_seat_choice` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_choice.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_seat_eight` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_eight.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_seat_thirteen` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_seat_thirteen.webp | dialog_layout_micro_model_switch.xml |
| `@mipmap/ic_room_slave_anchor_level` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_room_slave_anchor_level.png | layout_widget_pk_micro_item.xml, multi_normal_micro_item.xml |
| `@mipmap/ic_room_up_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_room_up_micro.webp | multi_normal_micro_item.xml |
| `@mipmap/ic_solo_room_pk_open_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_solo_room_pk_open_mic.png | layout_widget_pk_micro_item.xml |
| `@mipmap/ic_video_micro_guest_disable_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_video_micro_guest_disable_mic.webp | layout_video_micro_guest.xml |
| `@mipmap/ic_video_micro_guest_down_mic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_video_micro_guest_down_mic.png | layout_video_micro_guest.xml |
| `@mipmap/ic_video_room_focus` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/ic_video_room_focus.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/icon_connecting` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_connecting.webp | layout_video_micro_guest.xml |
| `@mipmap/icon_micro_accept` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-ar-xxhdpi-v4/icon_micro_accept.webp, res/mipmap-in-xxhdpi-v4/icon_micro_accept.webp, res/mipmap-vi-xxhdpi-v4/icon_micro_accept.webp | item_micro_apply_normal.xml |
| `@drawable/icon_micro_apply_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/drawable-xxhdpi-v4/icon_micro_apply_default.png | layout_empty_micro_apply_list.xml |
| `@mipmap/icon_micro_reject` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-ar-xxhdpi-v4/icon_micro_reject.webp, res/mipmap-in-xxhdpi-v4/icon_micro_reject.webp, res/mipmap-vi-xxhdpi-v4/icon_micro_reject.png | item_micro_apply_normal.xml |
| `@mipmap/icon_micro_shut_down` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-ar-xxhdpi-v4/icon_micro_shut_down.webp, res/mipmap-in-xxhdpi-v4/icon_micro_shut_down.webp, res/mipmap-vi-xxhdpi-v4/icon_micro_shut_down.webp | item_micro_apply_connecting.xml |
| `@mipmap/icon_room_action` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_action.webp | layout_widget_multi_audio_micro.xml |
| `@drawable/icon_room_mute_micro` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | PNG Bitmap | res/drawable-xhdpi-v4/icon_room_mute_micro.png | item_movie_fullscreen_mic.xml, list_item_guest_micro.xml |
| `@mipmap/icon_room_notice` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_notice.webp | layout_widget_multi_audio_micro.xml |
| `@mipmap/icon_room_up_micro_7` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_room_up_micro_7.webp | item_movie_fullscreen_mic.xml |
| `@mipmap/icon_video` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/icon_video.webp | item_micro_apply_connecting.xml, item_micro_apply_normal.xml |
| `@mipmap/mic_glamour` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/mipmap-xxhdpi-v4/mic_glamour.webp | list_item_guest_micro.xml |
| `@drawable/multi_micro_dynamic` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Drawable XML | res/drawable/multi_micro_dynamic.xml | multi_normal_micro_item.xml |
| `@drawable/nim_avatar_default` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | WebP Bitmap | res/drawable-xxhdpi-v4/nim_avatar_default.webp | list_item_room_normal.xml, layout_widget_multi_audio_micro.xml |
| `@drawable/selector_room_video_attention_btn` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Selector XML | res/drawable/selector_room_video_attention_btn.xml | layout_micro_user_info.xml, layout_widget_pk_micro_item.xml |
| `@drawable/shape_micro_apply_tips` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #ffc44dfa | res/drawable/shape_micro_apply_tips.xml, res/drawable-ar/shape_micro_apply_tips.xml | layout_mic_apply_tips.xml |
| `@drawable/shape_trans_r_90` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · #1a000000 · r=@dimen/dp_20 | res/drawable/shape_trans_r_90.xml | layout_micro_user_info.xml |
| `@drawable/shape_white_r_16` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_16 | res/drawable/shape_white_r_16.xml | dialog_lack_of_candy.xml, layout_dialog_invite_up_micro_waiting.xml |
| `@drawable/shape_white_round_12` | 1) مقاعد المايك (Mic Seat / Lock / Mute / Wave) | Shape XML · r=@dimen/dp_12 | res/drawable/shape_white_round_12.xml | layout_dialog_room_exception_user.xml, dialog_layout_micro_model_switch.xml |
| `@drawable/bg_rank_tv_diamond_count` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · #4c000000 · r=9dp | res/drawable/bg_rank_tv_diamond_count.xml | view_audio_room_rank_head.xml, layout_widget_rank_room_top.xml |
| `@drawable/bitmap_ic_online_become_vip_end` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_ic_online_become_vip_end.xml | list_item_online_user_vip_title.xml |
| `@drawable/bitmap_online_vip_member1` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member1.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member10` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member10.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member2` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member2.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member3` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member3.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member4` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member4.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member5` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member5.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member6` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member6.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member7` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member7.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member8` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member8.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/bitmap_online_vip_member9` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Drawable XML | res/drawable/bitmap_online_vip_member9.xml | VideoRoomOnlineUserAdapter.java |
| `@drawable/content_empty` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | WebP Bitmap | res/drawable-xhdpi-v4/content_empty.webp | fragment_rank_audio_room.xml |
| `@drawable/dialog_background` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | Shape XML · r=@dimen/dp_8 | res/drawable/dialog_background.xml | dialog_layout_upload_custom_room_background.xml, layout_pic_login_dialog.xml |
| `@mipmap/ic_audio_manager_flag` | 2) الشريط العلوي (Top Bar / Minimize / Close / Rank) | PNG Bitmap | res/mipmap-xxhdpi-v4/ic_audio_manager_flag.png | list_item_online_user_normal.xml |

- **مؤثرات وأنيميشن الغرفة الصوتية (`.svga`/Lottie/Waves — 35)**: `res/drawable-xhdpi-v4/bg_room_audio_default.webp`, `res/drawable-xhdpi-v4/icon_room_voice_point.webp`, `res/drawable-xhdpi-v4/icon_room_voice_point2.webp`, `res/drawable-xxhdpi-v4/bg_micro_apply_list_header.webp`, `res/mipmap-ar-xxhdpi-v4/icon_audio.webp`, `res/mipmap-ar-xxhdpi-v4/icon_micro_accept.webp`, `res/mipmap-ar-xxhdpi-v4/icon_micro_reject.webp`, `res/mipmap-ar-xxhdpi-v4/icon_micro_shut_down.webp`, `res/mipmap-in-xxhdpi-v4/icon_audio.webp`, `res/mipmap-in-xxhdpi-v4/icon_micro_accept.webp`, `res/mipmap-in-xxhdpi-v4/icon_micro_reject.webp`, `res/mipmap-in-xxhdpi-v4/icon_micro_shut_down.webp`, `res/mipmap-ldrtl-xxhdpi-v4/ic_audio_pk_quiz_result_item_bg1.webp`, `res/mipmap-ldrtl-xxhdpi-v4/ic_dyanmic_club_admin.webp`, `res/mipmap-ldrtl-xxhdpi-v4/ic_dyanmic_club_owner.webp`, `res/mipmap-ldrtl-xxhdpi-v4/ic_room_rank_voice_title.webp`, `res/mipmap-vi-xxhdpi-v4/icon_micro_accept.webp`, `res/mipmap-vi-xxhdpi-v4/icon_micro_shut_down.webp`, `res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_apply.webp`, `res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_close.webp`, `res/mipmap-xxhdpi-v4/bg_lian_micro_dialog_wait.webp`, `res/mipmap-xxhdpi-v4/bg_room_honor_throne_rule_seat_example1.webp`, `res/mipmap-xxhdpi-v4/bg_room_honor_throne_rule_seat_example2.webp`, `res/mipmap-xxhdpi-v4/bg_video_micro_guest_disable_mic.webp`, `res/mipmap-xxhdpi-v4/ic__audio_room_hour.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_prop_dialog_arrow.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_prop_dialog_bg.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_prop_dialog_item_select.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_prop_enter_right.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_rank_empty.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_rank_my_bg.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_result_bg1.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_result_bg2.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_select_bg.webp`, `res/mipmap-xxhdpi-v4/ic_audio_pk_quiz_select_item_select.webp`

---

## 5. ملفات XML الكاملة للغرفة الصوتية ومقاعد المايك والإعدادات (104)
### `res/layout/fragment_audio_pk_quiz_no_data.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:gravity="center_vertical"
    android:orientation="vertical">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/no_data_icon"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="@dimen/dp_72 /* 72dp */"
      android:layout_gravity="center_horizontal"
      android:src="@mipmap/icon_yu_chat_list_empty" />
  <TextView
      android:id="@id/no_data_text"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_gravity="center_horizontal"
      android:layout_marginTop="@dimen/dp_12 /* 12dp */"
      android:text="@string/no_list_data /* "No data" */" />
</LinearLayout>
```

### `res/layout/fragment_audio_room_detail.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.wooya.mobile.room.avroom.widget.room.RoomConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/cl_master_root"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.common.widget.TopCropImageView
      android:id="@id/iv_room_bg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/svga_room_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      android:scaleType="fillCenter"
      android:contentDescription="@null"
      app:layout_constraintDimensionRatio="750:1750"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.OnlineVapAnimView
      android:id="@id/vap_room_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="750:1750"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/space_top"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.room.avroom.widget.room.VideoEmojiClickLayout
      android:id="@id/emoji_click_container"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintBottom_toBottomOf="@id/emoji_layout"
      app:layout_constraintEnd_toEndOf="@id/emoji_layout"
      app:layout_constraintStart_toStartOf="@id/emoji_layout"
      app:layout_constraintTop_toTopOf="@id/emoji_layout" />
  <com.wooya.mobile.room.avroom.widget.micro.AudioMicroView
      android:id="@id/micro_container"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bottomBarView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <com.wooya.mobile.room.avroom.widget.bottom.AudioBottomView
      android:id="@id/bottom_view"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_55 /* 55dp */"
      android:layout_marginBottom="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toTopOf="@id/bottomBarView"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.wooya.mobile.room.avroom.widget.room.RoomFloatViewLayout
      android:id="@id/roomFloatLayout"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bottomBarView"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.room.avroom.widget.room.VideoEmojiShowLayout
      android:id="@id/emoji_layout"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toTopOf="@id/bottom_view"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.room.messagegift.view.MessageGiftNotifyViewPager
      android:id="@id/messageGiftNotifyViewPager"
      android:layout_width="80dp"
      android:layout_height="174dp"
      android:layout_marginTop="@dimen/dp_88 /* 88dp */"
      android:layout_marginStart="12dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <ViewStub
      android:id="@id/music_player_view_stub"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:layout="@layout/view_stub_music_player_view"
      android:inflatedId="@id/music_player_view_stub" />
  <ViewStub
      android:id="@id/view_stub_game_full_banner_view"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout="@layout/view_stub_game_full_banner_view"
      android:inflatedId="@id/view_stub_game_full_banner_view"
      android:layout_marginBottom="335dp"
      android:layout_marginEnd="@dimen/dp_100 /* 100dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.wooya.mobile.room.avroom.widget.enter.ComingMsgView
      android:id="@id/cmv_msg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginBottom="335dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioRoomPropLayout
      android:id="@id/arpl"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <com.wooya.mobile.room.avroom.widget.gift.GiftLazyView
      android:id="@id/gift_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:maxWidth="@dimen/dialog_portrait_fill_width /* 375dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.wooya.mobile.ui.widget.view.VapAnimView
      android:id="@id/vapHonorView"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <com.wooya.mobile.room.avroom.widget.anim.RightEnterLeftOutAnimLayout
      android:id="@id/enter_anim_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <ViewStub
      android:id="@id/view_stub_couple_banner"
      android:layout_width="@dimen/dp_342 /* 342dp */"
      android:layout_height="@dimen/dp_51 /* 51dp */"
      android:layout="@layout/view_stub_couple_banner_view"
      android:inflatedId="@id/view_stub_couple_banner"
      android:layout_marginTop="@dimen/dp_56 /* 56dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_couple_gift_banner"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/view_stub_couple_gift_banner_view"
      android:inflatedId="@id/view_stub_couple_gift_banner"
      android:layout_marginTop="@dimen/dp_56 /* 56dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_relation_gift_banner"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/view_stub_relation_gift_banner_view"
      android:inflatedId="@id/view_stub_relation_gift_banner"
      android:layout_marginTop="@dimen/dp_100 /* 100dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_big_gift_banner"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/view_stub_big_gift_banner"
      android:inflatedId="@id/view_stub_big_gift_banner"
      app:layout_constraintTop_toTopOf="parent" />
  <ViewStub
      android:id="@id/view_stub_blessing_gift_banner"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/view_stub_blessing_gift_banner"
      android:inflatedId="@id/view_stub_blessing_gift_banner"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintTop_toTopOf="parent" />
  <ViewStub
      android:id="@id/view_stub_lucky_gift_banner"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_120 /* 120dp */"
      android:layout="@layout/view_stub_lucky_gift_banner"
      android:inflatedId="@id/view_stub_lucky_gift_banner"
      android:layout_marginTop="@dimen/dp_80 /* 80dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_lucky_bag_banner"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_120 /* 120dp */"
      android:layout="@layout/view_stub_lucky_bag_banner"
      android:inflatedId="@id/view_stub_lucky_bag_banner"
      android:layout_marginTop="@dimen/dp_48 /* 48dp */"
      app:layout_constraintTop_toTopOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_lucky_pound_banner"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_120 /* 120dp */"
      android:layout="@layout/view_stub_lucky_pound_banner"
      android:inflatedId="@id/view_stub_lucky_pound_banner"
      android:layout_marginTop="@dimen/dp_60 /* 60dp */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_lucky_gift_view"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout="@layout/view_stub_lucky_gift_view"
      android:inflatedId="@id/view_stub_lucky_gift_view"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <ViewStub
      android:id="@id/view_stub_blessing_gift_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:layout="@layout/view_stub_blessing_gift_view"
      android:inflatedId="@id/view_stub_blessing_gift_view"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space_top" />
  <com.wooya.mobile.room.avroom.widget.lucky.LuckyCountDownView
      android:id="@id/lucy_count_down_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:maxWidth="@dimen/dialog_portrait_fill_width /* 375dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <ViewStub
      android:id="@id/view_stub_blindbox_view"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout="@layout/view_stub_room_blindbox_view"
      android:inflatedId="@id/view_stub_blindbox_view"
      android:layout_centerInParent="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <ViewStub
      android:id="@id/fl_float_view"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:layout="@layout/view_stub_room_float_screen"
      android:inflatedId="@id/fl_float_view" />
  <ViewStub
      android:id="@id/room_card_red_pack"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:layout="@layout/view_stub_room_card_red_pack"
      android:inflatedId="@id/room_card_red_pack" />
  <com.wooya.mobile.room.avroom.widget.roompk.AudioRoomPkQuizTipView
      android:id="@id/fl_pk_tip"
      android:layout_width="@dimen/dp_200 /* 200dp */"
      android:layout_height="@dimen/dp_35 /* 35dp */"
      android:visibility="gone"
      android:layout_marginTop="652dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constrai
```

### `res/layout/dialog_layout_micro_model_switch.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="323dp"
    android:layout_height="309dp"
    android:layout_gravity="center"
    android:tag="layout/dialog_layout_micro_model_switch_0"
    android:background="@drawable/shape_white_round_12">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_20 /* 20dp */"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:gravity="center"
      android:layout_marginTop="@dimen/dp_28 /* 28dp */"
      android:text="@string/mic_mode /* "Mic Mode" */"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_mode_eight_bg"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:layout_marginBottom="@dimen/dp_25 /* 25dp */"
      android:src="@mipmap/ic_room_seat_eight"
      android:layout_marginStart="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_confirm"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_eight_choice"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:src="@mipmap/ic_room_seat_choice"
      app:layout_constraintBottom_toBottomOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintTop_toTopOf="@id/iv_micro_mode_eight_bg" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_eight_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textColor="@color/color_666666 /* #FF666666 */"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:text="@string/default_seats /* "8 seats" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_eight_bg"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_mode_eight_bg" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_mode_twelve_bg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_25 /* 25dp */"
      android:src="@mipmap/ic_room_seat_thirteen"
      android:layout_marginEnd="@dimen/dp_32 /* 32dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_confirm"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_twelve_choice"
      android:layout_width="@dimen/dp_122 /* 122dp */"
      android:layout_height="@dimen/dp_100 /* 100dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_seat_choice"
      app:layout_constraintBottom_toBottomOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintTop_toTopOf="@id/iv_micro_mode_twelve_bg" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_twelve_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textColor="@color/color_666666 /* #FF666666 */"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:text="@string/thirteen_seats /* "12 seats" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      app:layout_constraintEnd_toEndOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintStart_toStartOf="@id/iv_micro_mode_twelve_bg"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_mode_twelve_bg" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_confirm"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:textSize="@dimen/dp_20 /* 20dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_32 /* 32dp */"
      android:layout_marginRight="@dimen/dp_32 /* 32dp */"
      android:layout_marginBottom="@dimen/dp_32 /* 32dp */"
      android:text="@string/ok /* "Confirm" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_32 /* 32dp */"
      app:d_radius="@dimen/dp_22 /* 22dp */"
      app:drawableType="shape"
      app:endColor="@color/color_ffff5284 /* #FFFF5284 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:startColor="@color/color_ffff7e73 /* #FFFF7E73 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_layout_multi_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom">
  <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="@dimen/dp_400 /* 400dp */">
    <com.juxiao.androidx.widget.DrawableTextView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:drawableType="shape"
        app:leftTopRadius="@dimen/dp_18 /* 18dp */"
        app:rightTopRadius="@dimen/dp_18 /* 18dp */" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_title"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:src="@mipmap/ic_multi_micro_apply_title"
        android:scaleType="fillCenter"
        android:adjustViewBounds="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatTextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_16 /* 16dp */"
        android:textStyle="bold"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
        android:text="@string/queue /* "Queue" */"
        android:textDirection="locale"
        android:layout_marginStart="@dimen/dp_20 /* 20dp */"
        app:layout_constraintBottom_toBottomOf="@id/iv_title"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="@id/iv_title" />
    <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_0 /* 0dp */"
        android:orientation="vertical"
        android:layout_marginBottom="@dimen/dp_12 /* 12dp */"
        app:layout_constraintBottom_toTopOf="@id/tv_video_living"
        app:layout_constraintTop_toBottomOf="@id/iv_title">
      <com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout
          android:id="@id/srl_base_refresh"
          android:layout_width="match_parent"
          android:layout_height="match_parent">
        <androidx.recyclerview.widget.RecyclerView
            android:id="@id/rv_base_list"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:scrollbars="0x0"
            android:overScrollMode="never" />
      </com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout>
    </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
    <androidx.constraintlayout.widget.Group
        android:id="@id/group_apply"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:visibility="gone"
        app:constraint_referenced_ids="tv_video_living, tv_voice_living"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/tv_video_living"
        android:layout_width="@dimen/dp_140 /* 140dp */"
        android:layout_height="@dimen/dp_46 /* 46dp */"
        android:textSize="@dimen/dp_15 /* 15dp */"
        android:textStyle="bold"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_marginBottom="@dimen/dp_28 /* 28dp */"
        android:text="@string/want_video_line /* "Video Living" */"
        android:textDirection="locale"
        app:d_radius="@dimen/dp_27 /* 27dp */"
        app:drawableType="shape"
        app:endColor="#ffff595d"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toStartOf="@id/tv_voice_living"
        app:layout_constraintStart_toStartOf="parent"
        app:startColor="#ffffe86a" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/tv_voice_living"
        android:layout_width="@dimen/dp_140 /* 140dp */"
        android:layout_height="@dimen/dp_46 /* 46dp */"
        android:textSize="@dimen/dp_15 /* 15dp */"
        android:textStyle="bold"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:layout_marginBottom="@dimen/dp_28 /* 28dp */"
        android:text="@string/want_audio_line /* "Voice Living" */"
        android:textDirection="locale"
        app:d_radius="@dimen/dp_27 /* 27dp */"
        app:drawableType="shape"
        app:endColor="#ff683aff"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/tv_video_living"
        app:startColor="#ffe247ff" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</FrameLayout>
```

### `res/layout/dialog_lian_micro_apply.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom"
    android:background="@mipmap/bg_lian_micro_dialog_apply">
  <TextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_16 /* 16sp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginTop="12dp"
      android:text="@string/connect_to_anchor /* "Guest living" */"
      android:layout_marginStart="@dimen/dp_25 /* 25dp */" />
  <TextView
      android:id="@id/tv_room_lian_micro_online_num"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginTop="13dp"
      android:layout_marginEnd="@dimen/dp_26 /* 26dp */"
      android:layout_alignParentEnd="true" />
  <ImageView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="57dp"
      android:src="@mipmap/ic_lian_micro_dialog_apply"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <TextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="@color/color_999999 /* #FF999999 */"
      android:layout_marginTop="130dp"
      android:text="@string/send_connect_apply /* "Start living with host" */"
      android:layout_centerHorizontal="true" />
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="162dp"
      android:layout_centerHorizontal="true">
    <TextView
        android:id="@id/btn_room_lian_micro_video"
        android:layout_width="149dp"
        android:layout_height="@dimen/dp_54 /* 54dp */"
        android:textSize="@dimen/dp_13 /* 13dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:background="@mipmap/ic_lian_micro_dialog_apply_btn_video"
        android:paddingBottom="@dimen/dp_5 /* 5dp */"
        android:text="@string/want_video_line /* "Video Living" */" />
    <TextView
        android:id="@id/btn_room_lian_micro_audio"
        android:layout_width="149dp"
        android:layout_height="@dimen/dp_54 /* 54dp */"
        android:textSize="@dimen/dp_13 /* 13dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:gravity="center"
        android:background="@mipmap/ic_lian_micro_dialog_apply_btn_audio"
        android:paddingBottom="@dimen/dp_5 /* 5dp */"
        android:text="@string/want_audio_line /* "Voice Living" */" />
  </LinearLayout>
</RelativeLayout>
```

### `res/layout/dialog_lian_micro_close.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="@mipmap/bg_lian_micro_dialog_close">
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_16 /* 16sp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginTop="12dp"
      android:text="@string/connect_to_anchor /* "Guest living" */"
      android:layout_marginStart="@dimen/dp_25 /* 25dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="61dp"
      android:src="@mipmap/ic_lian_micro_dialog_close"
      android:layout_centerHorizontal="true"
      android:contentDescription="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_content"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="@color/color_999999 /* #FF999999 */"
      android:layout_marginTop="10dp"
      android:layout_marginBottom="30dp"
      android:text="@string/anchor_reject_connect_line /* "Host does not accept guest living" */"
      android:layout_below="@id/iv_micro"
      android:layout_centerHorizontal="true" />
</RelativeLayout>
```

### `res/layout/dialog_lian_micro_wait.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:background="@color/transparent /* #00000000 */">
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:background="@mipmap/bg_lian_micro_dialog_wait"
      android:layout_marginTop="@dimen/dp_25 /* 25dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_lian_micro_avatar"
      android:layout_width="@dimen/dp_81 /* 81dp */"
      android:layout_height="@dimen/dp_81 /* 81dp */"
      android:src="@mipmap/ic_default_avatar"
      android:scaleType="centerCrop"
      android:layout_centerHorizontal="true" />
  <LinearLayout
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:gravity="center_vertical"
      android:orientation="horizontal"
      android:layout_marginTop="100dp"
      android:layout_centerHorizontal="true">
    <com.opensource.svgaplayer.SVGAImageView
        android:layout_width="14dp"
        android:layout_height="8dp"
        android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
        app:autoPlay="true"
        app:clearsAfterDetached="true"
        app:clearsAfterStop="true"
        app:loopCount="0"
        app:source="linkMic/inlianmicroleft.svga" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/tv_content"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="18sp"
        android:textColor="@color/color_333333 /* #FF333333 */"
        android:text="@string/apply_connecting_audio /* "Applying" */" />
    <com.opensource.svgaplayer.SVGAImageView
        android:layout_width="14dp"
        android:layout_height="8dp"
        android:layout_marginStart="@dimen/dp_3 /* 3dp */"
        app:autoPlay="true"
        app:clearsAfterDetached="true"
        app:clearsAfterStop="true"
        app:loopCount="0"
        app:source="linkMic/inlianmicroright.svga" />
  </LinearLayout>
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/btn_room_lian_micro_cancel"
      android:layout_width="198dp"
      android:layout_height="58dp"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center_horizontal"
      android:background="@mipmap/ic_lian_micro_dialog_wait_btn"
      android:paddingTop="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="145dp"
      android:text="@string/cancel_apply /* "Cancel" */"
      android:layout_centerHorizontal="true" />
</RelativeLayout>
```

### `res/layout/dialog_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:tag="layout/dialog_micro_apply_list_0"
    android:background="@drawable/bg_micro_apply_list">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_header_bg"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:background="@drawable/bg_micro_apply_list_header"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_num"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="15sp"
      android:textColor="#ff333333"
      android:layout_marginTop="6dp"
      android:text="@string/link_to_micro_member_count /* "Apply member: %d" */"
      android:layout_marginStart="19dp"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_header_bg" />
  <androidx.appcompat.widget.SwitchCompat
      android:id="@id/switch_micro"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:background="@null"
      android:layout_marginTop="@dimen/dp_3 /* 3dp */"
      android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_header_bg" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="13sp"
      android:textColor="#ff333333"
      android:text="@string/link_to_micro /* "Guest live" */"
      android:layout_marginEnd="8dp"
      app:layout_constraintBottom_toBottomOf="@id/switch_micro"
      app:layout_constraintEnd_toStartOf="@id/switch_micro"
      app:layout_constraintTop_toTopOf="@id/switch_micro" />
  <androidx.recyclerview.widget.RecyclerView
      android:id="@id/rv_apply_list"
      android:layout_width="match_parent"
      android:layout_height="300dp"
      android:layout_marginTop="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_num" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="16sp"
      android:textColor="#ffffffff"
      android:layout_marginTop="15dp"
      android:text="@string/link_micro_list /* "Guest live" */"
      android:layout_marginStart="20dp"
      app:layout_constraintStart_toStartOf="@id/iv_header_bg"
      app:layout_constraintTop_toTopOf="@id/iv_header_bg" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_micro_apply_connecting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_72 /* 72dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_shut_down"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:contentDescription="@null"
      android:layout_marginEnd="30dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:srcCompat="@mipmap/icon_micro_shut_down" />
  <com.wooya.mobile.ui.widget.view.CircleImageView
      android:id="@id/civ_avatar"
      android:layout_width="@dimen/dp_44 /* 44dp */"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:padding="@dimen/dp_half /* 0.5dp */"
      android:layout_marginBottom="@dimen/dp_1 /* 1dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_type"
      app:layout_constraintEnd_toEndOf="@id/iv_type"
      app:layout_constraintStart_toStartOf="@id/iv_type"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="#ffffa641"
      app:strokeWidth="@dimen/dp_1 /* 1dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="16sp"
      android:textColor="#ff333333"
      android:ellipsize="end"
      android:maxLines="1"
      android:layout_marginStart="8dp"
      android:layout_marginEnd="8dp"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_status"
      app:layout_constraintEnd_toStartOf="@id/iv_shut_down"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/civ_avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_connecting"
      android:layout_width="@dimen/dp_4 /* 4dp */"
      android:layout_height="@dimen/dp_4 /* 4dp */"
      android:background="@drawable/bg_micro_connecting_tips"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/tv_status"
      app:layout_constraintStart_toStartOf="@id/tv_nick"
      app:layout_constraintTop_toTopOf="@id/tv_status" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_status"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff9e9e9e"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:text="@string/connecting_live /* "is Living" */"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toEndOf="@id/iv_connecting"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_type"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_shut_down"
      app:layout_constraintStart_toStartOf="parent"
      app:srcCompat="@mipmap/icon_video" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_micro_apply_normal.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="72dp">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_accept"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:contentDescription="@null"
      android:layout_marginEnd="15dp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:srcCompat="@mipmap/icon_micro_accept" />
  <com.wooya.mobile.ui.widget.view.CircleImageView
      android:id="@id/civ_avatar"
      android:layout_width="41dp"
      android:layout_height="41dp"
      android:layout_marginBottom="1dp"
      android:src="@mipmap/ic_default_avatar"
      app:layout_constraintBottom_toBottomOf="@id/iv_type"
      app:layout_constraintEnd_toEndOf="@id/iv_type"
      app:layout_constraintStart_toStartOf="@id/iv_type"
      app:strokeColor="@null" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="16sp"
      android:textColor="#ff333333"
      android:ellipsize="end"
      android:maxLines="1"
      android:textDirection="locale"
      android:layout_marginStart="8dp"
      android:layout_marginEnd="8dp"
      app:layout_constrainedWidth="true"
      app:layout_constraintBottom_toTopOf="@id/tv_status"
      app:layout_constraintEnd_toStartOf="@id/iv_reject"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/civ_avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_status"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff9e9e9e"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="@id/tv_nick"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_type"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:contentDescription="@null"
      android:layout_marginStart="26dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_accept"
      app:layout_constraintStart_toStartOf="parent"
      app:srcCompat="@mipmap/icon_video" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:contentDescription="@null"
      android:layout_marginEnd="8dp"
      app:layout_constraintBottom_toBottomOf="@id/iv_accept"
      app:layout_constraintEnd_toStartOf="@id/iv_accept"
      app:layout_constraintTop_toTopOf="@id/iv_accept"
      app:srcCompat="@mipmap/icon_micro_reject" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_party_mode_detail_seat_bt.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.juxiao.androidx.widget.DrawableTextView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/dp_30 /* 30dp */"
    android:textSize="@dimen/dp_14 /* 14dp */"
    android:gravity="center"
    android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
    android:layout_marginRight="@dimen/dp_15 /* 15dp */"
    android:minWidth="@dimen/dp_70 /* 70dp */"
    android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
    app:angle="TOP_BOTTOM"
    app:d_radius="@dimen/dp_8 /* 8dp */"
    app:drawableType="gradient" />
```

### `res/layout/layout_audio_mic_normal.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/clBg0"
      android:layout_width="match_parent"
      android:layout_height="wrap_content" />
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicHorizontalScrollView
      android:id="@id/hsl"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:scrollbars="0x0"
      android:fillViewport="true"
      android:overScrollMode="never">
    <androidx.constraintlayout.motion.widget.MotionLayout
        android:id="@id/ml"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:clipChildren="true"
        android:clipToPadding="true"
        app:layoutDescription="@xml/scene_audio_mic">
      <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
          android:id="@id/amv0"
          android:layout_width="@dimen/dp_112 /* 112dp */"
          android:layout_height="137dp"
          android:visibility="gone"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toBottomOf="parent" />
    </androidx.constraintlayout.motion.widget.MotionLayout>
  </com.wooya.mobile.room.avroom.widget.micro.view.AudioMicHorizontalScrollView>
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/clBg1"
      android:layout_width="match_parent"
      android:layout_height="wrap_content" />
  <FrameLayout
      android:id="@id/flGame"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/mic_audio_game_height /* 72dp */">
    <com.wooya.mobile.ui.sud.ludo.view.RoomLudoGameView
        android:id="@id/roomLudoGameView"
        android:layout_width="match_parent"
        android:layout_height="407dp"
        android:transformPivotY="407dp" />
  </FrameLayout>
</merge>
```

### `res/layout/layout_audio_mic_pk.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.motion.widget.MotionLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/ml"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:clipChildren="false"
    android:clipToPadding="false"
    app:layoutDescription="@xml/scene_audio_pk">
  <androidx.legacy.widget.Space
      android:id="@id/sp_top"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_116 /* 116dp */"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/sp_pk_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_50 /* 50dp */"
      app:layout_constraintTop_toTopOf="@id/sp_left" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_pk_title"
      android:layout_width="@dimen/dp_375 /* 375dp */"
      android:layout_height="@dimen/dp_104 /* 104dp */"
      android:layout_marginTop="@dimen/dp_88 /* 88dp */"
      android:src="@mipmap/ic_audio_pk_room_title"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.LtRImageView
      android:id="@id/iv_left_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:src="@mipmap/ic_audio_pk_red_bg"
      android:scaleType="fillCenter"
      app:layout_constraintBottom_toBottomOf="@id/sp_left"
      app:layout_constraintEnd_toEndOf="@id/sp_left"
      app:layout_constraintStart_toStartOf="@id/sp_left"
      app:layout_constraintTop_toTopOf="@id/sp_left"
      app:strokeColor="@null" />
  <com.wooya.mobile.ui.widget.view.LtRImageView
      android:id="@id/iv_right_bg"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:src="@mipmap/ic_audio_pk_green_bg"
      android:scaleType="fillCenter"
      app:layout_constraintBottom_toBottomOf="@id/sp_right"
      app:layout_constraintEnd_toEndOf="@id/sp_right"
      app:layout_constraintStart_toStartOf="@id/sp_right"
      app:layout_constraintTop_toTopOf="@id/sp_right"
      app:strokeColor="@null" />
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicPkHalfSpace
      android:id="@id/sp_left"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_28 /* 28dp */"
      app:layout_constraintBottom_toBottomOf="@id/cl_mic_left"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sp_top" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/cl_mic_left"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="@id/sp_left"
      app:layout_constraintStart_toStartOf="@id/sp_left"
      app:layout_constraintTop_toTopOf="@id/sp_left">
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv0"
        android:layout_width="60dp"
        android:layout_height="84dp"
        android:layout_marginTop="@dimen/dp_1 /* 1dp */"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv1"
        app:layout_constraintStart_toStartOf="@id/amv1"
        app:layout_constraintTop_toTopOf="parent" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv1"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv2"
        app:layout_constraintHorizontal_chainStyle="spread"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/amv0" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv2"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/amv1"
        app:layout_constraintTop_toTopOf="@id/amv1" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv3"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv1"
        app:layout_constraintStart_toStartOf="@id/amv1"
        app:layout_constraintTop_toBottomOf="@id/amv1" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv4"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv2"
        app:layout_constraintStart_toStartOf="@id/amv2"
        app:layout_constraintTop_toBottomOf="@id/amv2" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv5"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv3"
        app:layout_constraintStart_toStartOf="@id/amv3"
        app:layout_constraintTop_toBottomOf="@id/amv3" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv6"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv4"
        app:layout_constraintStart_toStartOf="@id/amv4"
        app:layout_constraintTop_toBottomOf="@id/amv4" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv7"
        android:layout_width="45dp"
        android:layout_height="74dp"
        android:layout_marginTop="@dimen/dp_10 /* 10dp */"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv8"
        app:layout_constraintHorizontal_chainStyle="spread"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/amv5" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv8"
        android:layout_width="45dp"
        android:layout_height="74dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv9"
        app:layout_constraintStart_toEndOf="@id/amv7"
        app:layout_constraintTop_toTopOf="@id/amv7" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv9"
        android:layout_width="45dp"
        android:layout_height="74dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/amv8"
        app:layout_constraintTop_toTopOf="@id/amv7" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicPkHalfSpace
      android:id="@id/sp_right"
      android:layout_width="wrap_content"
      android:layout_height="0dp"
      android:layout_marginStart="@dimen/dp_7 /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/cl_mic_right"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintHorizontal_weight="1"
      app:layout_constraintTop_toTopOf="@id/sp_left" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/cl_mic_right"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      app:layout_constraintEnd_toEndOf="@id/sp_right"
      app:layout_constraintStart_toStartOf="@id/sp_right"
      app:layout_constraintTop_toTopOf="@id/sp_right">
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv10"
        android:layout_width="60dp"
        android:layout_height="84dp"
        android:layout_marginTop="@dimen/dp_1 /* 1dp */"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv12"
        app:layout_constraintStart_toStartOf="@id/amv12"
        app:layout_constraintTop_toTopOf="parent" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv11"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv12"
        app:layout_constraintHorizontal_chainStyle="spread"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/amv10" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv12"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/amv11"
        app:layout_constraintTop_toTopOf="@id/amv11" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv13"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv11"
        app:layout_constraintStart_toStartOf="@id/amv11"
        app:layout_constraintTop_toBottomOf="@id/amv11" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv14"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv12"
        app:layout_constraintStart_toStartOf="@id/amv12"
        app:layout_constraintTop_toBottomOf="@id/amv12" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv15"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv13"
        app:layout_constraintStart_toStartOf="@id/amv13"
        app:layout_constraintTop_toBottomOf="@id/amv13" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv16"
        android:layout_width="60dp"
        android:layout_height="84dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="@id/amv14"
        app:layout_constraintStart_toStartOf="@id/amv14"
        app:layout_constraintTop_toBottomOf="@id/amv14" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv17"
        android:layout_width="45dp"
        android:layout_height="74dp"
        android:layout_marginTop="@dimen/dp_10 /* 10dp */"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv18"
        app:layout_constraintHorizontal_chainStyle="spread"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/amv15" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv18"
        android:layout_width="45dp"
        android:layout_height="74dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toStartOf="@id/amv19"
        app:layout_constraintStart_toEndOf="@id/amv17"
        app:layout_constraintTop_toTopOf="@id/amv17" />
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicView
        android:id="@id/amv19"
        android:layout_width="45dp"
        android:layout_height="74dp"
        app:amv_pk="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/amv18"
        app:layout_constraintTop_toTopOf="@id/amv17" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_pk_rank"
      android:layout_width="@dimen/dp_36 /* 36dp */"
      android:layout_height="@dimen/dp_36 /* 36dp */"
      android:src="@mipmap/ic_audio_pk_room_rank"
      android:layout_marginStart="@dimen/dp_4 /* 4dp */"
      app:layout_constraintStart_toStartOf="@id/sp_left"
      app:layout_constraintTop_toBottomOf="@id/sp_top" />
  <com.wooya.mobile.ui.widget.view.LtRImageView
      andro
```

### `res/layout/layout_dialog_invite_up_micro_waiting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:background="@drawable/shape_white_r_16"
    android:layout_marginLeft="@dimen/dp_30 /* 30dp */"
    android:layout_marginRight="@dimen/dp_30 /* 30dp */"
    android:layout_marginHorizontal="@dimen/dp_30 /* 30dp */">
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_content"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/color_333333 /* #FF333333 */"
      android:layout_marginLeft="@dimen/dp_50 /* 50dp */"
      android:layout_marginTop="@dimen/dp_36 /* 36dp */"
      android:layout_marginRight="@dimen/dp_50 /* 50dp */"
      android:text="@string/invited_up_micro_tips /* "You were invited to live, do you agree to join Multi-live?" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_50 /* 50dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="@dimen/dp_128 /* 128dp */"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textColor="@color/color_ffb0b0b0 /* #FFB0B0B0 */"
      android:gravity="center"
      android:layout_marginTop="@dimen/dp_26 /* 26dp */"
      android:layout_marginBottom="@dimen/dp_26 /* 26dp */"
      android:text="@string/invite_up_micro_reject /* "Reject %1$s" */"
      android:textDirection="locale"
      android:layout_marginVertical="@dimen/dp_26 /* 26dp */"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_confirm"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_content"
      app:solidColor="#fff7f2f2" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_confirm"
      android:layout_width="@dimen/dp_128 /* 128dp */"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:text="@string/connect /* "Connect" */"
      android:textDirection="locale"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:endColor="@color/color_fff52863 /* #FFF52863 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_reject"
      app:layout_constraintTop_toBottomOf="@id/tv_content"
      app:startColor="@color/color_ffff6d51 /* #FFFF6D51 */" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_dialog_multi_micro_apply.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom">
  <androidx.constraintlayout.widget.ConstraintLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_400 /* 400dp */"
      android:layout_gravity="bottom">
    <com.juxiao.androidx.widget.DrawableTextView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:drawableType="shape"
        app:leftTopRadius="@dimen/dp_18 /* 18dp */"
        app:rightTopRadius="@dimen/dp_18 /* 18dp */" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_title"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:src="@mipmap/ic_multi_micro_apply_title"
        android:scaleType="fillCenter"
        android:adjustViewBounds="true"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_seats_settings"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
        android:src="@mipmap/ic_multi_micro_apply_setting"
        android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
        app:layout_constraintBottom_toBottomOf="@id/iv_title"
        app:layout_constraintEnd_toEndOf="@id/iv_title"
        app:layout_constraintTop_toTopOf="@id/iv_title" />
    <com.wooya.mobile.ui.widget.magicindicator.MagicIndicator
        android:id="@id/magic_indicator"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_40 /* 40dp */"
        android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
        android:layout_marginStart="@dimen/dp_10 /* 10dp */"
        app:layout_constraintBottom_toBottomOf="@id/iv_title"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="@id/iv_title" />
    <com.wooya.mobile.ui.widget.viewpager.RtlViewPagerFixed
        android:id="@id/viewpager"
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_0 /* 0dp */"
        android:overScrollMode="never"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/iv_title" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</FrameLayout>
```

### `res/layout/layout_dialog_multi_micro_settings.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom"
    android:tag="layout/layout_dialog_multi_micro_settings_0"
    android:minHeight="@dimen/dp_250 /* 250dp */">
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:leftTopRadius="@dimen/dp_18 /* 18dp */"
      app:rightTopRadius="@dimen/dp_18 /* 18dp */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_title"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_multi_micro_apply_title"
      android:scaleType="fillCenter"
      android:adjustViewBounds="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seats_settings_close"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:src="@mipmap/ic_multi_free_micro_window_close"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_title"
      app:layout_constraintEnd_toEndOf="@id/iv_title"
      app:layout_constraintTop_toTopOf="@id/iv_title" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/setting /* "Setting" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_title"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_title" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_save"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_46 /* 46dp */"
      android:textSize="@dimen/dp_15 /* 15dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_39 /* 39dp */"
      android:layout_marginRight="@dimen/dp_39 /* 39dp */"
      android:layout_marginBottom="@dimen/dp_28 /* 28dp */"
      android:text="@string/save /* "Save" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_39 /* 39dp */"
      app:d_radius="@dimen/dp_27 /* 27dp */"
      app:drawableType="shape"
      app:endColor="@color/color_ffff4a72 /* #FFFF4A72 */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:startColor="@color/color_ffff7a7a /* #FFFF7A7A */" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_four"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_four_normal"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_four_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_four_seats /* "4 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_four"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_four"
      app:layout_constraintStart_toStartOf="@id/iv_seat_four" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_six"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_six_normal"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintEnd_toStartOf="@id/iv_seat_nine"
      app:layout_constraintStart_toEndOf="@id/iv_seat_four" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_six_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_six_seats /* "6 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_six"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_six"
      app:layout_constraintStart_toStartOf="@id/iv_seat_six" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_seat_nine"
      android:layout_width="@dimen/dp_100 /* 100dp */"
      android:layout_height="@dimen/dp_90 /* 90dp */"
      android:layout_marginBottom="@dimen/dp_31 /* 31dp */"
      android:src="@mipmap/ic_multi_micro_seat_nine_normal"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/dt_save"
      app:layout_constraintEnd_toEndOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seat_nine_name"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ffb1b1b1 /* #FFB1B1B1 */"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:text="@string/live_prepare_nine_seats /* "9 seats" */"
      android:textDirection="locale"
      app:layout_constraintBottom_toBottomOf="@id/iv_seat_nine"
      app:layout_constraintEnd_toEndOf="@id/iv_seat_nine"
      app:layout_constraintStart_toStartOf="@id/iv_seat_nine" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_seats_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:layout_marginTop="@dimen/dp_42 /* 42dp */"
      android:layout_marginBottom="@dimen/dp_18 /* 18dp */"
      android:text="@string/room_seat /* "Room Seat" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/iv_seat_four"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_auto_tips" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_free_micro_switch"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginTop="@dimen/dp_33 /* 33dp */"
      android:src="@mipmap/ic_multi_free_micro_close"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_title" />
  <androidx.legacy.widget.Space
      android:id="@id/space"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toBottomOf="@id/iv_free_micro_switch"
      app:layout_constraintStart_toStartOf="@id/tv_seats_title"
      app:layout_constraintTop_toTopOf="@id/iv_free_micro_switch" />
  <androidx.appcompat.widget.AppCompatTextView
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textStyle="bold"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:text="@string/automatically_connect /* "Automatically Connect" */"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/space"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_auto_tips"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="#ff9e9e9e"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:text="@string/the_audience_in_your_room_can_connect_freely /* "The audience in your room can connect freely" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      android:layout_marginEnd="@dimen/dp_40 /* 40dp */"
      app:layout_constraintEnd_toStartOf="@id/iv_free_micro_switch"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/space" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_empty_micro_apply_list.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="300dp">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_apply_default"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      app:layout_constraintBottom_toTopOf="@id/tv_micro_apply_default"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:srcCompat="@drawable/icon_micro_apply_default" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_micro_apply_default"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="12sp"
      android:textColor="#ff999999"
      android:layout_marginTop="20dp"
      android:layout_marginBottom="8dp"
      android:text="@string/has_no_people_start_link_to_micro /* "0 member applying" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_micro_apply_default" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_micro_user_info.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="171dp"
    android:layout_height="@dimen/dp_50 /* 50dp */">
  <View
      android:id="@id/iv_bg"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_micro_user_info_0"
      android:background="@drawable/shape_trans_r_90"
      android:layout_marginStart="@dimen/dp_11 /* 11dp */"
      android:layout_marginEnd="@dimen/dp_11 /* 11dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_custom_bg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_micro_user_info_1"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.CircleImageView
      android:id="@id/avatar"
      android:layout_width="@dimen/dp_36 /* 36dp */"
      android:layout_height="@dimen/dp_36 /* 36dp */"
      android:tag="layout/layout_micro_user_info_2"
      android:layout_centerVertical="true"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_12 /* 12dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:strokeColor="@null" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_headwear"
      android:layout_width="@dimen/dp_49 /* 49dp */"
      android:layout_height="@dimen/dp_49 /* 49dp */"
      android:tag="layout/layout_micro_user_info_3"
      android:visibility="gone"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/avatar"
      app:layout_constraintStart_toStartOf="@id/avatar"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/sp_wear"
      android:layout_width="@dimen/dp_49 /* 49dp */"
      android:layout_height="@dimen/dp_49 /* 49dp */"
      android:tag="layout/layout_micro_user_info_4"
      android:contentDescription="@null"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/avatar"
      app:layout_constraintStart_toStartOf="@id/avatar"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.CustomSvgaView
      android:id="@id/svga_wear"
      android:layout_width="@dimen/dp_49 /* 49dp */"
      android:layout_height="@dimen/dp_49 /* 49dp */"
      android:tag="layout/layout_micro_user_info_5"
      android:visibility="gone"
      android:contentDescription="@null"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/avatar"
      app:layout_constraintStart_toStartOf="@id/avatar"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_noble_frame"
      android:layout_width="@dimen/dp_12 /* 12dp */"
      android:layout_height="@dimen/dp_12 /* 12dp */"
      android:tag="layout/layout_micro_user_info_6"
      android:visibility="gone"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/avatar"
      app:layout_constraintStart_toStartOf="@id/avatar" />
  <com.tongdaxing.xchat_core.view.VipNameView
      android:id="@id/tv_nick"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="marquee"
      android:gravity="start"
      android:tag="layout/layout_micro_user_info_7"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:lines="1"
      android:singleLine="true"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_id"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintStart_toEndOf="@id/avatar"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:layout_goneMarginEnd="@dimen/dp_12 /* 12dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_id"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="start"
      android:tag="layout/layout_micro_user_info_8"
      android:layout_marginTop="@dimen/dp_2 /* 2dp */"
      android:lines="1"
      android:singleLine="true"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintStart_toEndOf="@id/avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick"
      app:layout_goneMarginEnd="@dimen/dp_12 /* 12dp */" />
  <com.wooya.mobile.ui.widget.view.VipIdView
      android:id="@id/tv_id_vip"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:tag="layout/layout_micro_user_info_9"
      android:visibility="gone"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      app:layout_constrainedWidth="true"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintHorizontal_bias="0"
      app:layout_constraintStart_toEndOf="@id/avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_follow"
      android:layout_width="@dimen/dp_22 /* 22dp */"
      android:layout_height="@dimen/dp_22 /* 22dp */"
      android:tag="layout/layout_micro_user_info_10"
      android:visibility="gone"
      android:src="@drawable/selector_room_video_attention_btn"
      android:scaleType="fillCenter"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_18 /* 18dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</merge>
```

### `res/layout/layout_multi_micro_apply_list_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_65 /* 65dp */">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_42 /* 42dp */"
      android:layout_height="@dimen/dp_42 /* 42dp */"
      android:layout_marginStart="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_video_media"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_6 /* 6dp */"
      android:paddingTop="@dimen/dp_2 /* 2dp */"
      android:paddingRight="@dimen/dp_6 /* 6dp */"
      android:paddingBottom="@dimen/dp_2 /* 2dp */"
      android:visibility="gone"
      android:text="@string/video /* "Video" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_6 /* 6dp */"
      android:paddingVertical="@dimen/dp_2 /* 2dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="#ffff595d"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_avatar"
      app:startColor="#ffffe86a" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_audio_media"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_9 /* 9dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_6 /* 6dp */"
      android:paddingTop="@dimen/dp_2 /* 2dp */"
      android:paddingRight="@dimen/dp_6 /* 6dp */"
      android:paddingBottom="@dimen/dp_2 /* 2dp */"
      android:visibility="gone"
      android:text="@string/voice /* "Voice" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_6 /* 6dp */"
      android:paddingVertical="@dimen/dp_2 /* 2dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:endColor="#ff683aff"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_avatar"
      app:startColor="#ffe247ff" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="@dimen/dp_120 /* 120dp */"
      android:layout_height="wrap_content"
      android:textColor="@color/color_CC333333 /* #CC333333 */"
      android:ellipsize="end"
      android:lines="1"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      android:layout_marginEnd="@dimen/dp_40 /* 40dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_media"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_media"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_11 /* 11dp */"
      android:textColor="@color/color_ff9e9e9e /* #FF9E9E9E */"
      android:lines="1"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_10 /* 10dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintStart_toEndOf="@id/iv_avatar"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_reject"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="#fffa606a"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_5 /* 5dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_5 /* 5dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/reject /* "Reject" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_5 /* 5dp */"
      app:d_radius="@dimen/dp_20 /* 20dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/tv_connect"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/transparent /* #00000000 */"
      app:strikeColor="#fffa5b72"
      app:strikeWidth="@dimen/dp_half /* 0.5dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_connect"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_5 /* 5dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_5 /* 5dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/connect /* "Connect" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_5 /* 5dp */"
      app:d_radius="@dimen/dp_20 /* 20dp */"
      app:drawableType="shape"
      app:endColor="#fff97270"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="#fffa7c62" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_cancel"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_13 /* 13dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingTop="@dimen/dp_5 /* 5dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:paddingBottom="@dimen/dp_5 /* 5dp */"
      android:visibility="gone"
      android:minWidth="@dimen/dp_60 /* 60dp */"
      android:text="@string/cancel /* "Cancel" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_20 /* 20dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      android:paddingVertical="@dimen/dp_5 /* 5dp */"
      app:d_radius="@dimen/dp_20 /* 20dp */"
      app:drawableType="shape"
      app:endColor="#fff97270"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:startColor="#fffa7c62" />
  <View
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_half /* 0.5dp */"
      android:background="@color/color_ffececec /* #FFECECEC */"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/layout_video_micro_guest.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/layout_video_micro_guest_0">
  <androidx.cardview.widget.CardView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:background="@color/transparent /* #00000000 */"
      android:layout_margin="1px"
      android:elevation="@dimen/dp_0 /* 0dp */"
      app:cardBackgroundColor="@color/transparent /* #00000000 */"
      app:cardCornerRadius="@dimen/dp_8 /* 8dp */"
      app:cardElevation="@dimen/dp_0 /* 0dp */">
    <androidx.constraintlayout.widget.ConstraintLayout
        android:id="@id/cl_video_micro_guest"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <androidx.appcompat.widget.AppCompatImageView
          android:id="@id/iv_room_video_micro_guest_avatar_bg"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:scaleType="centerCrop"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <FrameLayout
          android:id="@id/fl_guest"
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <com.wooya.mobile.room.avroom.widget.micro.VipMicroWaveView
          android:id="@id/wave_view"
          android:layout_width="@dimen/dp_80 /* 80dp */"
          android:layout_height="@dimen/dp_80 /* 80dp */"
          app:layout_constraintBottom_toBottomOf="@id/iv_room_video_micro_guest_avatar"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="@id/iv_room_video_micro_guest_avatar"
          app:wave_color="@color/white_alpha_20 /* #33FFFFFF */" />
      <com.wooya.mobile.ui.widget.view.CircleImageView
          android:id="@id/iv_room_video_micro_guest_avatar"
          android:layout_width="@dimen/dp_52 /* 52dp */"
          android:layout_height="@dimen/dp_52 /* 52dp */"
          android:src="@mipmap/icon_connecting"
          android:scaleType="centerCrop"
          android:contentDescription="@null"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent"
          app:strokeColor="@null" />
      <com.juxiao.androidx.widget.DrawableTextView
          android:id="@id/iv_name_bg"
          android:layout_width="match_parent"
          android:layout_height="22dp"
          android:visibility="gone"
          android:contentDescription="@null"
          app:angle="TOP_BOTTOM"
          app:drawableType="shape"
          app:endColor="#ffb84a59"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:startColor="#00bd49ff" />
      <TextView
          android:id="@id/tv_room_video_micro_guest_name"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_10 /* 10dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:ellipsize="end"
          android:gravity="center"
          android:visibility="gone"
          android:layout_marginBottom="5dp"
          android:maxLines="1"
          android:layout_marginStart="@dimen/dp_11 /* 11dp */"
          android:layout_marginEnd="@dimen/dp_11 /* 11dp */"
          app:layout_constrainedWidth="true"
          app:layout_constraintBottom_toTopOf="@id/tv_room_video_micro_guest_name_tips"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_goneMarginBottom="@dimen/dp_5 /* 5dp */" />
      <TextView
          android:id="@id/tv_room_video_micro_guest_name_tips"
          android:layout_width="wrap_content"
          android:layout_height="wrap_content"
          android:textSize="@dimen/dp_10 /* 10dp */"
          android:textColor="@color/white /* #FFFFFFFF */"
          android:gravity="center"
          android:visibility="gone"
          android:layout_marginLeft="@dimen/dp_5 /* 5dp */"
          android:layout_marginRight="@dimen/dp_5 /* 5dp */"
          android:layout_marginBottom="5dp"
          android:layout_marginHorizontal="@dimen/dp_5 /* 5dp */"
          app:layout_constrainedWidth="true"
          app:layout_constraintBottom_toBottomOf="parent"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintStart_toStartOf="parent" />
      <ImageView
          android:id="@id/iv_mic_mute"
          android:layout_width="@dimen/dp_18 /* 18dp */"
          android:layout_height="@dimen/dp_18 /* 18dp */"
          android:background="@mipmap/bg_video_micro_guest_disable_mic"
          android:visibility="gone"
          android:src="@mipmap/ic_video_micro_guest_disable_mic"
          android:contentDescription="@null"
          app:layout_constraintStart_toStartOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
      <ImageView
          android:id="@id/btn_room_video_micro_guest_down_mic"
          android:layout_width="@dimen/dp_18 /* 18dp */"
          android:layout_height="@dimen/dp_18 /* 18dp */"
          android:background="@mipmap/bg_video_micro_guest_down_mic"
          android:padding="@dimen/dp_5 /* 5dp */"
          android:visibility="gone"
          android:src="@mipmap/ic_video_micro_guest_down_mic"
          android:contentDescription="@null"
          app:layout_constraintEnd_toEndOf="parent"
          app:layout_constraintTop_toTopOf="parent" />
    </androidx.constraintlayout.widget.ConstraintLayout>
  </androidx.cardview.widget.CardView>
  <com.wooya.mobile.ui.widget.view.GradientBgView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:focusable="false"
      android:clickable="false"
      app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
      app:gbv_endColor="#ffb84a59"
      app:gbv_radius="@dimen/dp_8 /* 8dp */"
      app:gbv_startColor="#ffbb6531" />
</FrameLayout>
```

### `res/layout/layout_widget_multi_audio_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicVpLayout
      android:id="@id/audioMicVpLayout"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
  <androidx.constraintlayout.widget.ConstraintLayout
      android:id="@id/content_info"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_64 /* 64dp */"
      android:maxWidth="@dimen/dp_218 /* 218dp */"
      android:minWidth="@dimen/dp_160 /* 160dp */"
      android:layout_alignParentTop="true"
      android:layout_alignParentStart="true">
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/tv_info_content"
        android:layout_width="@dimen/dp_0 /* 0dp */"
        android:layout_height="@dimen/dp_42 /* 42dp */"
        android:src="@drawable/bg_room_audio_owner_head"
        android:scaleType="fillCenter"
        android:layout_marginStart="@dimen/dp_16 /* 16dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:solidColor="@color/black_transparent_20 /* #33000000 */" />
    <androidx.legacy.widget.Space
        android:id="@id/sp_avatar"
        android:layout_width="@dimen/dp_64 /* 64dp */"
        android:layout_height="@dimen/dp_64 /* 64dp */"
        android:layout_gravity="center"
        android:layout_marginStart="@dimen/dp_4 /* 4dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_seat"
        android:layout_width="@dimen/dp_82 /* 82dp */"
        android:layout_height="@dimen/dp_82 /* 82dp */"
        android:visibility="gone"
        android:scaleType="fitStart"
        app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
        app:layout_constraintEnd_toEndOf="@id/sp_avatar"
        app:layout_constraintStart_toStartOf="@id/sp_avatar"
        app:layout_constraintTop_toTopOf="@id/sp_avatar" />
    <FrameLayout
        android:id="@id/fl_avatar"
        android:layout_width="@dimen/dp_64 /* 64dp */"
        android:layout_height="@dimen/dp_64 /* 64dp */"
        android:layout_marginStart="@dimen/dp_5 /* 5dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent">
      <com.wooya.mobile.room.avroom.widget.micro.SvgaMicroWaveView
          android:id="@id/svga_wave"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:layout_gravity="center" />
      <com.wooya.mobile.room.avroom.widget.micro.VipMicroWaveView
          android:id="@id/wave_view"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:layout_gravity="center" />
      <com.wooya.mobile.ui.widget.view.CircleImageView
          android:id="@id/iv_avatar"
          android:layout_width="@dimen/dp_42 /* 42dp */"
          android:layout_height="@dimen/dp_42 /* 42dp */"
          android:layout_gravity="center"
          android:src="@drawable/nim_avatar_default"
          app:strokeColor="@null" />
      <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
          android:id="@id/iv_headwear"
          android:layout_width="@dimen/dp_56 /* 56dp */"
          android:layout_height="@dimen/dp_56 /* 56dp */"
          android:layout_gravity="center"
          android:visibility="gone" />
      <com.wooya.mobile.ui.widget.view.CustomSvgaView
          android:id="@id/svga_wear"
          android:layout_width="@dimen/dp_56 /* 56dp */"
          android:layout_height="@dimen/dp_56 /* 56dp */"
          android:layout_gravity="center"
          android:visibility="gone"
          app:clearsAfterDetached="true"
          app:clearsAfterStop="true" />
      <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
          android:id="@id/ivGaming"
          android:layout_width="18dp"
          android:layout_height="18dp"
          android:layout_gravity="bottom|center_horizontal"
          android:visibility="gone"
          android:layout_marginBottom="@dimen/dp_4 /* 4dp */"
          android:src="@mipmap/ic_mic_gaming" />
      <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
          android:id="@id/ivLeader"
          android:layout_width="17dp"
          android:layout_height="17dp"
          android:visibility="gone"
          android:layout_marginTop="11dp"
          android:src="@mipmap/ic_mic_leader"
          android:layout_marginStart="11dp" />
      <com.wooya.mobile.ui.widget.view.RoomFaceImageView
          android:id="@id/iv_face_frame"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:layout_gravity="center"
          android:scaleType="fitStart" />
      <com.wooya.mobile.ui.widget.view.RoomFaceSvgaView
          android:id="@id/svga_face_frame"
          android:layout_width="@dimen/dp_64 /* 64dp */"
          android:layout_height="@dimen/dp_64 /* 64dp */"
          android:layout_gravity="center"
          android:scaleType="fitStart"
          app:loopCount="1" />
    </FrameLayout>
    <com.wooya.mobile.ui.widget.view.CircleImageView
        android:id="@id/iv_cover"
        android:layout_width="@dimen/dp_46 /* 46dp */"
        android:layout_height="@dimen/dp_46 /* 46dp */"
        android:visibility="gone"
        android:layout_marginStart="@dimen/dp_17 /* 17dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent"
        app:strokeColor="@null" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_online_state"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:visibility="gone"
        android:layout_marginTop="@dimen/dp_8 /* 8dp */"
        android:src="@mipmap/ic_owner_offline_state"
        android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
        app:layout_constraintEnd_toEndOf="@id/sp_avatar"
        app:layout_constraintTop_toTopOf="@id/sp_avatar" />
    <com.tongdaxing.xchat_core.view.VipNameView
        android:id="@id/tv_room_title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_16 /* 16dp */"
        android:textStyle="bold"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:ellipsize="marquee"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:layout_marginTop="@dimen/dp_3 /* 3dp */"
        android:minWidth="@dimen/dp_55 /* 55dp */"
        android:text="@string/app_name /* "Ligo Live" */"
        android:singleLine="true"
        android:includeFontPadding="false"
        android:drawablePadding="@dimen/dp_8 /* 8dp */"
        android:marqueeRepeatLimit="-1"
        android:textDirection="locale"
        android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
        app:autoSizeMaxTextSize="@dimen/dp_16 /* 16dp */"
        app:autoSizeMinTextSize="@dimen/dp_14 /* 14dp */"
        app:autoSizeTextType="uniform"
        app:layout_constrainedWidth="true"
        app:layout_constraintEnd_toStartOf="@id/iv_follow"
        app:layout_constraintHorizontal_bias="0"
        app:layout_constraintStart_toEndOf="@id/sp_avatar"
        app:layout_constraintTop_toTopOf="@id/tv_info_content"
        app:layout_goneMarginEnd="@dimen/dp_20 /* 20dp */" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_follow"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:visibility="gone"
        android:src="@mipmap/ic_video_room_focus"
        android:scaleType="fillCenter"
        android:contentDescription="@null"
        android:layout_marginEnd="@dimen/dp_12 /* 12dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatTextView
        android:id="@id/tv_room_uid"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_10 /* 10dp */"
        android:textColor="#ffd0bde5"
        android:layout_marginBottom="@dimen/dp_4 /* 4dp */"
        android:text="ID:000000"
        android:includeFontPadding="false"
        android:textDirection="locale"
        app:layout_constraintBottom_toBottomOf="@id/tv_info_content"
        app:layout_constraintStart_toEndOf="@id/sp_avatar" />
    <com.wooya.mobile.ui.widget.view.VipIdView
        android:id="@id/tv_room_uid_vip"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_18 /* 18dp */"
        android:visibility="gone"
        android:layout_marginBottom="@dimen/dp_3 /* 3dp */"
        android:includeFontPadding="false"
        app:layout_constrainedWidth="true"
        app:layout_constraintBottom_toBottomOf="@id/tv_info_content"
        app:layout_constraintEnd_toStartOf="@id/iv_follow"
        app:layout_constraintHorizontal_bias="0"
        app:layout_constraintStart_toEndOf="@id/sp_avatar" />
  </androidx.constraintlayout.widget.ConstraintLayout>
  <com.wooya.mobile.ui.widget.view.LowSizeChangeTextView
      android:id="@id/tv_contribute_num"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_22 /* 22dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bg_33000000_c15"
      android:layout_marginTop="@dimen/dp_64 /* 64dp */"
      android:minWidth="@dimen/dp_55 /* 55dp */"
      android:text="0"
      android:lines="1"
      android:drawablePadding="@dimen/dp_10 /* 10dp */"
      android:drawableStart="@mipmap/ic_audio_room_diamond"
      android:textDirection="locale"
      android:paddingStart="@dimen/dp_10 /* 10dp */"
      android:paddingEnd="@dimen/dp_14 /* 14dp */"
      android:layout_marginStart="@dimen/dp_16 /* 16dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_hour"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_22 /* 22dp */"
      android:textSize="@dimen/dp_14 /* 14dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@drawable/bg_33000000_c15"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:layout_marginTop="@dimen/dp_64 /* 64dp */"
      android:minWidth="@dimen/dp_70 /* 70dp */"
      android:text="50+"
      android:drawablePadding="@dimen/dp_4 /* 4dp */"
      android:drawableStart="@mipmap/ic__audio_room_hour"
      android:drawableEnd="@drawable/bitmap_ic_room_video_contribute"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_toEndOf="@id/tv_contribute_num"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_room_share"
      android:layout_width="@dimen/dp_20 /* 20dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_17 /* 17dp */"
      android:src="@mipmap/ic_audio_room_notice"
      android:layout_marginEnd="@dimen/dp_16 /* 16dp */"
      android:layout_toStartOf="@id/iv_operate" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_operate"
      android:layout_width="@dimen/dp_20 /* 20dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_17 /* 17dp */"
      android:src="@mipmap/icon_room_action"
      android:layout_marginEnd="@dimen/dp_16 /* 16dp */"
      android:layout_alignParentEnd="true" />
  <com.wooya.mobile.room.roomlevel.view.RoomCardMiniView
      android:id="@id/iv_room_card"
      android:layout_width="@dimen/dp_20 /* 20dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_17 /* 17dp */"
      android:src="@mipmap/icon_room_notice"
      android:layout_marginEnd="@dimen/dp_16 /* 16dp */"
      android:layout_toStartOf="@id/iv_ro
```

### `res/layout/layout_widget_pk_micro_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:background="@color/video_micro_view_bg /* #FF303430 */">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_blur_avatar"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_pk_micro_item_0"
      android:visibility="gone"
      android:scaleType="centerCrop" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_1"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar, tv_nick, tv_competitor" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="@dimen/dp_70 /* 70dp */"
      android:tag="layout/layout_widget_pk_micro_item_2"
      android:padding="@dimen/dp_half /* 0.5dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_nick"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:layout_constraintVertical_chainStyle="packed"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="@color/white /* #FFFFFFFF */"
      app:strokeWidth="@dimen/dp_1 /* 1dp */" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="center_horizontal"
      android:tag="layout/layout_widget_pk_micro_item_3"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:lines="1"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_competitor"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_competitor"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_16 /* 16dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center_horizontal"
      android:tag="layout/layout_widget_pk_micro_item_4"
      android:layout_marginLeft="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_20 /* 20dp */"
      android:text="@string/pk_competitor /* "PK competitor" */"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_20 /* 20dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_background"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_5"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_background, iv_background_state" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_background"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_pk_micro_item_6"
      android:scaleType="centerCrop" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_background_state"
      android:layout_width="@dimen/dp_56 /* 56dp */"
      android:layout_height="@dimen/dp_61 /* 61dp */"
      android:tag="layout/layout_widget_pk_micro_item_7"
      android:src="@mipmap/ic_room_slave_anchor_level"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_detail"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_8"
      android:visibility="gone"
      app:constraint_referenced_ids="dt_background, iv_detail_avatar, tv_detail_nick, iv_follow" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_background"
      android:layout_width="@dimen/dp_95 /* 95dp */"
      android:layout_height="@dimen/dp_26 /* 26dp */"
      android:tag="layout/layout_widget_pk_micro_item_9"
      android:layout_marginTop="@dimen/dp_8 /* 8dp */"
      android:layout_marginBottom="@dimen/dp_11 /* 11dp */"
      android:layout_marginStart="@dimen/dp_8 /* 8dp */"
      android:layout_marginEnd="@dimen/dp_10 /* 10dp */"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/black_transparent_30 /* #4D000000 */" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_detail_avatar"
      android:layout_width="@dimen/dp_16 /* 16dp */"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:tag="layout/layout_widget_pk_micro_item_10"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintStart_toStartOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_detail_nick"
      android:layout_width="@dimen/dp_0 /* 0dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:tag="layout/layout_widget_pk_micro_item_11"
      android:layout_marginLeft="@dimen/dp_3 /* 3dp */"
      android:layout_marginRight="@dimen/dp_3 /* 3dp */"
      android:lines="1"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:layout_marginHorizontal="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintEnd_toStartOf="@id/iv_follow"
      app:layout_constraintStart_toEndOf="@id/iv_detail_avatar"
      app:layout_constraintTop_toTopOf="@id/dt_background"
      app:layout_constraintVertical_chainStyle="packed" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_follow"
      android:layout_width="@dimen/dp_20 /* 20dp */"
      android:layout_height="@dimen/dp_20 /* 20dp */"
      android:tag="layout/layout_widget_pk_micro_item_12"
      android:src="@drawable/selector_room_video_attention_btn"
      android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
      app:layout_constraintBottom_toBottomOf="@id/dt_background"
      app:layout_constraintEnd_toEndOf="@id/dt_background"
      app:layout_constraintTop_toTopOf="@id/dt_background" />
  <com.wooya.mobile.room.avroom.widget.pk.PkContributeView
      android:id="@id/rv_left_list"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:orientation="horizontal"
      android:tag="layout/layout_widget_pk_micro_item_13"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:overScrollMode="never"
      android:layout_marginStart="@dimen/dp_1 /* 1dp */"
      app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:pk_gravity="START" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_result_left"
      android:layout_width="@dimen/dp_50 /* 50dp */"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:tag="layout/layout_widget_pk_micro_item_14"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_2 /* 2dp */"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toTopOf="@id/rv_left_list"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_result_right"
      android:layout_width="@dimen/dp_50 /* 50dp */"
      android:layout_height="@dimen/dp_50 /* 50dp */"
      android:tag="layout/layout_widget_pk_micro_item_15"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_2 /* 2dp */"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_5 /* 5dp */"
      app:layout_constraintBottom_toTopOf="@id/rv_right_list"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.wooya.mobile.room.avroom.widget.pk.PkContributeView
      android:id="@id/rv_right_list"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_44 /* 44dp */"
      android:orientation="horizontal"
      android:tag="layout/layout_widget_pk_micro_item_16"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_9 /* 9dp */"
      android:overScrollMode="never"
      android:layout_marginEnd="@dimen/dp_1 /* 1dp */"
      app:layoutManager="androidx.recyclerview.widget.LinearLayoutManager"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:pk_gravity="END" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_micro_state"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:tag="layout/layout_widget_pk_micro_item_17"
      android:padding="@dimen/dp_6 /* 6dp */"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_2 /* 2dp */"
      android:src="@mipmap/ic_solo_room_pk_open_mic"
      android:layout_marginEnd="@dimen/dp_9 /* 9dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toBottomOf="@id/dt_background" />
</merge>
```

### `res/layout/layout_widget_room_game_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_default_background"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_room_game_micro_0"
      android:src="@drawable/bg_room_audio_default"
      android:scaleType="centerCrop"
      android:contentDescription="@null" />
  <ViewFlipper
      android:id="@id/view_flipper"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:tag="layout/layout_widget_room_game_micro_1"
      android:visibility="gone"
      android:inAnimation="@anim/anim_fade_in"
      android:outAnimation="@anim/anim_fade_out"
      android:flipInterval="5000"
      android:contentDescription="@null" />
</merge>
```

### `res/layout/list_item_guest_micro.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:clipChildren="false"
    android:clipToPadding="false">
  <androidx.legacy.widget.Space
      android:id="@id/sp_wave"
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/sp_headwear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/sp_wave"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/sp_wave"
      app:layout_constraintStart_toStartOf="@id/sp_wave"
      app:layout_constraintTop_toTopOf="@id/sp_wave"
      app:layout_constraintWidth_percent="0.875" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/up_image"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintTop_toTopOf="@id/sp_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/lock_image"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintTop_toTopOf="@id/sp_avatar" />
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/avatar"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintTop_toTopOf="@id/sp_avatar"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="@null" />
  <androidx.legacy.widget.Space
      android:id="@id/sp_avatar"
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:layout_constraintBottom_toBottomOf="@id/sp_wave"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/sp_wave"
      app:layout_constraintStart_toStartOf="@id/sp_wave"
      app:layout_constraintTop_toTopOf="@id/sp_wave"
      app:layout_constraintWidth_percent="0.65" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_mic_gender"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:visibility="gone"
      android:layout_alignBottom="@id/sp_wave"
      android:alpha="0.9"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintTop_toTopOf="@id/sp_avatar" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_mic_position"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_8 /* 8dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:includeFontPadding="false"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar" />
  <com.wooya.mobile.ui.widget.view.GradientBgView
      android:id="@id/iv_border"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:gbv_angle="90"
      app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
      app:gbv_circle="true"
      app:gbv_style="stroke"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintTop_toTopOf="@id/sp_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_headwear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/sp_headwear"
      app:layout_constraintEnd_toEndOf="@id/sp_headwear"
      app:layout_constraintStart_toStartOf="@id/sp_headwear"
      app:layout_constraintTop_toTopOf="@id/sp_headwear" />
  <com.wooya.mobile.ui.widget.view.CustomSvgaView
      android:id="@id/svga_wear"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="@id/sp_headwear"
      app:layout_constraintEnd_toEndOf="@id/sp_headwear"
      app:layout_constraintStart_toStartOf="@id/sp_headwear"
      app:layout_constraintTop_toTopOf="@id/sp_headwear" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_noble_frame"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:visibility="gone"
      android:scaleType="fillCenter"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintStart_toStartOf="@id/sp_avatar"
      app:layout_constraintWidth_percent="0.3" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/mute_image"
      android:layout_width="@dimen/dp_15 /* 15dp */"
      android:layout_height="@dimen/dp_15 /* 15dp */"
      android:background="@drawable/icon_room_mute_micro"
      android:visibility="invisible"
      app:layout_constraintBottom_toBottomOf="@id/sp_avatar"
      app:layout_constraintEnd_toEndOf="@id/sp_avatar" />
  <com.tongdaxing.xchat_core.view.VipNameView
      android:id="@id/nick"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="marquee"
      android:gravity="center"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:layout_marginLeft="@dimen/dp_10 /* 10dp */"
      android:layout_marginRight="@dimen/dp_10 /* 10dp */"
      android:lines="1"
      android:singleLine="true"
      android:includeFontPadding="false"
      android:layout_below="@id/sp_wave"
      android:alpha="0.6"
      android:layout_marginHorizontal="@dimen/dp_10 /* 10dp */"
      app:autoSizeMaxTextSize="@dimen/dp_10 /* 10dp */"
      app:autoSizeMinTextSize="@dimen/dp_8 /* 8dp */"
      app:autoSizeTextType="uniform"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/sp_wave" />
  <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicCharmTextView
      android:id="@id/charm_tv"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:visibility="invisible"
      app:amctv_background="@drawable/bg_audio_mic_charm"
      app:amctv_backgroundPaddingBottom="@dimen/dp_1 /* 1dp */"
      app:amctv_backgroundPaddingLeft="@dimen/dp_5 /* 5dp */"
      app:amctv_backgroundPaddingRight="@dimen/dp_5 /* 5dp */"
      app:amctv_backgroundPaddingTop="@dimen/dp_1 /* 1dp */"
      app:amctv_prefixDrawable="@mipmap/mic_glamour"
      app:amctv_prefixGap="@dimen/dp_2 /* 2dp */"
      app:amctv_textColor="@color/white /* #FFFFFFFF */"
      app:amctv_textSize="10sp"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/multi_normal_micro_item.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/multi_normal_micro_item_0"
    android:padding="@dimen/dp_half /* 0.5dp */"
    android:layoutDirection="0">
  <FrameLayout
      android:id="@id/video_container"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:background="@color/transparent /* #00000000 */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.legacy.widget.Space
      android:id="@id/space"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/up_image"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_up_micro"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/lock_image"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      android:src="@mipmap/ic_room_lock_micro"
      android:contentDescription="@null"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_loading"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_transition, iv_avatar" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_transition"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.CircleImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_56 /* 56dp */"
      android:layout_height="@dimen/dp_56 /* 56dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:strokeColor="@null" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_headwear"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="@dimen/dp_70 /* 70dp */"
      android:visibility="gone"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.opensource.svgaplayer.SVGAImageView
      android:id="@id/svga_wear"
      android:layout_width="@dimen/dp_70 /* 70dp */"
      android:layout_height="@dimen/dp_70 /* 70dp */"
      android:visibility="gone"
      app:clearsAfterDetached="true"
      app:clearsAfterStop="true"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_background"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_avatar_background, iv_background_state" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_avatar_background"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_background_state"
      android:layout_width="@dimen/dp_56 /* 56dp */"
      android:layout_height="@dimen/dp_61 /* 61dp */"
      android:src="@mipmap/ic_room_slave_anchor_level"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.constraintlayout.widget.Group
      android:id="@id/group_info"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      app:constraint_referenced_ids="iv_info_mask, tv_nick, tv_diamond_count" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_info_mask"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:src="@mipmap/ic_multi_micro_item_mask"
      android:scaleType="fillCenter"
      android:adjustViewBounds="true"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_nick"
      android:layout_width="match_parent"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textStyle="bold"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:ellipsize="end"
      android:gravity="left"
      android:layout_marginLeft="@dimen/dp_6 /* 6dp */"
      android:layout_marginRight="@dimen/dp_6 /* 6dp */"
      android:layout_marginBottom="@dimen/dp_4 /* 4dp */"
      android:lines="1"
      android:singleLine="true"
      android:includeFontPadding="false"
      android:layout_marginHorizontal="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toTopOf="@id/tv_diamond_count"
      app:layout_constraintEnd_toStartOf="@id/rv_contribute"
      app:layout_constraintStart_toStartOf="@id/tv_diamond_count" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_diamond_count"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_8 /* 8dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginBottom="@dimen/dp_6 /* 6dp */"
      android:drawablePadding="@dimen/dp_2 /* 2dp */"
      android:drawableStart="@mipmap/ic_rank_list_item_diamond"
      android:textDirection="locale"
      android:layout_marginStart="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintStart_toStartOf="parent" />
  <com.wooya.mobile.room.avroom.widget.multi.MultiContributeView
      android:id="@id/rv_contribute"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_16 /* 16dp */"
      android:orientation="horizontal"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_6 /* 6dp */"
      android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_close_micro_state"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:src="@mipmap/ic_multi_micro_item_close_micro"
      android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.MultiMicVoiceView
      android:id="@id/iv_micro_dynamic"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:visibility="gone"
      android:layout_marginTop="@dimen/dp_4 /* 4dp */"
      android:src="@drawable/multi_micro_dynamic"
      android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
      android:id="@id/iv_face_frame"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:scaleType="centerInside"
      android:layout_centerHorizontal="true"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar"
      app:layout_constraintWidth_percent="0.75" />
  <com.wooya.mobile.ui.widget.view.RoomFaceSvgaView
      android:id="@id/svga_face_frame"
      android:layout_width="0dp"
      android:layout_height="0dp"
      android:scaleType="fitStart"
      android:layout_centerHorizontal="true"
      app:layout_constraintBottom_toBottomOf="@id/iv_avatar"
      app:layout_constraintDimensionRatio="1"
      app:layout_constraintEnd_toEndOf="@id/iv_avatar"
      app:layout_constraintStart_toStartOf="@id/iv_avatar"
      app:layout_constraintTop_toTopOf="@id/iv_avatar"
      app:layout_constraintWidth_percent="0.75"
      app:loopCount="1" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_strike"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      android:visibility="gone"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/space"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="@color/transparent /* #00000000 */"
      app:strikeColor="@color/color_ffff4a72 /* #FFFF4A72 */"
      app:strikeWidth="@dimen/dp_half /* 0.5dp */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_host_tab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_6 /* 6dp */"
      android:paddingTop="@dimen/dp_2 /* 2dp */"
      android:paddingRight="@dimen/dp_6 /* 6dp */"
      android:paddingBottom="@dimen/dp_2 /* 2dp */"
      android:visibility="gone"
      android:text="@string/host /* "Host" */"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_6 /* 6dp */"
      android:paddingVertical="@dimen/dp_2 /* 2dp */"
      app:drawableType="shape"
      app:endColor="@color/color_ffff7a7a /* #FFFF7A7A */"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:rightBottomRadius="@dimen/dp_4 /* 4dp */"
      app:startColor="@color/color_ffff4a72 /* #FFFF4A72 */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/dt_guest_tab"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_10 /* 10dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_12 /* 12dp */"
      android:paddingTop="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_12 /* 12dp */"
      android:paddingBottom="@dimen/dp_4 /* 4dp */"
      android:visibility="gone"
      android:includeFontPadding="false"
      android:textDirection="locale"
      android:paddingHorizontal="@di
```

### `res/layout/view_stub_micro_info_view.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.wooya.mobile.room.avroom.widget.link.MicroUserInfoView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="@dimen/dp_46 /* 46dp */"
    android:maxWidth="@dimen/dp_170 /* 170dp */"
    android:minWidth="@dimen/dp_140 /* 140dp */" />
```

### `res/layout/layout_audio_pk_progress_bar.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="@dimen/dp_212 /* 212dp */"
    android:layout_height="wrap_content"
    app:layoutDescription="@xml/scene_audio_pk_progress_bar"
    app:motionProgress="0.5">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_bg"
      android:layout_width="match_parent"
      android:layout_height="30dp"
      android:tag="layout/layout_audio_pk_progress_bar_0"
      android:src="@mipmap/ic_audio_pk_room_progress_bg"
      android:scaleType="fillCenter"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <FrameLayout
      android:id="@id/fl_punish"
      android:layout_width="0dp"
      android:layout_height="@dimen/dp_19 /* 19dp */"
      android:tag="layout/layout_audio_pk_progress_bar_1"
      android:clipChildren="true"
      android:clipToPadding="true"
      android:layout_marginLeft="@dimen/dp_4 /* 4dp */"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:layout_marginRight="@dimen/dp_4 /* 4dp */"
      android:layout_marginHorizontal="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_bg">
    <FrameLayout android:layout_width="wrap_content" android:layout_height="wrap_content">
      <com.opensource.svgaplayer.SVGAImageView
          android:id="@id/svga_progress_punish"
          android:layout_width="208dp"
          android:layout_height="@dimen/dp_19 /* 19dp */"
          android:layout_gravity="center"
          android:scaleType="fillCenter" />
    </FrameLayout>
  </FrameLayout>
  <FrameLayout
      android:id="@id/fl_left"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:tag="layout/layout_audio_pk_progress_bar_2"
      android:clipChildren="true"
      android:clipToPadding="true"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:layout_marginStart="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="@id/gl_pg"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="@id/iv_bg">
    <FrameLayout android:layout_width="wrap_content" android:layout_height="wrap_content">
      <com.opensource.svgaplayer.SVGAImageView
          android:id="@id/svga_progress_left"
          android:layout_width="208dp"
          android:layout_height="@dimen/dp_19 /* 19dp */"
          android:layout_gravity="end"
          android:scaleType="fillCenter" />
    </FrameLayout>
  </FrameLayout>
  <FrameLayout
      android:id="@id/fl_right"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:tag="layout/layout_audio_pk_progress_bar_3"
      android:clipChildren="true"
      android:clipToPadding="true"
      android:layout_marginTop="@dimen/dp_5 /* 5dp */"
      android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="@id/gl_pg"
      app:layout_constraintTop_toTopOf="@id/iv_bg">
    <FrameLayout android:layout_width="wrap_content" android:layout_height="wrap_content">
      <com.opensource.svgaplayer.SVGAImageView
          android:id="@id/svga_progress_right"
          android:layout_width="208dp"
          android:layout_height="@dimen/dp_19 /* 19dp */"
          android:layout_gravity="start"
          android:scaleType="fillCenter" />
    </FrameLayout>
  </FrameLayout>
  <androidx.constraintlayout.widget.Guideline
      android:id="@id/gl_pg"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:orientation="vertical"
      android:tag="layout/layout_audio_pk_progress_bar_4"
      app:layout_constraintGuide_percent="0.5" />
  <com.wooya.mobile.ui.widget.view.VapAnimView
      android:id="@id/iv_center_progress"
      android:layout_width="150dp"
      android:layout_height="67dp"
      android:tag="layout/layout_audio_pk_progress_bar_5"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/gl_pg"
      app:layout_constraintStart_toStartOf="@id/gl_pg"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_center_progress2"
      android:layout_width="73dp"
      android:layout_height="0dp"
      android:tag="layout/layout_audio_pk_progress_bar_6"
      android:visibility="gone"
      android:src="@mipmap/ic_audio_pk_room_progress_center"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintDimensionRatio="222:228"
      app:layout_constraintEnd_toEndOf="@id/gl_pg"
      app:layout_constraintStart_toStartOf="@id/gl_pg"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_left"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="10sp"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center_vertical"
      android:tag="layout/layout_audio_pk_progress_bar_7"
      android:text="0"
      android:layout_marginStart="@dimen/dp_7 /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_bg"
      app:layout_constraintStart_toStartOf="@id/iv_bg"
      app:layout_constraintTop_toTopOf="@id/iv_bg" />
  <TextView
      android:id="@id/tv_right"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="10sp"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center_vertical"
      android:tag="layout/layout_audio_pk_progress_bar_8"
      android:text="0"
      android:layout_marginEnd="@dimen/dp_7 /* 7dp */"
      app:layout_constraintBottom_toBottomOf="@id/iv_bg"
      app:layout_constraintEnd_toEndOf="@id/iv_bg"
      app:layout_constraintTop_toTopOf="@id/iv_bg" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/tv_settled"
      android:layout_width="138dp"
      android:layout_height="@dimen/dp_30 /* 30dp */"
      android:textSize="@dimen/sp_12 /* 12sp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:tag="layout/layout_audio_pk_progress_bar_9"
      android:background="@mipmap/ic_audio_pk_result_has_settled"
      android:paddingLeft="@dimen/dp_35 /* 35dp */"
      android:paddingRight="@dimen/dp_35 /* 35dp */"
      android:visibility="gone"
      android:text="@string/room_audio_pk_has_settled /* "Settled" */"
      android:paddingHorizontal="@dimen/dp_35 /* 35dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
</merge>
```

### `res/layout/layout_game_room_bottom_view.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="@dimen/dp_56 /* 56dp */"
    android:gravity="center_vertical">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/icon_room_send_msg"
      android:layout_width="@dimen/dp_38 /* 38dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_game_room_bottom_view_0"
      android:src="@mipmap/ic_room_msg"
      android:contentDescription="@null"
      android:layout_marginStart="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/rl_room_operate"
      android:layout_width="@dimen/dp_38 /* 38dp */"
      android:layout_height="@dimen/dp_38 /* 38dp */"
      android:tag="layout/layout_game_room_bottom_view_1"
      android:background="@mipmap/ic_room_video_more"
      android:contentDescription="@null"
      android:layout_marginEnd="@dimen/dp_15 /* 15dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_room_msg_mark"
      android:layout_width="@dimen/dp_8 /* 8dp */"
      android:layout_height="@dimen/dp_8 /* 8dp */"
      android:tag="layout/layout_game_room_bottom_view_2"
      android:visibility="gone"
      android:src="@mipmap/ic_room_msg_mark"
      android:contentDescription="@null"
      app:layout_constraintEnd_toEndOf="@id/rl_room_operate"
      app:layout_constraintTop_toTopOf="@id/rl_room_operate" />
</merge>
```

### `res/layout/layout_widget_rank_room_top.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content">
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
      android:id="@id/tv_nike"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="14sp"
      android:textColor="#ffffffff"
      android:ellipsize="marquee"
      android:gravity="center"
      android:tag="layout/layout_widget_rank_room_top_0"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:focusable="true"
      android:focusableInTouchMode="true"
      android:maxWidth="@dimen/dp_70 /* 70dp */"
      android:lines="1"
      android:singleLine="true"
      android:includeFontPadding="false"
      android:layout_centerHorizontal="true"
      android:marqueeRepeatLimit="-1"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toStartOf="@id/iv_country"
      app:layout_constraintHorizontal_chainStyle="packed"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_country"
      android:layout_width="@dimen/dp_21 /* 21dp */"
      android:layout_height="@dimen/dp_14 /* 14dp */"
      android:tag="layout/layout_widget_rank_room_top_1"
      android:scaleType="centerCrop"
      app:layout_constraintBottom_toBottomOf="@id/tv_nike"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toEndOf="@id/tv_nike"
      app:layout_constraintTop_toTopOf="@id/tv_nike" />
  <com.wooya.mobile.ui.widget.view.BlingImageView
      android:id="@id/iv_badge1"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_21 /* 21dp */"
      android:tag="layout/layout_widget_rank_room_top_2"
      android:scaleType="fitStart"
      android:adjustViewBounds="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_nike" />
  <com.wooya.mobile.ui.widget.view.BlingImageView
      android:id="@id/iv_badge2"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_21 /* 21dp */"
      android:tag="layout/layout_widget_rank_room_top_3"
      android:scaleType="fitStart"
      android:adjustViewBounds="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_badge1" />
  <androidx.appcompat.widget.AppCompatTextView
      android:id="@id/tv_diamond_count"
      android:layout_width="wrap_content"
      android:layout_height="@dimen/dp_18 /* 18dp */"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff68"
      android:gravity="center"
      android:tag="layout/layout_widget_rank_room_top_4"
      android:background="@drawable/bg_rank_tv_diamond_count"
      android:paddingLeft="@dimen/dp_4 /* 4dp */"
      android:paddingRight="@dimen/dp_4 /* 4dp */"
      android:minWidth="@dimen/dp_70 /* 70dp */"
      android:drawableStart="@mipmap/ic_rank_list_item_diamond"
      android:drawableEnd="@mipmap/ic_rank_contribute_upgrade"
      android:textDirection="locale"
      android:paddingHorizontal="@dimen/dp_4 /* 4dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_badge2" />
</merge>
```

### `res/layout/activity_room_select_mic_bg.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_select_mic_bg_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasLine="true"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:title="@string/room_settings_room_mic_bg /* "Room mic style" */" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/tv_custom"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:paddingLeft="@dimen/dp_15 /* 15dp */"
      android:paddingTop="@dimen/dp_6 /* 6dp */"
      android:paddingRight="@dimen/dp_15 /* 15dp */"
      android:paddingBottom="@dimen/dp_6 /* 6dp */"
      android:visibility="gone"
      android:layout_marginBottom="@dimen/dp_8 /* 8dp */"
      android:text="@string/save /* "Save" */"
      android:textDirection="locale"
      android:layout_marginEnd="@dimen/dp_11 /* 11dp */"
      android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
      android:paddingVertical="@dimen/dp_6 /* 6dp */"
      app:d_radius="@dimen/dp_20 /* 20dp */"
      app:drawableType="shape"
      app:endColor="@color/color_ffff5284 /* #FFFF5284 */"
      app:layout_constraintBottom_toBottomOf="@id/toolbar"
      app:layout_constraintEnd_toEndOf="parent"
      app:startColor="@color/color_ffff7e73 /* #FFFF7E73 */" />
  <com.tongdaxing.erban.libcommon.common.widget.StatusLayout
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_0 /* 0dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintTop_toBottomOf="@id/toolbar">
    <com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout
        android:id="@id/srl_base_refresh"
        android:layout_width="match_parent"
        android:layout_height="match_parent">
      <LinearLayout
          android:layout_width="match_parent"
          android:layout_height="match_parent"
          android:orientation="vertical">
        <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
            android:id="@id/tv_tip"
            android:layout_width="match_parent"
            android:layout_height="40dp"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="#ffff495c"
            android:gravity="center_vertical"
            android:background="#1aff495c"
            android:paddingLeft="@dimen/dp_16 /* 16dp */"
            android:paddingRight="@dimen/dp_16 /* 16dp */"
            android:text="@string/room_settings_room_mic_bg_set_tip /* "Your current room level is %s, you can set the style of the mike!" */"
            android:paddingHorizontal="@dimen/dp_16 /* 16dp */" />
        <androidx.recyclerview.widget.RecyclerView
            android:id="@id/rv_base_list"
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:padding="@dimen/dp_6 /* 6dp */"
            android:layout_weight="1"
            android:overScrollMode="never" />
      </LinearLayout>
    </com.tongdaxing.erban.libcommon.common.widget.refresh.SSPullToRefreshLayout>
  </com.tongdaxing.erban.libcommon.common.widget.StatusLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/activity_room_setting.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_setting_0">
  <com.juxiao.androidx.widget.AppToolBar
      android:id="@id/toolbar"
      style="@style/AppToolBar_style"
      app:hasRightTitle="true"
      app:rightTitle="@string/save /* "Save" */"
      app:rightTitleColor="@color/color_theme /* #FFFA5B72 */"
      app:rightTitleSize="@dimen/dp_17 /* 17dp */"
      app:title="@string/room_setting /* "Room setting" */" />
  <androidx.core.widget.NestedScrollView android:layout_width="match_parent" android:layout_height="match_parent">
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">
      <RelativeLayout
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:background="@color/white /* #FFFFFFFF */"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginTop="@dimen/dp_14 /* 14dp */"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/name_text"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textColor="@color/color_666666 /* #FF666666 */"
            android:text="@string/room_name /* "Room name" */"
            android:layout_centerVertical="true" />
        <androidx.appcompat.widget.AppCompatEditText
            android:id="@id/name_edit"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/text_color_primary /* #FF333333 */"
            android:textColorHint="@color/text_color_secondary /* #FF999999 */"
            android:background="@null"
            android:paddingLeft="@dimen/dp_15 /* 15dp */"
            android:paddingRight="@dimen/dp_15 /* 15dp */"
            android:hint="@string/please_set_room_title /* "Please set the room title" */"
            android:maxLength="30"
            android:textCursorDrawable="@null"
            android:layout_marginStart="15dp"
            android:layout_toEndOf="@id/name_text"
            android:paddingHorizontal="@dimen/dp_15 /* 15dp */" />
      </RelativeLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <RelativeLayout
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:background="@color/white /* #FFFFFFFF */"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/pwd_text"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="14dp"
            android:textColor="@color/color_666666 /* #FF666666 */"
            android:text="@string/password /* "Password" */"
            android:layout_centerVertical="true" />
        <androidx.appcompat.widget.AppCompatEditText
            android:id="@id/pwd_edit"
            android:layout_width="match_parent"
            android:layout_height="match_parent"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/text_color_primary /* #FF333333 */"
            android:textColorHint="@color/text_color_secondary /* #FF999999 */"
            android:background="@null"
            android:paddingLeft="@dimen/dp_15 /* 15dp */"
            android:paddingRight="@dimen/dp_15 /* 15dp */"
            android:hint="@string/please_set_room_password /* "Please set the room password" */"
            android:maxLength="8"
            android:inputType="number"
            android:textCursorDrawable="@null"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            android:layout_toEndOf="@id/pwd_text"
            android:paddingHorizontal="@dimen/dp_15 /* 15dp */" />
      </RelativeLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:layout_marginBottom="@dimen/dp_14 /* 14dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:id="@id/clAvatar"
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:background="@color/white /* #FFFFFFFF */"
          android:visibility="gone">
        <TextView
            android:id="@id/tvChangeAvatar"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="16sp"
            android:textColor="#ff333333"
            android:layout_marginTop="@dimen/dp_17 /* 17dp */"
            android:text="@string/room_set_avatar /* "Room Cover Display" */"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.google.android.material.imageview.ShapeableImageView
            android:id="@id/ivAvatar"
            android:layout_width="@dimen/dp_78 /* 78dp */"
            android:layout_height="@dimen/dp_78 /* 78dp */"
            android:layout_marginTop="@dimen/dp_7 /* 7dp */"
            android:layout_marginBottom="@dimen/dp_17 /* 17dp */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="@id/tvChangeAvatar"
            app:layout_constraintTop_toBottomOf="@id/tvChangeAvatar"
            app:shapeAppearance="@style/ShapeableImageViewCorner16Style" />
        <com.juxiao.androidx.widget.DrawableTextView
            android:id="@id/tvPreview"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:textSize="10sp"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:gravity="center"
            android:text="@string/preview /* "Preview" */"
            app:angle="TOP_BOTTOM"
            app:drawableType="gradient"
            app:endColor="#cc000000"
            app:layout_constraintBottom_toBottomOf="@id/ivAvatar"
            app:layout_constraintEnd_toEndOf="@id/ivAvatar"
            app:layout_constraintStart_toStartOf="@id/ivAvatar"
            app:leftBottomRadius="@dimen/dp_16 /* 16dp */"
            app:rightBottomRadius="@dimen/dp_16 /* 16dp */"
            app:startColor="#00000000" />
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="wrap_content"
            android:layout_height="@dimen/dp_60 /* 60dp */"
            android:textColor="@color/text_color_primary /* #FF333333 */"
            android:gravity="center_vertical"
            android:background="@color/white /* #FFFFFFFF */"
            android:paddingLeft="@dimen/dp_15 /* 15dp */"
            android:paddingRight="@dimen/dp_15 /* 15dp */"
            android:text="@string/change /* "Change" */"
            android:drawablePadding="10dp"
            android:drawableEnd="@drawable/arrow_right"
            android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
            app:layout_constraintBottom_toBottomOf="@id/ivAvatar"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/ivAvatar" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:id="@id/lineAvatar"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:visibility="gone" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bg_layout"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:background="@color/white /* #FFFFFFFF */"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_background /* "Theme" */"
          android:drawableEnd="@drawable/arrow_right"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */" />
      <View
          android:id="@id/line_bg"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <FrameLayout
          android:id="@id/fl_micro_mode"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:background="@color/white /* #FFFFFFFF */"
          android:visibility="gone">
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="match_parent"
            android:layout_height="@dimen/dp_60 /* 60dp */"
            android:textColor="@color/text_color_primary /* #FF333333 */"
            android:gravity="center_vertical"
            android:background="@color/white /* #FFFFFFFF */"
            android:paddingLeft="@dimen/dp_15 /* 15dp */"
            android:paddingRight="@dimen/dp_15 /* 15dp */"
            android:text="@string/room_mode /* "Room mode" */"
            android:drawableEnd="@drawable/arrow_right"
            android:paddingHorizontal="@dimen/dp_15 /* 15dp */" />
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_seats"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textStyle="bold"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:gravity="center_vertical"
            android:layout_gravity="end|center_vertical"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginEnd="@dimen/dp_38 /* 38dp */" />
      </FrameLayout>
      <View
          android:id="@id/line_mode"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:visibility="gone"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.appcompat.widget.AppCompatTextView
          android:id="@id/bt_mic_bg"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:textColor="@color/text_color_primary /* #FF333333 */"
          android:gravity="center_vertical"
          android:background="@color/white /* #FFFFFFFF */"
          android:paddingLeft="@dimen/dp_15 /* 15dp */"
          android:paddingRight="@dimen/dp_15 /* 15dp */"
          android:text="@string/room_settings_room_mic_bg /* "Room mic style" */"
          android:drawableEnd="@drawable/arrow_right"
          android:paddingHorizontal="@dimen/dp_15 /* 15dp */" />
      <View
          android:id="@id/line_mic"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_half /* 0.5dp */"
          android:background="@color/line_color /* #FFEEEEEE */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <RelativeLayout
          android:id="@id/rl_small_gift_effect"
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_60 /* 60dp */"
          android:background="@color/white /* #FFFFFFFF */">
        <TextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textColor="@color/text_color_primary /* #FF333333 */"
            android:text="@string/user_is_special_effects /* "Small gift special effects" */"
            android:layout_centerVertical="true"
            android:layout_marginStart="15dp" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_small_gift_effect"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:l
```

### `res/layout/activity_room_settings_audio_effect.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_settings_audio_effect_0"
    android:background="@color/white /* #FFFFFFFF */">
  <FrameLayout android:layout_width="match_parent" android:layout_height="wrap_content">
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_back"
        android:layout_width="@dimen/dp_48 /* 48dp */"
        android:layout_height="@dimen/dp_48 /* 48dp */"
        android:padding="@dimen/dp_12 /* 12dp */"
        android:src="@drawable/uilib_arrow_left"
        android:tint="@color/title_212121 /* #FF212121 */"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sbv" />
    <TextView
        android:id="@id/tv_title"
        android:layout_width="wrap_content"
        android:layout_height="48dp"
        android:textSize="@dimen/dp_18 /* 18dp */"
        android:textStyle="bold"
        android:textColor="@color/title_212121 /* #FF212121 */"
        android:gravity="center"
        android:layout_gravity="center"
        android:text="@string/room_voice_set_title /* "Sound Effects" */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sbv" />
  </FrameLayout>
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">
      <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="@dimen/dp_62 /* 62dp */">
        <com.juxiao.androidx.widget.DrawableTextView
            android:id="@id/tv_all_notices"
            android:layout_width="match_parent"
            android:layout_height="@dimen/dp_62 /* 62dp */"
            android:background="@color/color_fffcfcfc /* #FFFCFCFC */"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textStyle="bold"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:text="@string/room_voice_set_all /* "All Sound Effects" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
            app:layout_constraintStart_toStartOf="@id/tv_all_notices"
            app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_all_notices"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_1"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
            app:layout_constraintEnd_toEndOf="@id/tv_all_notices"
            app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_22 /* 22dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_room_entry_information"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:layout_marginTop="@dimen/dp_22 /* 22dp */"
            android:text="@string/room_voice_set_car /* "Ride Sound Effects" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sbCar"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_2"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="@id/tv_room_entry_information"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/tv_room_entry_information" />
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_room_entry_information_tips"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_12 /* 12dp */"
            android:textColor="@color/color_999999 /* #FF999999 */"
            android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
            android:layout_marginTop="@dimen/dp_12 /* 12dp */"
            android:layout_marginRight="@dimen/dp_15 /* 15dp */"
            android:text="@string/room_voice_set_car_tip /* "Turn on/off only applies to ride sound effects (excludes ride effects)" */"
            android:includeFontPadding="false"
            android:lineSpacingExtra="@dimen/dp_4 /* 4dp */"
            android:textDirection="locale"
            android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_22 /* 22dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_gift_effect"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:layout_marginTop="@dimen/dp_22 /* 22dp */"
            android:text="@string/room_voice_set_gift /* "Gift Sound Effects" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sbGift"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_3"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="@id/tv_gift_effect"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/tv_gift_effect" />
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_gift_effect_tips"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_12 /* 12dp */"
            android:textColor="@color/color_999999 /* #FF999999 */"
            android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
            android:layout_marginTop="@dimen/dp_12 /* 12dp */"
            android:layout_marginRight="@dimen/dp_15 /* 15dp */"
            android:text="@string/room_voice_set_gift_tip /* "Turn on/off only applies to gift sound effects (excludes gift effects)" */"
            android:includeFontPadding="false"
            android:lineSpacingExtra="@dimen/dp_4 /* 4dp */"
            android:textDirection="locale"
            android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_gift_effect" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_22 /* 22dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_gift_combo_sound"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:layout_marginTop="@dimen/dp_22 /* 22dp */"
            android:text="@string/gift_combo_sound /* "Gift-giving sound effects" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constrainedWidth="true"
            app:layout_constraintEnd_toStartOf="@id/sbGiftComboSound"
            app:layout_constraintHorizontal_bias="0"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sbGiftComboSound"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_4"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effec
```

### `res/layout/activity_room_settings_by_audience.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:tag="layout/activity_room_settings_by_audience_0"
    android:background="@color/white /* #FFFFFFFF */">
  <FrameLayout android:layout_width="match_parent" android:layout_height="wrap_content">
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_back"
        android:layout_width="@dimen/dp_48 /* 48dp */"
        android:layout_height="@dimen/dp_48 /* 48dp */"
        android:padding="@dimen/dp_12 /* 12dp */"
        android:src="@drawable/uilib_arrow_left"
        android:tint="@color/title_212121 /* #FF212121 */"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sbv" />
    <TextView
        android:id="@id/tv_title"
        android:layout_width="wrap_content"
        android:layout_height="48dp"
        android:textSize="@dimen/dp_18 /* 18dp */"
        android:textStyle="bold"
        android:textColor="@color/title_212121 /* #FF212121 */"
        android:gravity="center"
        android:layout_gravity="center"
        android:text="@string/room_more_my_effect /* "Personal effects" */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sbv" />
  </FrameLayout>
  <androidx.core.widget.NestedScrollView
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:fillViewport="true">
    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="vertical">
      <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="@dimen/dp_62 /* 62dp */">
        <com.juxiao.androidx.widget.DrawableTextView
            android:id="@id/tv_all_notices"
            android:layout_width="match_parent"
            android:layout_height="@dimen/dp_62 /* 62dp */"
            android:background="@color/color_fffcfcfc /* #FFFCFCFC */"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textStyle="bold"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:text="@string/room_settings_all_notices_title /* "All notifications" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
            app:layout_constraintStart_toStartOf="@id/tv_all_notices"
            app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_all_notices"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_1"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="@id/tv_all_notices"
            app:layout_constraintEnd_toEndOf="@id/tv_all_notices"
            app:layout_constraintTop_toTopOf="@id/tv_all_notices" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="@dimen/dp_62 /* 62dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:text="@string/room_settings_coin_return_notice /* "Lucky Gift Notification" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_coin_return_notice"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_2"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="@dimen/dp_62 /* 62dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:text="@string/room_settings_gift_announcement /* "Gift Announcement" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_gift_announcement"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_3"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="parent"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_22 /* 22dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_room_entry_information"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:layout_marginTop="@dimen/dp_22 /* 22dp */"
            android:text="@string/room_settings_entry_information /* "Room entry information" */"
            android:includeFontPadding="false"
            android:textDirection="locale"
            android:layout_marginStart="@dimen/dp_15 /* 15dp */"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toTopOf="parent" />
        <com.kyleduo.switchbutton.SwitchButton
            android:id="@id/sb_room_entry_information"
            style="@style/SwitchButtonStyle"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_16 /* 16dp */"
            android:textColor="@color/white /* #FFFFFFFF */"
            android:tag="binding_4"
            android:layout_marginEnd="@dimen/dp_3 /* 3dp */"
            app:kswBackColor="@color/selector_room_settings"
            app:kswTextAdjust="-2dp"
            app:kswTextExtra="@dimen/dp_8 /* 8dp */"
            app:kswTextOff="@string/close_room_effect /* "OFF" */"
            app:kswTextOn="@string/open_room_effect /* "ON" */"
            app:kswThumbColor="@color/white /* #FFFFFFFF */"
            app:layout_constraintBottom_toBottomOf="@id/tv_room_entry_information"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintTop_toTopOf="@id/tv_room_entry_information" />
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_room_entry_information_tips"
            android:layout_width="match_parent"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_12 /* 12dp */"
            android:textColor="@color/color_999999 /* #FF999999 */"
            android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
            android:layout_marginTop="@dimen/dp_12 /* 12dp */"
            android:layout_marginRight="@dimen/dp_15 /* 15dp */"
            android:text="@string/room_settings_entry_information_tips /* "Including room entry barrage, room entry banner and car special effects." */"
            android:includeFontPadding="false"
            android:lineSpacingExtra="@dimen/dp_4 /* 4dp */"
            android:textDirection="locale"
            android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */"
            app:layout_constraintEnd_toEndOf="parent"
            app:layout_constraintStart_toStartOf="parent"
            app:layout_constraintTop_toBottomOf="@id/tv_room_entry_information" />
      </androidx.constraintlayout.widget.ConstraintLayout>
      <View
          android:layout_width="match_parent"
          android:layout_height="@dimen/dp_1 /* 1dp */"
          android:background="@color/color_f5f5f5 /* #FFF5F5F5 */"
          android:layout_marginLeft="@dimen/dp_15 /* 15dp */"
          android:layout_marginRight="@dimen/dp_15 /* 15dp */"
          android:layout_marginHorizontal="@dimen/dp_15 /* 15dp */" />
      <androidx.constraintlayout.widget.ConstraintLayout
          android:layout_width="match_parent"
          android:layout_height="wrap_content"
          android:paddingBottom="@dimen/dp_22 /* 22dp */">
        <androidx.appcompat.widget.AppCompatTextView
            android:id="@id/tv_gift_effect"
            android:layout_width="wrap_content"
            android:layout_height="wrap_content"
            android:textSize="@dimen/dp_14 /* 14dp */"
            android:textColor="@color/color_333333 /* #FF333333 */"
            android:layout_marginTop="@dimen/dp_22 /* 22dp */"
        
```

### `res/layout/dialog_room_mode_music_select.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_gravity="bottom">
  <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="363dp">
    <com.juxiao.androidx.widget.DrawableTextView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:drawableType="shape"
        app:leftTopRadius="@dimen/dp_16 /* 16dp */"
        app:rightTopRadius="@dimen/dp_16 /* 16dp */"
        app:solidColor="@color/black /* #FF000000 */" />
    <TextView
        android:id="@id/tv_title"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_20 /* 20dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:layout_marginTop="@dimen/dp_21 /* 21dp */"
        android:text="@string/room_mode_music /* "Default music" */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_my"
        android:layout_width="@dimen/dp_40 /* 40dp */"
        android:layout_height="@dimen/dp_40 /* 40dp */"
        android:padding="@dimen/dp_8 /* 8dp */"
        android:src="@mipmap/ic_room_mode_music_my"
        android:layout_marginEnd="@dimen/dp_8 /* 8dp */"
        app:layout_constraintBottom_toBottomOf="@id/tv_title"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="@id/tv_title" />
    <androidx.recyclerview.widget.RecyclerView
        android:id="@id/rv"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:layout_marginTop="@dimen/dp_16 /* 16dp */"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tv_title" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</FrameLayout>
```

### `res/layout/fragment_room_bg.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<com.wooya.mobile.ui.widget.view.RoomConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:id="@id/rcl"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_bg"
      android:layout_width="match_parent"
      android:layout_height="match_parent"
      android:scaleType="centerCrop" />
  <View
      android:id="@id/v_touch"
      android:layout_width="match_parent"
      android:layout_height="@dimen/dp_75 /* 75dp */"
      app:layout_constraintBottom_toBottomOf="parent" />
  <FrameLayout
      android:id="@id/fl_room"
      android:layout_width="match_parent"
      android:layout_height="match_parent" />
</com.wooya.mobile.ui.widget.view.RoomConstraintLayout>
```

### `res/layout/fragment_room_error_password.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:tag="layout/fragment_room_error_password_0"
    android:background="#cc000000">
  <TextView
      android:id="@id/tv_tip"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_60 /* 60dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:layout_marginTop="@dimen/dp_32 /* 32dp */"
      android:text="输入密码啊啊啊啊啊 "
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:layout_width="0dp"
      android:layout_height="0dp"
      app:d_radius="@dimen/dp_16 /* 16dp */"
      app:drawableType="shape"
      app:layout_constraintBottom_toBottomOf="@id/et_password"
      app:layout_constraintEnd_toEndOf="@id/et_password"
      app:layout_constraintStart_toStartOf="@id/et_password"
      app:layout_constraintTop_toTopOf="@id/et_password"
      app:solidColor="#ff000000" />
  <EditText
      android:id="@id/et_password"
      android:layout_width="@dimen/dp_280 /* 280dp */"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_32 /* 32dp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:background="@null"
      android:paddingTop="@dimen/dp_16 /* 16dp */"
      android:paddingBottom="@dimen/dp_16 /* 16dp */"
      android:lines="1"
      android:inputType="number"
      android:paddingVertical="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_tip" />
  <Button
      android:id="@id/bt_enter"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/dp_32 /* 32dp */"
      android:paddingLeft="@dimen/dp_32 /* 32dp */"
      android:paddingRight="@dimen/dp_32 /* 32dp */"
      android:layout_marginTop="@dimen/dp_32 /* 32dp */"
      android:text="确定嗷"
      android:paddingHorizontal="@dimen/dp_32 /* 32dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/et_password" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_custom_chat_room_bg.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <FrameLayout
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="84:133"
      app:layout_constraintTop_toTopOf="parent">
    <com.juxiao.androidx.widget.DrawableTextView
        android:layout_width="match_parent"
        android:layout_height="@dimen/dp_290 /* 290dp */"
        android:layout_gravity="center_vertical"
        android:layout_marginLeft="@dimen/dp_5 /* 5dp */"
        android:layout_marginRight="@dimen/dp_5 /* 5dp */"
        android:layout_marginHorizontal="@dimen/dp_5 /* 5dp */"
        app:d_radius="@dimen/dp_8 /* 8dp */"
        app:drawableType="shape"
        app:solidColor="#ffeff1f1" />
    <androidx.appcompat.widget.AppCompatTextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_12 /* 12dp */"
        android:textStyle="bold"
        android:textColor="#fffb5971"
        android:layout_gravity="center"
        android:text="@string/room_background_more /* "More themes" */"
        android:drawableTop="@drawable/bitmap_ic_room_custom_info"
        android:drawablePadding="@dimen/dp_6 /* 6dp */"
        android:textDirection="locale" />
  </FrameLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_normal_chat_room_bg.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content">
  <FrameLayout
      android:layout_width="match_parent"
      android:layout_height="0dp"
      app:layout_constraintDimensionRatio="84:133"
      app:layout_constraintTop_toTopOf="parent">
    <com.tongdaxing.erban.libcommon.widget.image.RecycledShapeableImageView
        android:id="@id/iv_room_bg"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:layout_gravity="center_vertical"
        android:padding="@dimen/dp_1 /* 1dp */"
        android:layout_margin="@dimen/dp_5 /* 5dp */"
        android:scaleType="centerCrop"
        android:contentDescription="@null"
        app:shapeAppearance="@style/ShapeableImageViewCorner8Style"
        app:strokeColor="@color/white /* #FFFFFFFF */"
        app:strokeWidth="@dimen/dp_2 /* 2dp */" />
    <com.tongdaxing.erban.libcommon.widget.image.RecycledImageView
        android:id="@id/iv_mark"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:layout_gravity="start|top"
        android:visibility="gone"
        android:layout_margin="@dimen/dp_11 /* 11dp */"
        android:adjustViewBounds="true" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_select_icon"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="end|bottom"
        android:visibility="gone"
        android:layout_margin="@dimen/dp_11 /* 11dp */"
        android:src="@mipmap/ic_room_select_mark"
        android:contentDescription="@null" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_10 /* 10dp */"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:layout_gravity="start|bottom"
        android:paddingLeft="@dimen/dp_8 /* 8dp */"
        android:paddingTop="@dimen/dp_5 /* 5dp */"
        android:paddingRight="@dimen/dp_8 /* 8dp */"
        android:paddingBottom="@dimen/dp_5 /* 5dp */"
        android:visibility="gone"
        android:layout_margin="@dimen/dp_11 /* 11dp */"
        android:includeFontPadding="false"
        android:drawablePadding="@dimen/dp_3 /* 3dp */"
        android:drawableStart="@mipmap/ic_room_custom_info_time"
        android:textDirection="locale"
        android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
        android:paddingVertical="@dimen/dp_5 /* 5dp */"
        app:d_radius="@dimen/dp_10 /* 10dp */"
        app:drawableType="shape"
        app:solidColor="@color/black_transparent_40 /* #66000000 */" />
  </FrameLayout>
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/item_view_store_room_bg.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.cardview.widget.CardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginLeft="5dp"
    android:layout_marginTop="@dimen/dp_12 /* 12dp */"
    android:layout_marginRight="5dp"
    android:elevation="@dimen/dp_0 /* 0dp */"
    android:layout_marginHorizontal="5dp"
    app:cardCornerRadius="@dimen/dp_8 /* 8dp */"
    app:cardElevation="0dp"
    app:cardUseCompatPadding="false">
  <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="wrap_content">
    <androidx.appcompat.widget.AppCompatImageView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:src="@mipmap/ic_store_item_theme_bg"
        android:scaleType="fillCenter"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.legacy.widget.Space
        android:id="@id/sp_iv"
        android:layout_width="@dimen/dp_100 /* 100dp */"
        android:layout_height="@dimen/dp_100 /* 100dp */"
        android:layout_marginTop="@dimen/dp_24 /* 24dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <com.google.android.material.imageview.ShapeableImageView
        android:id="@id/iv"
        android:layout_width="wrap_content"
        android:layout_height="0dp"
        android:scaleType="fillCenter"
        android:adjustViewBounds="true"
        app:layout_constraintBottom_toBottomOf="@id/sp_iv"
        app:layout_constraintEnd_toEndOf="@id/sp_iv"
        app:layout_constraintStart_toStartOf="@id/sp_iv"
        app:layout_constraintTop_toTopOf="@id/sp_iv"
        app:shapeAppearance="@style/ShapeableImageViewCorner10Style" />
    <com.opensource.svgaplayer.SVGAImageView
        android:id="@id/svga"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintBottom_toBottomOf="@id/sp_iv"
        app:layout_constraintEnd_toEndOf="@id/sp_iv"
        app:layout_constraintStart_toStartOf="@id/sp_iv"
        app:layout_constraintTop_toTopOf="@id/sp_iv" />
    <com.wooya.mobile.ui.widget.view.LtRImageView
        android:id="@id/iv_play"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_40 /* 40dp */"
        android:paddingTop="@dimen/dp_16 /* 16dp */"
        android:src="@mipmap/ic_store_item_play"
        app:layout_constraintBottom_toBottomOf="@id/iv"
        app:layout_constraintStart_toEndOf="@id/iv"
        app:strokeColor="@null" />
    <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
        android:id="@id/tv_name"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_13 /* 13dp */"
        android:textStyle="bold"
        android:textColor="#fffe99ff"
        android:ellipsize="marquee"
        android:gravity="center"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
        android:layout_marginTop="@dimen/dp_22 /* 22dp */"
        android:layout_marginRight="@dimen/dp_16 /* 16dp */"
        android:lines="1"
        android:singleLine="true"
        android:includeFontPadding="false"
        android:marqueeRepeatLimit="-1"
        android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sp_iv" />
    <View
        android:id="@id/v_line"
        android:layout_width="0dp"
        android:layout_height="1dp"
        android:background="#1a93bcc5"
        android:layout_marginLeft="@dimen/dp_9 /* 9dp */"
        android:layout_marginTop="@dimen/dp_12 /* 12dp */"
        android:layout_marginRight="@dimen/dp_9 /* 9dp */"
        android:layout_marginHorizontal="@dimen/dp_9 /* 9dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tv_name" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_coin"
        android:layout_width="@dimen/dp_14 /* 14dp */"
        android:layout_height="@dimen/dp_14 /* 14dp */"
        android:layout_marginTop="@dimen/dp_13 /* 13dp */"
        android:layout_marginBottom="@dimen/dp_13 /* 13dp */"
        android:src="@mipmap/ic_dress_mall_gold"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toStartOf="@id/tv_price"
        app:layout_constraintHorizontal_chainStyle="packed"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="@id/v_line" />
    <TextView
        android:id="@id/tv_price"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp"
        android:textColor="#ffc593c1"
        android:layout_marginStart="@dimen/dp_6 /* 6dp */"
        app:layout_constraintBottom_toBottomOf="@id/iv_coin"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/iv_coin"
        app:layout_constraintTop_toTopOf="@id/iv_coin" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/bt_renew"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_30 /* 30dp */"
        android:textSize="14sp"
        android:textColor="#ff4e2401"
        android:gravity="center"
        android:paddingLeft="@dimen/dp_15 /* 15dp */"
        android:paddingRight="@dimen/dp_15 /* 15dp */"
        android:visibility="gone"
        android:layout_marginTop="@dimen/dp_5 /* 5dp */"
        android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
        android:minWidth="@dimen/dp_90 /* 90dp */"
        android:text="@string/txt_renewal_fee /* "Renew" */"
        android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
        app:angle="TOP_BOTTOM"
        app:d_radius="@dimen/dp_15 /* 15dp */"
        app:drawableType="gradient"
        app:endColor="#fffaa600"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/v_line"
        app:startColor="#ffffdf00" />
    <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
        android:id="@id/tv_mark"
        android:layout_width="@dimen/dp_68 /* 68dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:textSize="@dimen/dp_12 /* 12dp */"
        android:textColor="#ff4e2401"
        android:ellipsize="marquee"
        android:gravity="center"
        android:background="@mipmap/ic_store_item_mark"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:visibility="gone"
        android:lines="1"
        android:singleLine="true"
        android:includeFontPadding="false"
        android:marqueeRepeatLimit="-1"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_mark"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:visibility="gone"
        android:adjustViewBounds="true"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_expiry_time"
        android:layout_width="@dimen/dp_10 /* 10dp */"
        android:layout_height="@dimen/dp_10 /* 10dp */"
        android:visibility="gone"
        android:src="@mipmap/ic_store_item_time"
        android:tint="@color/white /* #FFFFFFFF */"
        android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
        app:layout_constraintBottom_toBottomOf="@id/tv_expiry_time"
        app:layout_constraintEnd_toStartOf="@id/tv_expiry_time"
        app:layout_constraintTop_toTopOf="@id/tv_expiry_time"
        app:tint="@color/white /* #FFFFFFFF */" />
    <TextView
        android:id="@id/tv_expiry_time"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:layout_marginTop="@dimen/dp_3 /* 3dp */"
        android:includeFontPadding="false"
        android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <com.wooya.mobile.ui.widget.view.GradientBgView
        android:id="@id/iv_select"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:visibility="gone"
        app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
        app:gbv_endColor="#fffaa600"
        app:gbv_radius="@dimen/dp_8 /* 8dp */"
        app:gbv_startColor="#ffffdf00"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</androidx.cardview.widget.CardView>
```

### `res/layout/item_view_store_theme.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.cardview.widget.CardView
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:layout_marginLeft="5dp"
    android:layout_marginTop="@dimen/dp_12 /* 12dp */"
    android:layout_marginRight="5dp"
    android:elevation="@dimen/dp_0 /* 0dp */"
    android:layout_marginHorizontal="5dp"
    app:cardCornerRadius="@dimen/dp_8 /* 8dp */"
    app:cardElevation="0dp"
    app:cardUseCompatPadding="false">
  <androidx.constraintlayout.widget.ConstraintLayout android:layout_width="match_parent" android:layout_height="wrap_content">
    <androidx.appcompat.widget.AppCompatImageView
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:src="@mipmap/ic_store_item_bg"
        android:scaleType="fillCenter"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.legacy.widget.Space
        android:id="@id/sp_iv"
        android:layout_width="@dimen/dp_100 /* 100dp */"
        android:layout_height="@dimen/dp_100 /* 100dp */"
        android:layout_marginTop="@dimen/dp_24 /* 24dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <com.google.android.material.imageview.ShapeableImageView
        android:id="@id/iv"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:scaleType="fillCenter"
        android:adjustViewBounds="true"
        app:layout_constraintBottom_toBottomOf="@id/sp_iv"
        app:layout_constraintEnd_toEndOf="@id/sp_iv"
        app:layout_constraintStart_toStartOf="@id/sp_iv"
        app:layout_constraintTop_toTopOf="@id/sp_iv"
        app:shapeAppearance="@style/ShapeableImageViewCorner10Style"
        app:strokeColor="@null" />
    <com.opensource.svgaplayer.SVGAImageView
        android:id="@id/svga"
        android:layout_width="0dp"
        android:layout_height="0dp"
        app:layout_constraintBottom_toBottomOf="@id/sp_iv"
        app:layout_constraintEnd_toEndOf="@id/sp_iv"
        app:layout_constraintStart_toStartOf="@id/sp_iv"
        app:layout_constraintTop_toTopOf="@id/sp_iv" />
    <com.wooya.mobile.ui.widget.view.LtRImageView
        android:id="@id/iv_play"
        android:layout_width="@dimen/dp_24 /* 24dp */"
        android:layout_height="@dimen/dp_40 /* 40dp */"
        android:paddingTop="@dimen/dp_16 /* 16dp */"
        android:src="@mipmap/ic_store_item_play"
        app:layout_constraintBottom_toBottomOf="@id/iv"
        app:layout_constraintStart_toEndOf="@id/iv"
        app:strokeColor="@null" />
    <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
        android:id="@id/tv_name"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:textSize="@dimen/dp_13 /* 13dp */"
        android:textStyle="bold"
        android:textColor="#ff00e4ca"
        android:ellipsize="marquee"
        android:gravity="center"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
        android:layout_marginTop="@dimen/dp_22 /* 22dp */"
        android:layout_marginRight="@dimen/dp_16 /* 16dp */"
        android:lines="1"
        android:singleLine="true"
        android:includeFontPadding="false"
        android:marqueeRepeatLimit="-1"
        android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/sp_iv" />
    <View
        android:id="@id/v_line"
        android:layout_width="0dp"
        android:layout_height="1dp"
        android:background="#1a93bcc5"
        android:layout_marginLeft="@dimen/dp_9 /* 9dp */"
        android:layout_marginTop="@dimen/dp_12 /* 12dp */"
        android:layout_marginRight="@dimen/dp_9 /* 9dp */"
        android:layout_marginHorizontal="@dimen/dp_9 /* 9dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/tv_name" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_coin"
        android:layout_width="@dimen/dp_14 /* 14dp */"
        android:layout_height="@dimen/dp_14 /* 14dp */"
        android:layout_marginTop="@dimen/dp_13 /* 13dp */"
        android:layout_marginBottom="@dimen/dp_13 /* 13dp */"
        android:src="@mipmap/ic_dress_mall_gold"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toStartOf="@id/tv_price"
        app:layout_constraintHorizontal_chainStyle="packed"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="@id/v_line" />
    <TextView
        android:id="@id/tv_price"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="14sp"
        android:textColor="#ff93bcc5"
        android:layout_marginStart="@dimen/dp_6 /* 6dp */"
        app:layout_constraintBottom_toBottomOf="@id/iv_coin"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toEndOf="@id/iv_coin"
        app:layout_constraintTop_toTopOf="@id/iv_coin" />
    <com.juxiao.androidx.widget.DrawableTextView
        android:id="@id/bt_renew"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_30 /* 30dp */"
        android:textSize="14sp"
        android:textColor="#ff4e2401"
        android:gravity="center"
        android:paddingLeft="@dimen/dp_15 /* 15dp */"
        android:paddingRight="@dimen/dp_15 /* 15dp */"
        android:visibility="gone"
        android:layout_marginTop="@dimen/dp_5 /* 5dp */"
        android:layout_marginBottom="@dimen/dp_5 /* 5dp */"
        android:minWidth="@dimen/dp_90 /* 90dp */"
        android:text="@string/txt_renewal_fee /* "Renew" */"
        android:paddingHorizontal="@dimen/dp_15 /* 15dp */"
        app:angle="TOP_BOTTOM"
        app:d_radius="@dimen/dp_15 /* 15dp */"
        app:drawableType="gradient"
        app:endColor="#fffaa600"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toBottomOf="@id/v_line"
        app:startColor="#ffffdf00" />
    <com.wooya.mobile.room.avroom.widget.rank.MarqueeTextView
        android:id="@id/tv_mark"
        android:layout_width="@dimen/dp_68 /* 68dp */"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:textSize="@dimen/dp_12 /* 12dp */"
        android:textColor="#ff4e2401"
        android:ellipsize="marquee"
        android:gravity="center"
        android:background="@mipmap/ic_store_item_mark"
        android:focusable="true"
        android:focusableInTouchMode="true"
        android:visibility="gone"
        android:lines="1"
        android:singleLine="true"
        android:includeFontPadding="false"
        android:marqueeRepeatLimit="-1"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_mark"
        android:layout_width="wrap_content"
        android:layout_height="@dimen/dp_24 /* 24dp */"
        android:visibility="gone"
        android:adjustViewBounds="true"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_expiry_time"
        android:layout_width="@dimen/dp_10 /* 10dp */"
        android:layout_height="@dimen/dp_10 /* 10dp */"
        android:visibility="gone"
        android:src="@mipmap/ic_store_item_time"
        android:tint="@color/white /* #FFFFFFFF */"
        android:layout_marginEnd="@dimen/dp_4 /* 4dp */"
        app:layout_constraintBottom_toBottomOf="@id/tv_expiry_time"
        app:layout_constraintEnd_toStartOf="@id/tv_expiry_time"
        app:layout_constraintTop_toTopOf="@id/tv_expiry_time"
        app:tint="@color/white /* #FFFFFFFF */" />
    <TextView
        android:id="@id/tv_expiry_time"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:textSize="12sp"
        android:textColor="@color/white /* #FFFFFFFF */"
        android:layout_marginTop="@dimen/dp_3 /* 3dp */"
        android:includeFontPadding="false"
        android:layout_marginEnd="@dimen/dp_6 /* 6dp */"
        app:layout_constraintEnd_toEndOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
    <com.wooya.mobile.ui.widget.view.GradientBgView
        android:id="@id/iv_select"
        android:layout_width="match_parent"
        android:layout_height="0dp"
        android:visibility="gone"
        app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
        app:gbv_endColor="#fffaa600"
        app:gbv_radius="@dimen/dp_8 /* 8dp */"
        app:gbv_startColor="#ffffdf00"
        app:layout_constraintBottom_toBottomOf="parent"
        app:layout_constraintTop_toTopOf="parent" />
  </androidx.constraintlayout.widget.ConstraintLayout>
</androidx.cardview.widget.CardView>
```

### `res/layout/view_custom_bg_mic_preview.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<merge
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent">
  <com.tongdaxing.erban.libcommon.common.widget.StatusbarView
      android:id="@id/statusBar"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:scaleY="0.832" />
  <androidx.legacy.widget.Space
      android:id="@id/spTop"
      android:layout_width="wrap_content"
      android:layout_height="78dp"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/statusBar" />
  <com.wooya.mobile.ui.widget.view.RoundFrameLayout
      android:id="@id/flMic"
      android:layout_width="375dp"
      android:layout_height="wrap_content"
      android:scaleX="0.832"
      android:scaleY="0.832"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/spTop">
    <com.wooya.mobile.room.avroom.widget.micro.view.AudioMicNormalLayout
        android:id="@id/rv_micro_content"
        android:layout_width="375dp"
        android:layout_height="wrap_content" />
  </com.wooya.mobile.ui.widget.view.RoundFrameLayout>
  <com.wooya.mobile.ui.widget.view.InterceptionRecyclerView
      android:id="@id/rv_seat"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:layout_marginBottom="@dimen/dp_24 /* 24dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent" />
  <com.juxiao.androidx.widget.DrawableTextView
      android:id="@id/btEffect"
      android:layout_width="wrap_content"
      android:layout_height="30dp"
      android:textSize="@dimen/sp_14 /* 14sp */"
      android:textColor="@color/white /* #FFFFFFFF */"
      android:gravity="center"
      android:paddingLeft="@dimen/dp_8 /* 8dp */"
      android:paddingRight="@dimen/dp_8 /* 8dp */"
      android:layout_marginTop="@dimen/dp_16 /* 16dp */"
      android:text="@string/effect_preview /* "Effect Preview" */"
      android:drawablePadding="@dimen/dp_8 /* 8dp */"
      android:drawableStart="@mipmap/ic_audio_room_custom_bg_effect_open"
      android:layout_marginStart="@dimen/dp_21 /* 21dp */"
      android:paddingHorizontal="@dimen/dp_8 /* 8dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:drawableType="shape"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent"
      app:solidColor="#80000000" />
</merge>
```

### `res/layout/dialog_audio_room_pk_end_tip.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:tag="layout/dialog_audio_room_pk_end_tip_0">
  <androidx.appcompat.widget.AppCompatImageView
      android:id="@id/iv_bg"
      android:layout_width="@dimen/dp_313 /* 313dp */"
      android:layout_height="239dp"
      android:layout_marginTop="@dimen/dp_57 /* 57dp */"
      android:src="@mipmap/ic_audo_room_dialog_bg1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/dp_375 /* 375dp */"
      android:layout_height="118dp"
      android:src="@mipmap/ic_audo_room_dialog_top_pk1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.ShadowTextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textColor="#ffffee01"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="118dp"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/iv_bg"
      app:layout_constraintStart_toStartOf="@id/iv_bg"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_tip"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textColor="#ffffff90"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/iv_bg"
      app:layout_constraintStart_toStartOf="@id/iv_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_exit"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt1"
      android:layout_marginBottom="@dimen/dp_32 /* 32dp */"
      android:text="@string/room_audio_pk_rego_room /* "Rrecovery room" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/bt_keep"
      app:layout_constraintStart_toStartOf="@id/iv_bg" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_keep"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt2"
      android:layout_marginBottom="@dimen/dp_32 /* 32dp */"
      android:text="@string/room_audio_pk_keep_room /* "Reserve room" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/bt_pk"
      app:layout_constraintStart_toEndOf="@id/bt_exit" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_pk"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffc93200"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt3"
      android:layout_marginBottom="@dimen/dp_32 /* 32dp */"
      android:text="@string/room_audio_pk_keep /* "Continue PK" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/iv_bg"
      app:layout_constraintStart_toEndOf="@id/bt_keep" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_audio_room_pk_invite.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:tag="layout/dialog_audio_room_pk_invite_0">
  <com.wooya.mobile.ui.widget.view.RoundFrameLayout
      android:id="@id/fl_bg"
      android:layout_width="@dimen/dp_313 /* 313dp */"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_57 /* 57dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent">
    <com.tongdaxing.erban.libcommon.common.widget.TopCropImageView
        android:id="@id/iv_bg"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:src="@mipmap/ic_audo_room_dialog_bg2" />
    <com.wooya.mobile.ui.widget.view.GradientBgView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:gbv_angle="90"
        app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
        app:gbv_endColor="#fffcfd36"
        app:gbv_radius="@dimen/dp_8 /* 8dp */"
        app:gbv_startColor="#ffe4a20a" />
  </com.wooya.mobile.ui.widget.view.RoundFrameLayout>
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/dp_375 /* 375dp */"
      android:layout_height="118dp"
      android:src="@mipmap/ic_audo_room_dialog_top_pk1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.ShadowTextView
      android:id="@id/tv_title"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textColor="#ffffee01"
      android:layout_marginTop="118dp"
      android:text="@string/room_audio_pk_invite_title /* "PK invitation" */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.google.android.material.imageview.ShapeableImageView
      android:id="@id/iv_avatar"
      android:layout_width="@dimen/dp_72 /* 72dp */"
      android:layout_height="@dimen/dp_72 /* 72dp */"
      android:padding="@dimen/dp_2 /* 2dp */"
      android:layout_marginTop="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/tv_title"
      app:shapeAppearance="@style/ShapeableImageViewCircleStyle"
      app:strokeColor="#ffffff90"
      app:strokeWidth="@dimen/dp_2 /* 2dp */" />
  <TextView
      android:id="@id/tv_nick"
      android:layout_width="wrap_content"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_14 /* 14sp */"
      android:textStyle="bold"
      android:textColor="#ffffff90"
      android:layout_marginTop="@dimen/dp_6 /* 6dp */"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toBottomOf="@id/iv_avatar" />
  <TextView
      android:id="@id/tv_tip"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_14 /* 14sp */"
      android:textColor="#ffffff90"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="@dimen/dp_2 /* 2dp */"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:text="@string/room_audio_pk_invite_title_tip /* "You are invited to PK!" */"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_nick" />
  <TextView
      android:id="@id/tv_tip2"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_12 /* 12sp */"
      android:textColor="#ffffff90"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="@dimen/dp_6 /* 6dp */"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:text="@string/room_audio_pk_invite_title_tip2 /* "*If you are in theme room mode, the theme room will be closed" */"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_tip" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_cancel"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt1"
      android:layout_marginTop="@dimen/dp_24 /* 24dp */"
      android:layout_marginBottom="@dimen/dp_33 /* 33dp */"
      android:text="@string/reject /* "Reject" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/bt_ok"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_tip2" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_ok"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt2"
      android:text="@string/agree /* "Agree" */"
      app:layout_constraintBottom_toBottomOf="@id/bt_cancel"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toEndOf="@id/bt_cancel" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_audio_room_pk_ok_cancel.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:tag="layout/dialog_audio_room_pk_ok_cancel_0">
  <com.wooya.mobile.ui.widget.view.RoundFrameLayout
      android:id="@id/fl_bg"
      android:layout_width="@dimen/dp_313 /* 313dp */"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_57 /* 57dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent">
    <com.tongdaxing.erban.libcommon.common.widget.TopCropImageView
        android:id="@id/iv_bg"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:src="@mipmap/ic_audo_room_dialog_bg2" />
    <com.wooya.mobile.ui.widget.view.GradientBgView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:gbv_angle="90"
        app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
        app:gbv_endColor="#fffcfd36"
        app:gbv_radius="@dimen/dp_8 /* 8dp */"
        app:gbv_startColor="#ffe4a20a" />
  </com.wooya.mobile.ui.widget.view.RoundFrameLayout>
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/dp_375 /* 375dp */"
      android:layout_height="118dp"
      android:src="@mipmap/ic_audo_room_dialog_top_pk1"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <com.wooya.mobile.ui.widget.view.ShadowTextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textColor="#ffffee01"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="118dp"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_tip"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_14 /* 14sp */"
      android:textColor="#ffffff90"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/sp_16 /* 16sp */"
      android:layout_marginTop="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/sp_16 /* 16sp */"
      android:layout_marginHorizontal="@dimen/sp_16 /* 16sp */"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_cancel"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt1"
      android:layout_marginTop="@dimen/dp_24 /* 24dp */"
      android:layout_marginBottom="@dimen/dp_33 /* 33dp */"
      android:text="@string/cancel /* "Cancel" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/bt_ok"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_tip" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_ok"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt2"
      android:layout_marginTop="@dimen/dp_24 /* 24dp */"
      android:layout_marginBottom="@dimen/dp_33 /* 33dp */"
      android:text="@string/ok /* "Confirm" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toEndOf="@id/bt_cancel"
      app:layout_constraintTop_toBottomOf="@id/tv_tip" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

### `res/layout/dialog_audio_room_pk_ok_cancel2.xml`
```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_gravity="center"
    android:tag="layout/dialog_audio_room_pk_ok_cancel2_0"
    android:minHeight="@dimen/dp_313 /* 313dp */">
  <com.wooya.mobile.ui.widget.view.RoundFrameLayout
      android:id="@id/fl_bg"
      android:layout_width="@dimen/dp_313 /* 313dp */"
      android:layout_height="0dp"
      android:layout_marginTop="@dimen/dp_57 /* 57dp */"
      app:d_radius="@dimen/dp_8 /* 8dp */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent">
    <androidx.appcompat.widget.AppCompatImageView
        android:id="@id/iv_bg"
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        android:src="@mipmap/ic_audo_room_dialog_bg3"
        android:scaleType="centerCrop" />
    <com.wooya.mobile.ui.widget.view.GradientBgView
        android:layout_width="match_parent"
        android:layout_height="match_parent"
        app:gbv_angle="90"
        app:gbv_borderWidth="@dimen/dp_1 /* 1dp */"
        app:gbv_endColor="#ffebebeb"
        app:gbv_radius="@dimen/dp_8 /* 8dp */"
        app:gbv_startColor="#ffebebeb" />
  </com.wooya.mobile.ui.widget.view.RoundFrameLayout>
  <androidx.appcompat.widget.AppCompatImageView
      android:layout_width="@dimen/dp_375 /* 375dp */"
      android:layout_height="118dp"
      android:src="@mipmap/ic_audo_room_dialog_top_pk2"
      app:layout_constraintEnd_toEndOf="parent"
      app:layout_constraintStart_toStartOf="parent"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_title"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="20sp"
      android:textStyle="bold"
      android:textColor="#fffefef8"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginTop="118dp"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:shadowColor="#80000000"
      android:shadowDx="0"
      android:shadowDy="2"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toTopOf="parent" />
  <TextView
      android:id="@id/tv_title_center"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="20sp"
      android:textStyle="bold"
      android:textColor="#fffefef8"
      android:gravity="center"
      android:layout_marginLeft="@dimen/dp_16 /* 16dp */"
      android:layout_marginRight="@dimen/dp_16 /* 16dp */"
      android:shadowColor="#80000000"
      android:shadowDx="0"
      android:shadowDy="2"
      android:layout_marginHorizontal="@dimen/dp_16 /* 16dp */"
      app:layout_constraintBottom_toBottomOf="@id/fl_bg"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toTopOf="@id/fl_bg" />
  <TextView
      android:id="@id/tv_tip"
      android:layout_width="0dp"
      android:layout_height="wrap_content"
      android:textSize="@dimen/sp_14 /* 14sp */"
      android:textColor="#ffebebeb"
      android:gravity="center_horizontal"
      android:layout_marginLeft="@dimen/sp_16 /* 16sp */"
      android:layout_marginTop="@dimen/dp_20 /* 20dp */"
      android:layout_marginRight="@dimen/sp_16 /* 16sp */"
      android:layout_marginBottom="@dimen/dp_16 /* 16dp */"
      android:layout_marginHorizontal="@dimen/sp_16 /* 16sp */"
      app:layout_constraintBottom_toTopOf="@id/bt_ok"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toStartOf="@id/fl_bg"
      app:layout_constraintTop_toBottomOf="@id/tv_title" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_cancel"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt1"
      android:layout_marginTop="@dimen/dp_24 /* 24dp */"
      android:layout_marginBottom="@dimen/dp_33 /* 33dp */"
      android:text="@string/cancel /* "Cancel" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toStartOf="@id/bt_ok"
      app:layout_constraintStart_toStartOf="@id/fl_bg" />
  <com.wooya.mobile.room.avroom.widget.rank.MarqueeAutoTextView
      android:id="@id/bt_ok"
      android:layout_width="89dp"
      android:layout_height="32dp"
      android:textSize="@dimen/dp_12 /* 12dp */"
      android:textColor="#ffffff90"
      android:gravity="center"
      android:background="@mipmap/ic_audo_room_dialog_bt2"
      android:layout_marginTop="@dimen/dp_24 /* 24dp */"
      android:layout_marginBottom="@dimen/dp_33 /* 33dp */"
      android:text="@string/ok /* "Confirm" */"
      app:layout_constraintBottom_toBottomOf="parent"
      app:layout_constraintEnd_toEndOf="@id/fl_bg"
      app:layout_constraintStart_toEndOf="@id/bt_cancel" />
</androidx.constraintlayout.widget.ConstraintLayout>
```
