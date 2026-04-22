package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y00 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        a = new vp2(x00.class, new xw(10));
        b = new tp2(myVarC, new xw(11));
        c = new xr1(t00.class, new xw(12));
        d = new sr1(myVarC, new xw(13));
    }

    public static ol2 a(v8 v8Var) {
        if (v8.f == v8Var) {
            return ol2.TINK;
        }
        if (v8.g == v8Var) {
            return ol2.CRUNCHY;
        }
        if (v8.h == v8Var) {
            return ol2.RAW;
        }
        ms1.l(v8Var, "Unable to serialize variant: ");
        return null;
    }

    public static v8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return v8.f;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return v8.h;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return v8.g;
    }
}
