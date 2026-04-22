package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.AesGcmKey");
        a = new vp2(z9.class, new y2(19));
        b = new tp2(myVarC, new y2(20));
        c = new xr1(v9.class, new y2(21));
        d = new sr1(myVarC, new y2(22));
    }

    public static ol2 a(g8 g8Var) throws GeneralSecurityException {
        if (g8.g == g8Var) {
            return ol2.TINK;
        }
        if (g8.h == g8Var) {
            return ol2.CRUNCHY;
        }
        if (g8.i == g8Var) {
            return ol2.RAW;
        }
        ms1.l(g8Var, "Unable to serialize variant: ");
        return null;
    }

    public static g8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return g8.g;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return g8.i;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return g8.h;
    }

    public static void c(z9 z9Var) {
        int i = z9Var.c;
        int i2 = z9Var.b;
        if (i != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(z9Var.c)));
        }
        if (i2 != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i2)));
        }
    }
}
