package com.wooya.mobile.ui.home.activity;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.a0;
import com.tongdaxing.xchat_core.AppGlobalVariable;
import com.tongdaxing.xchat_core.game.DomiModularInfo;
import com.tongdaxing.xchat_core.manager.room.AvRoomDataManager;
import com.tongdaxing.xchat_core.room.bean.RoomInfo;
import com.wooya.mobile.ui.home.activity.GameActivity;
import com.wooya.mobile.ui.web.dialog.WebViewStatusDialog;
import defpackage.dr4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;

public final class GameActivity extends AppCompatActivity {
    public static final /* synthetic */ int e = 0;
    public final ta7 c;
    public final ta7 d;

    public GameActivity() {
        final int i = 0;
        this.c = a.b(new Function0(this) { // from class: zl5
            public final /* synthetic */ GameActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i2 = i;
                GameActivity gameActivity = this.b;
                switch (i2) {
                    case 0:
                        int i3 = GameActivity.e;
                        return gameActivity.getIntent().getStringExtra("type");
                    default:
                        int i4 = GameActivity.e;
                        return Long.valueOf(gameActivity.getIntent().getLongExtra("playRoomId", 0L));
                }
            }
        });
        final int i2 = 1;
        this.d = a.b(new Function0(this) { // from class: zl5
            public final /* synthetic */ GameActivity b;

            {
                this.b = this;
            }

            public final Object invoke() {
                int i3 = i2;
                GameActivity gameActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = GameActivity.e;
                        return gameActivity.getIntent().getStringExtra("type");
                    default:
                        int i5 = GameActivity.e;
                        return Long.valueOf(gameActivity.getIntent().getLongExtra("playRoomId", 0L));
                }
            }
        });
    }

    public final void onCreate(Bundle bundle) {
        ta7 ta7Var;
        Object next;
        super/*androidx.fragment.app.FragmentActivity*/.onCreate(bundle);
        List modularGameConfigs = AppGlobalVariable.INSTANCE.getModularGameConfigs();
        if (modularGameConfigs != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : modularGameConfigs) {
                if (((DomiModularInfo) obj).shouldShowInList()) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            do {
                boolean zHasNext = it.hasNext();
                ta7Var = this.c;
                if (!zHasNext) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!String.valueOf(((DomiModularInfo) next).getGameMark()).equals((String) ta7Var.getValue()));
            DomiModularInfo domiModularInfo = (DomiModularInfo) next;
            if (domiModularInfo != null) {
                String skipUrl = domiModularInfo.getSkipUrl();
                String gameMarkStr = domiModularInfo.getGameMarkStr();
                RoomInfo currentRoomInfo = AvRoomDataManager.get().getCurrentRoomInfo();
                WebViewStatusDialog webViewStatusDialogQ = a6a.q(currentRoomInfo != null ? currentRoomInfo.getRoomId() : ((Number) this.d.getValue()).longValue(), skipUrl, gameMarkStr, 0.0f);
                a0 supportFragmentManager = getSupportFragmentManager();
                supportFragmentManager.getClass();
                webViewStatusDialogQ.show(supportFragmentManager, "WebViewStatusDialog" + ((String) ta7Var.getValue()));
                getSupportFragmentManager().g0("WebViewStatusDialog_RESULT", this, new dr4(this, 6));
                return;
            }
        }
        finish();
    }
}