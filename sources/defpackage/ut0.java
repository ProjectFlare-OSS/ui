package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ut0 {
    public static final vp2 a;
    public static final tp2 b;
    public static final xr1 c;
    public static final sr1 d;
    public static final xr1 e;
    public static final sr1 f;
    public static final dx0 g;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
        my myVarC2 = j74.c("type.googleapis.com/google.crypto.tink.Ed25519PublicKey");
        a = new vp2(pt0.class, new jd0(19));
        b = new tp2(myVarC, new jd0(20));
        c = new xr1(wt0.class, new jd0(21));
        d = new sr1(myVarC2, new jd0(22));
        e = new xr1(rt0.class, new jd0(23));
        f = new sr1(myVarC, new jd0(24));
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ol2.RAW, ot0.e);
        cx0VarA.a(ol2.TINK, ot0.b);
        cx0VarA.a(ol2.CRUNCHY, ot0.c);
        cx0VarA.a(ol2.LEGACY, ot0.d);
        g = cx0VarA.b();
    }

    public static xt0 a(wt0 wt0Var) {
        vt0 vt0VarA = xt0.A();
        byte[] bArrB = wt0Var.p.b();
        hy hyVarD = ky.d(bArrB, 0, bArrB.length);
        vt0VarA.g();
        xt0.w((xt0) vt0VarA.b, hyVarD);
        return (xt0) vt0VarA.c();
    }
}
