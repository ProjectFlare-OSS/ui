package ads_mobile_sdk;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.tombayley.volumepanel.R;
import defpackage.is3;
import defpackage.mk5;
import defpackage.y44;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zh1 {
    public final je0 a;
    public final vh1 b;
    public final dr0 c;
    public final defpackage.kf0 d;
    public final x e;

    public zh1(je0 je0Var, vh1 vh1Var, dr0 dr0Var, defpackage.kf0 kf0Var, x xVar) {
        je0Var.getClass();
        vh1Var.getClass();
        dr0Var.getClass();
        kf0Var.getClass();
        xVar.getClass();
        this.a = je0Var;
        this.b = vh1Var;
        this.c = dr0Var;
        this.d = kf0Var;
        this.e = xVar;
    }

    public final y44 a(bs0 bs0Var, Map map) {
        String string;
        String string2;
        String string3;
        String string4;
        Activity activityB = this.e.b();
        y44 y44Var = y44.a;
        if (activityB == null) {
            mk5.T(this.d, null, new xh1(this, bs0Var, "Activity context is required to show calendar event alert.", null), 3);
            return y44Var;
        }
        je0 je0Var = this.a;
        je0Var.getClass();
        Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
        type.getClass();
        if (!je0Var.a(type)) {
            mk5.T(this.d, null, new xh1(this, bs0Var, "This feature is not available on the device.", null), 3);
            return y44Var;
        }
        String str = (String) map.get("start_ticks");
        Long lM = str != null ? is3.M(str) : null;
        String str2 = (String) map.get("end_ticks");
        Long lM2 = str2 != null ? is3.M(str2) : null;
        String str3 = (String) map.get("description");
        String str4 = str3 == null ? "" : str3;
        String str5 = (String) map.get("summary");
        String str6 = str5 == null ? "" : str5;
        String str7 = (String) map.get("location");
        String str8 = str7 == null ? "" : str7;
        Resources resources = activityB.getResources();
        if (resources == null || (string = resources.getString(R.string.mraid_create_calendar_event)) == null) {
            string = "Create calendar event";
        }
        if (resources == null || (string2 = resources.getString(R.string.mraid_allow_calendar_event)) == null) {
            string2 = "Allow Ad to create a calendar event?";
        }
        if (resources == null || (string3 = resources.getString(R.string.mraid_alert_accept)) == null) {
            string3 = "Accept";
        }
        if (resources == null || (string4 = resources.getString(R.string.mraid_alert_decline)) == null) {
            string4 = "Decline";
        }
        mk5.T(this.d, null, new yh1(activityB, string, string2, string3, string4, str4, str8, str6, lM, lM2, this, bs0Var, null), 3);
        return y44Var;
    }
}
