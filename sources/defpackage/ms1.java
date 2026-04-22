package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ms1 implements ww2, wp2, up2, yr1, tr1, o0, xm0 {
    public final /* synthetic */ int a;

    public /* synthetic */ ms1(int i) {
        this.a = i;
    }

    private final void h(os1 os1Var) {
    }

    public static /* synthetic */ void i(int i, Object obj) {
        throw new IllegalStateException("Source subfield " + i + ((Object) " is present but null: ") + obj);
    }

    public static /* synthetic */ void j(int i, StringBuilder sb) {
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, Object obj2, String str) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    public static /* synthetic */ void l(Object obj, String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str + obj);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, Object obj4) {
        throw new IllegalStateException((str + obj + obj2 + obj3 + obj4).toString());
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void p(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        switch (this.a) {
            case 7:
                bs1 bs1Var = (bs1) ly2Var.c;
                if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    ki4.f(bs1Var.B(), "Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    return new zu1(ws1.A(bs1Var.C(), jy0.a()).y(), av1.b(bs1Var.A()));
                } catch (cn1 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKeyFormat failed: ", e);
                }
            default:
                bs1 bs1Var2 = (bs1) ly2Var.c;
                if (!bs1Var2.B().equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    ki4.f(bs1Var2.B(), "Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    return dv1.a(ct1.C(bs1Var2.C(), jy0.a()), bs1Var2.A());
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
                }
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        int i = this.a;
        jr1 jr1Var = jr1.REMOTE;
        switch (i) {
            case 8:
                yu1 yu1Var = (yu1) jwVar;
                ts1 ts1VarZ = us1.z();
                vs1 vs1VarZ = ws1.z();
                String str = yu1Var.o.a;
                vs1VarZ.g();
                ws1.w((ws1) vs1VarZ.b, str);
                ws1 ws1Var = (ws1) vs1VarZ.c();
                ts1VarZ.g();
                us1.w((us1) ts1VarZ.b, ws1Var);
                return ky2.a("type.googleapis.com/google.crypto.tink.KmsAeadKey", ((us1) ts1VarZ.c()).f(), jr1Var, av1.a(yu1Var.o.b), yu1Var.q);
            case 12:
                bv1 bv1Var = (bv1) jwVar;
                zs1 zs1VarZ = at1.z();
                ct1 ct1VarB = dv1.b(bv1Var.o);
                zs1VarZ.g();
                at1.w((at1) zs1VarZ.b, ct1VarB);
                return ky2.a("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", ((at1) zs1VarZ.c()).f(), jr1Var, dv1.c(bv1Var.o.a), bv1Var.q);
            default:
                ky2 ky2Var = ((fv1) jwVar).o;
                fv1.H(ky2Var);
                return ky2Var;
        }
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        switch (this.a) {
            case 14:
                q7Var.n();
                break;
            case 19:
                q7Var.n();
                break;
            case 23:
                q7Var.n();
                break;
            case 26:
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
            case 6:
                zu1 zu1Var = (zu1) sp2Var;
                as1 as1VarD = bs1.D();
                as1VarD.i("type.googleapis.com/google.crypto.tink.KmsAeadKey");
                vs1 vs1VarZ = ws1.z();
                String str = zu1Var.a;
                vs1VarZ.g();
                ws1.w((ws1) vs1VarZ.b, str);
                as1VarD.j(((ws1) vs1VarZ.c()).f());
                as1VarD.h(av1.a(zu1Var.b));
                return ly2.e((bs1) as1VarD.c());
            default:
                cv1 cv1Var = (cv1) sp2Var;
                as1 as1VarD2 = bs1.D();
                as1VarD2.i("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
                as1VarD2.j(dv1.b(cv1Var).f());
                as1VarD2.h(dv1.c(cv1Var.a));
                return ly2.e((bs1) as1VarD2.c());
        }
    }

    @Override // defpackage.xm0
    public void e(az2 az2Var) {
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        ky2 ky2Var = (ky2) rg3Var;
        switch (this.a) {
            case 9:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.KmsAeadKey")) {
                    xw.l("Wrong type URL in call to LegacyKmsAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    us1 us1VarA = us1.A(ky2Var.c, jy0.a());
                    if (us1VarA.y() == 0) {
                        return yu1.H(new zu1(us1VarA.x().y(), av1.b(ky2Var.e)), ky2Var.f);
                    }
                    throw new GeneralSecurityException("KmsAeadKey are only accepted with version 0, got " + us1VarA);
                } catch (cn1 e) {
                    throw new GeneralSecurityException("Parsing KmsAeadKey failed: ", e);
                }
            default:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey")) {
                    xw.l("Wrong type URL in call to LegacyKmsEnvelopeAeadProtoSerialization.parseKey");
                    return null;
                }
                try {
                    at1 at1VarA = at1.A(ky2Var.c, jy0.a());
                    if (at1VarA.y() == 0) {
                        return bv1.H(dv1.a(at1VarA.x(), ky2Var.e), ky2Var.f);
                    }
                    throw new GeneralSecurityException("KmsEnvelopeAeadKeys are only accepted with version 0, got " + at1VarA);
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKey failed: ", e2);
                }
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        int i = this.a;
        ol2 ol2Var = ol2.LEGACY;
        switch (i) {
            case 4:
                ys1.a(((yu1) jwVar).o.a);
                throw null;
            case 5:
                ys1.a(((bv1) jwVar).o.b);
                throw null;
            case 15:
                ky2 ky2Var = ((fv1) jwVar).o;
                fv1.H(ky2Var);
                Integer num = ky2Var.f;
                int iOrdinal = ky2Var.e.ordinal();
                if (iOrdinal == 1) {
                    pl2.b(num.intValue()).b();
                } else if (iOrdinal == 2) {
                    pl2.a(num.intValue()).b();
                } else if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        ki4.s("unknown output prefix type");
                        return null;
                    }
                    pl2.a(num.intValue()).b();
                } else {
                    pl2.a.b();
                }
                return new uw2();
            case 24:
                ky2 ky2Var2 = ((fv1) jwVar).o;
                fv1.H(ky2Var2);
                yt0.b(ky2Var2);
                ky2Var2.e.equals(ol2Var);
                return new et0();
            default:
                ky2 ky2Var3 = ((fv1) jwVar).o;
                fv1.H(ky2Var3);
                return new yt0((cz2) rr1.d.a(cz2.class, ky2Var3.a).a(ky2Var3.c), yt0.b(ky2Var3), ky2Var3.e.equals(ol2Var) ? new byte[]{0} : new byte[0]);
        }
    }
}
