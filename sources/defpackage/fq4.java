package defpackage;

import ads_mobile_sdk.m7;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fq4 {
    public static m7 a(int i) throws Exception {
        m7 m7Var = (m7) m7.c.get(Integer.valueOf(i));
        if (m7Var != null) {
            return m7Var;
        }
        throw new Exception("Invalid for value enum " + fq4.class.getName() + ": " + i);
    }
}
