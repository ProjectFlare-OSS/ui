package defpackage;

import com.google.firebase.abt.component.AbtRegistrar;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Provider;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y2 implements t80, ww2, wp2, up2, yr1, tr1 {
    public final /* synthetic */ int a;

    public /* synthetic */ y2(int i) {
        this.a = i;
    }

    public static /* synthetic */ void c() {
        throw new ConcurrentModificationException();
    }

    public static /* synthetic */ void e(w61 w61Var, String str) {
        throw new IllegalStateException(str + ((Object) w61Var.toString()) + ((Object) " is already attached to a FragmentManager."));
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        switch (this.a) {
            case 5:
                bs1 bs1Var = (bs1) ly2Var.c;
                if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    ki4.f(bs1Var.B(), "Wrong type URL in call to AesCmacProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    d8 d8VarB = d8.B(bs1Var.C(), jy0.a());
                    s15 s15VarB = h8.b();
                    s15VarB.B(d8VarB.y());
                    s15VarB.E(d8VarB.z().y());
                    s15VarB.d = m8.b(bs1Var.A());
                    return s15VarB.e();
                } catch (cn1 e) {
                    throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e);
                }
            case 10:
                bs1 bs1Var2 = (bs1) ly2Var.c;
                if (!bs1Var2.B().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    ki4.f(bs1Var2.B(), "Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    r8 r8VarB = r8.B(bs1Var2.C(), jy0.a());
                    if (r8VarB.z().B() != 0) {
                        ki4.s("Only version 0 keys are accepted");
                        return null;
                    }
                    q7 q7VarB = w8.b();
                    q7VarB.q(r8VarB.y().z());
                    q7VarB.r(r8VarB.z().z());
                    q7VarB.s(r8VarB.y().A().y());
                    q7VarB.u(r8VarB.z().A().A());
                    q7VarB.e = x8.b(r8VarB.z().A().z());
                    q7VarB.f = x8.d(bs1Var2.A());
                    return q7VarB.k();
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e2);
                }
            case 15:
                bs1 bs1Var3 = (bs1) ly2Var.c;
                if (!bs1Var3.B().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    ki4.f(bs1Var3.B(), "Wrong type URL in call to AesEaxProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    l9 l9VarB = l9.B(bs1Var3.C(), jy0.a());
                    o14 o14VarB = o9.b();
                    o14VarB.P(l9VarB.y());
                    o14VarB.O(l9VarB.z().y());
                    o14VarB.Q();
                    o14VarB.e = r9.c(bs1Var3.A());
                    return o14VarB.i();
                } catch (cn1 e3) {
                    throw new GeneralSecurityException("Parsing AesEaxParameters failed: ", e3);
                }
            case 20:
                bs1 bs1Var4 = (bs1) ly2Var.c;
                if (!bs1Var4.B().equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    ki4.f(bs1Var4.B(), "Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    x9 x9VarA = x9.A(bs1Var4.C(), jy0.a());
                    if (x9VarA.y() != 0) {
                        ki4.s("Only version 0 parameters are accepted");
                        return null;
                    }
                    o14 o14VarB2 = z9.b();
                    o14VarB2.P(x9VarA.x());
                    o14VarB2.N();
                    o14VarB2.Q();
                    o14VarB2.e = aa.b(bs1Var4.A());
                    return o14VarB2.j();
                } catch (cn1 e4) {
                    throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e4);
                }
            default:
                bs1 bs1Var5 = (bs1) ly2Var.c;
                if (!bs1Var5.B().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    ki4.f(bs1Var5.B(), "Wrong type URL in call to AesGcmSivProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    ha haVarA = ha.A(bs1Var5.C(), jy0.a());
                    if (haVarA.y() != 0) {
                        ki4.s("Only version 0 parameters are accepted");
                        return null;
                    }
                    ly2 ly2VarB = ja.b();
                    ly2VarB.x(haVarA.x());
                    ly2VarB.c = ka.b(bs1Var5.A());
                    return ly2VarB.c();
                } catch (cn1 e5) {
                    throw new GeneralSecurityException("Parsing AesGcmSivParameters failed: ", e5);
                }
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        int i = this.a;
        jr1 jr1Var = jr1.SYMMETRIC;
        switch (i) {
            case 6:
                b8 b8Var = (b8) jwVar;
                z7 z7VarB = a8.B();
                h8 h8Var = b8Var.o;
                i8 i8VarZ = j8.z();
                int i2 = h8Var.b;
                i8VarZ.g();
                j8.w((j8) i8VarZ.b, i2);
                j8 j8Var = (j8) i8VarZ.c();
                z7VarB.g();
                a8.x((a8) z7VarB.b, j8Var);
                byte[] bArrB = ((my) b8Var.p.a).b();
                hy hyVarD = ky.d(bArrB, 0, bArrB.length);
                z7VarB.g();
                a8.w((a8) z7VarB.b, hyVarD);
                return ky2.a("type.googleapis.com/google.crypto.tink.AesCmacKey", ((a8) z7VarB.c()).f(), jr1Var, m8.a(b8Var.o.c), b8Var.r);
            case 11:
                p8 p8Var = (p8) jwVar;
                n8 n8VarB = o8.B();
                a9 a9VarC = b9.C();
                e9 e9VarZ = f9.z();
                int i3 = p8Var.o.c;
                e9VarZ.g();
                f9.w((f9) e9VarZ.b, i3);
                f9 f9Var = (f9) e9VarZ.c();
                a9VarC.g();
                b9.w((b9) a9VarC.b, f9Var);
                byte[] bArrB2 = ((my) p8Var.p.a).b();
                hy hyVarD2 = ky.d(bArrB2, 0, bArrB2.length);
                a9VarC.g();
                b9.x((b9) a9VarC.b, hyVarD2);
                b9 b9Var = (b9) a9VarC.c();
                n8VarB.g();
                o8.w((o8) n8VarB.b, b9Var);
                if1 if1VarC = jf1.C();
                w8 w8Var = p8Var.o;
                sf1 sf1VarA = x8.a(w8Var);
                if1VarC.g();
                jf1.w((jf1) if1VarC.b, sf1VarA);
                byte[] bArrB3 = ((my) p8Var.q.a).b();
                hy hyVarD3 = ky.d(bArrB3, 0, bArrB3.length);
                if1VarC.g();
                jf1.x((jf1) if1VarC.b, hyVarD3);
                jf1 jf1Var = (jf1) if1VarC.c();
                n8VarB.g();
                o8.x((o8) n8VarB.b, jf1Var);
                return ky2.a("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((o8) n8VarB.c()).f(), jr1Var, x8.c(w8Var.e), p8Var.s);
            case 16:
                j9 j9Var = (j9) jwVar;
                h9 h9VarB = i9.B();
                q9 q9VarA = r9.a(j9Var.o);
                h9VarB.g();
                i9.w((i9) h9VarB.b, q9VarA);
                byte[] bArrB4 = ((my) j9Var.p.a).b();
                hy hyVarD4 = ky.d(bArrB4, 0, bArrB4.length);
                h9VarB.g();
                i9.x((i9) h9VarB.b, hyVarD4);
                return ky2.a("type.googleapis.com/google.crypto.tink.AesEaxKey", ((i9) h9VarB.c()).f(), jr1Var, r9.b(j9Var.o.d), j9Var.r);
            case 21:
                v9 v9Var = (v9) jwVar;
                aa.c(v9Var.o);
                t9 t9VarZ = u9.z();
                byte[] bArrB5 = ((my) v9Var.p.a).b();
                hy hyVarD5 = ky.d(bArrB5, 0, bArrB5.length);
                t9VarZ.g();
                u9.w((u9) t9VarZ.b, hyVarD5);
                return ky2.a("type.googleapis.com/google.crypto.tink.AesGcmKey", ((u9) t9VarZ.c()).f(), jr1Var, aa.a(v9Var.o.d), v9Var.r);
            default:
                fa faVar = (fa) jwVar;
                da daVarZ = ea.z();
                byte[] bArrB6 = ((my) faVar.p.a).b();
                hy hyVarD6 = ky.d(bArrB6, 0, bArrB6.length);
                daVarZ.g();
                ea.w((ea) daVarZ.b, hyVarD6);
                return ky2.a("type.googleapis.com/google.crypto.tink.AesGcmSivKey", ((ea) daVarZ.c()).f(), jr1Var, ka.a(faVar.o.b), faVar.r);
        }
    }

    @Override // defpackage.wp2
    public ly2 d(sp2 sp2Var) {
        switch (this.a) {
            case 4:
                h8 h8Var = (h8) sp2Var;
                as1 as1VarD = bs1.D();
                as1VarD.i("type.googleapis.com/google.crypto.tink.AesCmacKey");
                c8 c8VarA = d8.A();
                i8 i8VarZ = j8.z();
                int i = h8Var.b;
                i8VarZ.g();
                j8.w((j8) i8VarZ.b, i);
                j8 j8Var = (j8) i8VarZ.c();
                c8VarA.g();
                d8.x((d8) c8VarA.b, j8Var);
                int i2 = h8Var.a;
                c8VarA.g();
                d8.w((d8) c8VarA.b, i2);
                as1VarD.j(((d8) c8VarA.c()).f());
                as1VarD.h(m8.a(h8Var.c));
                return ly2.e((bs1) as1VarD.c());
            case 9:
                w8 w8Var = (w8) sp2Var;
                as1 as1VarD2 = bs1.D();
                as1VarD2.i("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
                q8 q8VarA = r8.A();
                c9 c9VarB = d9.B();
                e9 e9VarZ = f9.z();
                int i3 = w8Var.c;
                e9VarZ.g();
                f9.w((f9) e9VarZ.b, i3);
                f9 f9Var = (f9) e9VarZ.c();
                c9VarB.g();
                d9.w((d9) c9VarB.b, f9Var);
                int i4 = w8Var.a;
                c9VarB.g();
                d9.x((d9) c9VarB.b, i4);
                d9 d9Var = (d9) c9VarB.c();
                q8VarA.g();
                r8.w((r8) q8VarA.b, d9Var);
                lf1 lf1VarC = mf1.C();
                sf1 sf1VarA = x8.a(w8Var);
                lf1VarC.g();
                mf1.w((mf1) lf1VarC.b, sf1VarA);
                int i5 = w8Var.b;
                lf1VarC.g();
                mf1.x((mf1) lf1VarC.b, i5);
                mf1 mf1Var = (mf1) lf1VarC.c();
                q8VarA.g();
                r8.x((r8) q8VarA.b, mf1Var);
                as1VarD2.j(((r8) q8VarA.c()).f());
                as1VarD2.h(x8.c(w8Var.e));
                return ly2.e((bs1) as1VarD2.c());
            case 14:
                o9 o9Var = (o9) sp2Var;
                as1 as1VarD3 = bs1.D();
                as1VarD3.i("type.googleapis.com/google.crypto.tink.AesEaxKey");
                k9 k9VarA = l9.A();
                q9 q9VarA = r9.a(o9Var);
                k9VarA.g();
                l9.w((l9) k9VarA.b, q9VarA);
                int i6 = o9Var.a;
                k9VarA.g();
                l9.x((l9) k9VarA.b, i6);
                as1VarD3.j(((l9) k9VarA.c()).f());
                as1VarD3.h(r9.b(o9Var.d));
                return ly2.e((bs1) as1VarD3.c());
            case 19:
                z9 z9Var = (z9) sp2Var;
                aa.c(z9Var);
                as1 as1VarD4 = bs1.D();
                as1VarD4.i("type.googleapis.com/google.crypto.tink.AesGcmKey");
                w9 w9VarZ = x9.z();
                int i7 = z9Var.a;
                w9VarZ.g();
                x9.w((x9) w9VarZ.b, i7);
                as1VarD4.j(((x9) w9VarZ.c()).f());
                as1VarD4.h(aa.a(z9Var.d));
                return ly2.e((bs1) as1VarD4.c());
            default:
                ja jaVar = (ja) sp2Var;
                as1 as1VarD5 = bs1.D();
                as1VarD5.i("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
                ga gaVarZ = ha.z();
                int i8 = jaVar.a;
                gaVarZ.g();
                ha.w((ha) gaVarZ.b, i8);
                as1VarD5.j(((ha) gaVarZ.c()).f());
                as1VarD5.h(ka.a(jaVar.b));
                return ly2.e((bs1) as1VarD5.c());
        }
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        boolean z = false;
        ky2 ky2Var = (ky2) rg3Var;
        switch (this.a) {
            case 7:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    xw.l("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
                    return null;
                }
                try {
                    a8 a8VarC = a8.C(ky2Var.c, jy0.a());
                    if (a8VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    s15 s15VarB = h8.b();
                    s15VarB.B(a8VarC.y().size());
                    s15VarB.E(a8VarC.z().y());
                    s15VarB.d = m8.b(ky2Var.e);
                    h8 h8VarE = s15VarB.e();
                    s15 s15Var = new s15(5, z);
                    s15Var.c = null;
                    s15Var.d = null;
                    s15Var.b = h8VarE;
                    s15Var.c = new gj2(my.a(a8VarC.y().k()));
                    s15Var.d = ky2Var.f;
                    return s15Var.d();
                } catch (cn1 | IllegalArgumentException unused) {
                    ki4.s("Parsing AesCmacKey failed");
                    return null;
                }
            case 12:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    xw.l("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    o8 o8VarC = o8.C(ky2Var.c, jy0.a());
                    if (o8VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (o8VarC.y().B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
                    }
                    if (o8VarC.z().B() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
                    }
                    q7 q7VarB = w8.b();
                    q7VarB.q(o8VarC.y().z().size());
                    q7VarB.r(o8VarC.z().z().size());
                    q7VarB.s(o8VarC.y().A().y());
                    q7VarB.u(o8VarC.z().A().A());
                    q7VarB.e = x8.b(o8VarC.z().A().z());
                    q7VarB.f = x8.d(ky2Var.e);
                    w8 w8VarK = q7VarB.k();
                    o14 o14Var = new o14(2, z);
                    o14Var.c = null;
                    o14Var.d = null;
                    o14Var.e = null;
                    o14Var.b = w8VarK;
                    o14Var.c = new gj2(my.a(o8VarC.y().z().k()));
                    o14Var.d = new gj2(my.a(o8VarC.z().z().k()));
                    o14Var.e = ky2Var.f;
                    return o14Var.h();
                } catch (cn1 unused2) {
                    ki4.s("Parsing AesCtrHmacAeadKey failed");
                    return null;
                }
            case 17:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    xw.l("Wrong type URL in call to AesEaxProtoSerialization.parseKey");
                    return null;
                }
                try {
                    i9 i9VarC = i9.C(ky2Var.c, jy0.a());
                    if (i9VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    o14 o14VarB = o9.b();
                    o14VarB.P(i9VarC.y().size());
                    o14VarB.O(i9VarC.z().y());
                    o14VarB.Q();
                    o14VarB.e = r9.c(ky2Var.e);
                    o9 o9VarI = o14VarB.i();
                    s15 s15Var2 = new s15(7, z);
                    s15Var2.c = null;
                    s15Var2.d = null;
                    s15Var2.b = o9VarI;
                    s15Var2.c = new gj2(my.a(i9VarC.y().k()));
                    s15Var2.d = ky2Var.f;
                    return s15Var2.f();
                } catch (cn1 unused3) {
                    ki4.s("Parsing AesEaxcKey failed");
                    return null;
                }
            case 22:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
                    xw.l("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    u9 u9VarA = u9.A(ky2Var.c, jy0.a());
                    if (u9VarA.y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    o14 o14VarB2 = z9.b();
                    o14VarB2.P(u9VarA.x().size());
                    o14VarB2.N();
                    o14VarB2.Q();
                    o14VarB2.e = aa.b(ky2Var.e);
                    z9 z9VarJ = o14VarB2.j();
                    s15 s15Var3 = new s15(8, z);
                    s15Var3.c = null;
                    s15Var3.d = null;
                    s15Var3.b = z9VarJ;
                    s15Var3.c = new gj2(my.a(u9VarA.x().k()));
                    s15Var3.d = ky2Var.f;
                    return s15Var3.g();
                } catch (cn1 unused4) {
                    ki4.s("Parsing AesGcmKey failed");
                    return null;
                }
            default:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    xw.l("Wrong type URL in call to AesGcmSivProtoSerialization.parseKey");
                    return null;
                }
                try {
                    ea eaVarA = ea.A(ky2Var.c, jy0.a());
                    if (eaVarA.y() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    ly2 ly2VarB = ja.b();
                    ly2VarB.x(eaVarA.x().size());
                    ly2VarB.c = ka.b(ky2Var.e);
                    ja jaVarC = ly2VarB.c();
                    s15 s15Var4 = new s15(9, z);
                    s15Var4.c = null;
                    s15Var4.d = null;
                    s15Var4.b = jaVarC;
                    s15Var4.c = new gj2(my.a(eaVarA.x().k()));
                    s15Var4.d = ky2Var.f;
                    return s15Var4.h();
                } catch (cn1 unused5) {
                    ki4.s("Parsing AesGcmSivKey failed");
                    return null;
                }
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        byte[] bArrB;
        uw2 uw2Var = null;
        switch (this.a) {
            case 1:
                ky2 ky2Var = ((fv1) jwVar).o;
                fv1.H(ky2Var);
                Integer num = ky2Var.f;
                ol2 ol2Var = ky2Var.e;
                int iOrdinal = ol2Var.ordinal();
                if (iOrdinal == 1) {
                    bArrB = pl2.b(num.intValue()).b();
                } else if (iOrdinal == 2) {
                    bArrB = pl2.a(num.intValue()).b();
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        ms1.l(ol2Var, "unknown output prefix type ");
                        return null;
                    }
                    bArrB = pl2.a(num.intValue()).b();
                } else {
                    bArrB = pl2.a.b();
                }
                x7 x7Var = new x7();
                if (bArrB.length == 0 || bArrB.length == 5) {
                    return x7Var;
                }
                xw.l("identifier has an invalid length");
                return null;
            case 2:
                b8 b8Var = (b8) jwVar;
                if (b8Var.o.a != 32) {
                    ki4.s("AesCmacKey size wrong, must be 32 bytes");
                    return null;
                }
                if (!s82.f(1)) {
                    ki4.s("Cannot use AES-CMAC in FIPS-mode.");
                    return null;
                }
                Provider providerI = nl1.I();
                if (providerI != null) {
                    try {
                        return f30.a(b8Var, providerI);
                    } catch (GeneralSecurityException unused) {
                    }
                }
                return new f30();
            case 3:
                b8 b8Var2 = (b8) jwVar;
                h8 h8Var = b8Var2.o;
                int i = h8Var.a;
                if (i == 32) {
                    uw2Var = new uw2();
                    sg0.q(k8.G(l8.b(i), b8Var2.p));
                    b8Var2.q.b();
                    if (h8Var.c.equals(g8.e)) {
                        Arrays.copyOf(uw2.a, 1);
                    }
                } else {
                    ki4.s("AesCmacKey size wrong, must be 32 bytes");
                }
                return uw2Var;
            case 8:
                p8 p8Var = (p8) jwVar;
                byte[] bArrB2 = ((my) p8Var.p.a).b();
                w8 w8Var = p8Var.o;
                int i2 = w8Var.c;
                if (!s82.g(2)) {
                    ki4.s("Can not use AES-CTR in FIPS-mode, as BoringCrypto module is not available.");
                    return null;
                }
                t74.a(bArrB2.length);
                new SecretKeySpec(bArrB2, "AES");
                int blockSize = ((Cipher) z8.a.get()).getBlockSize();
                if (i2 < 12 || i2 > blockSize) {
                    ki4.s("invalid IV size");
                    return null;
                }
                ig igVar = new ig("HMAC" + w8Var.f, new SecretKeySpec(((my) p8Var.q.a).b(), "HMAC"));
                int i3 = w8Var.d;
                if (i3 < 10) {
                    throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
                }
                byte[] bArr = new byte[0];
                tw2 tw2Var = (tw2) igVar.b;
                if (i3 > igVar.a) {
                    throw new InvalidAlgorithmParameterException("tag size too big");
                }
                ((Mac) tw2Var.get()).update(bArr);
                Arrays.copyOf(((Mac) tw2Var.get()).doFinal(), i3);
                p8Var.r.b();
                return new x7();
            case 13:
                j9 j9Var = (j9) jwVar;
                int i4 = g9.a;
                if (!s82.f(1)) {
                    ki4.s("Can not use AES-EAX in FIPS-mode.");
                    return null;
                }
                o9 o9Var = j9Var.o;
                if (o9Var.c != 16) {
                    throw new GeneralSecurityException("AesEaxJce only supports 16 byte tag size, not " + o9Var.c);
                }
                byte[] bArrB3 = ((my) j9Var.p.a).b();
                int i5 = o9Var.b;
                j9Var.q.b();
                g9 g9Var = new g9();
                if (!s82.f(1)) {
                    ki4.s("Can not use AES-EAX in FIPS-mode.");
                    return null;
                }
                if (i5 != 12 && i5 != 16) {
                    xw.l("IV size should be either 12 or 16 bytes");
                    return null;
                }
                t74.a(bArrB3.length);
                new SecretKeySpec(bArrB3, "AES");
                sg0.q(k8.G(l8.b(bArrB3.length), new gj2(my.a(bArrB3))));
                return g9Var;
            case 18:
                v9 v9Var = (v9) jwVar;
                z9 z9Var = v9Var.o;
                int i6 = z9Var.b;
                int i7 = z9Var.c;
                if (i6 != 12) {
                    throw new GeneralSecurityException("Expected IV Size 12, got " + z9Var.b);
                }
                if (i7 != 16) {
                    throw new GeneralSecurityException("Expected tag Size 16, got " + i7);
                }
                byte[] bArrB4 = ((my) v9Var.p.a).b();
                my myVar = v9Var.q;
                x7 x7Var2 = new x7();
                if (!s82.g(2)) {
                    ki4.s("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                    return null;
                }
                int i8 = s9.a;
                t74.a(bArrB4.length);
                new SecretKeySpec(bArrB4, "AES");
                myVar.b();
                return x7Var2;
            default:
                fa faVar = (fa) jwVar;
                y8 y8Var = ba.a;
                byte[] bArr2 = ca.a;
                try {
                    Cipher cipher = (Cipher) ba.a.get();
                    if (cipher == null) {
                        throw new GeneralSecurityException("AES GCM SIV cipher is invalid.");
                    }
                    if (!ca.a(cipher)) {
                        xw.p("Cipher does not implement AES GCM SIV.");
                        return null;
                    }
                    byte[] bArrB5 = ((my) faVar.p.a).b();
                    faVar.q.b();
                    ca caVar = new ca();
                    t74.a(bArrB5.length);
                    new SecretKeySpec(bArrB5, "AES");
                    return caVar;
                } catch (IllegalStateException e) {
                    throw new GeneralSecurityException("AES GCM SIV cipher is not available or is invalid.", e);
                }
        }
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        return AbtRegistrar.lambda$getComponents$0(q7Var);
    }
}
