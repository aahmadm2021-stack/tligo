# خريطة أنظمة الغرف، الـ VIP، القنابل، متجر الإطارات والدخوليات، الهدايا، وSVGA — com.wooya.mobile

> يمنع هذا التقرير الخلط بين **الغرف الصوتية (Audio/Voice Rooms)** و**غرف البث المرئي (Video Live Rooms)**، ويحدد آلية عمل كل ميزة (VIP، القنابل/صناديق الحظ، **متجر الإطارات والدخوليات**، والهدايا) ومكان ملفات `.svga` ودور كل منها في الشاشات.

- **كلاسات الغرف الصوتية (`Audio/Voice`)**: 71 | **كلاسات البث المرئي (`Video Live`)**: 42
- **كلاسات الـ `VIP / Noble`**: 31 | **موارد VIP المكتشفة**: 60
- **كلاسات القنابل / صناديق الحظ (`Bomb / LuckyBox / RedPacket`)**: 63
- **كلاسات متجر الإطارات والدخوليات (`Mall / DressUp / Frames / Mounts`)**: 55 | **موارد الإطارات والدخوليات**: 46
- **كلاسات الهدايا**: 282 | **ملفات ومراجع `.svga` / `.pag` / الرسوميات**: 128

---

## 1. الفصل الصارم بين أنواع الغرف وآلية عمل كل نوع (Audio vs. Video Rooms)

| وجه المقارنة | أ) الغرف الصوتية (Audio / Voice Room) | ب) غرف الفيديو المباشر (Video Live Room) |
| --- | --- | --- |
| **مكوّن الوسائط (RTC)** | بث صوتي فقط (`enableLocalVideo(false)` / Voice Seats) + مؤثرات BGM وموجات الصوت | كاميرا كاملة (`SurfaceView` / `TextureView` + `setupLocalVideo` + فلاتر تجميل) |
| **آلية التفاعل** | شبكة مقاعد مايك (1 مضيف + مقاعد ضيوف) مع طلب مايك، قفل/فتح المقعد، كتم المايك | بث المضيف الفردي (`Master`) أو فيديو متعدد/PK (`Slave`/`Multi`) + تذاكر بث مدفوعة |
| **أدوار المستخدمين** | صاحب الغرفة (`Master`) -> الضيف على المايك (`OnMic`) -> المشرف (`RoomManager`) -> المستمع -> المحظور | المذيع (`Master`) -> الضيف المشارك (`Slave`) -> المشرف (`RoomManager`) -> المشاهد -> المحظور |
| **الشاشات التابعة حصراً** | `IMChatRoomMember`, `AudioRoomPKMsgAttachment`, `AudioRoomPkMsgActionStrategy`, `QueueChangedActionStrategy`, `VoiceRoomConfigMainAreaNoticeStrategy` | `VideoRoomTagInfo`, `FaceUnityBeautyAPI`, `FaceUnityBeautyAPIImpl`, `FaceBeautySource`, `VideoRoomPkPredictedDoingNoticeStrategy` |

### أ) كلاسات وملفات Layout الغرف الصوتية (Audio / Voice Room Only)
| الكلاس | الدور داخل الغرفة الصوتية | الإشارات البرمجية |
| --- | --- | --- |
| `IMChatRoomMember` | Room Component / Overlay | NameMatch |
| `AudioRoomPKMsgAttachment` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomPkMsgActionStrategy` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `QueueChangedActionStrategy` | Room Component / Overlay | downMic, micPosition |
| `VoiceRoomConfigMainAreaNoticeStrategy` | Room Component / Overlay | NameMatch |
| `ChatRoomMessage` | Room Component / Overlay | NameMatch |
| `GameRoomMusicPlayer` | Room Component / Overlay | NameMatch |
| `AvRoomDataManager` | Room Moderator / Banned Control (المشرف / الحظر) | downMic, micPosition |
| `AudioRoomPropItemBean` | Room Component / Overlay | NameMatch |
| `AudioRoomPropListBean` | Room Component / Overlay | NameMatch |
| `AudioRoomQuizConfigBean` | Room Component / Overlay | NameMatch |
| `AudioRoomQuizConfigItemBean` | Room Component / Overlay | NameMatch |
| `IMAudioRoomPropNotifyBean` | Room Component / Overlay | NameMatch |
| `IMAudioRoomQuizBean` | Room Component / Overlay | NameMatch |
| `IMAudioRoomQuizResultBean` | Room Component / Overlay | NameMatch |
| `IMVoiceRoomAwardItemBean` | Room Component / Overlay | NameMatch |
| `IMVoiceRoomPkAwardBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `ImVoiceRoomPkScoreBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `ImVoiceRoomResultBean` | Room Component / Overlay | NameMatch |
| `UIAudioRoomPkInvitaTipBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `UIAudioRoomPkMatchStateBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `RoomMusicConfig` | Room Component / Overlay | NameMatch |
| `AudioRoomBlackListActivity` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `AudioRoomBlackAdapter` | Room Moderator / Banned Control (المشرف / الحظر) | NameMatch |
| `MultiMicroApplyAdapter` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyListDialog` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyMasterDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `MultiMicroApplySettingsDialog` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroApplyListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `MultiMicroInviteListFragment` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch |
| `AudioRoomDetailsFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch, micPosition |
| `VideoMultiMicroView` | Mic Seat Controller (إدارة مقاعد المايك) | NameMatch, micPosition |
| `AudioRoomPkPropLayout` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomPropLayout` | Room Component / Overlay | NameMatch |
| `AudioRoomPkProgressBarView` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomPkQuizTipView` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `AudioRoomPkContributeDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomPkEndTipDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AudioRoomPkInvateWaitTimeDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |

- **ملفات XML الخاصة بالغرف الصوتية/المايكات (40)**: `res/layout/activity_room_select_mic_bg.xml`, `res/layout/activity_room_setting.xml`, `res/layout/audio_room_online_item.xml`, `res/layout/dialog_audio_room_pk_end_tip.xml`, `res/layout/dialog_audio_room_pk_invite.xml`, `res/layout/dialog_audio_room_pk_ok_cancel.xml`, `res/layout/dialog_audio_room_pk_ok_cancel2.xml`, `res/layout/dialog_audio_room_pk_quiz_rank_list.xml`, `res/layout/dialog_audio_room_pk_quiz_result.xml`, `res/layout/dialog_audio_room_pk_rule.xml`, `res/layout/dialog_custom_mic_select.xml`, `res/layout/dialog_layout_micro_model_switch.xml`, `res/layout/dialog_layout_multi_micro_apply_list.xml`, `res/layout/dialog_lian_micro_apply.xml`, `res/layout/dialog_lian_micro_close.xml`, `res/layout/dialog_lian_micro_wait.xml`, `res/layout/dialog_micro_apply_list.xml`, `res/layout/dialog_party_mode_detail.xml`, `res/layout/dialog_party_mode_renew.xml`, `res/layout/dialog_party_mode_select.xml`, `res/layout/dialog_party_room_pk_piazza.xml`, `res/layout/dialog_party_room_pk_record.xml`, `res/layout/dialog_party_room_pk_search.xml`, `res/layout/dialog_party_room_pk_sender_tab.xml`, `res/layout/dialog_party_room_pk_start_match.xml`, `res/layout/dialog_party_room_pk_user_tab.xml`, `res/layout/dialog_store_product_detail.xml`, `res/layout/dialog_voice_seek.xml`, `res/layout/fragment_audio_room_detail.xml`, `res/layout/fragment_live_preview.xml`, `res/layout/fragment_rank_audio_room.xml`, `res/layout/item_audio_room_pk_quizuser.xml`, `res/layout/item_audio_room_pk_recommend.xml`, `res/layout/item_audio_room_pk_sender.xml`, `res/layout/item_micro_apply_connecting.xml`, `res/layout/item_micro_apply_normal.xml`, `res/layout/item_movie_fullscreen_mic.xml`, `res/layout/item_party_mode_detail_prices_bt.xml`, `res/layout/item_party_mode_detail_seat_bt.xml`, `res/layout/item_room_custom_mic.xml`

