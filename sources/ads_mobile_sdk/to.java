package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import defpackage.y44;
import defpackage.yi4;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class to implements yi4 {
    public final Context a;

    public to(Context context) {
        context.getClass();
        this.a = context;
    }

    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, defpackage.ee0 ee0Var) throws Throwable {
        int i = Build.VERSION.SDK_INT;
        y44 y44Var = y44.a;
        if (i >= 30) {
            r33.a("CanOpenAppGmsgHandler not enabled on R+ devices.", null, 6);
            return y44Var;
        }
        String str = (String) map.get("package_name");
        if (str == null || str.length() == 0) {
            r33.a("Package name missing in canOpenApp GMSG.", null, 6);
            return y44Var;
        }
        PackageManager packageManager = this.a.getPackageManager();
        boolean z = (packageManager != null ? packageManager.getLaunchIntentForPackage(str) : null) != null;
        defpackage.fq1 fq1Var = new defpackage.fq1();
        fq1Var.v(str, Boolean.valueOf(z));
        Object objA = bs0Var.a(fq1Var, "openableApp", ee0Var);
        return objA == defpackage.lf0.a ? objA : y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_CAN_OPEN_APP;
    }
}
