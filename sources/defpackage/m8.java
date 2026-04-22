package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m8 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.AesCmacKey");
        a = new vp2(h8.class, new y2(4));
        b = new tp2(myVarC, new y2(5));
        c = new xr1(b8.class, new y2(6));
        d = new sr1(myVarC, new y2(7));
    }

    public static ol2 a(g8 g8Var) throws GeneralSecurityException {
        if (g8.c == g8Var) {
            return ol2.TINK;
        }
        if (g8.d == g8Var) {
            return ol2.CRUNCHY;
        }
        if (g8.f == g8Var) {
            return ol2.RAW;
        }
        if (g8.e == g8Var) {
            return ol2.LEGACY;
        }
        ms1.l(g8Var, "Unable to serialize variant: ");
        return null;
    }

    public static g8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return g8.c;
        }
        if (iOrdinal == 2) {
            return g8.e;
        }
        if (iOrdinal == 3) {
            return g8.f;
        }
        if (iOrdinal == 4) {
            return g8.d;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
    }
}