### ب) كلاسات وملفات Layout غرف البث المرئي (Video Live Room Only)
| الكلاس | الدور داخل غرفة الفيديو | الإشارات البرمجية |
| --- | --- | --- |
| `VideoRoomTagInfo` | Room Component / Overlay | NameMatch |
| `FaceUnityBeautyAPI` | Room Component / Overlay | faceunity, setupLocalVideo |
| `FaceUnityBeautyAPIImpl` | Room Component / Overlay | faceunity, SurfaceView, TextureView, VideoCanvas, setupLocalVideo |
| `FaceBeautySource` | Room Component / Overlay | faceunity, SurfaceView, TextureView, setupLocalVideo |
| `VideoRoomPkPredictedDoingNoticeStrategy` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoRoomPkPredictedResNoticeStrategy` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoRoomPkPropUseNoticeStrategy` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `AvRoomVideoTeamPkData` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `LiveRoomFinishInfo` | Room Component / Overlay | NameMatch |
| `RoomVideoTeamPkListBean` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoRoomMasterFinishedActivity` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomSettingActivity` | Room Component / Overlay | NameMatch |
| `PaidLiveDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailAdapter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareAdapter` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomClosedAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomOnlineUserAdapter` | Room Component / Overlay | NameMatch |
| `VideoRoomMasterExitDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `PaidLiveDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLiveListDetailDialog` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `PaidLivePrepareDialog` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `LivePreviewFragment` | Room Component / Overlay | faceunity, setupLocalVideo |
| `VideoRoomDetailsFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `VideoRoomMasterDetailsFragment` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomMasterMultiDetailsFragment` | Room Master / Host (المضيف / المذيع) | NameMatch |
| `VideoRoomSlaveDetailsFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `VideoRoomSlaveMultiDetailsFragment` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |
| `LiveRoomFaceUnityDialog` | Room Component / Overlay | NameMatch, faceunity |
| `NewVideoMicroView` | Mic Seat Controller (إدارة مقاعد المايك) | TextureView, textureView |
| `LiveRoomPkView` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoRoomOnlineDialog` | Room Component / Overlay | NameMatch |
| `VideoTeamPKResultDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkCommonOpDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkFightDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkLeaderInviteDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkSearchDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkSenderDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkTeamDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoTeamPkUserInviteDialog` | PK Battle Overlay (تحدي PK داخل الغرفة) | NameMatch |
| `VideoRoomDetailPresenter` | Co-Host / Audience / Viewer (المساعد / المشاهد) | NameMatch |

- **ملفات XML الخاصة بغرف الفيديو والبث المدفوع (40)**: `res/layout/activity_video_room_master_finished.xml`, `res/layout/dialog_layout_paid_live_check.xml`, `res/layout/dialog_layout_paid_live_detail.xml`, `res/layout/dialog_layout_paid_live_list_detail.xml`, `res/layout/dialog_layout_paid_live_prepare.xml`, `res/layout/dialog_layout_pk_invite_wait.xml`, `res/layout/dialog_layout_pk_invited_info.xml`, `res/layout/dialog_layout_pk_invited_reject.xml`, `res/layout/dialog_layout_pk_item_banner.xml`, `res/layout/dialog_layout_pk_item_info.xml`, `res/layout/dialog_layout_pk_prepared_start.xml`, `res/layout/dialog_layout_pk_prepared_start_friend.xml`, `res/layout/dialog_layout_pk_prepared_start_search.xml`, `res/layout/dialog_layout_pk_team_item_info.xml`, `res/layout/dialog_layout_pk_team_item_title.xml`, `res/layout/dialog_layout_room_master_background.xml`, `res/layout/dialog_layout_team_pk_search.xml`, `res/layout/dialog_live_room_faceunity.xml`, `res/layout/dialog_paid_live_detail_list_item.xml`, `res/layout/dialog_paid_live_list_detail_list_item.xml`, `res/layout/dialog_paid_live_prepare_list_item.xml`, `res/layout/dialog_video_room_master_exit.xml`, `res/layout/dialog_video_team_pk_common_op.xml`, `res/layout/dialog_video_team_pk_fight.xml`, `res/layout/dialog_video_team_pk_leader_invite.xml`, `res/layout/dialog_video_team_pk_team.xml`, `res/layout/dialog_video_team_pk_user_invite.xml`, `res/layout/fragment_live_pager_pk_tab.xml`, `res/layout/fragment_live_preview.xml`, `res/layout/fragment_rank_video_room.xml`, `res/layout/fragment_video_master_multi_room_detail.xml`, `res/layout/fragment_video_master_room_detail.xml`, `res/layout/fragment_video_slave_multi_room_detail.xml`, `res/layout/fragment_video_slave_room_detail.xml`, `res/layout/item_dynamic_master_banner.xml`, `res/layout/item_home_live_master_banner.xml`, `res/layout/item_home_live_room.xml`, `res/layout/item_home_live_room_attention.xml`, `res/layout/item_home_live_room_hot.xml`, `res/layout/item_pk_1v1_history.xml`

### ج) الطبقات المشتركة داخل الغرفة (Chat / Overlays / Controls)
| الكلاس | الوظيفة |
| --- | --- |
| `IRoomBlackView` | Room Moderator / Banned Control (المشرف / الحظر) |
| `IRoomInviteView` | Room Component / Overlay |
| `IRoomManagerView` | Room Moderator / Banned Control (المشرف / الحظر) |
| `IRoomMemberView` | Room Component / Overlay |
| `IRoomSettingView` | Room Component / Overlay |
| `IRoomSearchView` | Room Component / Overlay |
| `BaseRoomFrameActivity` | Room Component / Overlay |
| `RoomFrameActivity` | Room Component / Overlay |
| `RoomFrameLoopActivity` | Room Component / Overlay |
| `CustomRoomBackgroundActivity` | Room Component / Overlay |
| `RoomCardSettingsActivity` | Room Component / Overlay |
| `RoomFinishedActivity` | Room Component / Overlay |
| `RoomInviteActivity` | Room Component / Overlay |
| `RoomManagerListActivity` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomPersonalChatDialog` | Room Component / Overlay |
| `RoomPlayTipActivity` | Room Component / Overlay |
| `RoomSelectBackgroundActivity` | Room Component / Overlay |
| `RoomSelectMicBgActivity` | Mic Seat Controller (إدارة مقاعد المايك) |
| `RoomSettingsActivity` | Room Component / Overlay |
| `RoomTopicActivity` | Room Component / Overlay |
| `RoomLuckyBagRecordActivity` | Room Component / Overlay |
| `UploadCustomRoomBackgroundDialog` | Room Component / Overlay |
| `LiveCheckWarnDialog` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomExceptionUserDialog` | Room Moderator / Banned Control (المشرف / الحظر) |
| `RoomContributeListDialog` | Room Component / Overlay |
| `ExitRecommendRoomDialog` | Room Component / Overlay |
| `RoomMasterBackgroundDialog` | Room Master / Host (المضيف / المذيع) |
| `RoomGameCoinBackDialog` | Room Component / Overlay |
| `RoomFunctionDialog` | Room Component / Overlay |
| `SendFeeRoomGiftDialog` | Room Component / Overlay |

---

