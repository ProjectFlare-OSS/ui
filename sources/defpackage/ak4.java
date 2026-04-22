package defpackage;

import ads_mobile_sdk.d1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ak4 {
    public static d1 a(int i) throws Exception {
        d1 d1Var = (d1) d1.c.get(Integer.valueOf(i));
        if (d1Var != null) {
            return d1Var;
        }
        throw new Exception("Invalid value for enum " + ak4.class.getName() + ": " + i);
    }
}
