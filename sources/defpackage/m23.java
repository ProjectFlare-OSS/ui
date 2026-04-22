package defpackage;

import android.view.View;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m23 implements o0, mq0, ai2, wp2, up2, yr1, tr1, ww2 {
    public final /* synthetic */ int a;

    public /* synthetic */ m23(int i) {
        this.a = i;
    }

    public static /* synthetic */ void h() {
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void i(int i, String str) {
        throw new IllegalStateException((str + i).toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void l(Object obj, Object obj2, String str) {
        throw new x70(str + obj + obj2);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void n(String str, float f, Object obj, float f2, Object obj2) {
        throw new IllegalArgumentException(str + f + obj + f2 + obj2);
    }

    public static /* synthetic */ void o(String str, Object obj, Throwable th) {
        throw new RuntimeException(str + obj, th);
    }

    public static /* synthetic */ void p(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void r(Object obj, Object obj2, String str) {
        throw new IllegalArgumentException(str + obj + obj2);
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        switch (this.a) {
            case 13:
                bs1 bs1Var = (bs1) ly2Var.c;
                if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    ki4.f(bs1Var.B(), "Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    q93 q93VarD = q93.D(bs1Var.C(), jy0.a());
                    r93 r93VarB = u93.b();
                    r93VarB.c = (s93) aa3.h.b(q93VarD.A().y());
                    r93VarB.b = wx4.B(q93VarD.B().k());
                    r93VarB.a = Integer.valueOf(q93VarD.z());
                    r93VarB.d = (t93) aa3.g.b(bs1Var.A());
                    return r93VarB.a();
                } catch (cn1 e) {
                    throw new GeneralSecurityException("Parsing RsaSsaPkcs1Parameters failed: ", e);
                }
            default:
                bs1 bs1Var2 = (bs1) ly2Var.c;
                if (!bs1Var2.B().equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    ki4.f(bs1Var2.B(), "Wrong type URL in call to RsaSsaPssProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    ja3 ja3VarD = ja3.D(bs1Var2.C(), jy0.a());
                    ka3 ka3VarB = na3.b();
                    dx0 dx0Var = ta3.h;
                    ka3VarB.c = (la3) dx0Var.b(ja3VarD.A().C());
                    ka3VarB.d = (la3) dx0Var.b(ja3VarD.A().A());
                    ka3VarB.b = wx4.B(ja3VarD.B().k());
                    ka3VarB.a = Integer.valueOf(ja3VarD.z());
                    ka3VarB.b(ja3VarD.A().B());
                    ka3VarB.f = (ma3) ta3.g.b(bs1Var2.A());
                    return ka3VarB.a();
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing RsaSsaPssParameters failed: ", e2);
                }
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        int i = this.a;
        jr1 jr1Var = jr1.ASYMMETRIC_PUBLIC;
        jr1 jr1Var2 = jr1.ASYMMETRIC_PRIVATE;
        switch (i) {
            case 14:
                ca3 ca3Var = (ca3) jwVar;
                return ky2.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey", aa3.c(ca3Var).f(), jr1Var, (ol2) aa3.g.c(ca3Var.o.c), ca3Var.r);
            case 16:
                y93 y93Var = (y93) jwVar;
                x93 x93VarM = z93.M();
                x93VarM.g();
                z93.w((z93) x93VarM.b);
                da3 da3VarC = aa3.c(y93Var.o);
                x93VarM.g();
                z93.B((z93) x93VarM.b, da3VarC);
                hy hyVarB = aa3.b((BigInteger) y93Var.p.b);
                x93VarM.g();
                z93.C((z93) x93VarM.b, hyVarB);
                hy hyVarB2 = aa3.b((BigInteger) y93Var.q.b);
                x93VarM.g();
                z93.D((z93) x93VarM.b, hyVarB2);
                hy hyVarB3 = aa3.b((BigInteger) y93Var.r.b);
                x93VarM.g();
                z93.x((z93) x93VarM.b, hyVarB3);
                hy hyVarB4 = aa3.b((BigInteger) y93Var.s.b);
                x93VarM.g();
                z93.y((z93) x93VarM.b, hyVarB4);
                hy hyVarB5 = aa3.b((BigInteger) y93Var.t.b);
                x93VarM.g();
                z93.z((z93) x93VarM.b, hyVarB5);
                hy hyVarB6 = aa3.b((BigInteger) y93Var.u.b);
                x93VarM.g();
                z93.A((z93) x93VarM.b, hyVarB6);
                return ky2.a("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey", ((z93) x93VarM.c()).f(), jr1Var2, (ol2) aa3.g.c(y93Var.o.o.c), y93Var.p());
            case 22:
                va3 va3Var = (va3) jwVar;
                return ky2.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey", ta3.d(va3Var).f(), jr1Var, (ol2) ta3.g.c(va3Var.o.c), va3Var.r);
            default:
                ra3 ra3Var = (ra3) jwVar;
                qa3 qa3VarM = sa3.M();
                qa3VarM.g();
                sa3.w((sa3) qa3VarM.b);
                wa3 wa3VarD = ta3.d(ra3Var.o);
                qa3VarM.g();
                sa3.B((sa3) qa3VarM.b, wa3VarD);
                hy hyVarB7 = ta3.b((BigInteger) ra3Var.p.b);
                qa3VarM.g();
                sa3.C((sa3) qa3VarM.b, hyVarB7);
                hy hyVarB8 = ta3.b((BigInteger) ra3Var.q.b);
                qa3VarM.g();
                sa3.D((sa3) qa3VarM.b, hyVarB8);
                hy hyVarB9 = ta3.b((BigInteger) ra3Var.r.b);
                qa3VarM.g();
                sa3.x((sa3) qa3VarM.b, hyVarB9);
                hy hyVarB10 = ta3.b((BigInteger) ra3Var.s.b);
                qa3VarM.g();
                sa3.y((sa3) qa3VarM.b, hyVarB10);
                hy hyVarB11 = ta3.b((BigInteger) ra3Var.t.b);
                qa3VarM.g();
                sa3.z((sa3) qa3VarM.b, hyVarB11);
                hy hyVarB12 = ta3.b((BigInteger) ra3Var.u.b);
                qa3VarM.g();
                sa3.A((sa3) qa3VarM.b, hyVarB12);
                return ky2.a("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey", ((sa3) qa3VarM.c()).f(), jr1Var2, (ol2) ta3.g.c(ra3Var.o.o.c), ra3Var.p());
        }
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        switch (this.a) {
            case 1:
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
            case 12:
                u93 u93Var = (u93) sp2Var;
                as1 as1VarD = bs1.D();
                as1VarD.i("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey");
                p93 p93VarC = q93.C();
                v93 v93VarZ = w93.z();
                zd1 zd1Var = (zd1) aa3.h.c(u93Var.d);
                v93VarZ.g();
                w93.w((w93) v93VarZ.b, zd1Var);
                w93 w93Var = (w93) v93VarZ.c();
                p93VarC.g();
                q93.w((q93) p93VarC.b, w93Var);
                int i = u93Var.a;
                p93VarC.g();
                q93.x((q93) p93VarC.b, i);
                hy hyVarB = aa3.b(u93Var.b);
                p93VarC.g();
                q93.y((q93) p93VarC.b, hyVarB);
                as1VarD.j(((q93) p93VarC.c()).f());
                as1VarD.h((ol2) aa3.g.c(u93Var.c));
                return ly2.e((bs1) as1VarD.c());
            default:
                na3 na3Var = (na3) sp2Var;
                as1 as1VarD2 = bs1.D();
                as1VarD2.i("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey");
                ia3 ia3VarC = ja3.C();
                pa3 pa3VarC = ta3.c(na3Var);
                ia3VarC.g();
                ja3.w((ja3) ia3VarC.b, pa3VarC);
                int i2 = na3Var.a;
                ia3VarC.g();
                ja3.x((ja3) ia3VarC.b, i2);
                hy hyVarB2 = ta3.b(na3Var.b);
                ia3VarC.g();
                ja3.y((ja3) ia3VarC.b, hyVarB2);
                as1VarD2.j(((ja3) ia3VarC.c()).f());
                as1VarD2.h((ol2) ta3.g.c(na3Var.c));
                return ly2.e((bs1) as1VarD2.c());
        }
    }

    @Override // defpackage.mq0
    public double e(double d) {
        return d;
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        int i = 12;
        int i2 = 13;
        boolean z = false;
        ky2 ky2Var = (ky2) rg3Var;
        switch (this.a) {
            case 15:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PublicKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePublicKey: ");
                    return null;
                }
                try {
                    da3 da3VarF = da3.F(ky2Var.c, jy0.a());
                    if (da3VarF.D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigIntegerB = wx4.B(da3VarF.B().k());
                    int iBitLength = bigIntegerB.bitLength();
                    r93 r93VarB = u93.b();
                    r93VarB.c = (s93) aa3.h.b(da3VarF.C().y());
                    r93VarB.b = wx4.B(da3VarF.A().k());
                    r93VarB.a = Integer.valueOf(iBitLength);
                    r93VarB.d = (t93) aa3.g.b(ky2Var.e);
                    u93 u93VarA = r93VarB.a();
                    jo2 jo2Var = new jo2(i, z);
                    jo2Var.c = u93VarA;
                    jo2Var.b = bigIntegerB;
                    jo2Var.d = ky2Var.f;
                    return jo2Var.k();
                } catch (cn1 | IllegalArgumentException unused) {
                    ki4.s("Parsing RsaSsaPkcs1PublicKey failed");
                    return null;
                }
            case 17:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.RsaSsaPkcs1PrivateKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to RsaSsaPkcs1ProtoSerialization.parsePrivateKey: ");
                    return null;
                }
                try {
                    z93 z93VarN = z93.N(ky2Var.c, jy0.a());
                    if (z93VarN.L() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    da3 da3VarJ = z93VarN.J();
                    if (da3VarJ.D() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigIntegerB2 = wx4.B(da3VarJ.B().k());
                    int iBitLength2 = bigIntegerB2.bitLength();
                    BigInteger bigIntegerB3 = wx4.B(da3VarJ.A().k());
                    r93 r93VarB2 = u93.b();
                    r93VarB2.c = (s93) aa3.h.b(da3VarJ.C().y());
                    r93VarB2.b = bigIntegerB3;
                    r93VarB2.a = Integer.valueOf(iBitLength2);
                    r93VarB2.d = (t93) aa3.g.b(ky2Var.e);
                    u93 u93VarA2 = r93VarB2.a();
                    jo2 jo2Var2 = new jo2(i, z);
                    jo2Var2.c = u93VarA2;
                    jo2Var2.b = bigIntegerB2;
                    jo2Var2.d = ky2Var.f;
                    ca3 ca3VarK = jo2Var2.k();
                    w80 w80Var = new w80(1);
                    w80Var.c = null;
                    w80Var.d = null;
                    w80Var.e = null;
                    w80Var.f = null;
                    w80Var.g = null;
                    w80Var.h = null;
                    w80Var.b = ca3VarK;
                    vm2 vm2VarA = aa3.a(z93VarN.I());
                    vm2 vm2VarA2 = aa3.a(z93VarN.K());
                    w80Var.d = vm2VarA;
                    w80Var.e = vm2VarA2;
                    w80Var.c = aa3.a(z93VarN.F());
                    vm2 vm2VarA3 = aa3.a(z93VarN.G());
                    vm2 vm2VarA4 = aa3.a(z93VarN.H());
                    w80Var.f = vm2VarA3;
                    w80Var.g = vm2VarA4;
                    w80Var.h = aa3.a(z93VarN.E());
                    return w80Var.g();
                } catch (cn1 | IllegalArgumentException unused2) {
                    ki4.s("Parsing RsaSsaPkcs1PrivateKey failed");
                    return null;
                }
            case 23:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPublicKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to RsaSsaPssProtoSerialization.parsePublicKey: ");
                    return null;
                }
                try {
                    wa3 wa3VarG = wa3.G(ky2Var.c, jy0.a());
                    if (wa3VarG.E() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigIntegerB4 = wx4.B(wa3VarG.C().k());
                    int iBitLength3 = bigIntegerB4.bitLength();
                    ka3 ka3VarB = na3.b();
                    dx0 dx0Var = ta3.h;
                    ka3VarB.c = (la3) dx0Var.b(wa3VarG.D().C());
                    ka3VarB.d = (la3) dx0Var.b(wa3VarG.D().A());
                    ka3VarB.b = wx4.B(wa3VarG.B().k());
                    ka3VarB.a = Integer.valueOf(iBitLength3);
                    ka3VarB.b(wa3VarG.D().B());
                    ka3VarB.f = (ma3) ta3.g.b(ky2Var.e);
                    na3 na3VarA = ka3VarB.a();
                    jo2 jo2Var3 = new jo2(i2, z);
                    jo2Var3.c = na3VarA;
                    jo2Var3.b = bigIntegerB4;
                    jo2Var3.d = ky2Var.f;
                    return jo2Var3.l();
                } catch (cn1 | IllegalArgumentException unused3) {
                    ki4.s("Parsing RsaSsaPssPublicKey failed");
                    return null;
                }
            default:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.RsaSsaPssPrivateKey")) {
                    ki4.f(ky2Var.a, "Wrong type URL in call to RsaSsaPssProtoSerialization.parsePrivateKey: ");
                    return null;
                }
                try {
                    sa3 sa3VarN = sa3.N(ky2Var.c, jy0.a());
                    if (sa3VarN.L() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    wa3 wa3VarJ = sa3VarN.J();
                    if (wa3VarJ.E() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    BigInteger bigIntegerB5 = wx4.B(wa3VarJ.C().k());
                    int iBitLength4 = bigIntegerB5.bitLength();
                    BigInteger bigIntegerB6 = wx4.B(wa3VarJ.B().k());
                    ka3 ka3VarB2 = na3.b();
                    dx0 dx0Var2 = ta3.h;
                    ka3VarB2.c = (la3) dx0Var2.b(wa3VarJ.D().C());
                    ka3VarB2.d = (la3) dx0Var2.b(wa3VarJ.D().A());
                    ka3VarB2.b = bigIntegerB6;
                    ka3VarB2.a = Integer.valueOf(iBitLength4);
                    ka3VarB2.b(wa3VarJ.D().B());
                    ka3VarB2.f = (ma3) ta3.g.b(ky2Var.e);
                    na3 na3VarA2 = ka3VarB2.a();
                    jo2 jo2Var4 = new jo2(i2, z);
                    jo2Var4.c = na3VarA2;
                    jo2Var4.b = bigIntegerB5;
                    jo2Var4.d = ky2Var.f;
                    va3 va3VarL = jo2Var4.l();
                    e14 e14Var = new e14();
                    e14Var.b = null;
                    e14Var.c = null;
                    e14Var.d = null;
                    e14Var.e = null;
                    e14Var.f = null;
                    e14Var.g = null;
                    e14Var.a = va3VarL;
                    vm2 vm2VarA5 = ta3.a(sa3VarN.I());
                    vm2 vm2VarA6 = ta3.a(sa3VarN.K());
                    e14Var.c = vm2VarA5;
                    e14Var.d = vm2VarA6;
                    e14Var.b = ta3.a(sa3VarN.F());
                    vm2 vm2VarA7 = ta3.a(sa3VarN.G());
                    vm2 vm2VarA8 = ta3.a(sa3VarN.H());
                    e14Var.e = vm2VarA7;
                    e14Var.f = vm2VarA8;
                    e14Var.g = ta3.a(sa3VarN.E());
                    return e14Var.a();
                } catch (cn1 | IllegalArgumentException unused4) {
                    ki4.s("Parsing RsaSsaPssPrivateKey failed");
                    return null;
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0154  */
    @Override // defpackage.ww2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object g(defpackage.jw r14) throws java.security.GeneralSecurityException {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m23.g(jw):java.lang.Object");
    }

    @Override // defpackage.ai2
    public ue4 j(View view, ue4 ue4Var) {
        view.getClass();
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
        return ue4Var;
    }
}
