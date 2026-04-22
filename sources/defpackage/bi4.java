package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bi4 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        a = new vp2(ai4.class, new tk3(26));
        b = new tp2(myVarC, new tk3(27));
        c = new xr1(xh4.class, new tk3(28));
        d = new sr1(myVarC, new tk3(29));
    }

    public static ol2 a(n9 n9Var) throws GeneralSecurityException {
        if (n9.i == n9Var) {
            return ol2.TINK;
        }
        if (n9.j == n9Var) {
            return ol2.CRUNCHY;
        }
        if (n9.k == n9Var) {
            return ol2.RAW;
        }
        ms1.l(n9Var, "Unable to serialize variant: ");
        return null;
    }

    public static n9 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return n9.i;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return n9.k;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return n9.j;
    }
}
