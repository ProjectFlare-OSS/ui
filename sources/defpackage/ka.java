package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ka {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        a = new vp2(ja.class, new y2(24));
        b = new tp2(myVarC, new y2(25));
        c = new xr1(fa.class, new y2(26));
        d = new sr1(myVarC, new y2(27));
    }

    public static ol2 a(u8 u8Var) throws GeneralSecurityException {
        if (u8.h == u8Var) {
            return ol2.TINK;
        }
        if (u8.i == u8Var) {
            return ol2.CRUNCHY;
        }
        if (u8.j == u8Var) {
            return ol2.RAW;
        }
        ms1.l(u8Var, "Unable to serialize variant: ");
        return null;
    }

    public static u8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return u8.h;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return u8.j;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return u8.i;
    }
}
