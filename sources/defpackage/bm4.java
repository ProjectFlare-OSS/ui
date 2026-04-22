package defpackage;

import ads_mobile_sdk.g1;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bm4 {
    public static g1 a(int i) throws Exception {
        g1 g1Var = (g1) g1.c.get(Integer.valueOf(i));
        if (g1Var != null) {
            return g1Var;
        }
        throw new Exception("Invalid for value enum " + bm4.class.getName() + ": " + i);
    }
}
