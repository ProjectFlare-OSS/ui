package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf1 {
    public static final dx0 a;
    public static final dx0 b;
    public static final vp2 c;
    public static final tp2 d;
    public static final xr1 e;
    public static final sr1 f;

    static {
        my myVarC = j74.c("type.googleapis.com/google.crypto.tink.HmacKey");
        cx0 cx0VarA = dx0.a();
        cx0VarA.a(ol2.RAW, pf1.e);
        cx0VarA.a(ol2.TINK, pf1.b);
        cx0VarA.a(ol2.LEGACY, pf1.d);
        cx0VarA.a(ol2.CRUNCHY, pf1.c);
        a = cx0VarA.b();
        cx0 cx0VarA2 = dx0.a();
        cx0VarA2.a(zd1.SHA1, of1.b);
        cx0VarA2.a(zd1.SHA224, of1.c);
        cx0VarA2.a(zd1.SHA256, of1.d);
        cx0VarA2.a(zd1.SHA384, of1.e);
        cx0VarA2.a(zd1.SHA512, of1.f);
        b = cx0VarA2.b();
        c = new vp2(qf1.class, new zz0(19));
        d = new tp2(myVarC, new zz0(20));
        e = new xr1(kf1.class, new zz0(21));
        f = new sr1(myVarC, new zz0(22));
    }
}
