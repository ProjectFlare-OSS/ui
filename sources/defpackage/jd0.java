package defpackage;

import android.util.Log;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.send.DataTransportCrashlyticsReportSender;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.util.ArrayDeque;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jd0 implements tg2, x14, t80, o0, wp2, up2, yr1, tr1, ww2 {
    public final /* synthetic */ int a;

    public /* synthetic */ jd0(jx0 jx0Var) {
        this.a = 25;
    }

    public static /* synthetic */ void e(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        switch (this.a) {
            case 10:
                bs1 bs1Var = (bs1) ly2Var.c;
                if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    ki4.f(bs1Var.B(), "Wrong type URL in call to EcdsaProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    ss0 ss0VarZ = ss0.z(bs1Var.C(), jy0.a());
                    o14 o14VarB = us0.b();
                    o14VarB.d = at0.e(ss0VarZ.x().C());
                    o14VarB.b = at0.g(ss0VarZ.x().B());
                    o14VarB.c = at0.d(ss0VarZ.x().z());
                    o14VarB.e = at0.h(bs1Var.A());
                    return o14VarB.k();
                } catch (cn1 e) {
                    throw new GeneralSecurityException("Parsing EcdsaParameters failed: ", e);
                }
            default:
                bs1 bs1Var2 = (bs1) ly2Var.c;
                if (!bs1Var2.B().equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    ki4.f(bs1Var2.B(), "Wrong type URL in call to Ed25519ProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    if (nt0.y(bs1Var2.C(), jy0.a()).x() == 0) {
                        return new pt0((ot0) ut0.g.b(bs1Var2.A()));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing Ed25519Parameters failed: ", e2);
                }
        }
    }

    @Override // defpackage.x14
    public Object apply(Object obj) {
        switch (this.a) {
            case 2:
                return DataTransportCrashlyticsReportSender.lambda$static$0((CrashlyticsReport) obj);
            default:
                lh3 lh3Var = (lh3) obj;
                String strN = mh3.b.n(lh3Var);
                strN.getClass();
                lh3Var.getClass();
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = strN.getBytes(e20.a);
                bytes.getClass();
                return bytes;
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) throws GeneralSecurityException {
        int i = this.a;
        jr1 jr1Var = jr1.ASYMMETRIC_PUBLIC;
        jr1 jr1Var2 = jr1.ASYMMETRIC_PRIVATE;
        switch (i) {
            case 11:
                ct0 ct0Var = (ct0) jwVar;
                return ky2.a("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", at0.c(ct0Var).f(), jr1Var, at0.f(ct0Var.o.d), ct0Var.r);
            case 13:
                ys0 ys0Var = (ys0) jwVar;
                int iA = at0.a(ys0Var.o.o.b);
                xs0 xs0VarB = zs0.B();
                ct0 ct0Var2 = ys0Var.o;
                dt0 dt0VarC = at0.c(ct0Var2);
                xs0VarB.g();
                zs0.w((zs0) xs0VarB.b, dt0VarC);
                byte[] bArrN = wx4.N((BigInteger) ys0Var.p.b, iA);
                hy hyVarD = ky.d(bArrN, 0, bArrN.length);
                xs0VarB.g();
                zs0.x((zs0) xs0VarB.b, hyVarD);
                return ky2.a("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", ((zs0) xs0VarB.c()).f(), jr1Var2, at0.f(ct0Var2.o.d), ys0Var.p());
            case 21:
                wt0 wt0Var = (wt0) jwVar;
                return ky2.a("type.googleapis.com/google.crypto.tink.Ed25519PublicKey", ut0.a(wt0Var).f(), jr1Var, (ol2) ut0.g.c(wt0Var.o.a), wt0Var.r);
            default:
                rt0 rt0Var = (rt0) jwVar;
                qt0 qt0VarB = st0.B();
                xt0 xt0VarA = ut0.a(rt0Var.o);
                qt0VarB.g();
                st0.x((st0) qt0VarB.b, xt0VarA);
                byte[] bArrB = ((my) rt0Var.p.a).b();
                hy hyVarD2 = ky.d(bArrB, 0, bArrB.length);
                qt0VarB.g();
                st0.w((st0) qt0VarB.b, hyVarD2);
                return ky2.a("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey", ((st0) qt0VarB.c()).f(), jr1Var2, (ol2) ut0.g.c(rt0Var.o.o.a), rt0Var.p());
        }
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        switch (this.a) {
            case 4:
                q7Var.n();
                break;
            default:
                q7Var.n();
                break;
        }
    }

    @Override // defpackage.wp2
    public ly2 d(sp2 sp2Var) {
        switch (this.a) {
            case 9:
                us0 us0Var = (us0) sp2Var;
                as1 as1VarD = bs1.D();
                as1VarD.i("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey");
                rs0 rs0VarY = ss0.y();
                ws0 ws0VarB = at0.b(us0Var);
                rs0VarY.g();
                ss0.w((ss0) rs0VarY.b, ws0VarB);
                as1VarD.j(((ss0) rs0VarY.c()).f());
                as1VarD.h(at0.f(us0Var.d));
                return ly2.e((bs1) as1VarD.c());
            default:
                as1 as1VarD2 = bs1.D();
                as1VarD2.i("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey");
                as1VarD2.j(nt0.w().f());
                as1VarD2.h((ol2) ut0.g.c(((pt0) sp2Var).a));
                return ly2.e((bs1) as1VarD2.c());
        }
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        int i = 23;
        boolean z = false;
        ky2 ky2Var = (ky2) rg3Var;
        switch (this.a) {
            case 12:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.EcdsaPublicKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to EcdsaProtoSerialization.parsePublicKey: ");
                    return null;
                }
                try {
                    dt0 dt0VarF = dt0.F(ky2Var.c, jy0.a());
                    if (dt0VarF.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    o14 o14VarB = us0.b();
                    o14VarB.d = at0.e(dt0VarF.A().C());
                    o14VarB.b = at0.g(dt0VarF.A().B());
                    o14VarB.c = at0.d(dt0VarF.A().z());
                    o14VarB.e = at0.h(ky2Var.e);
                    us0 us0VarK = o14VarB.k();
                    s15 s15Var = new s15(i, z);
                    s15Var.c = null;
                    s15Var.d = null;
                    s15Var.b = us0VarK;
                    s15Var.c = new ECPoint(wx4.B(dt0VarF.C().k()), wx4.B(dt0VarF.D().k()));
                    s15Var.d = ky2Var.f;
                    return s15Var.j();
                } catch (cn1 | IllegalArgumentException unused) {
                    ki4.s("Parsing EcdsaPublicKey failed");
                    return null;
                }
            case 14:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to EcdsaProtoSerialization.parsePrivateKey: ");
                    return null;
                }
                try {
                    zs0 zs0VarC = zs0.C(ky2Var.c, jy0.a());
                    if (zs0VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    dt0 dt0VarZ = zs0VarC.z();
                    if (dt0VarZ.B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    o14 o14VarB2 = us0.b();
                    o14VarB2.d = at0.e(dt0VarZ.A().C());
                    o14VarB2.b = at0.g(dt0VarZ.A().B());
                    o14VarB2.c = at0.d(dt0VarZ.A().z());
                    o14VarB2.e = at0.h(ky2Var.e);
                    us0 us0VarK2 = o14VarB2.k();
                    s15 s15Var2 = new s15(i, z);
                    s15Var2.c = null;
                    s15Var2.d = null;
                    s15Var2.b = us0VarK2;
                    s15Var2.c = new ECPoint(wx4.B(dt0VarZ.C().k()), wx4.B(dt0VarZ.D().k()));
                    s15Var2.d = ky2Var.f;
                    ct0 ct0VarJ = s15Var2.j();
                    xg0 xg0Var = new xg0(9, z);
                    xg0Var.c = null;
                    xg0Var.b = ct0VarJ;
                    xg0Var.c = new vm2(11, wx4.B(zs0VarC.y().k()));
                    return xg0Var.k();
                } catch (cn1 | IllegalArgumentException unused2) {
                    ki4.s("Parsing EcdsaPrivateKey failed");
                    return null;
                }
            case 22:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.Ed25519PublicKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to Ed25519ProtoSerialization.parsePublicKey: ");
                    return null;
                }
                try {
                    xt0 xt0VarB = xt0.B(ky2Var.c, jy0.a());
                    if (xt0VarB.z() == 0) {
                        return wt0.H((ot0) ut0.g.b(ky2Var.e), my.a(xt0VarB.y().k()), ky2Var.f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (cn1 unused3) {
                    ki4.s("Parsing Ed25519PublicKey failed");
                    return null;
                }
            default:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.Ed25519PrivateKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to Ed25519ProtoSerialization.parsePrivateKey: ");
                    return null;
                }
                try {
                    st0 st0VarC = st0.C(ky2Var.c, jy0.a());
                    if (st0VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    xt0 xt0VarZ = st0VarC.z();
                    if (xt0VarZ.z() == 0) {
                        return rt0.I(wt0.H((ot0) ut0.g.b(ky2Var.e), my.a(xt0VarZ.y().k()), ky2Var.f), new gj2(my.a(st0VarC.y().k())));
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (cn1 unused4) {
                    ki4.s("Parsing Ed25519PrivateKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        int i = this.a;
        ot0 ot0Var = ot0.d;
        switch (i) {
            case 15:
                ys0 ys0Var = (ys0) jwVar;
                Provider providerI = nl1.I();
                ex0 ex0Var = (ex0) ht0.i.c(ys0Var.o.o.c);
                dx0 dx0Var = ht0.j;
                ct0 ct0Var = ys0Var.o;
                dx0 dx0Var2 = ht0.k;
                us0 us0Var = ct0Var.o;
                ys0Var.G().b();
                if (us0Var.d.equals(v8.k)) {
                    byte[] bArr = et0.b;
                } else {
                    byte[] bArr2 = et0.a;
                }
                et0 et0Var = new et0();
                if (!s82.g(2)) {
                    ki4.s("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
                    throw null;
                }
                t74.d(ex0Var);
                StringBuilder sb = new StringBuilder();
                sb.append(ex0Var);
                sb.append("withECDSA");
                return et0Var;
            case 16:
                ct0 ct0Var2 = (ct0) jwVar;
                byte[] bArr3 = ht0.g;
                Provider providerI2 = nl1.I();
                dx0 dx0Var3 = ht0.k;
                us0 us0Var2 = ct0Var2.o;
                return new ht0((ECPublicKey) (providerI2 != null ? KeyFactory.getInstance("EC", providerI2) : (KeyFactory) vw0.g.a.i("EC")).generatePublic(new ECPublicKeySpec(ct0Var2.p, n95.t((tu0) dx0Var3.c(us0Var2.b)))), (ex0) ht0.i.c(us0Var2.c), (uu0) ht0.j.c(us0Var2.a), ct0Var2.q.b(), us0Var2.d.equals(v8.k) ? ht0.h : ht0.g, providerI2);
            case 17:
                rt0 rt0Var = (rt0) jwVar;
                if (!s82.f(1)) {
                    ki4.s("Can not use Ed25519 in FIPS-mode.");
                    return null;
                }
                try {
                    return et0.a(rt0Var);
                } catch (GeneralSecurityException unused) {
                    byte[] bArrB = ((my) rt0Var.p.a).b();
                    rt0Var.G().b();
                    ot0 ot0Var2 = rt0Var.o.o.a;
                    et0 et0Var2 = new et0();
                    if (!s82.f(1)) {
                        ki4.s("Can not use Ed25519 in FIPS-mode.");
                        throw null;
                    }
                    if (bArrB.length == 32) {
                        lt0.h(lt0.e(bArrB)).G();
                        return et0Var2;
                    }
                    xw.l("Given private key's length is not 32");
                    throw null;
                }
            default:
                wt0 wt0Var = (wt0) jwVar;
                if (s82.f(1)) {
                    try {
                        return zt0.b(wt0Var);
                    } catch (GeneralSecurityException unused2) {
                        return new yt0(wt0Var.p.b(), wt0Var.q.b(), wt0Var.o.a != ot0Var ? new byte[0] : new byte[]{0});
                    }
                }
                ki4.s("Can not use Ed25519 in FIPS-mode.");
                return null;
        }
    }

    @Override // defpackage.tg2
    public Object h() {
        switch (this.a) {
            case 0:
                return new TreeSet();
            default:
                return new ArrayDeque();
        }
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        switch (this.a) {
            case 3:
                Set setB = q7Var.b(kz2.a(no.class));
                wa1 wa1Var = wa1.c;
                if (wa1Var == null) {
                    synchronized (wa1.class) {
                        try {
                            wa1Var = wa1.c;
                            if (wa1Var == null) {
                                wa1Var = new wa1(0);
                                wa1.c = wa1Var;
                            }
                        } finally {
                        }
                        break;
                    }
                }
                return new wm0(setB, wa1Var);
            case 26:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 27:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case 28:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            default:
                lu1 lu1Var = ExecutorsRegistrar.a;
                return p44.a;
        }
    }

    public /* synthetic */ jd0(int i) {
        this.a = i;
    }
}
