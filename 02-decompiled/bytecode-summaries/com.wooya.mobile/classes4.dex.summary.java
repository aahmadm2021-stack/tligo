// Compact Security-Complete Dalvik Bytecode Summary for classes4.dex
// Total Strings Indexed: 60898 of 60898 (357 security indicators preserved)
// Defined Classes: 8985

// === Security-Relevant Symbols, APIs & String Literals (357 matched — 100% preserved) ===
AES/ECB/NoPadding
DES
Error reading service account credential from JSON, expecting  'client_id', 'client_email', 'private_key' and 'private_key_id'.
Ljava/lang/ProcessBuilder;
Ljava/security/PrivateKey;
Ljava/security/interfaces/ECPrivateKey;
Ljava/security/spec/ECPrivateKeySpec;
MD5
Parsing EcdsaPrivateKey failed
Parsing HpkePrivateKey failed
RC4
SHA-1
SHA1
Wrong type URL in call to EciesProtoSerialization.parsePrivateKey: 
Wrong type URL in call to HpkeProtoSerialization.parsePrivateKey: 
You are authenticating using user credentials. For production, we recommend using service account credentials.\n\nTo learn more about service account credentials, see http://cloud.google.com/docs/authentication/external/set-up-adc-on-cloud
addJavascriptInterface
getPrivateKey
getPrivateKeyId
http://metadata.google.internal
md5
privateKey
privateKeyId
private_key
private_key_id
setAllowFileAccessFromFileURLs
setAllowUniversalAccessFromFileURLs
setJavaScriptEnabled
sha-1
sha1
type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey
type.googleapis.com/google.crypto.tink.HpkePrivateKey
 (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/IntegrityErrorCode.html#
 (https://developer.android.com/google/play/integrity/reference/com/google/android/play/core/integrity/model/StandardIntegrityErrorCode.html#
 (https://developer.android.com/reference/com/google/android/play/core/assetpacks/model/AssetPackErrorCode.html#
 available, see https://developers.google.com/tink/faq/registration_errors
, see https://developers.google.com/tink/faq/registration_errors
/verifyPassword
A password must be provided.
AES GCM SIV cipher is invalid.
AES GCM SIV cipher is not available or is invalid.
API-Key
API_KEY_HEADER_KEY
AWS_ACCESS_KEY_ID
AWS_DEFAULT_REGION
AWS_IMDSV2_SESSION_TOKEN_HEADER
AWS_IMDSV2_SESSION_TOKEN_TTL
AWS_IMDSV2_SESSION_TOKEN_TTL_HEADER
AWS_METRICS_HEADER_VALUE
AWS_REGION
AWS_SECRET_ACCESS_KEY
AWS_SESSION_TOKEN
App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics
BAD_PASSWORD
CLIENT_SECRET_BASIC
CLIENT_SECRET_POST
Cannot create an EmailAuthCredential without a password or emailLink.
Cannot serialize bundle value to SharedPreferences
Cannot serialize bundle value to SharedPreferences. Type
Cipher didn't write full block
Cipher does not implement AES GCM SIV.
Ciphertext is too short
Ciphertext is too short.
DELETE FROM 
DELETE FROM %s
DELETE FROM conversation
DELETE FROM delete_message_record WHERE session_id = ? AND session_type = ? AND time <= ?
DELETE FROM lstmsg
DELETE FROM lstmsg WHERE EXISTS (    SELECT 1 FROM temp_affected_sessions t     WHERE t.session_id = uid     AND t.session_type = sessiontype     AND t.remaining_count = 0)
DELETE FROM msghistory
DELETE FROM msghistory WHERE time <= ?
DELETE FROM super_tuser WHERE 
DELETE FROM super_tuser WHERE tid='
DELETE FROM tuser WHERE 
DELETE FROM tuser WHERE tid='
Decryption failed (ciphertext too short).
EMAIL_PASSWORD_PROVIDER
ERROR_MISSING_PASSWORD
ERROR_WEAK_PASSWORD
ERROR_WRONG_PASSWORD
Error executing cipher_migrate: 
Error loading bundle from SharedPreferences. Values will be lost
Error reading user credential from JSON,  expecting 'client_id', 'client_secret' and 'refresh_token'.
Error reading value from SharedPreferences. Value dropped
ExternalAccountAuthorizedUserCredentials must be initialized with an access token or fields to enable refresh: ('refresh_token', 'token_url', 'client_id', 'client_secret').
Failed to write to SharedPreferences
INSERT INTO temp_affected_sessions SELECT     m.id as session_id,     m.sessiontype as session_type,     COUNT(*) as total_count,     SUM(CASE WHEN m.time <= ? THEN 1 ELSE 0 END) as delete_count,     SUM(CASE WHEN m.time > ? THEN 1 ELSE 0 END) as remaining_count,     MAX(CASE WHEN ls.messageId IS NOT NULL AND ls.time <= ? THEN 1 ELSE 0 END) as latest_msg_deleted,     COALESCE(MAX(ls.unreadnum), 0) as original_unread_count,     0 as session_updated FROM msghistory m  LEFT JOIN lstmsg ls ON m.id = ls.uid AND m.sessiontype = ls.sessiontype GROUP BY m.id, m.sessiontype HAVING SUM(CASE WHEN m.time <= ? THEN 1 ELSE 0 END) > 0
INSERT INTO temp_latest_messages SELECT     m.id,     m.sessiontype,     m.uuid,     m.time,     m.content,     m.msgtype,     m.fromid,     m.attach,     m.status FROM msghistory m INNER JOIN (    SELECT         m2.id,         m2.sessiontype,         MAX(m2.time) as max_time,         MAX(m2.messageid) as max_auto_id     FROM msghistory m2     WHERE EXISTS (        SELECT 1 FROM temp_affected_sessions t         WHERE t.session_id = m2.id         AND t.session_type = m2.sessiontype         AND t.remaining_count > 0         AND t.latest_msg_deleted = 1    )     GROUP BY m2.id, m2.sessiontype) latest ON m.id = latest.id     AND m.sessiontype = latest.sessiontype     AND m.time = latest.max_time     AND m.messageid = latest.max_auto_id
INVALID_PASSWORD
Invalid ciphertext (output prefix mismatch)
Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id
Landroid/content/SharedPreferences$Editor;
Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
Landroid/content/SharedPreferences;
Landroid/text/method/PasswordTransformationMethod;
Lcom/google/auth/ApiKeyCredentials;
Lcom/netease/nimlib/database/encrypt/SqlcipherDBHelper;
Lcom/netease/nimlib/database/encrypt/SqlcipherUpdateHook;
Ljavax/crypto/Cipher;
Ljavax/crypto/CipherInputStream;
Ljavax/crypto/SecretKey;
Ljavax/crypto/spec/SecretKeySpec;
Ljavax/net/ssl/HostnameVerifier;
Ljavax/net/ssl/SSLSocketFactory;
Ljavax/net/ssl/TrustManagerFactory;
Lnet/zetetic/database/sqlcipher/SQLiteConnection;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase$CursorFactory;
Lnet/zetetic/database/sqlcipher/SQLiteDatabase;
Lnet/zetetic/database/sqlcipher/SQLiteDatabaseHook;
Lorg/apache/http/conn/ssl/DefaultHostnameVerifier$HostNameType;
MISSING_PASSWORD
Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI
PASSWORD
PASSWORD_LOGIN_DISABLED
PASSWORD_RESET
PRAGMA cipher_migrate;
RESET_PASSWORD_EXCEED_LIMIT
SELECT * FROM 
SELECT COUNT(*) FROM ce
SELECT COUNT(*) FROM sqlite_master WHERE type=? AND name=?
SELECT COUNT(*) from 
SELECT COUNT(*) from team where valid_flag='1' and member_flag='1'
SELECT COUNT(*) from team where valid_flag='1' and member_flag='1' and type='
SELECT COUNT(*) from tuser where tid='
SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?
SELECT COUNT(1) FROM conditional_properties WHERE app_id=?
SELECT COUNT(1) FROM queue WHERE rowid IN 
SELECT COUNT(1) FROM upload_queue WHERE rowid = 
SELECT account from super_tuser where tid='
SELECT account from tuser where tid='
SELECT bits FROM super_tuser where tid='
SELECT bits FROM tuser where tid='
SELECT id from 
SELECT id from team where name='
SELECT id, name, creator, type, level, valid_flag, count, member_tt, introduce, announcement, config, timetag, extension, create_time, join_mode, member_flag, ext_server, bits, icon, be_invite_mode, invite_mode, update_tinfo_mode, update_custom_mode, all_mute from 
SELECT id, sessiontype, COUNT(*) as unread_count FROM msghistory WHERE (
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from 
SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from team where valid_flag='1' and member_flag='1' and type='
SELECT l.uid, l.fromuid, l.messageId, l.msgstatus, l.unreadnum, l.content, l.time, l.sessiontype, l.tag, l.msgtype, l.attach, l.extension, l.update_time, l.create_time, l.sort_order FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.session_updated = 1
SELECT l.uid, l.sessiontype FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.remaining_count = 0
SELECT l.uid, l.sessiontype, l.messageId, l.unreadnum FROM lstmsg l INNER JOIN temp_affected_sessions t ON l.uid = t.session_id AND l.sessiontype = t.session_type WHERE t.remaining_count = 0
SELECT member_tt from 
SELECT member_tt from team where id='
SELECT name from 
SELECT name from team where id='
SELECT session_id, session_type FROM temp_affected_sessions WHERE remaining_count > 0  AND latest_msg_deleted = 1
SELECT session_id, session_type, original_unread_count FROM temp_affected_sessions WHERE remaining_count > 0 AND latest_msg_deleted = 0
SELECT session_id, session_type, time FROM session_read_record WHERE 
SELECT sqlcipher_export('plaintext')
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids FROM tuser WHERE tid = ? AND account IN (
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from super_tuser where 
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from super_tuser where tid='
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from tuser where 
SELECT tid, account, type, nick, bits, join_time, valid, custom, mute, invitor_accid, update_time, follow_account_ids from tuser where tid='
SELECT tid,bits from super_tuser where account='
SELECT tid,bits from tuser where account='
SELECT type FROM super_tuser where tid='
SELECT type FROM tuser where tid='
SELECT uid, fromuid, messageId, msgstatus, unreadnum, content, time, sessiontype, tag, msgtype, attach, extension, update_time, create_time, sort_order FROM lstmsg WHERE messageId IS NOT NULL AND messageId != ''
SELECT uid, sessiontype FROM lstmsg WHERE messageId IS NOT NULL AND messageId != ''
STORAGE_PROVIDER_AWS_S3
SqlcipherUpdateHook
The given password is invalid.
The password is invalid or the user does not have a password.
UPDATE %s SET %s=?
UPDATE %s SET %s=? WHERE %s IN (%s)
UPDATE %s SET %s=? WHERE %s=?
UPDATE conversation SET last_read_time=? WHERE conversation_id=?
UPDATE conversation SET local_extension=? WHERE conversation_id=?
UPDATE conversation SET stick_top=? WHERE conversation_id=?
UPDATE conversation SET unread_count=?
UPDATE conversation SET unread_count=? WHERE conversation_id IN (
UPDATE lstmsg SET messageId = '', content = '', msgstatus = ?, attach = '', unreadnum = 0, create_time = ?, update_time = ?
UPDATE lstmsg SET messageId = '', content = '', msgstatus = ?, attach = '', unreadnum = 0, create_time = ?, update_time = ? WHERE uid = ? AND sessiontype = ?
UPDATE lstmsg SET messageId = (    SELECT uuid     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), time = (    SELECT time     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), content = (    SELECT content     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), msgtype = (    SELECT msgtype     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), fromuid = (    SELECT fromid     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), attach = (    SELECT attach     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), msgstatus = (    SELECT status     FROM temp_latest_messages     WHERE id = ?     AND sessiontype = ?), update_time = ?, unreadnum = ? WHERE uid = ? AND sessiontype = ?
UPDATE lstmsg SET unreadnum = ? WHERE uid = ? AND sessiontype = ?
UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN 
UPDATE temp_affected_sessions SET session_updated = 1 WHERE session_id = ? AND session_type = ?
Unable to refresh ExternalAccountAuthorizedUserCredentials. All of 'refresh_token','token_url', 'client_id', 'client_secret' are required to refresh.
Unable to update margins because original view margins are not set
WEAK_PASSWORD
WeakPassword
Your default credentials were not found. To set up Application Default Credentials for your environment, see https://cloud.google.com/docs/authentication/external/set-up-adc.
[Ljavax/net/ssl/TrustManager;
[Lorg/apache/http/conn/ssl/DefaultHostnameVerifier$HostNameType;
android_credentials_TYPE_PASSWORD_CREDENTIAL
apiKey
apiKey, oobCode and mode are required in a valid action code URL
app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;
audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in 
cipher_migrate result = 
ciphertext is null
ciphertext too short
clientSecret
client_secret
com.google.firebase.auth.KEY_API_KEY
confirm_password
confirm_password_fail
delete from "
delete from default_event_params where app_id=?
delete from main_event_params where app_id=?
delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)
delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);
edit_password_selectable
execSQL
forget_password
getApiKey
getCipherSuite
getCipherSuite: 
getCiphertext
getClientSecret
getDefaultHostnameVerifier
getDefaultSharedPreferences
getPassword
getPasswordVisibilityToggleContentDescription
getPasswordVisibilityToggleDrawable
getRawQuery
getSecretKey
getSharedPreferences
getSqlcipherVersion
getTrustManagers
hasPassword
hide_password_duration
https://accounts.google.com/o/oauth2/auth
https://accounts.google.com/o/oauth2/revoke?token=
https://api.ip.sb/geoip/
https://app-measurement.com/a
https://app-measurement.com/s/d
https://cdn.branch.io/
https://checkip.amazonaws.com
https://get.geojs.io/v1/ip/geo/
https://google.com/search?
https://iamcredentials.
https://iamcredentials.googleapis.com/v1/projects/-/serviceAccounts/
https://iamcredentials.googleapis.com/v1/projects/-/serviceAccounts/%s:signBlob
https://ifconfig.me/ip
https://ipapi.co/
https://ipinfo.io/
https://ipinfo.io/ip
https://ipwhois.app/json/
https://nosup-hz1.127.net
https://oauth2.googleapis.com/revoke
https://oauth2.googleapis.com/token
https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps
https://pipeline.qiniu.com
https://sts.{UNIVERSE_DOMAIN}/v1/token
https://sts.{region}.amazonaws.com?Action=GetCallerIdentity&Version=2011-06-15
https://sts.{universe_domain}/v1/token
https://wannos.127.net/lbs
https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=
https://www.googleapis.com/auth/cloud-platform
https://www.googleapis.com/auth/games.firstparty
https://www.googleapis.com/auth/iam
https://www.recaptcha.net/recaptcha/api3
input_password
invalid cipher text
invalid ciphertext
invalid username or password
isPassword
login_password_tip
password
password cannot be null
password cannot be null or empty
passwordHash
passwordToggleContentDescription
passwordToggleDrawable
passwordToggleEnabled
passwordToggleTint
passwordToggleTintMode
password_error_input_again
password_login
password_toggle
password_toggle_content_description
path_password_eye
path_password_eye_mask_strike_through
path_password_eye_mask_visible
path_password_strike_through
please_input_room_password
please_set_room_password
publishWorldReadableSharedPreferences
rawExecSQL
rawPassword
rawQuery
rawQuery exception: %s selectionArgs: %s
reauthenticateWithEmailPassword
reauthenticateWithEmailPasswordWithData
register_check_password
resetPassword
reset_login_password
reset_password
reset_password_success
rollbackSQLCipher
rollback_sql_cipher
room_password
room_set_password
room_set_password_tip
rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)
rowid in (select rowid from messages order by rowid asc limit ?)
rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)
secretKey
secret_key
select (rowid - 1) as max_rowid from raw_events where app_id = ? and metadata_fingerprint != ? order by rowid limit 1;
select DISTINCT tbl_name from sqlite_master where tbl_name = '
select DISTINCT tbl_name from sqlite_master;
select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;
select app_id from queue order by has_realtime desc, rowid asc limit 1;
select app_id, metadata_fingerprint from raw_events where 
select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;
select consent_state, consent_source from consent_settings where app_id=? limit 1;
select conversation_id,type,stick_top,group_ids,local_extension,server_extension,last_message,last_message_status,unread_count,create_time,sort_order,update_time,is_local,last_read_time from conversation
select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;
select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;
select count(1) > 0 from queue where has_realtime = 1
select count(1) > 0 from raw_events
select count(1) > 0 from raw_events where realtime = 1
select count(1) from audience_filter_values where app_id=?
select count(1) from events where app_id=? and name not like '!_%' escape '!'
select count(1) from messages
select count(1) from raw_events where app_id = ? and name = ?
select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'
select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'
select dma_consent_settings from consent_settings where app_id=? limit 1;
select first_open_count from app2 where app_id=?
select main_event, children_to_process from main_event_params where app_id=? and event_id=?
select max(bundle_end_timestamp) from queue
select max(timestamp) from raw_events
select metadata_fingerprint from raw_events where app_id = ?
select msgtype,messageid,sessiontype,id,time,content,1 from msghistory where id='
select msgtype,messageid,sessiontype,id,time,content,count(*) from msghistory where content like 
select parameters from default_event_params where app_id=?
select rowid from raw_events order by rowid desc limit 1;
select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1
select storage_consent_at_bundling from consent_settings where app_id=? limit 1;
setPassword
setPasswordVisibilityToggleContentDescription
setPasswordVisibilityToggleDrawable
setPasswordVisibilityToggleEnabled
setPasswordVisibilityToggleTintList
setPasswordVisibilityToggleTintMode
setSSLSocketFactory
show_password_duration
signInWithEmailAndPassword
signInWithPassword
signUpPassword
sqlcipher
sqlcipherVersion
sqlcipher_reset
two_passwords_are_different
update super_tuser set invitor_accid='
update super_tuser set mute='
update super_tuser set valid='0' where tid='
update tuser set invitor_accid='
update tuser set mute='
update tuser set valid='0' where tid='
updatePassword
val$appSecret
x-goog-api-key

// === Sample Defined Classes (18) ===
Lcom/wooya/mobile/LigoLiveApplication$initAppCheck$1;
Lcom/wooya/mobile/im/holder/MsgViewHolderNewUserWelfare$1;
Lcom/wooya/mobile/room/avroom/widget/micro/view/AudioMicCharmTextView;
Lcom/wooya/mobile/room/avroom/widget/micro/view/AudioMicHorizontalScrollView;
Lcom/wooya/mobile/service/DaemonService;
Lcom/wooya/mobile/ui/dynamic/view/DynamicShareRoomView;
Lcom/wooya/mobile/ui/login/adapter/FacebookBindListAdapter;
Lcom/wooya/mobile/ui/me/setting/adapter/LanguageAdapter;
Lcom/wooya/mobile/ui/me/shopping/adapter/FriendsGiveGoodsAdapter;
Lcom/wooya/mobile/ui/me/shopping/view/StoreBuyBehavior;
Lcom/wooya/mobile/ui/me/user/dialog/UserTimePickerDialog;
Lcom/wooya/mobile/ui/message/adapter/PrivateChatListAdapter;
Lcom/wooya/mobile/ui/web/activity/CommonWebViewActivity$receiver$2$1;
Lcom/wooya/mobile/ui/widget/magicindicator/buildins/commonnavigator/titles/badge/BadgeAnchor;
Lcom/wooya/mobile/ui/widget/pagerlayout/PagerLayoutManager$a;
Lcom/wooya/mobile/ui/widget/pagerlayout/PagerLayoutManager;
Lcom/wooya/mobile/ui/widget/view/CircleImageView;
Lcom/wooya/mobile/ui/widget/view/LowSizeChangeTextView;
