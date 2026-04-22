package ads_mobile_sdk;

import android.text.TextUtils;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p22 {
    public final String a;
    public final String b;

    public p22(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static p22 a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            xw.l("Name is null or empty");
            return null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return new p22(str, str2);
        }
        xw.l("Version is null or empty");
        return null;
    }
}
