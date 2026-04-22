package ads_mobile_sdk;

import android.content.Intent;
import defpackage.bs3;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ap2 implements yi4 {
    public final dr0 a;

    public ap2(dr0 dr0Var) {
        dr0Var.getClass();
        this.a = dr0Var;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) {
        String str = (String) map.get("text");
        String str2 = (String) map.get("title");
        y44 y44Var = y44.a;
        if (str != null && !bs3.U(str)) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            if (str2 != null && !bs3.U(str2)) {
                intent.putExtra("android.intent.extra.TITLE", str2);
            }
            this.a.a(intent);
        }
        return y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_SHARE_SHEET;
    }
}