## 2. نظام الـ VIP والنبلاء (الأدوار، الامتيازات، والموارد)
- **دور المشتري/المُهدي (`Buyer/Sender`)**: شاشات الشراء والتجديد وإهداء الـ VIP لصديق.
- **دور حامل الـ VIP (`VIP Holder`)**: شارة المستوى (`vipGrade`/`nobleLevel`)، مركبة دخول `SVGA` عند دخول الغرفة، إطار صورة (`Avatar Frame`)، فقاعة دردشة، وضع التخفي/مكافحة الطرد (`stealth`/`antiKick`) حسب الكود.
- **دور الزائر غير المشترك (`Non-VIP`)**: يرى شارات وامتيازات الـ VIP للآخرين وتظهر له أزرار الترقية/الاشتراك.

| كلاس الـ VIP | الدور / المسؤولية | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `SendVipAttachment` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipAttachment |
| `SendVipStateAttachment` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipStateAttachment |
| `CustomAttachParser` | VIP Model / Controller | SendVipAttachment, SendVipStateAttachment |
| `RankItemInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `NIMSendVipBean` | VIP Buyer / Gifter (شراء/إهداء VIP) | vipGrade |
| `VipDetailInfo` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipProdBean` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VipProdListBean` | VIP Model / Controller | VipProdListBean |
| `VipSendRecordBean` | VIP Buyer / Gifter (شراء/إهداء VIP) | vipGrade |
| `VipSendRecordListBean` | VIP Buyer / Gifter (شراء/إهداء VIP) | VipSendRecordListBean |
| `VipStateBean` | VIP Model / Controller | VipStateBean |
| `VipNameView` | VIP Model / Controller | VipNameView |
| `MsgViewHolderSendVip` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipAttachment, sendVipAttachment |
| `MsgViewHolderSendVipState` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipStateAttachment, sendVipStateAttachment, sendVipStateAttachment2 |
| `MainPersonalChatActivity` | VIP Model / Controller | SendVipSingleDialog, sendVipSingleDialog |
| `MessageAdapter` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `VideoRoomDetailsFragment` | VIP Tiers & Privileges Showcase | vipGrade |
| `VipMicroWaveView` | VIP Model / Controller | VipMicroWaveView |
| `AudioMicView` | VIP Gating / Badge / Entrance Effect | vipGrade |
| `PersonalChatFragment` | VIP Model / Controller | SendVipSingleDialog, sendVipSingleDialog |
| `MineCenterFragment` | VIP Tiers & Privileges Showcase | vipGrade |
| `UserInfoActivity` | VIP Tiers & Privileges Showcase | vipGrade |
| `MessageListFragment` | VIP Gating / Badge / Entrance Effect | SendVipDialog, vipGrade |
| `SendVipRecordAdapter` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipRecordAdapter |
| `SendVipDialog` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipDialog, SendVipRecordDialog, SendVipPresenter, sendVipDialog, vipGrade, sendVipRecordDialog |
| `SendVipRecordDialog` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipRecordAdapter, SendVipPresenter, SendVipRecordDialog |
| `SendVipSingleDialog` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipRecordDialog, SendVipSingleDialog, SendVipPresenter, sendVipSingleDialog, vipGrade, sendVipRecordDialog |
| `SendVipPresenter` | VIP Buyer / Gifter (شراء/إهداء VIP) | SendVipPresenter, sendVipPresenter, vipGrade |
| `BaseJSInterface` | VIP Model / Controller | openVipPage |
| `VipLevelImageView` | VIP Tiers & Privileges Showcase | VipLevelImageView |
| `VipIdView` | VIP Model / Controller | VipIdView |

- **ملفات Layout الـ VIP (10)**: `res/layout/dialog_send_single_vip.xml`, `res/layout/dialog_send_vip.xml`, `res/layout/dialog_send_vip_record.xml`, `res/layout/item_send_vip_record.xml`, `res/layout/layout_msg_view_holder_room_send_vip.xml`, `res/layout/layout_vip_id_view.xml`, `res/layout/list_item_chatroom_tip_vip.xml`, `res/layout/list_item_online_user_vip_empty.xml`, `res/layout/list_item_online_user_vip_title.xml`, `res/layout/view_gift_tip_vip.xml`
- **موارد وصور VIP في `res/` و`assets/` (60)**: `res/drawable-xxhdpi-v4/icon_send_vip_action.webp`, `res/drawable/bitmap_ic_online_become_vip_end.xml`, `res/drawable/bitmap_online_vip_member1.xml`, `res/drawable/bitmap_online_vip_member10.xml`, `res/drawable/bitmap_online_vip_member2.xml`, `res/drawable/bitmap_online_vip_member3.xml`, `res/drawable/bitmap_online_vip_member4.xml`, `res/drawable/bitmap_online_vip_member5.xml`, `res/drawable/bitmap_online_vip_member6.xml`, `res/drawable/bitmap_online_vip_member7.xml`, `res/drawable/bitmap_online_vip_member8.xml`, `res/drawable/bitmap_online_vip_member9.xml`, `res/mipmap-xxhdpi-v4/ic_gift_title_become_vip.webp`, `res/mipmap-xxhdpi-v4/ic_me_vip_family.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip1.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip10.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip2.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip3.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip4.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip5.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip6.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip7.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip8.webp`, `res/mipmap-xxhdpi-v4/ic_medal_pid_vip9.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_10.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_6.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_7.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_8.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_9.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_fifth.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_first.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_fourth.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_second.webp`, `res/mipmap-xxhdpi-v4/ic_noble_banner_enter_third.webp`, `res/mipmap-xxhdpi-v4/ic_online_become_vip_end.webp`, `res/mipmap-xxhdpi-v4/ic_online_become_vip_start.webp`, `res/mipmap-xxhdpi-v4/ic_online_vip_member1.webp`, `res/mipmap-xxhdpi-v4/ic_online_vip_member10.webp`, `res/mipmap-xxhdpi-v4/ic_online_vip_member2.webp`, `res/mipmap-xxhdpi-v4/ic_online_vip_member3.webp`
- **واجهات VIP API / URLs**: `https://beta.ligo.wooyavip.com`, `https://ligo.res.wooyavip.com`, `wss://ligo.im.wooyavip.com/`
- **نصوص VIP المستخرجة**: `become_vip`: "Become VIP" | `chat_to_vip_title`: "This function is only open to VIP%d users" | `cp_privilege_title`: "CP Privileges" | `distinguish_guest_hint`: "You don't have VIP\n VIP is a symbol of the noble status in this room" | `face_anim_unlock`: "This emoji is for VIP%d only" | `gift_item_title_vip`: "VIP" | `gift_title_become_vip`: "Become to VIP to give exclusive gifts." | `go_vip`: "Confirm" | `ic_cp_space_privilege_bg`: "ic_cp_space_privilege_bg" | `ic_send_vip_im_bg1`: "ic_send_vip_im_bg1" | `ic_send_vip_im_bg2`: "ic_send_vip_im_bg2" | `ic_send_vip_im_bg3`: "ic_send_vip_im_bg3" | `ic_send_vip_im_bg4`: "ic_send_vip_im_bg4" | `ic_send_vip_im_bg5`: "ic_send_vip_im_bg5" | `ic_user_center_vip_bg1`: "ic_user_center_vip_bg1" | `ic_user_center_vip_bg10`: "ic_user_center_vip_bg10" | `ic_user_center_vip_bg2`: "ic_user_center_vip_bg2" | `ic_user_center_vip_bg3`: "ic_user_center_vip_bg3" | `ic_user_center_vip_bg4`: "ic_user_center_vip_bg4" | `ic_user_center_vip_bg5`: "ic_user_center_vip_bg5" | `ic_user_center_vip_bg6`: "ic_user_center_vip_bg6" | `ic_user_center_vip_bg7`: "ic_user_center_vip_bg7" | `ic_user_center_vip_bg8`: "ic_user_center_vip_bg8" | `ic_user_center_vip_bg9`: "ic_user_center_vip_bg9" | `ic_user_info_noble_frame_bg_cp_3`: "ic_user_info_noble_frame_bg_cp_3"

