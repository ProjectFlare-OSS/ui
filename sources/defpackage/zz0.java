package defpackage;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zz0 implements oi2, t80, du3, ww2, wp2, up2, yr1, tr1 {
    public final /* synthetic */ int a;

    public /* synthetic */ zz0(int i) {
        this.a = i;
    }

    public static /* synthetic */ void e(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    public static /* synthetic */ void h(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void i(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    public static /* synthetic */ void j(String str) throws IOException {
        throw new IOException(str);
    }

    public static /* synthetic */ void k(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void l(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4);
    }

    public static /* synthetic */ void m(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void n(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void o(Object obj, Object obj2, String str) {
        throw new x70(str + obj + ((Object) " at path ") + obj2);
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void q(Throwable th) {
        throw new x70(th);
    }

    public static /* synthetic */ void r(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void s(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        bs1 bs1Var = (bs1) ly2Var.c;
        if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            ki4.f(bs1Var.B(), "Wrong type URL in call to HmacProtoSerialization.parseParameters: ");
            return null;
        }
        try {
            mf1 mf1VarD = mf1.D(bs1Var.C(), jy0.a());
            if (mf1VarD.B() != 0) {
                throw new GeneralSecurityException("Parsing HmacParameters failed: unknown Version " + mf1VarD.B());
            }
            o14 o14VarB = qf1.b();
            o14VarB.b = Integer.valueOf(mf1VarD.z());
            o14VarB.c = Integer.valueOf(mf1VarD.A().A());
            o14VarB.d = (of1) tf1.b.b(mf1VarD.A().z());
            o14VarB.e = (pf1) tf1.a.b(bs1Var.A());
            return o14VarB.l();
        } catch (cn1 e) {
            throw new GeneralSecurityException("Parsing HmacParameters failed: ", e);
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        kf1 kf1Var = (kf1) jwVar;
        if1 if1VarC = jf1.C();
        qf1 qf1Var = kf1Var.o;
        rf1 rf1VarB = sf1.B();
        int i = qf1Var.b;
        rf1VarB.g();
        sf1.x((sf1) rf1VarB.b, i);
        zd1 zd1Var = (zd1) tf1.b.c(qf1Var.d);
        rf1VarB.g();
        sf1.w((sf1) rf1VarB.b, zd1Var);
        sf1 sf1Var = (sf1) rf1VarB.c();
        if1VarC.g();
        jf1.w((jf1) if1VarC.b, sf1Var);
        byte[] bArrB = ((my) kf1Var.p.a).b();
        hy hyVarD = ky.d(bArrB, 0, bArrB.length);
        if1VarC.g();
        jf1.x((jf1) if1VarC.b, hyVarD);
        return ky2.a("type.googleapis.com/google.crypto.tink.HmacKey", ((jf1) if1VarC.c()).f(), jr1.SYMMETRIC, (ol2) tf1.a.c(kf1Var.o.c), kf1Var.r);
    }

    @Override // defpackage.oi2
    public void c(Exception exc) {
        FirebaseCrashlytics.lambda$init$0(exc);
    }

    @Override // defpackage.wp2
    public ly2 d(sp2 sp2Var) {
        qf1 qf1Var = (qf1) sp2Var;
        as1 as1VarD = bs1.D();
        as1VarD.i("type.googleapis.com/google.crypto.tink.HmacKey");
        lf1 lf1VarC = mf1.C();
        rf1 rf1VarB = sf1.B();
        int i = qf1Var.b;
        rf1VarB.g();
        sf1.x((sf1) rf1VarB.b, i);
        zd1 zd1Var = (zd1) tf1.b.c(qf1Var.d);
        rf1VarB.g();
        sf1.w((sf1) rf1VarB.b, zd1Var);
        sf1 sf1Var = (sf1) rf1VarB.c();
        lf1VarC.g();
        mf1.w((mf1) lf1VarC.b, sf1Var);
        int i2 = qf1Var.a;
        lf1VarC.g();
        mf1.x((mf1) lf1VarC.b, i2);
        as1VarD.j(((mf1) lf1VarC.c()).f());
        as1VarD.h((ol2) tf1.a.c(qf1Var.c));
        return ly2.e((bs1) as1VarD.c());
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        ky2 ky2Var = (ky2) rg3Var;
        if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
            xw.l("Wrong type URL in call to HmacProtoSerialization.parseKey");
            return null;
        }
        try {
            jf1 jf1VarD = jf1.D(ky2Var.c, jy0.a());
            if (jf1VarD.B() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            o14 o14VarB = qf1.b();
            o14VarB.b = Integer.valueOf(jf1VarD.z().size());
            o14VarB.c = Integer.valueOf(jf1VarD.A().A());
            o14VarB.d = (of1) tf1.b.b(jf1VarD.A().z());
            o14VarB.e = (pf1) tf1.a.b(ky2Var.e);
            qf1 qf1VarL = o14VarB.l();
            s15 s15Var = new s15(29, false);
            s15Var.c = null;
            s15Var.d = null;
            s15Var.b = qf1VarL;
            s15Var.c = new gj2(my.a(jf1VarD.z().k()));
            s15Var.d = ky2Var.f;
            return s15Var.k();
        } catch (cn1 | IllegalArgumentException unused) {
            ki4.s("Parsing HmacKey failed");
            return null;
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        switch (this.a) {
            case 17:
                f30 f30Var = new f30();
                if (s82.g(2)) {
                    return f30Var;
                }
                ki4.s("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
                return null;
            default:
                kf1 kf1Var = (kf1) jwVar;
                uw2 uw2Var = new uw2();
                new ig("HMAC" + kf1Var.o.d, new SecretKeySpec(((my) kf1Var.p.a).b(), "HMAC"));
                qf1 qf1Var = kf1Var.o;
                qf1Var.getClass();
                kf1Var.q.b();
                if (qf1Var.c.equals(pf1.d)) {
                    Arrays.copyOf(uw2.a, 1);
                }
                return uw2Var;
        }
    }

    @Override // defpackage.du3
    public gx3 then(Object obj) {
        switch (this.a) {
            case 7:
                break;
            default:
                break;
        }
        return wx4.A(null);
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        switch (this.a) {
            case 6:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(q7Var);
            case 10:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(q7Var);
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(q7Var);
        }
    }
}
