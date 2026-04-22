package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r9 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.AesEaxKey");
        a = new vp2(o9.class, new y2(14));
        b = new tp2(myVarC, new y2(15));
        c = new xr1(j9.class, new y2(16));
        d = new sr1(myVarC, new y2(17));
    }

    public static q9 a(o9 o9Var) {
        if (o9Var.c != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports aes eax keys with tag size equal to 16 bytes.", Integer.valueOf(o9Var.c)));
        }
        p9 p9VarZ = q9.z();
        int i = o9Var.b;
        p9VarZ.g();
        q9.w((q9) p9VarZ.b, i);
        return (q9) p9VarZ.c();
    }

    public static ol2 b(n9 n9Var) throws GeneralSecurityException {
        if (n9.c == n9Var) {
            return ol2.TINK;
        }
        if (n9.d == n9Var) {
            return ol2.CRUNCHY;
        }
        if (n9.e == n9Var) {
            return ol2.RAW;
        }
        ms1.l(n9Var, "Unable to serialize variant: ");
        return null;
    }

    public static n9 c(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return n9.c;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return n9.e;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return n9.d;
    }
}
