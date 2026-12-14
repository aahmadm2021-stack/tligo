// Compact Security-Complete Dalvik Bytecode Summary for classes.dex
// Total Strings Indexed: 69171 of 69171 (566 security indicators preserved)
// Defined Classes: 7235

// === Security-Relevant Symbols, APIs & String Literals (566 matched — 100% preserved) ===
DES
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$UnSafeTrustManager;
Ljava/lang/ProcessBuilder;
MD5
RC4
SHA-1
SHA1
UnSafeTrustManager
addJavascriptInterface
checkServerTrusted
md5
setAllowFileAccess
setJavaScriptEnabled
sha1
\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                
\n        SELECT gameMark, uid, SUM(playTime) as playTime, MAX(time) as time, MAX(id) as id\n        FROM local_game_play_time_record \n        WHERE uid = ? AND time >= (? - 2592000000) \n        GROUP BY gameMark \n        ORDER BY SUM(playTime) DESC \n    
\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    
\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    
 (https://developer.android.com/reference/com/google/android/play/core/install/model/InstallErrorCode#
 AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))
 cipherSuite=
$sharedPreferencesName
', appSecret='
()Landroid/content/SharedPreferences;
). Please report to Google or use https://goo.gle/compose-feedback
; password: 
A valid Facebook client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk. Visit https://developers.facebook.com/docs/android/getting-started#add-app_id for more information.
APPROVED_CIPHER_SUITES
ApiKey cannot be null
Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.
At least one cipher suite is required
Call to Remote Config failed: %s. This may cause a degraded experience with Firebase Performance. Please reach out to Firebase Support https://firebase.google.com/support/
Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.
ConnectionSpec(cipherSuites=
DELETE FROM 
DELETE FROM SystemIdInfo WHERE work_spec_id IN (SELECT work_spec_id FROM SystemIdInfo LEFT JOIN WorkSpec ON work_spec_id = id WHERE WorkSpec.id IS NULL)
DELETE FROM SystemIdInfo where work_spec_id=?
DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?
DELETE FROM WorkProgress
DELETE FROM `Dependency`
DELETE FROM `Preference`
DELETE FROM `SystemIdInfo`
DELETE FROM `WorkName`
DELETE FROM `WorkProgress`
DELETE FROM `WorkSpec`
DELETE FROM `WorkTag`
DELETE FROM ab_test_table
DELETE FROM ab_test_table WHERE experiment_key='
DELETE FROM ab_test_table where time < 
DELETE FROM clear_message_record
DELETE FROM collect_info where id IN (
DELETE FROM delete_message_record
DELETE FROM delete_message_record WHERE session_id='
DELETE FROM dynamic_sketch_info WHERE localId = ?
DELETE FROM event_history
DELETE FROM event_history where event_id IN (
DELETE FROM event_history where time < 
DELETE FROM friend_add_application
DELETE FROM friend_add_application WHERE 
DELETE FROM friend_add_application WHERE server_id IN (
DELETE FROM friend_add_application WHERE server_id=?
DELETE FROM local_music_info WHERE localId = ?
DELETE FROM local_music_info WHERE roomMode == 0
DELETE FROM lstmsg
DELETE FROM lstmsg where uid = '
DELETE FROM msg_pin WHERE session_id='
DELETE FROM msg_pin WHERE uuid='
DELETE FROM msghistory
DELETE FROM msghistory WHERE id=? AND sessiontype=?
DELETE FROM msghistory WHERE id=? AND sessiontype=? AND time>? AND time<?
DELETE FROM msghistory where (id='
DELETE FROM msghistory where(id='
DELETE FROM quick_comment where uuid='
DELETE FROM roam_msg_has_more where session_id='
DELETE FROM room_tip_info_info
DELETE FROM session_stick_top
DELETE FROM session_stick_top WHERE session_id='
DELETE FROM super_tuser WHERE 
DELETE FROM super_tuser WHERE tid='
DELETE FROM system_msg
DELETE FROM system_msg where messageid='
DELETE FROM system_msg where type in(
DELETE FROM team_join_action
DELETE FROM team_join_action WHERE 
DELETE FROM team_join_action WHERE from_account=? AND target_account=? AND team_id=? AND team_type=? AND server_id IS NULL AND action_status=? AND update_time>=? AND update_time<=?
DELETE FROM team_join_action WHERE server_id IS NULL AND (action_status=? OR action_status=? ) AND update_time>=? AND update_time<=?
DELETE FROM team_join_action WHERE server_id=? AND team_id=? AND team_type=?
DELETE FROM tuser WHERE 
DELETE FROM tuser WHERE tid='
DELETE FROM uinfo where account='
DELETE FROM workspec WHERE id=?
DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))
DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < 
DELETE from WorkProgress where work_spec_id=?
DELETE from friend
DELETE from friend where account='
DELETE from robot
DELETE from user_tag
DecimalPassword
DecimalPasswordSigned
FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.
Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.
Goog-Api-Key
INSERT INTO `_new_SystemIdInfo` (`work_spec_id`,`system_id`) SELECT `work_spec_id`,`system_id` FROM `SystemIdInfo`
INSERT INTO `_new_WorkSpec` (\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            ) SELECT\n            `id`,\n            `state`,\n            `worker_class_name`,\n            `input_merger_class_name`,\n            `input`,\n            `output`,\n            `initial_delay`,\n            `interval_duration`,\n            `flex_duration`,\n            `run_attempt_count`,\n            `backoff_policy`,\n            `backoff_delay_duration`,\n            `last_enqueue_time`,\n            `minimum_retention_duration`,\n            `schedule_requested_at`,\n            `run_in_foreground`,\n            `out_of_quota_policy`,\n            `period_count`,\n            `generation`,\n            `required_network_type`,\n            `requires_charging`,\n            `requires_device_idle`,\n            `requires_battery_not_low`,\n            `requires_storage_not_low`,\n            `trigger_content_update_delay`,\n            `trigger_max_content_delay`,\n            `content_uri_triggers`\n            FROM `WorkSpec`
INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`
INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`
INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`
INSERT INTO `_new_WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) SELECT `id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers` FROM `WorkSpec`
INSERT INTO global_log_event_state VALUES (
INSERT INTO msghistory(uuid,serverid,time,content,msgtype,sessiontype,fromid,id,direct,status,status2,attach) SELECT uuid,serverid,time,content,msgtype,sessiontype,fromid,id,direct,status,status2,attach FROM src.msghistory
INSERT OR IGNORE INTO lstmsg(uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order) SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM src.lstmsg
Key %s from sharedPreferences has type other than String: %s
Key %s from sharedPreferences has type other than double: %s
Key %s from sharedPreferences has type other than long: %s
Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980
Landroid/content/SharedPreferences$Editor;
Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
Landroid/content/SharedPreferences;
Landroid/net/http/X509TrustManagerExtensions;
Landroid/text/method/PasswordTransformationMethod;
Lcom/netease/nimlib/database/encrypt/SqlcipherDBHelper;
Lcom/netease/nimlib/database/encrypt/SqlcipherUpdateHook;
Lcom/tongdaxing/xchat_framework/im/ping/HttpsUtils$MyTrustManager;
Lcom/wooya/mobile/ui/login/activity/PasswordLoginActivity;
Ljava/net/PasswordAuthentication;
Ljavax/crypto/Cipher;
Ljavax/crypto/SecretKey;
Ljavax/crypto/SecretKeyFactory;
Ljavax/crypto/spec/SecretKeySpec;
Ljavax/net/ssl/HostnameVerifier;
Ljavax/net/ssl/SSLSocketFactory;
Ljavax/net/ssl/TrustManagerFactory;
Ljavax/net/ssl/X509TrustManager;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase$CursorFactory;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase;
Lnet/zetetic/database/sqlcipher/SQLiteDatabaseHook;
Lokhttp3/CipherSuite$Companion$ORDER_BY_NAME$1;
Lokhttp3/CipherSuite$Companion;
Lokhttp3/CipherSuite;
Lokhttp3/internal/tls/OkHostnameVerifier;
NumberPassword
NumberPasswordSigned
PASSWORD_ENCODE_SET
Password
Password cannot be empty
Password must be set
PasswordVisible
Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.
Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.
Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.
RESTRICTED_CIPHER_SUITES
RSAAsymmetric#createAndInitCipher RSA transformation = 
RSAAsymmetric#createAndInitCipher RSA_OAEP_1 transformation = 
RSAAsymmetric#createAndInitCipher RSA_OAEP_256 transformation = 
SELECT * FROM download_bean WHERE remotePath = ? LIMIT 1
SELECT * FROM dynamic_sketch_info  WHERE uid=? ORDER BY updateTime DESC
SELECT * FROM dynamic_sketch_info WHERE localId = ? and uid=?
SELECT * FROM friend WHERE 
SELECT * FROM friend where flag!='0'
SELECT * FROM friend where flag!='0' and alias like 
SELECT * FROM friend_add_application
SELECT * FROM friend_add_application WHERE 
SELECT * FROM friend_add_application WHERE applicant_account=? AND recipient_account=? AND status=?
SELECT * FROM im_info WHERE uid = ?
SELECT * FROM local_music_info WHERE isInPlayerList = 1 AND roomMode = 0
SELECT * FROM local_music_info WHERE localId = ?
SELECT * FROM local_music_info WHERE roomMode != 0
SELECT * FROM local_music_info WHERE roomMode = 0
SELECT * FROM local_music_info WHERE roomMode == ?
SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? AND (time 
SELECT * FROM msghistory WHERE id = ? AND sessiontype = ? ORDER BY time 
SELECT * FROM msghistory WHERE uuid IN ('
SELECT * FROM room_table_modification_log WHERE invalidated = 1
SELECT * FROM room_tip_info_info WHERE roomId = ?
SELECT * FROM share_local_info WHERE sharekey = ?
SELECT * FROM team_join_action
SELECT * FROM team_join_action WHERE 
SELECT * FROM uinfo
SELECT * FROM user_info WHERE uid = ?
SELECT * FROM workspec WHERE id=?
SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1
SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time
SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))
SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?
SELECT * FROM workspec WHERE state=1
SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'
SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'
SELECT COALESCE((SELECT seq FROM sqlite_sequence WHERE name = 'msghistory'), 0)
SELECT COALESCE(MAX(rowid), -1) AS max_rowid FROM 
SELECT COUNT(*) FROM (SELECT id, fromid, type FROM system_msg WHERE type IN (
SELECT COUNT(*) FROM friend_add_application WHERE read = ?
SELECT COUNT(*) FROM lstmsg WHERE uid = ? AND sessiontype = ?
SELECT COUNT(*) FROM sqlite_master WHERE type=? AND name=?
SELECT COUNT(*) FROM super_team WHERE id = ? AND CAST(valid_flag AS INTEGER)= 1 AND CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) FROM team WHERE id = ? AND CAST(valid_flag AS INTEGER)= 1 AND CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) FROM team_join_action WHERE read = ?
SELECT COUNT(*) from super_team where CAST(valid_flag AS  )= 1 and CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) from super_tuser where tid='
SELECT COUNT(*) from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1
SELECT COUNT(*) from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= 
SELECT COUNT(*) from tuser where tid='
SELECT COUNT(1) FROM delete_message_record WHERE uuid='
SELECT COUNT(1) FROM friend_add_application LIMIT 1
SELECT COUNT(1) FROM msghistory WHERE threadmsgidclient='
SELECT COUNT(1) FROM msghistory WHERE threadmsgidclient=? AND id=? AND sessiontype=?
SELECT COUNT(1) FROM session_stick_top WHERE session_id='
SELECT COUNT(DISTINCT fromid) FROM system_msg WHERE type = ? AND status = ? AND unread = ?
SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?
SELECT DISTINCT work_spec_id FROM SystemIdInfo
SELECT ab_test_id,time,experiment_key,scheme_key,variates FROM ab_test_table ORDER BY time 
SELECT account FROM friend where alias='
SELECT account FROM friend where flag!='0'
SELECT account FROM uinfo where name='
SELECT account FROM user_tag where 
SELECT account from super_tuser where tid='
SELECT account from tuser where tid='
SELECT account, updatetime from uinfo where account 
SELECT account,alias FROM friend where flag!='0'
SELECT account,black from user_tag where account in (
SELECT account,nick FROM sender_nick
SELECT bits FROM super_tuser where tid='
SELECT bits FROM tuser where tid='
SELECT count(*) FROM ab_test_table
SELECT count(*) FROM event_history
SELECT count(*) FROM lstmsg where time = 
SELECT count(*) FROM msghistory WHERE 1=1
SELECT count(*) FROM robot where account='
SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'
SELECT count(*) FROM system_msg where unread=='1'
SELECT count(*) FROM system_msg where unread=='1' and type in(
SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id
SELECT event_id,id,time,content FROM event_history ORDER BY time 
SELECT event_id,id,time,content FROM event_history order by priority desc,time desc limit 
SELECT event_id,id,time,content FROM event_history where time < 
SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)
SELECT id from 
SELECT id from super_team where name='
SELECT id from team where id in ('
SELECT id from team where name='
SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute FROM 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from super_team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from super_team where name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and CAST(type AS INTEGER)= 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where name like 
SELECT id,session_id, session_type, start_time, start_server_id, start_client_id, stop_time, stop_server_id, stop_client_id FROM session_reliable_table WHERE session_id='
SELECT id,timetag from 
SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1
SELECT long_value FROM Preference where `key`=?
SELECT max(time) FROM msghistory where id='
SELECT member_tt from super_team where id='
SELECT member_tt from team where id='
SELECT messageid FROM msghistory order by messageid desc LIMIT 1 OFFSET 0
SELECT messageid FROM msghistory where uuid='
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE fromid=? AND type IN (
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE type IN (
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg WHERE type=
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where type in(
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where type!=6 ORDER BY time desc LIMIT 
SELECT messageid, serverId, id, fromid, type, time, status, content, attach, unread FROM system_msg where unread=='1'
SELECT msgid,serverid,tid,snapshot,bitmap FROM team_msg_ack where msgid='
SELECT name from super_team where id='
SELECT name from team where id='
SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'
SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?
SELECT nick from super_tuser where (tid = ? AND account = ?)
SELECT nick from tuser where (tid = ? AND account = ?)
SELECT operator, type, time, ext FROM quick_comment WHERE uuid='
SELECT rowid,id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute FROM 
SELECT server_id FROM team_join_action WHERE 
SELECT serverid FROM msghistory where uuid='
SELECT serverid FROM roam_msg_has_more WHERE session_id='
SELECT session_id, session_type, ext, create_time, update_time FROM session_stick_top
SELECT session_id,session_type,time from session_read_record where 
SELECT session_id,time FROM send_receipt_record
SELECT session_id,time,max_time,action_time FROM message_receipt
SELECT session_id,time,max_time,action_time FROM message_receipt where session_id in(
SELECT sqlcipher_export('encrypted')
SELECT state FROM workspec WHERE id=?
SELECT sum(unreadnum) FROM lstmsg
SELECT tid, bits FROM 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM super_tuser WHERE tid = ? AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids FROM tuser WHERE tid = ? AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account = ?  AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account in (
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where tid='
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where 
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account = ?  AND CAST(valid AS INTEGER)=1
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account in (
SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where tid='
SELECT tid,bits from super_tuser where account = ? 
SELECT tid,bits from super_tuser where account = ? and tid in (
SELECT tid,bits from tuser where account = ? 
SELECT tid,bits from tuser where account = ? and tid in (
SELECT time FROM clear_message_record WHERE session_id='
SELECT time FROM msghistory where uuid='
SELECT time FROM roam_msg_has_more WHERE session_id='
SELECT time FROM session_read_record where session_id='
SELECT time, action_time FROM session_read_record where session_id='
SELECT type FROM super_tuser where tid='
SELECT type FROM system_msg where messageid='
SELECT type FROM tuser where tid='
SELECT uid, sessiontype, unreadnum FROM lstmsg WHERE unreadnum > 0
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order FROM lstmsg WHERE sessiontype IN (
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where 
SELECT uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 and 
SELECT uid,sessiontype from lstmsg where 
SELECT updatetime from uinfo where account='
SELECT uuid FROM delete_message_record WHERE uuid IN (
SELECT uuid FROM msghistory WHERE uuid IN (
SELECT uuid FROM revoke_message where uuid='
SELECT uuid, session_id, operator, ext, create_time, update_time FROM msg_pin WHERE session_id='
SELECT uuid,session_id,session_type,time,server_id,from_account FROM delete_message_record WHERE session_id=? AND session_type=? ORDER BY time ASC, server_id ASC
SELECT valid_flag FROM super_team WHERE id = ?
SELECT valid_flag FROM team WHERE id = ?
SELECT work_spec_id FROM dependency WHERE prerequisite_id=?
SharedPreferencesMigration.android.kt
SqlCipherResetTimetag save true
Starting with v13 of the SDK, a client token must be embedded in your client code before making Graph API calls. Visit https://developers.facebook.com/docs/android/getting-started#client-token to learn how to implement this change.
TextInputLayout_passwordToggleContentDescription
TextInputLayout_passwordToggleDrawable
TextInputLayout_passwordToggleEnabled
TextInputLayout_passwordToggleTint
TextInputLayout_passwordToggleTintMode
The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin
The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent
The tag for fragment_room_error_password is invalid. Received: 
This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542
UPDATE OR ABORT `WorkSpec` SET `id` = ?,`state` = ?,`worker_class_name` = ?,`input_merger_class_name` = ?,`input` = ?,`output` = ?,`initial_delay` = ?,`interval_duration` = ?,`flex_duration` = ?,`run_attempt_count` = ?,`backoff_policy` = ?,`backoff_delay_duration` = ?,`last_enqueue_time` = ?,`minimum_retention_duration` = ?,`schedule_requested_at` = ?,`run_in_foreground` = ?,`out_of_quota_policy` = ?,`period_count` = ?,`generation` = ?,`next_schedule_time_override` = ?,`next_schedule_time_override_generation` = ?,`stop_reason` = ?,`required_network_type` = ?,`requires_charging` = ?,`requires_device_idle` = ?,`requires_battery_not_low` = ?,`requires_storage_not_low` = ?,`trigger_content_update_delay` = ?,`trigger_max_content_delay` = ?,`content_uri_triggers` = ? WHERE `id` = ?
UPDATE WorkSpec\n                SET input_merger_class_name = '
UPDATE WorkSpec SET `last_enqueue_time` = -1 WHERE `last_enqueue_time` = 0
UPDATE collect_info SET type='
UPDATE friend SET flag='0',beflag='0' where account='
UPDATE friend SET flag='0',beflag='0',alias='' where account='
UPDATE lstmsg SET fromuid='
UPDATE lstmsg SET fromuid=? WHERE fromuid=?
UPDATE lstmsg SET update_time = time, create_time = time, sort_order = time WHERE rowid IN (SELECT rowid FROM lstmsg ORDER BY time LIMIT 10000)
UPDATE msg_pin SET ext='
UPDATE msghistory SET
UPDATE msghistory SET fromid='
UPDATE msghistory SET fromid=? WHERE fromid=?
UPDATE msghistory SET localext=? WHERE messageid=?
UPDATE msghistory SET status=?WHERE messageid=?
UPDATE msghistory set
UPDATE msghistory set ackcount='
UPDATE msghistory set acksend='1' where uuid in(
UPDATE msghistory set callbackext='
UPDATE msghistory set callbackext=? where messageid=?
UPDATE msghistory set isblacked=? where uuid=?
UPDATE msghistory set localext='
UPDATE msghistory set status2='
UPDATE msghistory set status='
UPDATE roam_msg_has_more SET time='
UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1
UPDATE session_stick_top SET ext='
UPDATE super_tuser SET mute=? WHERE tid=? and account=?
UPDATE super_tuser SET valid=? WHERE tid=?
UPDATE super_tuser SET valid=? WHERE tid=? and account=?
UPDATE system_msg SET status='
UPDATE system_msg SET status=?
UPDATE system_msg SET status=? where id=? and fromid=? and type=? and status=?
UPDATE system_msg SET status=? where id=? and type=? and status=?
UPDATE system_msg SET unread='0'
UPDATE system_msg SET unread='0' where id=? and fromid=? and type=?
UPDATE system_msg SET unread='0' where messageid='
UPDATE system_msg SET unread='0' where type in(
UPDATE team_join_action SET action_status=?, update_time=?  WHERE action_status=? AND 
UPDATE team_join_action SET action_status=?, update_time=? WHERE (action_status=? AND (from_account=? OR target_account=?) AND team_id=? AND team_type=?)
UPDATE team_msg_ack set bitmap='
UPDATE tuser SET mute=? WHERE tid=? and account=?
UPDATE tuser SET valid=? WHERE tid=?
UPDATE tuser SET valid=? WHERE tid=? and account=?
UPDATE uinfo set updatetime='
UPDATE workspec SET content_uri_triggers = x'' WHERE content_uri_triggers is NULL
UPDATE workspec SET generation=generation+1 WHERE id=?
UPDATE workspec SET last_enqueue_time=? WHERE id=?
UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)
UPDATE workspec SET next_schedule_time_override=? WHERE id=?
UPDATE workspec SET output=? WHERE id=?
UPDATE workspec SET period_count = 1 WHERE last_enqueue_time <> 0 AND interval_duration <> 0
UPDATE workspec SET period_count=period_count+1 WHERE id=?
UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL 
UPDATE workspec SET run_attempt_count=0 WHERE id=?
UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?
UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)
UPDATE workspec SET schedule_requested_at=? WHERE id=?
UPDATE workspec SET state=? WHERE id=?
UPDATE workspec SET stop_reason = CASE WHEN state=1 THEN 1 ELSE -256 END, state=5 WHERE id=?
UPDATE workspec SET stop_reason=? WHERE id=?
WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot
X-Goog-Api-Key
You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.
[Lcom/google/android/gms/common/api/HasApiKey;
[Ljavax/net/ssl/TrustManager;
[Lokhttp3/CipherSuite;
^(?i)((http|https):\/\/).*[\/|?|#].*\b(password|o?auth|o?auth.?token|access|access.?token)\b
^(?i)(?!(http|https):).*(:|:.*\b)(password|o?auth|o?auth.?token|access|access.?token)\b
_id in (SELECT _id FROM t_cr order by _id limit 5)
` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = 
android_credentials_TYPE_PASSWORD_CREDENTIAL
androidx.datastore.migrations.SharedPreferencesMigration
androidx.datastore.preferences.SharedPreferencesMigrationKt$getMigrationFunction$1
androidx.datastore.preferences.SharedPreferencesMigrationKt$getShouldRunMigration$1
apiKey
avd_hide_password
avd_show_password
chooseTrustManager
cipherSuite == 
cipherSuite == null
client_secret
com.facebook.AccessTokenManager.SharedPreferences
com.facebook.accountkit.AccessTokenManager.SharedPreferences
confirm_password
confirm_password_fail
design_password_eye
edit_password_selectable
execSQL
fetchDomainConfig: https://domain.hulekeji.com/domain/get
file is not a database，clear sqlcipher version
forget_password
getAllMyMemberBits sql = SELECT tid,bits from super_tuser where account = ? 
getAllMyMemberBits sql = SELECT tid,bits from tuser where account = ? 
getApiKey
getCipherSuite
getDefaultCipherSuites
getDefaultHostnameVerifier
getDefaultSharedPreferences
getEnabledCipherSuites
getHostnameVerifier
getPassword
getSSLSocketFactory
getSharedApiKey
getSharedPreferences
getSqlcipherUpdateHook db file is null,dbName = 
getSqlcipherUpdateHook dbPath is empty
getSqlcipherUpdateHook error
getSqlcipherUpdateHook hook is null
getSqlcipherUpdateHook old sqlcipher version = 
getSqlcipherUpdateHook set hook of 
getSqlcipherUpdateHook uid = 
getSqlcipherUpdateHook version < 4, dbName = 
getSqlcipherVersion
getSslSocketFactory
getSupportedCipherSuites
getTrustManagers
google_api_key
https://.facebook.com
https://abt-online.netease.im/v1/api/abt/client/getExperimentInfo
https://android.bugly.qq.com/rqd/async
https://api2.branch.io/
https://astat.bugly.cros.wr.pvp.net/:8180/rqd/async
https://astat.bugly.qcloud.com/rqd/async
https://beta.games.shijianline.cn/ligo
https://beta.ligo.wooyavip.com
https://bnc.lt/a/
https://cdnligo.vchat-onlie.com
https://check-ipv4.netease.im/
https://check-ipv6.netease.im/
https://console.firebase.google.com/project/
https://d2vu5cbnzmqthq.cloudfront.net/games
https://d2vu5cbnzmqthq.cloudfront.net/tests
https://domain.hulekeji.com/domain/get
https://facebook.com
https://fcmregistrations.googleapis.com/v1/projects/
https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/
https://game-res.ligoliveapp.com
https://game-res.vchat-onlie.com/ligo
https://graph-video.%s
https://graph.%s
https://h.trace.qq.com/kv
https://lbs.netease.im/lbs/chat.jsp
https://lbs.netease.im/lbs/conf.jsp
https://ligo.res.wooyavip.com
https://ligo.vchat-onlie.com
https://nosup-hz1.127.net
https://pic.vchat-onlie.com
https://pic.vchat-onlie.com/
https://pic.vchat-onlie.com/build_v/index.html#/longRecharge?entryType=1
https://pic.vchat-onlie.com/country/flag/ic_pakistan.png
https://pic.vchat-onlie.com/video/1729523415473.mp4
https://pic.vchat-onlie.com/video/1729523452516.mp4
https://picwooyalive.vchat-onlie.com/
https://privacy-sandbox.appsflyersdk.com/api/trigger
https://statistic-overseas.yunxinfw.com
https://statistic.live.126.net
https://wannos.127.net/lbs
https://www.
https://www.googleapis.com/auth/games
https://www.googleapis.com/auth/games_lite
https://www.googleapis.com/youtube/v3/search
https://www.googleapis.com/youtube/v3/videos
https://www.turingfraud.net:30013
input_password
isPassword
k_sqlcipher_reset_timetag
k_sqlcipher_rollback_main
k_sqlcipher_rollback_msg
layout/fragment_room_error_password_0
load library sqlcipher failed
login_password_tip
m3_avd_hide_password
m3_avd_show_password
m3_password_eye
no cipher suites for cleartext connections
okhttp3/CipherSuite$Companion$ORDER_BY_NAME$1
openFileOutput
password
password_error_input_again
password_login
password_toggle_content_description
path_password_eye
path_password_eye_mask_strike_through
path_password_eye_mask_visible
path_password_strike_through
please_input_room_password
please_set_room_password
prepareTrustManager
queryAllMyMember sql = SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from super_tuser where account = ?  AND CAST(valid AS INTEGER)=1
queryAllMyMember sql = SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time,follow_account_ids from tuser where account = ?  AND CAST(valid AS INTEGER)=1
rawExecSQL
rawQuery
rawQuery error
rawQuery exception: %s selectionArgs: %s
rawQueryWithDatabase
rawQueryWithFactory
register_check_password
requestPasswordAuthentication
reset_login_password
reset_password
reset_password_success
rollbackSQLCipher
rollback_sql_cipher
room_password
room_set_password
room_set_password_tip
sSLSocketFactory
saveSqlCipherVersion: dbName=
secretKey
select count(*) from msghistory
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg order by time desc
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg order by time desc limit 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where time <= 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where time >= 
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where uid='
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 AND sessiontype=
select uid,fromuid,messageId,msgstatus,unreadnum,content,time,sessiontype,tag,msgtype,attach,extension,update_time,create_time,sort_order from lstmsg where unreadnum > 0 order by time desc
setEnabledCipherSuites
setHostnameVerifier
setPassword
setSSLSocketFactory
setSavePassword
sqlcipher
sqlcipher_version_
sqlcipherutils
sslSocketFactory == null
trustManager
two_passwords_are_different
update super_tuser set mute=
x-goog-api-key
x509TrustManager == null

// === Sample Defined Classes (151) ===
Lcom/wooya/mobile/base/activity/BaseMvpActivity;
Lcom/wooya/mobile/Hilt_LigoLiveApplication;
Lcom/wooya/mobile/LigoLiveApplication;
Lcom/wooya/mobile/LigoLiveApplication$messageNotifierCustomization$1;
Lcom/wooya/mobile/base/fragment/BaseComposeDialogFragment;
Lcom/wooya/mobile/base/fragment/BaseMvpFragment;
Lcom/wooya/mobile/base/fragment/BaseMvpListFragment;
Lcom/wooya/mobile/im/holder/MsgViewHolderActivityInvite;
Lcom/wooya/mobile/im/holder/MsgViewHolderCenterTip;
Lcom/wooya/mobile/im/holder/MsgViewHolderClubManagerInvite;
Lcom/wooya/mobile/im/holder/MsgViewHolderClubManagerInviteState;
Lcom/wooya/mobile/im/holder/MsgViewHolderClubNotify;
Lcom/wooya/mobile/im/holder/MsgViewHolderClubShare;
Lcom/wooya/mobile/im/holder/MsgViewHolderContent;
Lcom/wooya/mobile/im/holder/MsgViewHolderContentJump;
Lcom/wooya/mobile/im/holder/MsgViewHolderDynamic;
Lcom/wooya/mobile/im/holder/MsgViewHolderDynamicTopic;
Lcom/wooya/mobile/im/holder/MsgViewHolderFace;
Lcom/wooya/mobile/im/holder/MsgViewHolderFamilyBan;
Lcom/wooya/mobile/im/holder/MsgViewHolderFamilyMemberInvited;
Lcom/wooya/mobile/im/holder/MsgViewHolderFamilyMemberInvitedState;
Lcom/wooya/mobile/im/holder/MsgViewHolderFamilyShare;
Lcom/wooya/mobile/im/holder/MsgViewHolderFamilyTip;
Lcom/wooya/mobile/im/holder/MsgViewHolderGift;
Lcom/wooya/mobile/im/holder/MsgViewHolderGiftRelation;
Lcom/wooya/mobile/im/holder/MsgViewHolderInvitationAgency;
Lcom/wooya/mobile/im/holder/MsgViewHolderInvitationFans;
Lcom/wooya/mobile/im/holder/MsgViewHolderLetter;
Lcom/wooya/mobile/im/holder/MsgViewHolderNewFans;
Lcom/wooya/mobile/im/holder/MsgViewHolderNewImageAndText;
Lcom/wooya/mobile/im/holder/MsgViewHolderNewUserWelfare;
Lcom/wooya/mobile/im/holder/MsgViewHolderOnline;
Lcom/wooya/mobile/im/holder/MsgViewHolderRoomCard;
Lcom/wooya/mobile/im/holder/MsgViewHolderSendGift;
Lcom/wooya/mobile/im/holder/MsgViewHolderSendVip;
Lcom/wooya/mobile/im/holder/MsgViewHolderSendVipState;
Lcom/wooya/mobile/im/holder/MsgViewHolderTeamGift;
Lcom/wooya/mobile/im/holder/MsgViewHolderTip;
Lcom/wooya/mobile/model/InitModel$1$1;
Lcom/wooya/mobile/model/InitModel$1$1$onReceive$1;
Lcom/wooya/mobile/model/InitModel$getClientConfigure$1;
Lcom/wooya/mobile/model/InitModel$getClientInit$1;
Lcom/wooya/mobile/model/InitModel$getClientInit$1$onSuccess$2;
Lcom/wooya/mobile/model/InitModel$getCountryListInfo$1;
Lcom/wooya/mobile/model/InitModel$getCountryListInfo$1$onSuccess$1;
Lcom/wooya/mobile/model/InitModel$getHomeRoomTagList$1;
Lcom/wooya/mobile/presenter/home/HomePresenter;
Lcom/wooya/mobile/presenter/home/HomePresenter$getAnniversaryReminderList$1;
Lcom/wooya/mobile/presenter/home/HomePresenter$getHomeVideoRoomList$1;
Lcom/wooya/mobile/presenter/home/HomePresenter$getLetterList$1;
Lcom/wooya/mobile/presenter/home/HomePresenter$getShowGameEnter$1;
Lcom/wooya/mobile/presenter/home/IHomeView;
Lcom/wooya/mobile/presenter/home/MainPresenter;
Lcom/wooya/mobile/presenter/home/MainPresenter$chargePopNewUser$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getClientGameConfig$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getClientLogQuery$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getClientResource$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getCpConfig$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getCpConfig$1$onSuccess$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getGiftBarAct$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getGiftBarAct$1$onSuccess$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getMedalAchievementRedDotNum$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getNewUserInviteInputCode$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getNewUserPackList$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getResourceAllConfig$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomLevelUpConfig$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomLevelUpConfig$1$onSuccess$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomModeThemes$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomMusic$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomNewFaceAnim$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getRoomNewFaceAnim$1$onSuccess$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getSignInTask$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getUserAppTheme$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$getUserRewardData$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$isPhone$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$redDynamicActivityRedRemind$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$redRemindGetAllRedRemind$1;
Lcom/wooya/mobile/presenter/home/MainPresenter$showBannerActivityPopup$1;
Lcom/wooya/mobile/presenter/login/IBaseCertMvpView;
Lcom/wooya/mobile/presenter/init/IInitView;
Lcom/wooya/mobile/presenter/login/BaseCertMvpPresenter;
Lcom/wooya/mobile/presenter/init/InitPresenter;
Lcom/wooya/mobile/presenter/login/BaseCertMvpPresenter$1;
Lcom/wooya/mobile/presenter/login/ILoginMvpView;
Lcom/wooya/mobile/presenter/login/LoginPresenter;
Lcom/wooya/mobile/presenter/login/LoginPresenter$Companion;
Lcom/wooya/mobile/room/activity/BaseRoomFrameActivity;
Lcom/wooya/mobile/room/activity/Hilt_RoomFrameActivity;
Lcom/wooya/mobile/room/activity/Hilt_RoomFrameLoopActivity;
Lcom/wooya/mobile/room/activity/RoomFrameActivity;
Lcom/wooya/mobile/room/activity/RoomFrameLoopActivity;
Lcom/wooya/mobile/room/avroom/widget/rank/MarqueeTextView;
Lcom/wooya/mobile/room/layoutmanager/NoBugGridLayoutManager;
Lcom/wooya/mobile/room/model/a;
Lcom/wooya/mobile/room/partymode/a;
Lcom/wooya/mobile/room/partymode/PartyModeConfig$updateRoomModeList$1;
Lcom/wooya/mobile/service/FirebaseMessageService;
Lcom/wooya/mobile/ui/Hilt_MainActivity;
Lcom/wooya/mobile/ui/MainActivity;
Lcom/wooya/mobile/ui/MainActivity$onCreate$$inlined$observe$1;
Lcom/wooya/mobile/ui/MainActivity$onCreate$$inlined$observeRoomEvent$1;
Lcom/wooya/mobile/ui/MainActivity$onCreate$$inlined$observeRoomEvent$1$1$2;
Lcom/wooya/mobile/ui/dynamic/utils/a;
Lcom/wooya/mobile/ui/home/adpater/LiveStreamByTagAdapter;
Lcom/wooya/mobile/ui/home/adpater/LiveStreamRecyclerAdapter;
Lcom/wooya/mobile/ui/home/dialog/ActivityBannerDialog;
Lcom/wooya/mobile/ui/home/dialog/InviteInputCodeDialog;
Lcom/wooya/mobile/ui/home/dialog/NewUserPackDialog;
Lcom/wooya/mobile/ui/home/dialog/OneYearHappyDialog;
Lcom/wooya/mobile/ui/home/dialog/SignInAwardsDialog;
Lcom/wooya/mobile/ui/home/dialog/UserBirthdayDialog;
Lcom/wooya/mobile/ui/home/fragment/BaseThemeFragment;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerFragment;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerFragment$bindLivePageCallbacks$1;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerFragment$bindLivePageCallbacks$3;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerGameTabFragment;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerMainStreamFragment;
Lcom/wooya/mobile/ui/home/fragment/live/LivePagerNationStreamFragment;
Lcom/wooya/mobile/ui/home/widget/HomeRelationBannerView;
Lcom/wooya/mobile/ui/launch/activity/NimMiddleProcessActivity;
Lcom/wooya/mobile/ui/launch/activity/SplashActivity;
Lcom/wooya/mobile/ui/letter/LetterDetailDialog;
Lcom/wooya/mobile/ui/login/activity/BaseCertMvpActivity;
Lcom/wooya/mobile/ui/login/activity/BaseCertMvpActivity$onCreate$1;
Lcom/wooya/mobile/ui/login/activity/BaseCertMvpActivity$onLogin$1$1;
Lcom/wooya/mobile/ui/login/activity/Hilt_LoginActivity;
Lcom/wooya/mobile/ui/login/activity/LoginActivity;
Lcom/wooya/mobile/ui/login/activity/LoginActivity$onCreate$5;
Lcom/wooya/mobile/ui/me/center/dialog/MineInviteTipDialog;
Lcom/wooya/mobile/ui/me/model/a;
Lcom/wooya/mobile/ui/me/setting/fragment/BindPhoneTipDialog;
Lcom/wooya/mobile/ui/me/user/activity/UserInfoActivity;
Lcom/wooya/mobile/ui/me/wallet/activity/BaseMvpBillingActivity;
Lcom/wooya/mobile/ui/message/activity/ChatSettingActivity;
Lcom/wooya/mobile/ui/web/activity/BaseWebViewActivity;
Lcom/wooya/mobile/ui/web/activity/CommonWebViewActivity;
Lcom/wooya/mobile/ui/widget/home/HomeItemPhotoView;
Lcom/wooya/mobile/ui/widget/home/HomeItemView;
Lcom/wooya/mobile/ui/widget/home/MascotsChatView;
Lcom/wooya/mobile/ui/widget/magicindicator/MagicIndicator;
Lcom/wooya/mobile/ui/widget/minimize/MiniViewActivityLifecycleCallbacks$init$$inlined$observeRoomEvent$1;
Lcom/wooya/mobile/ui/widget/minimize/MiniViewActivityLifecycleCallbacks$init$$inlined$observeRoomEvent$1$1$2;
Lcom/wooya/mobile/ui/widget/minimize/MinimizeView;
Lcom/wooya/mobile/ui/widget/tab/TabItemView;
Lcom/wooya/mobile/ui/widget/tab/TabView;
Lcom/wooya/mobile/ui/widget/tab/TabView$queryUnreadMsg$1;
Lcom/wooya/mobile/ui/widget/view/BlingImageView;
Lcom/wooya/mobile/ui/widget/view/GradientTextView;
Lcom/wooya/mobile/ui/widget/view/RoundConstraintLayout;
Lcom/wooya/mobile/ui/widget/viewpager/SvgaBannerViewPager;
Lcom/wooya/mobile/model/a;
