package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class av1 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.KmsAeadKey");
        a = new vp2(zu1.class, new ms1(6));
        b = new tp2(myVarC, new ms1(7));
        c = new xr1(yu1.class, new ms1(8));
        d = new sr1(myVarC, new ms1(9));
    }

    public static ol2 a(g8 g8Var) throws GeneralSecurityException {
        if (g8.m == g8Var) {
            return ol2.TINK;
        }
        if (g8.n == g8Var) {
            return ol2.RAW;
        }
        ms1.l(g8Var, "Unable to serialize variant: ");
        return null;
    }

    public static g8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return g8.m;
        }
        if (iOrdinal == 3) {
            return g8.n;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
    }
}