---

## 3. نظام القنابل وصناديق الحظ والظرف الأحمر (Bombs / LuckyBox / RedPacket — آلية العمل)
> **تسلسل العمل القياسي في الكود**:
> 1. **الإطلاق/الشحن (`Launch`)**: تفعيل القنبلة/الصندوق عبر إنفاق عملات/هدايا بالغرفة أو شحن عداد التقدم.
> 2. **العد التنازلي والبث (`Countdown & Broadcast`)**: إرسال إشعار Socket/IM لجميع من في الغرفة مع مؤقت عد تنازلي عائم فوق الغرفة.
> 3. **الالتقاط (`Claim / Grab`)**: عند انتهاء العد التنازلي يضغط الحضور لالتقاط المكافأة وفق شروط الأهلية (متابعة/تواجد بالغرفة).
> 4. **التشغيل البصري (`Visuals`)**: تشغيل أنيميشن `.svga` للانفجار/الفتح وعرض قائمة الفائزين.

| كلاس القنبلة / الصندوق | المرحلة في دورة العمل | الإشارات والحقول المكتشفة |
| --- | --- | --- |
| `BlindBoxConfig` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxGiftAttachment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxGiftItem` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxNewest` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxRankItem` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxRecordItem` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | blindbox |
| `BombCarouseBean` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | BombCarouseBean |
| `BombLevelReward` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | BombLevelReward |
| `BombPrize` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | BombPrize |
| `BombRecordBean` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | BombRecordBean |
| `FamilyAirdropGiftInfo` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | FamilyAirdropGiftInfo |
| `BlindBoxFullBannerAttachment` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | BlindBoxFullBannerAttachment |
| `RedPacketAttachment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `FullBlindBoxBannerActionStrategy` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | blindbox |
| `LuckyBagDestroyActionStrategy` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagDestroyActionStrategy |
| `RoomLuckyBagActionStrategy` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagActionStrategy |
| `ActionDialogInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RedPacketInfoV2` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ShareRedBagInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `WebViewInfo` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RoomLuckyBoxAddGold` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBoxAddGold |
| `LuckyBagInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagInfo |
| `LuckyBagRecordInfo` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagRecordInfo |
| `IShareCore` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `ShareCoreImpl` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | redpacket, LuckyBox |
| `RoomFrameActivity` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | Explode, explode |
| `RoomLuckyBagRecordActivity` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordActivity |
| `RoomLuckyBagRecordAdapter` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagRecordAdapter |
| `AudioRoomDetailsFragment` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | blindbox, countDown |
| `RoomLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | RoomLuckyBagFragment |
| `WorldLuckyBagFragment` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | WorldLuckyBagFragment |
| `VideoRoomMasterDetailsFragment` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | countDown, countdown |
| `LuckyBagBannerView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagBannerView |
| `LuckyBagCountView` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagCountView |
| `LuckyBagFloatProgressView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagFloatProgressView |
| `LuckyBagFloatView` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | LuckyBagFloatView |
| `LuckyBagTypeItemView` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagTypeItemView |
| `LuckyBagTypeView` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | LuckyBagTypeView |
| `RoomBannerViewPager` | 2) العد التنازلي والبث بالغرفة (Countdown & Room Broadcast) | redpacket, LuckyBox |
| `BlindBoxDialog` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxPresenter` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxRankDialog` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxRankListFragment` | 4) نموذج بيانات / واجهة قنبلة أو صندوق حظ (Bomb / Box UI & State) | blindbox |
| `BlindBoxRecordDialog` | 3) الالتقاط وتوزيع الجوائز (Claim / Grab & Reward Split) | blindbox |
| `BlindBoxRuleDialog` | 1) الإطلاق والشحن (Launch / Recharge Trigger) | blindbox |

- **ملفات Layout القنابل والصناديق (25)**: `res/layout/activity_lucky_bag_record_list_item.xml`, `res/layout/activity_lucky_bag_record_list_item_header.xml`, `res/layout/dialog_blind_box.xml`, `res/layout/dialog_blind_box_rank.xml`, `res/layout/dialog_blind_box_rank_list.xml`, `res/layout/dialog_blind_box_record.xml`, `res/layout/dialog_blind_box_rule.xml`, `res/layout/dialog_layout_room_lucky_bag.xml`, `res/layout/dialog_lucky_bag_receive.xml`, `res/layout/dialog_lucky_bag_receive_detail.xml`, `res/layout/fragment_room_lucky_bag.xml`, `res/layout/fragment_world_lucky_bag.xml`, `res/layout/item_blind_box_notice.xml`, `res/layout/item_blindbox_gift.xml`, `res/layout/layout_widget_lucky_bag_count.xml`, `res/layout/layout_widget_lucky_bag_float.xml`, `res/layout/layout_widget_lucky_bag_type.xml`, `res/layout/layout_widget_lucky_bag_type_item.xml`, `res/layout/list_item_chatrrom_msg_blind_box.xml`, `res/layout/view_blind_box_jackpot.xml`, `res/layout/view_blind_box_tab.xml`, `res/layout/view_item_blind_box_rank.xml`, `res/layout/view_item_blind_box_record.xml`, `res/layout/view_item_blind_box_record_expend.xml`, `res/layout/view_item_blind_box_record_gift.xml`
- **أصول القنابل في `res/` و`assets/` (50)**: `assets/roomPacket/lred_packet_room.svga`, `res/drawable/bg_item_blind_box_rank_normal.xml`, `res/drawable/bg_item_blind_box_rank_top1.xml`, `res/drawable/bg_item_blind_box_rank_top2.xml`, `res/drawable/bg_item_blind_box_rank_top3.xml`, `res/drawable/bitmap_combo_gift_item_blind_box_normal.xml`, `res/drawable/item_blindbox_gift_tv_bg.xml`, `res/mipmap-ldrtl-xxhdpi-v4/ic_lucky_bag_title_bg.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb1.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb10.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb2.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb3.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb4.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb5.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb6.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb7.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb8.webp`, `res/mipmap-xxhdpi-v4/egg_gift_bg_bomb9.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_backpack.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_close.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_coin.png`, `res/mipmap-xxhdpi-v4/ic_bomb_default_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_dialog_has_boom.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_dialog_user_bg1.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_dialog_user_bg2.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_dialog_user_bg3.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_dialog_user_wear1.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_empty.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_crystals_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_crystals_progress.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_crystals_progress_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_crystals_progress_light.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_left_arrow.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_level_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_reward_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_reward_drive.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_reward_gift_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_reward_item_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_reward_mini_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_right_arrow.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_main_user_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_notifiy.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_rank.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_reward_detail_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_reward_detail_close.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_reward_detail_light.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_rule.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_rule_index_bg.webp`, `res/mipmap-xxhdpi-v4/ic_bomb_rule_list_bg.webp`
- **واجهات API / URLs للقنابل**: _None_
- **نصوص القنابل المستخرجة**: `added_to_treasure_chest`: "add %d coins into" | `blindbox_gift_can_not_name`: "This gift does not support one-click naming" | `blindbox_gift_congratulations`: "Congratulations on the Bind Box, you get %s" | `blindbox_gift_congratulations_room`: "Congratulations on the Bind Box you sent, %1s get %2s" | `blindbox_gift_congratulations_tip`: "Congratulations to %1s for winning %2s*%3s" | `blindbox_gift_send_room_on_mic_tip`: "Network error" | `blindbox_gift_send_room_owner_tip`: "Network error" | `blindbox_gift_unlock`: "You need to reach higher wealth levels to unlock this gift" | `blindbox_gift_welcome_to_room`: "Welcome to %s's room" | `blindbox_list_empty`: "No Blind Box Record" | `blindbox_mini`: "blindbox_mini" | `blindbox_rank`: "Rank" | `blindbox_rank_title`: "Blind Box Rank" | `blindbox_record`: "Record" | `blindbox_record_gift_user`: "Receiver:%s" | `blindbox_record_title`: "Blind Box Record" | `blindbox_rule_title`: "Rules" | `blindbox_rules`: "Rules" | `blindbox_send`: "Send" | `blindbox_tab_advanced`: "Advanced"

---

## 4. نظام الهدايا وملفات `.svga` والرسوميات المتحركة (المكان والدور الدقيق)

### أ) كلاسات الهدايا ولوحة الإرسال
| كلاس الهدية | الدور والمكان | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `AppGlobalVariableKt` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `BaseMvpPresenter` | Gift Logic / Controller | BaseMvpPresenter |
| `DynamicGiftUserUpdate` | Gift Logic / Controller | DynamicGiftUserUpdate |
| `LuckyRainGift` | Gift Logic / Controller | giftId, giftName |
| `ExpendInfo` | Gift DTO / Pricing & Media Model | giftName, GiftName |
| `BlindBoxGiftAttachment` | Gift Logic / Controller | giftId |
| `BlindBoxGiftItem` | Gift DTO / Pricing & Media Model | giftId, giftName |
| `BlindBoxNewest` | Gift Logic / Controller | giftId, giftName |
| `CelebrityGiftDetailBean` | Gift DTO / Pricing & Media Model | giftName |
| `CelebrityGiftInfoBean` | Gift DTO / Pricing & Media Model | CelebrityGiftInfoBean |
| `LayoutWidgetDynamicViewBinding` | Gift Logic / Controller | SVGAImageView, sVGAImageView |
| `ExploreFullBanner` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | giftId, giftName |
| `DynamicGiftListResponseBean` | Gift DTO / Pricing & Media Model | DynamicGiftListResponseBean |
| `DynamicGiftUserBean` | Gift DTO / Pricing & Media Model | giftCoin, giftName |
| `SVGAExtKt` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | SVGAImageView, sVGAImageView |
| `FamilyAirdropGiftInfo` | Gift DTO / Pricing & Media Model | FamilyAirdropGiftInfo |
| `FamilyAirdropReceivedGiftBean` | Gift DTO / Pricing & Media Model | giftId, giftName |
| `GameCoinBackGiftBean` | Gift DTO / Pricing & Media Model | giftId, giftPrice, giftType |
| `ComboGiftUIModel` | Gift DTO / Pricing & Media Model | comboCount, giftId, giftType |
| `EggFreeGiftInfo` | Gift DTO / Pricing & Media Model | EggFreeGiftInfo |
| `EggGiftInfo` | Gift DTO / Pricing & Media Model | giftId, giftName, giftType |
| `EggGiftInfos` | Gift DTO / Pricing & Media Model | EggGiftInfos |
| `GiftActInfo` | Gift DTO / Pricing & Media Model | GiftActInfo |
| `GiftAnim` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | GiftAnim |
| `GiftCoreImpl` | Gift Logic / Controller | giftName |
| `GiftInfo` | Gift DTO / Pricing & Media Model | giftId, giftName, giftType |
| `GiftListInfo` | Gift DTO / Pricing & Media Model | GiftListInfo |
| `GiftNamingInfoBean` | Gift DTO / Pricing & Media Model | GiftNamingInfoBean |
| `GiftReceiveInfo` | Gift DTO / Pricing & Media Model | comboCount, giftId |
| `GiftTabBean` | Gift DTO / Pricing & Media Model | GiftTabBean |
| `IGiftCore` | Gift Logic / Controller | IGiftCore |
| `IGiftCoreClient` | Gift Logic / Controller | IGiftCoreClient |
| `IMSendGiftBean` | Gift DTO / Pricing & Media Model | giftId, giftName, giftType |
| `IMSendTeamGiftBean` | Gift DTO / Pricing & Media Model | comboNum, giftId, giftName, giftType |
| `LaborUnionGiftDetailBean` | Gift DTO / Pricing & Media Model | LaborUnionGiftDetailBean |
| `LuckyGiftBackInfo` | Gift DTO / Pricing & Media Model | LuckyGiftBackInfo |
| `UpgradeGiftInfoBean` | Gift DTO / Pricing & Media Model | giftId |
| `UserRelationGiftRewardDTO` | Gift DTO / Pricing & Media Model | UserRelationGiftRewardDTO |
| `WishGiftBean` | Gift DTO / Pricing & Media Model | giftName |
| `WishGiftListBean` | Gift DTO / Pricing & Media Model | WishGiftListBean |
| `GiftComboUtils` | Gift Logic / Controller | GiftComboUtils |
| `UserInviteRewardBean` | Gift DTO / Pricing & Media Model | giftId, giftName, giftType |
| `BlindBoxFullBannerAttachment` | Room SVGA / Banner Playback Layer (تشغيل التأثير في الغرفة) | giftId, giftName |
| `BurstGiftAttachment` | Gift Logic / Controller | giftId, giftName, giftType |
| `GiftAttachment` | Gift Logic / Controller | GiftAttachment |
| `LuckyGiftAttachment` | Gift Logic / Controller | giftId, giftName |
| `GiftRelationAttachment` | Gift Logic / Controller | GiftRelationAttachment |
| `NimGiftAttachment` | Gift Logic / Controller | giftId |
| `SendGiftAttachment` | Gift Logic / Controller | SendGiftAttachment |
| `SendTeamGiftAttachment` | Gift Logic / Controller | SendTeamGiftAttachment |

- **ملفات Layout الهدايا (30)**: `res/layout/activity_celebirty_gift.xml`, `res/layout/activity_gift_good_list_item.xml`, `res/layout/activity_gift_wall_state_edit_list_item.xml`, `res/layout/activity_gift_wall_state_eidt.xml`, `res/layout/activity_store_backpack.xml`, `res/layout/activity_theme_backpack.xml`, `res/layout/dialog_bottom_gift_rv.xml`, `res/layout/dialog_celebrity_gift_preview.xml`, `res/layout/dialog_gift_number.xml`, `res/layout/dialog_gift_number2.xml`, `res/layout/dialog_gift_number3.xml`, `res/layout/dialog_gift_number_item.xml`, `res/layout/dialog_gift_number_item2.xml`, `res/layout/dialog_layout_naming_gift_wall.xml`, `res/layout/dialog_layout_naming_gift_wall_rank.xml`, `res/layout/dialog_layout_naming_gift_wall_rule.xml`, `res/layout/dialog_layout_once_naming_gift.xml`, `res/layout/dialog_layout_send_fee_room_gift.xml`, `res/layout/dialog_message_gift_detail.xml`, `res/layout/dialog_message_send_gift.xml`, `res/layout/dialog_send_gift.xml`, `res/layout/fragment_dynamic_gift_list.xml`, `res/layout/fragment_list_expend_gift_item.xml`, `res/layout/fragment_room_gift_act_tab.xml`, `res/layout/fragment_room_gift_list.xml`, `res/layout/fragment_room_gift_tab.xml`, `res/layout/fragment_userpage_honor_gifts.xml`, `res/layout/item_blindbox_gift.xml`, `res/layout/item_broadcast_big_gift.xml`, `res/layout/item_broadcast_big_gift_discover.xml`
- **واجهات Gift / SVGA APIs**: `[GET] /user/grade/list -> com.tongdaxing.xchat_core.mvi.api.ServerApi.getUserGradeList() : hxb<ServiceResult<GiftPagerSelectorInfo>>`, `[GET] /gift/namingList -> com.tongdaxing.xchat_core.mvi.api.ServerApi.giftNamingInfo() : hxb<ServiceResult<List<GiftInfo>>>`

### ب) الفهرس الدقيق لملفات ومراجع `.svga` و`.pag` وLottie (128)
| المسار أو المرجع | المصدر | الحجم | الدور الوظيفي | المكان داخل التطبيق |
| --- | --- | ---: | --- | --- |
| `assets/giftBanner/gift_full_banner_level1.svga` | APK assets/ | 145.8 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level2.svga` | APK assets/ | 216.9 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level3.svga` | APK assets/ | 157.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/giftBanner/gift_full_banner_level4.svga` | APK assets/ | 285.6 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/home/home_room_running.svga` | APK assets/ | 0.8 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab1.svga` | APK assets/ | 28.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab2.svga` | APK assets/ | 28.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab3.svga` | APK assets/ | 23.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/home/main_tab4.svga` | APK assets/ | 25.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/audiolianmicro.svga` | APK assets/ | 5.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicro.svga` | APK assets/ | 2.8 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicroleft.svga` | APK assets/ | 2.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/linkMic/inlianmicroright.svga` | APK assets/ | 2.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/local_resource.json` | APK assets/ | 143.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/luckyPound/1.svga` | APK assets/ | 72.5 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/10.svga` | APK assets/ | 89.8 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/2.svga` | APK assets/ | 77.2 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/3.svga` | APK assets/ | 77.9 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/4.svga` | APK assets/ | 80.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/5.svga` | APK assets/ | 74.0 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/6.svga` | APK assets/ | 76.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/7.svga` | APK assets/ | 78.8 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/8.svga` | APK assets/ | 83.8 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyPound/9.svga` | APK assets/ | 84.7 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyRain/button.svga` | APK assets/ | 1281.3 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyRain/click.svga` | APK assets/ | 821.1 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/luckyRain/ready_go.svga` | APK assets/ | 1172.4 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/minimizeState/audio.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/onlineState/microredwave.svga` | APK assets/ | 1.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/onlineState/user_live.svga` | APK assets/ | 0.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/ranklist/ic_rank_contribute_reward1.svga` | APK assets/ | 35.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/ranklist/ic_rank_contribute_reward2.svga` | APK assets/ | 38.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/ranklist/ic_rank_contribute_reward3.svga` | APK assets/ | 39.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/ranklist/ic_rank_contribute_reward4.svga` | APK assets/ | 35.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/ranklist/ic_rank_contribute_reward5.svga` | APK assets/ | 27.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/refresh/act_loading.svga` | APK assets/ | 628.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/refresh/refresh.svga` | APK assets/ | 17.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/refresh/refresh1.svga` | APK assets/ | 546.9 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/refresh/refresh2.svga` | APK assets/ | 524.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/refresh/refresh3.svga` | APK assets/ | 563.4 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomAudioPk/ic_room_pk_match.svga` | APK assets/ | 12.3 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomAudioPk/ic_room_pk_progress_left.svga` | APK assets/ | 18.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomAudioPk/ic_room_pk_progress_punish.svga` | APK assets/ | 17.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomAudioPk/ic_room_pk_progress_right.svga` | APK assets/ | 19.8 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomGift/ic_room_gift.svga` | APK assets/ | 17.2 KB | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `assets/roomLevel/room_level_redpack.svga` | APK assets/ | 3.5 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPacket/lred_packet_room.svga` | APK assets/ | 22.5 KB | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `assets/roomPk/ic_pk_result_wait.svga` | APK assets/ | 2.4 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_countdown.svga` | APK assets/ | 4.0 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_approach_start.svga` | APK assets/ | 186.3 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/pk_voice.svga` | APK assets/ | 366.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/team_pk_start.svga` | APK assets/ | 231.4 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPk/team_pk_start_ar.svga` | APK assets/ | 231.2 KB | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `assets/roomPlant/plantbean.svga` | APK assets/ | 45.6 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roomPlant/plantbeanreward.svga` | APK assets/ | 20.3 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roommode/music_play.svga` | APK assets/ | 41.7 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roommode/music_play2.svga` | APK assets/ | 1.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roommode/room_mode_play.svga` | APK assets/ | 8.1 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/roommode/room_party_mode_center.svga` | APK assets/ | 150.8 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `assets/supplierconfig.json` | APK assets/ | 0.2 KB | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svga` | Code Ref (`CustomSvgaImageView$drawSvgaEffect$5`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svgaplayer.SVGA` | Code Ref (`CustomSvgaImageView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.erban.libcommon.svga.Svga` | Code Ref (`CustomSvgaImageView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.erban.libcommon.svga` | Code Ref (`SVGAImageViewExtKt$loadResource$3$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.erban.libcommon.svga.SVGA` | Code Ref (`SVGAImageViewExtKt$loadResource$3$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.pag` | Code Ref (`AccountInfo`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `this.svga` | Code Ref (`LayoutWidgetDynamicViewBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `R.id.svga` | Code Ref (`LayoutWidgetDynamicViewBinding`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `R.string.svga` | Code Ref (`GiftComboUtils`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `this._binding.svga` | Code Ref (`DynamicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `layoutWidgetDynamicViewBinding.svga` | Code Ref (`DynamicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `onlineState/microredwave.svga` | Code Ref (`DynamicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `styleable.Pag` | Code Ref (`PageIndicatorView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `luckyRain/click.svga` | Code Ref (`LuckyRainDialogKt$RainContent$8$1`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `com.opensource.svgaplayer.Svga` | Code Ref (`f`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.opensource.svgaplayer.loader.Svga` | Code Ref (`f`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `luckyRain/ready_go.svga` | Code Ref (`f`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `roommode/music_play.svga` | Code Ref (`MusicPlayerView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `home/home_room_running.svga` | Code Ref (`ExitRecommendRoomAdapter`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `androidx.compose.foundation.pag` | Code Ref (`RoomFunctionDialogKt$RoomFunctionDialogView$2$1$1$1$1$1$1`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomLevel/room_level_redpack.svga` | Code Ref (`AudioRoomDetailsFragment`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomGift/ic_room_gift.svga` | Code Ref (`AudioRoomDetailsFragment`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `linkMic/inlianmicro.svga` | Code Ref (`VideoMasterBottomView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `giftBanner/gift_full_banner_level4.svga` | Code Ref (`RoomBigGiftBannerView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `giftBanner/gift_full_banner_level3.svga` | Code Ref (`RoomBigGiftBannerView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `giftBanner/gift_full_banner_level1.svga` | Code Ref (`RoomBigGiftBannerView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `giftBanner/gift_full_banner_level2.svga` | Code Ref (`RoomBigGiftBannerView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `luckyPound/1.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/2.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/3.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/4.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/5.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/6.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/7.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/8.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/9.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `luckyPound/10.svga` | Code Ref (`LuckyPoundView`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `roomPk/team_pk_start_ar.svga` | Code Ref (`TeamPkDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPk/team_pk_start.svga` | Code Ref (`TeamPkDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roommode/room_mode_play.svga` | Code Ref (`AudioMicNormalLayout`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `roommode/room_party_mode_center.svga` | Code Ref (`AudioMicNormalLayout`) | - | **Chat Bubble / Mic Wave Effect (فقاعة/موجة)** | Room Chat Item Background / Voice Room Mic Wave Ring |
| `com.wooya.mobile.room.avroom.widget.micro.Svga` | Code Ref (`AudioMicView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPk/ic_pk_result_wait.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPk/pk_approach_countdown.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPk/pk_approach_start.svga` | Code Ref (`PkPageDetailView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPacket/lred_packet_room.svga` | Code Ref (`LuckyBagFloatView`) | - | **Bomb / LuckyBox / Red-Packet Effect** | Room Floating Bomb Countdown -> Claim/Explosion Overlay |
| `roomAudioPk/ic_room_pk_progress_punish.svga` | Code Ref (`AudioRoomPkProgressBarView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomAudioPk/ic_room_pk_progress_left.svga` | Code Ref (`AudioRoomPkProgressBarView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomAudioPk/ic_room_pk_progress_right.svga` | Code Ref (`AudioRoomPkProgressBarView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `roomPlant/plantbeanreward.svga` | Code Ref (`PlantBeansDialog`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.view.Pag` | Code Ref (`GiftActTabPagerFragment`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `com.shencoder.pagergridlayoutmanager.Pag` | Code Ref (`GiftRvPagerFragment`) | - | **Gift Luxury / Combo Animation** | Gift Tray Selection (`GiftDialog`) -> Fullscreen Room `SVGAImageView` |
| `roomAudioPk/ic_room_pk_match.svga` | Code Ref (`AudioRoomPkInvateWaitTimeDialog`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `ranklist/ic_rank_contribute_reward1.svga` | Code Ref (`RankListActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `ranklist/ic_rank_contribute_reward2.svga` | Code Ref (`RankListActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `ranklist/ic_rank_contribute_reward3.svga` | Code Ref (`RankListActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `ranklist/ic_rank_contribute_reward4.svga` | Code Ref (`RankListActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `ranklist/ic_rank_contribute_reward5.svga` | Code Ref (`RankListActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roommode/music_play2.svga` | Code Ref (`UserInfoModifyActivity`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.tongdaxing.xchat_core.ext.SVGA` | Code Ref (`CoupleCertificateDialog`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `onlineState/user_live.svga` | Code Ref (`UserPageMiniLiveView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentNimRecentContactsBinding2.svga` | Code Ref (`MessageListFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentNimRecentContactsBinding5.svga` | Code Ref (`MessageListFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `fragmentNimRecentContactsBinding7.svga` | Code Ref (`MessageListFragment`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `roomPk/pk_voice.svga` | Code Ref (`HomeItemView`) | - | **PK Battle / Level-Up Animation** | Room PK Split Header / Honor Level-Up Overlay |
| `minimizeState/audio.svga` | Code Ref (`MinimizeView`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |
| `com.wooya.mobile.ui.widget.pag` | Code Ref (`PagerLayoutManager`) | - | **Interactive Room / UI Animation** | Triggered via `SVGAParser` in Room or Store Preview |

---

## 5. متجر الإطارات والدخوليات والزينة (Frames, Entrances/Mounts & Dress-Up Mall)
> **أدوار المتجر والمقتنيات**:
> - **المشتري / المُهدي (`Buyer / Gifter`)**: يتصفح أقسام المتجر (**إطارات الصورة**، **الدخوليات والمركبات**، **فقاعات الدردشة**، **موجات المايك**)، يعاين الـ `SVGA` أو الإطار قبل الدفع، يحدد المدة (7/15/30 يوم)، ثم يشتري لنفسه (`buyDress`/`buyProp`) أو يهدي لصديق (`giveProp`/`giveFriend`).
> - **المالك / المرتدي (`Owner / Wearer`)**: يدير مقتنياته من الحقيبة/الخزانة (`MyBag` / `Wardrobe`)، يقوم بالارتداء (`wear`/`equip`) أو الخلع (`takeOff`/`unwear`) وتجديد العناصر قبل انتهاء `expireTime`.
> - **الحضور بالغرفة والزائر (`Room Audience / Visitor`)**: يشاهد **الإطار** حول صورة المستخدم في مقاعد المايك والـ Chat والملف الشخصي، وعند دخول المالك للغرفة يُعرض تأثير **الدخولية (`Entrance Mount SVGA`)** تلقائياً للجميع عبر حدث الدخول.
>
> **آلية العمل في 4 خطوات**:
> 1. **العرض والمعاينة (`Preview`)**: تحميل تبويبات المتجر وتجربة أنيميشن الدخولية/الإطار محلياً قبل الشراء.
> 2. **الشراء/الإهداء (`Purchase/Gift`)**: خصم العملات وإضافة العنصر إلى حقيبة المستلم بتاريخ صلاحية (`expireTime`).
> 3. **التجهيز (`Equip/Wear`)**: تعيين `isUsing=1` وتحديث حقول المستخدم (`headwearUrl`, `mountUrl`, `bubbleUrl`).
> 4. **العرض المتزامن (`Room & Profile Sync`)**: بث المعرفات عند دخول الغرفة لتشغيل `.svga` الدخولية ورسم الإطار على الصورة الرمزية.

| كلاس المتجر / الزينة | المرحلة / الدور | الحقول والدوال المكتشفة |
| --- | --- | --- |
| `IMChatRoomMember` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear_name, headwear_url, headwear_vgg_url, enterEffect |
| `RankingItemInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwear_url |
| `RoomMemberComeInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | enterEffect |
| `DressInfo` | متجر الزينة والمظهر (Cosmetic Store / Model) | DressInfo |
| `ComboGiftUIModel` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl |
| `GiftReceiveInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearName, headwearUrl, headwearVggUrl |
| `HourRankBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `RankItemInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `RoomRankInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `CpHeadWear` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | CpHeadWear |
| `DressDisCountBean` | متجر الزينة والمظهر (Cosmetic Store / Model) | DressDisCountBean |
| `DressItemBean` | متجر الزينة والمظهر (Cosmetic Store / Model) | DressItemBean |
| `DressTabBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DressTabBean |
| `DressUpInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearId, headwearName, carId |
| `UserHomeDressUpInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearId, headwearName, carId |
| `NamingGiftItemUIModel` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `UserHomeWearGalleryBean` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVos |
| `UserInfo` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, carUrl, headwearName, headwearUrl, headwearVggUrl |
| `BeanUtils` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl, carUrl |
| `SocketAddress` | متجر الزينة والمظهر (Cosmetic Store / Model) | SocketAddress |
| `DressUpPresenter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, buyDress, headwearId, carId |
| `VideoRoomOnlineUserAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl, headwearUrl2, Equip |
| `BaseRoomDetailsFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwear |
| `AudioMicroView` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl |
| `AudioMicNormalLayout` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances |
| `AudioRoomPkPropSelectDialog` | متجر الزينة والمظهر (Cosmetic Store / Model) | AudioRoomPkPropSelectDialog |
| `DressExpendAdapter` | متجر الزينة والمظهر (Cosmetic Store / Model) | DressExpendAdapter |
| `BillDressMvpFragment` | متجر الزينة والمظهر (Cosmetic Store / Model) | BillDressMvpFragment |
| `MineCenterFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearVggUrl, headwearUrl, Equip |
| `RoomBgStoreActivity` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | RoomBgStoreActivity |
| `StoreActivity` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearUrl, headwearVggUrl |
| `StoreBackpackActivity` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreBackpackActivity |
| `ThemeStoreActivity` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ThemeStoreActivity |
| `DressUpMallItemAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | DressUpMallItemAdapter |
| `StoreDisCountAdapter` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreDisCountAdapter |
| `StoreItemAdapter` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | StoreItemAdapter |
| `StoreBuyConfirmDialog` | 2) الشراء أو الإهداء لصديق (Buyer vs Gifter / Duration Tiers) | StoreBuyConfirmDialog |
| `StoreGiveSelectDialog` | 2) الشراء أو الإهداء لصديق (Buyer vs Gifter / Duration Tiers) | StoreGiveSelectDialog |
| `StoreGradleSelectDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | StoreGradleSelectDialog |
| `StoreProductDetailDialog` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | StoreProductDetailDialog |
| `StoreRenewConfirmDialog` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreRenewConfirmDialog |
| `DressUpMallItemFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | Entrances, headwearId, Equip |
| `RoomBgStoreFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | RoomBgStoreFragment |
| `StoreFragment` | 3) الحقيبة والارتداء (Owner Equip / Wear / TakeOff & Expiry) | StoreFragment |
| `StoreTabFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreTabFragment |
| `ThemeStoreFragment` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | ThemeStoreFragment |
| `StoreBuyBehavior` | 2) الشراء أو الإهداء لصديق (Buyer vs Gifter / Duration Tiers) | StoreBuyBehavior |
| `StoreDisCountView` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreDisCountView |
| `StoreHeadBehavior` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreHeadBehavior |
| `StoreHeadView` | 1) واجهة المتجر والتصنيفات والمعاينة (Frames / Entrances / Bubbles Preview) | StoreHeadView |

- **ملفات Layout المتجر والإطارات والدخوليات (21)**: `res/layout/activity_room_bg_store.xml`, `res/layout/activity_store.xml`, `res/layout/activity_store_backpack.xml`, `res/layout/activity_theme_store.xml`, `res/layout/dialog_shop_use_rules.xml`, `res/layout/dialog_store_product_detail.xml`, `res/layout/dialog_store_simple_buy_confim.xml`, `res/layout/dialog_store_simple_renew_confim.xml`, `res/layout/fragment_dress_up_mall.xml`, `res/layout/fragment_dress_up_mall_list_item.xml`, `res/layout/fragment_list_mall_payout_item.xml`, `res/layout/fragment_store_tab.xml`, `res/layout/item_view_store_product.xml`, `res/layout/item_view_store_room_bg.xml`, `res/layout/item_view_store_tab.xml`, `res/layout/item_view_store_tab2.xml`, `res/layout/item_view_store_theme.xml`, `res/layout/layout_avatar_with_headwear.xml`, `res/layout/layout_widget_room_frame_pager_container.xml`, `res/layout/view_store_discount_item.xml`, `res/layout/view_store_head.xml`
- **موارد الإطارات (`Frames / Headwear` — 15)**: `res/drawable/tooltip_frame_dark.xml`, `res/drawable/tooltip_frame_light.xml`, `res/mipmap-xxhdpi-v4/ic_cb_gift_frame_high.webp`, `res/mipmap-xxhdpi-v4/ic_cb_gift_frame_low.webp`, `res/mipmap-xxhdpi-v4/ic_srore_tab_headwear.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_noble_frame_bg_10.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_noble_frame_bg_6.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_noble_frame_bg_7.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_noble_frame_bg_8.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_noble_frame_bg_9.webp`, `res/mipmap-xxhdpi-v4/ic_userinfo_dialog_frame_10.webp`, `res/mipmap-xxhdpi-v4/ic_userinfo_dialog_frame_6.webp`, `res/mipmap-xxhdpi-v4/ic_userinfo_dialog_frame_7.webp`, `res/mipmap-xxhdpi-v4/ic_userinfo_dialog_frame_8.webp`, `res/mipmap-xxhdpi-v4/ic_userinfo_dialog_frame_9.webp`
- **موارد الدخوليات والمركبات (`Entrances / Mounts / Cars` — 10)**: `res/drawable-ar/shape_shop_car_item_activity.xml`, `res/drawable-ar/shape_shop_car_item_level.xml`, `res/drawable-xhdpi-v4/ic_car_try_out.webp`, `res/drawable/shape_shop_car_item_activity.xml`, `res/drawable/shape_shop_car_item_level.xml`, `res/mipmap-xhdpi-v4/car_time.png`, `res/mipmap-xxhdpi-v4/ic_home_item_bride_bottom.webp`, `res/xml/scene_audio_mic_bride_1.xml`, `res/xml/scene_audio_mic_bride_2.xml`, `res/xml/scene_audio_mic_bride_3.xml`
- **موارد الفقاعات والزينة (`Bubbles / Waves / Decor` — 21)**: `res/drawable-hdpi-v4/nim_loading_small_white.png`, `res/drawable-xhdpi-v4/ic_dress_select_bg.webp`, `res/drawable-xhdpi-v4/nim_g_ic_failed_small.png`, `res/drawable/nim_progress_small_white.xml`, `res/mipmap-ar-xxhdpi-v4/ic_pk_result_lose_small.webp`, `res/mipmap-ar-xxhdpi-v4/ic_pk_result_win_small.webp`, `res/mipmap-xxhdpi-v4/ic_dress_mall_gold.webp`, `res/mipmap-xxhdpi-v4/ic_dress_mall_gold16.webp`, `res/mipmap-xxhdpi-v4/ic_dress_mall_gold_add.png`, `res/mipmap-xxhdpi-v4/ic_pk_result_lose_small.webp`, `res/mipmap-xxhdpi-v4/ic_pk_result_win_small.webp`, `res/mipmap-xxhdpi-v4/ic_room_set_tip_mall.webp`, `res/mipmap-xxhdpi-v4/ic_room_set_tip_mall_arrow.webp`, `res/mipmap-xxhdpi-v4/ic_small_naming_gift_level1.webp`, `res/mipmap-xxhdpi-v4/ic_small_naming_gift_level2.webp`, `res/mipmap-xxhdpi-v4/ic_small_naming_gift_level3.webp`, `res/mipmap-xxhdpi-v4/ic_srore_tab_mic_wave.webp`, `res/mipmap-xxhdpi-v4/ic_user_info_couple_decoration_heart.webp`, `res/mipmap-xxhdpi-v4/ic_wallet_recharge_coin_small.webp`, `res/mipmap-xxhdpi-v4/icon_music_pause_small.webp`, `res/mipmap-xxhdpi-v4/rain_packet_small.webp`
- **واجهات Store / DressUp APIs**: _None_
- **نصوص المتجر المستخرجة**: `ask_camera`: "Please give the app album permission so that it can be used normally." | `bill_dress_other`: "Other" | `bill_dress_record`: "Mall payout" | `blocked_small_gifts_effects`: "Special effects for small gifts in this room have been blocked" | `car`: "Ride" | `car_level_title`: "Level %s" | `charge_tips`: "Please select the amount of recharge" | `choice_withdraw_amount`: "Please select the withdrawal amount" | `com_accountkit_email_loading_title`: "Verifying your email address …" | `com_accountkit_email_login_title`: "Enter your email address" | `com_accountkit_email_verify_title`: "Open the email and confirm your email address" | `come_msg_tip_car`: "Come in %s" | `come_msg_tip_not_car`: "Coming" | `common_google_play_services_wear_update_text`: "New version of Google Play services needed. It will update itself shortly." | `complimentary_car`: "Give a car" | `complimentary_head_wear`: "Gift headdress" | `cp_rivilege_item_2_0`: "CP Headwear" | `cp_rivilege_item_3_0`: "CP Card" | `cp_rivilege_item_5_0`: "Room Chat Bubble" | `cp_rivilege_item_6_0`: "1v1 Private Chat Bubble" | `cp_rivilege_item_7_0`: "CP Ride" | `cp_space_show_tip`: "Close CP Card" | `dress_mall_activity_car`: "Activity" | `dress_mall_activity_headwear`: "Activity" | `dress_mall_level_car`: "Level car"
