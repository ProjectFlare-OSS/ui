package defpackage;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class at0 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;
    public static final xr1 e;
    public static final sr1 f;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
        my myVarC2 = j74.c("type.googleapis.com/google.crypto.tink.EcdsaPublicKey");
        a = new vp2(us0.class, new jd0(9));
        b = new tp2(myVarC, new jd0(10));
        c = new xr1(ct0.class, new jd0(11));
        d = new sr1(myVarC2, new jd0(12));
        e = new xr1(ys0.class, new jd0(13));
        f = new sr1(myVarC, new jd0(14));
    }

    public static int a(ts0 ts0Var) {
        if (ts0.c.equals(ts0Var)) {
            return 33;
        }
        if (ts0.d.equals(ts0Var)) {
            return 49;
        }
        if (ts0.e.equals(ts0Var)) {
            return 67;
        }
        ms1.l(ts0Var, "Unable to serialize CurveType ");
        return 0;
    }

    public static ws0 b(us0 us0Var) {
        zd1 zd1Var;
        su0 su0Var;
        gt0 gt0Var;
        vs0 vs0VarD = ws0.D();
        g8 g8Var = us0Var.c;
        if (g8.j == g8Var) {
            zd1Var = zd1.SHA256;
        } else if (g8.k == g8Var) {
            zd1Var = zd1.SHA384;
        } else {
            if (g8.l != g8Var) {
                ms1.l(g8Var, "Unable to serialize HashType ");
                return null;
            }
            zd1Var = zd1.SHA512;
        }
        vs0VarD.g();
        ws0.w((ws0) vs0VarD.b, zd1Var);
        ts0 ts0Var = us0Var.b;
        if (ts0.c.equals(ts0Var)) {
            su0Var = su0.NIST_P256;
        } else if (ts0.d.equals(ts0Var)) {
            su0Var = su0.NIST_P384;
        } else {
            if (!ts0.e.equals(ts0Var)) {
                ms1.l(ts0Var, "Unable to serialize CurveType ");
                return null;
            }
            su0Var = su0.NIST_P521;
        }
        vs0VarD.g();
        ws0.x((ws0) vs0VarD.b, su0Var);
        u8 u8Var = us0Var.a;
        if (u8.k == u8Var) {
            gt0Var = gt0.IEEE_P1363;
        } else {
            if (u8.l != u8Var) {
                ms1.l(u8Var, "Unable to serialize SignatureEncoding ");
                return null;
            }
            gt0Var = gt0.DER;
        }
        vs0VarD.g();
        ws0.y((ws0) vs0VarD.b, gt0Var);
        return (ws0) vs0VarD.c();
    }

    public static dt0 c(ct0 ct0Var) {
        int iA = a(ct0Var.o.b);
        ECPoint eCPoint = ct0Var.p;
        bt0 bt0VarE = dt0.E();
        ws0 ws0VarB = b(ct0Var.o);
        bt0VarE.g();
        dt0.w((dt0) bt0VarE.b, ws0VarB);
        byte[] bArrN = wx4.N(eCPoint.getAffineX(), iA);
        hy hyVarD = ky.d(bArrN, 0, bArrN.length);
        bt0VarE.g();
        dt0.x((dt0) bt0VarE.b, hyVarD);
        byte[] bArrN2 = wx4.N(eCPoint.getAffineY(), iA);
        hy hyVarD2 = ky.d(bArrN2, 0, bArrN2.length);
        bt0VarE.g();
        dt0.y((dt0) bt0VarE.b, hyVarD2);
        return (dt0) bt0VarE.c();
    }

    public static ts0 d(su0 su0Var) throws GeneralSecurityException {
        int iOrdinal = su0Var.ordinal();
        if (iOrdinal == 1) {
            return ts0.c;
        }
        if (iOrdinal == 2) {
            return ts0.d;
        }
        if (iOrdinal == 3) {
            return ts0.e;
        }
        throw new GeneralSecurityException("Unable to parse EllipticCurveType: " + su0Var.a());
    }

    public static g8 e(zd1 zd1Var) throws GeneralSecurityException {
        int iOrdinal = zd1Var.ordinal();
        if (iOrdinal == 2) {
            return g8.k;
        }
        if (iOrdinal == 3) {
            return g8.j;
        }
        if (iOrdinal == 4) {
            return g8.l;
        }
        throw new GeneralSecurityException("Unable to parse HashType: " + zd1Var.b());
    }

    public static ol2 f(v8 v8Var) throws GeneralSecurityException {
        if (v8.i == v8Var) {
            return ol2.TINK;
        }
        if (v8.j == v8Var) {
            return ol2.CRUNCHY;
        }
        if (v8.l == v8Var) {
            return ol2.RAW;
        }
        if (v8.k == v8Var) {
            return ol2.LEGACY;
        }
        ms1.l(v8Var, "Unable to serialize variant: ");
        return null;
    }

    public static u8 g(gt0 gt0Var) throws GeneralSecurityException {
        int iOrdinal = gt0Var.ordinal();
        if (iOrdinal == 1) {
            return u8.k;
        }
        if (iOrdinal == 2) {
            return u8.l;
        }
        throw new GeneralSecurityException("Unable to parse EcdsaSignatureEncoding: " + gt0Var.a());
    }

    public static v8 h(ol2 ol2Var) throws GeneralSecurityException {
        int iOrdinal = ol2Var.ordinal();
        if (iOrdinal == 1) {
            return v8.i;
        }
        if (iOrdinal == 2) {
            return v8.k;
        }
        if (iOrdinal == 3) {
            return v8.l;
        }
        if (iOrdinal == 4) {
            return v8.j;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + ol2Var.b());
    }
}
