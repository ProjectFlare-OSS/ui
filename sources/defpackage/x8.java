package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x8 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        a = new vp2(w8.class, new y2(9));
        b = new tp2(myVarC, new y2(10));
        c = new xr1(p8.class, new y2(11));
        d = new sr1(myVarC, new y2(12));
    }

    public static sf1 a(w8 w8Var) {
        zd1 zd1Var;
        rf1 rf1VarB = sf1.B();
        int i = w8Var.d;
        rf1VarB.g();
        sf1.x((sf1) rf1VarB.b, i);
        u8 u8Var = w8Var.f;
        if (u8.c == u8Var) {
            zd1Var = zd1.SHA1;
        } else if (u8.d == u8Var) {
            zd1Var = zd1.SHA224;
        } else if (u8.e == u8Var) {
            zd1Var = zd1.SHA256;
        } else if (u8.f == u8Var) {
            zd1Var = zd1.SHA384;
        } else {
            if (u8.g != u8Var) {
                ms1.l(u8Var, "Unable to serialize HashType ");
                return null;
            }
            zd1Var = zd1.SHA512;
        }
        rf1VarB.g();
        sf1.w((sf1) rf1VarB.b, zd1Var);
        return (sf1) rf1VarB.c();
    }

    public static u8 b(zd1 zd1Var) throws GeneralSecurityException {
        int iOrdinal = zd1Var.ordinal();
        if (iOrdinal == 1) {
            return u8.c;
        }
        if (iOrdinal == 2) {
            return u8.f;
        }
        if (iOrdinal == 3) {
            return u8.e;
        }
        if (iOrdinal == 4) {
            return u8.g;
        }
        if (iOrdinal == 5) {
            return u8.d;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zd1Var.b());
    }

    public static ol2 c(v8 v8Var) throws GeneralSecurityException {
        if (v8.c == v8Var) {
            return ol2.TINK;
        }
        if (v8.d == v8Var) {
            return ol2.CRUNCHY;
        }
        if (v8.e == v8Var) {
            return ol2.RAW;
        }
        ms1.l(v8Var, "Unable to serialize variant: ");
        return null;
    }

    public static v8 d(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return v8.c;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return v8.e;
            }
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
            }
        }
        return v8.d;
    }
}
