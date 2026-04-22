package com.tombayley.volumepanel.app.ui.widgetshortcut;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.service.MyAccessibilityService;
import defpackage.eo2;
import defpackage.q04;
import defpackage.t83;
import defpackage.um1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class OpenPanelShortcutActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        if (um1.d(getIntent().getAction(), "android.intent.action.CREATE_SHORTCUT")) {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.setClassName(this, "com.tombayley.volumepanel." + getLocalClassName());
            Parcelable parcelableFromContext = Intent.ShortcutIconResource.fromContext(this, R.drawable.ic_app_icon);
            Intent intent2 = new Intent();
            intent2.putExtra("android.intent.extra.shortcut.INTENT", intent).putExtra("android.intent.extra.shortcut.NAME", getString(R.string.open_volume_panel)).putExtra("android.intent.extra.shortcut.ICON_RESOURCE", parcelableFromContext);
            setResult(-1, intent2);
        } else if (MyAccessibilityService.A) {
            MyAccessibilityService myAccessibilityService = MyAccessibilityService.z;
            myAccessibilityService.getClass();
            eo2 eo2Var = myAccessibilityService.b;
            eo2Var.getClass();
            eo2Var.i();
        } else if (MyAccessibilityService.z == null) {
            q04.c(this, R.string.service_not_running, 0).show();
        } else {
            t83.J(this);
            MyAccessibilityService myAccessibilityService2 = MyAccessibilityService.z;
            myAccessibilityService2.getClass();
            eo2 eo2Var2 = myAccessibilityService2.b;
            eo2Var2.getClass();
            eo2Var2.i();
        }
        finish();
    }
}
