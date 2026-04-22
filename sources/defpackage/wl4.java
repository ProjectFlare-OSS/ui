package defpackage;

import ads_mobile_sdk.bs0;
import ads_mobile_sdk.fp0;
import ads_mobile_sdk.kq0;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wl4 implements yi4 {
    @Override // defpackage.yi4
    public final Object a(bs0 bs0Var, Map map, ee0 ee0Var) throws Throwable {
        String str = (String) map.get("urls");
        y44 y44Var = y44.a;
        if (str == null || str.length() == 0) {
            fp0.c("URLs missing in canOpenURLs GMSG.", null);
            return y44Var;
        }
        List<String> listD0 = bs3.d0(str, 6, new String[]{","});
        fq1 fq1Var = new fq1();
        PackageManager packageManager = bs0Var.getContext().getPackageManager();
        for (String str2 : listD0) {
            List listD02 = bs3.d0(str2, 2, new String[]{";"});
            boolean z = false;
            if (packageManager.resolveActivity(new Intent(listD02.size() > 1 ? bs3.i0((String) listD02.get(1)).toString() : "android.intent.action.VIEW", Uri.parse(bs3.i0((String) listD02.get(0)).toString())), 65536) != null) {
                z = true;
            }
            fq1Var.v(str2, Boolean.valueOf(z));
        }
        String str3 = (String) map.get("ad_mid");
        if (str3 != null && !bs3.U(str3)) {
            fq1Var.w("ad_mid", str3);
        }
        Object objA = bs0Var.a(fq1Var, "openableURLs", ee0Var);
        return objA == lf0.a ? objA : y44Var;
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_CAN_OPEN_URLS;
    }
}
