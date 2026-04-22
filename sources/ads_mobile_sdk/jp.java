package ads_mobile_sdk;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class jp {
    public final String a;
    public final ip b;
    public final rq c;

    public jp(String str, ip ipVar, rq rqVar) {
        str.getClass();
        ipVar.getClass();
        this.a = str;
        this.b = ipVar;
        this.c = rqVar;
    }

    public final String a() {
        rq rqVar = this.c;
        if (rqVar != null) {
            return Base64.encodeToString(rqVar.a(), 10);
        }
        return null;
    }

    public final ip b() {
        return this.b;
    }

    public final rq c() {
        return this.c;
    }
}
