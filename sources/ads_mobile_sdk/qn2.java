package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qn2 extends ax2 {
    public final String d;
    public final cm0 e;
    public final Context f;
    public final dr0 g;
    public final String h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn2(String str, cm0 cm0Var, Context context, dr0 dr0Var, String str2) {
        super(iq0.CUI_NAME_SDKINIT_INIT_ENVIRONMENT_SIGNAL);
        str.getClass();
        cm0Var.getClass();
        context.getClass();
        dr0Var.getClass();
        str2.getClass();
        this.d = str;
        this.e = cm0Var;
        this.f = context;
        this.g = dr0Var;
        this.h = str2;
    }

    @Override // defpackage.zi4
    public final oq0 a() {
        return oq0.SDK_ENV;
    }

    @Override // defpackage.zi4
    public final Object c(defpackage.ee0 ee0Var) {
        ApplicationInfo applicationInfo = this.f.getApplicationInfo();
        int i = applicationInfo != null ? applicationInfo.targetSdkVersion : 0;
        String str = this.d;
        cm0 cm0Var = this.e;
        cm0Var.getClass();
        String str2 = (String) cm0Var.a("gads:sdk_core_constants:caps", "", vl.o);
        String str3 = this.h;
        boolean zC = this.g.c();
        this.g.getClass();
        int iMyUid = Process.myUid();
        return new op0(new pn2(str, str2, i, str3, zC, iMyUid == 0 || iMyUid == 1000 || iMyUid == 1001 || iMyUid == 1002 || iMyUid == 1027));
    }
}
