package defpackage;

import java.security.spec.ECParameterSpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ts0 {
    public static final ts0 c = new ts0("NIST_P256", wu0.a);
    public static final ts0 d = new ts0("NIST_P384", wu0.b);
    public static final ts0 e = new ts0("NIST_P521", wu0.c);
    public final String a;
    public final ECParameterSpec b;

    public ts0(String str, ECParameterSpec eCParameterSpec) {
        this.a = str;
        this.b = eCParameterSpec;
    }

    public final String toString() {
        return this.a;
    }
}
