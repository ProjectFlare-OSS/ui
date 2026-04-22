package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uh4 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.XAesGcmKey");
        a = new vp2(rh4.class, new tk3(21));
        b = new tp2(myVarC, new tk3(22));
        c = new xr1(oh4.class, new tk3(23));
        d = new sr1(myVarC, new tk3(24));
    }

    public static ol2 a(v8 v8Var) throws GeneralSecurityException {
        if (v8Var.equals(v8.o)) {
            return ol2.TINK;
        }
        if (v8Var.equals(v8.p)) {
            return ol2.RAW;
        }
        ms1.l(v8Var, "Unable to serialize variant: ");
        return null;
    }

    public static v8 b(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return v8.o;
        }
        if (iOrdinal == 3) {
            return v8.p;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
    }
}
