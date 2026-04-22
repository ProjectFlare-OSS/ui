package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa3 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;
    public static final xr1 e;
    public static final sr1 f;
    public static final dx0 g;
    public static final dx0 h;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
        my myVarC2 = j74.c("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey");
        a = new vp2(u93.class, new m23(12));
        b = new tp2(myVarC, new m23(13));
        c = new xr1(ca3.class, new m23(14));
        d = new sr1(myVarC2, new m23(15));
        e = new xr1(y93.class, new m23(16));
        f = new sr1(myVarC, new m23(17));
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ol2.RAW, t93.e);
        cx0VarA.a(ol2.TINK, t93.b);
        cx0VarA.a(ol2.CRUNCHY, t93.c);
        cx0VarA.a(ol2.LEGACY, t93.d);
        g = cx0VarA.b();
        cx0 cx0VarA2 = dx0.a();
        cx0VarA2.a(zd1.SHA256, s93.b);
        cx0VarA2.a(zd1.SHA384, s93.c);
        cx0VarA2.a(zd1.SHA512, s93.d);
        h = cx0VarA2.b();
    }

    public static vm2 a(ky kyVar) {
        return new vm2(11, wx4.B(kyVar.k()));
    }

    public static hy b(BigInteger bigInteger) {
        if (bigInteger.signum() == -1) {
            xw.l("n must not be negative");
            return null;
        }
        byte[] byteArray = bigInteger.toByteArray();
        hy hyVar = ky.b;
        return ky.d(byteArray, 0, byteArray.length);
    }

    public static da3 c(ca3 ca3Var) {
        ba3 ba3VarE = da3.E();
        u93 u93Var = ca3Var.o;
        v93 v93VarZ = w93.z();
        zd1 zd1Var = (zd1) h.c(u93Var.d);
        v93VarZ.g();
        w93.w((w93) v93VarZ.b, zd1Var);
        w93 w93Var = (w93) v93VarZ.c();
        ba3VarE.g();
        da3.w((da3) ba3VarE.b, w93Var);
        hy hyVarB = b(ca3Var.p);
        ba3VarE.g();
        da3.x((da3) ba3VarE.b, hyVarB);
        hy hyVarB2 = b(ca3Var.o.b);
        ba3VarE.g();
        da3.y((da3) ba3VarE.b, hyVarB2);
        return (da3) ba3VarE.c();
    }
}
