package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ta3 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;
    public static final xr1 e;
    public static final sr1 f;
    public static final dx0 g;
    public static final dx0 h;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
        my myVarC2 = j74.c("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey");
        a = new vp2(na3.class, new m23(20));
        b = new tp2(myVarC, new m23(21));
        c = new xr1(va3.class, new m23(22));
        d = new sr1(myVarC2, new m23(23));
        e = new xr1(ra3.class, new m23(24));
        f = new sr1(myVarC, new m23(25));
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ol2.RAW, ma3.e);
        cx0VarA.a(ol2.TINK, ma3.b);
        cx0VarA.a(ol2.CRUNCHY, ma3.c);
        cx0VarA.a(ol2.LEGACY, ma3.d);
        g = cx0VarA.b();
        cx0 cx0VarA2 = dx0.a();
        cx0VarA2.a(zd1.SHA256, la3.b);
        cx0VarA2.a(zd1.SHA384, la3.c);
        cx0VarA2.a(zd1.SHA512, la3.d);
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

    public static pa3 c(na3 na3Var) {
        oa3 oa3VarD = pa3.D();
        la3 la3Var = na3Var.d;
        dx0 dx0Var = h;
        zd1 zd1Var = (zd1) dx0Var.c(la3Var);
        oa3VarD.g();
        pa3.w((pa3) oa3VarD.b, zd1Var);
        zd1 zd1Var2 = (zd1) dx0Var.c(na3Var.e);
        oa3VarD.g();
        pa3.x((pa3) oa3VarD.b, zd1Var2);
        int i = na3Var.f;
        oa3VarD.g();
        pa3.y((pa3) oa3VarD.b, i);
        return (pa3) oa3VarD.c();
    }

    public static wa3 d(va3 va3Var) {
        ua3 ua3VarF = wa3.F();
        pa3 pa3VarC = c(va3Var.o);
        ua3VarF.g();
        wa3.x((wa3) ua3VarF.b, pa3VarC);
        hy hyVarB = b(va3Var.p);
        ua3VarF.g();
        wa3.y((wa3) ua3VarF.b, hyVarB);
        hy hyVarB2 = b(va3Var.o.b);
        ua3VarF.g();
        wa3.z((wa3) ua3VarF.b, hyVarB2);
        ua3VarF.g();
        wa3.w((wa3) ua3VarF.b);
        return (wa3) ua3VarF.c();
    }
}
