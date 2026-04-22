package defpackage;

import com.google.firebase.datatransport.TransportRegistrar;
import com.tombayley.volumepanel.app.ui.TransparentActivity;
import java.io.FileNotFoundException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tk3 implements ku3, hy3, o5, y24, t80, ww2, wp2, up2, yr1, tr1 {
    public static final tk3 b = new tk3(4);
    public static final tk3 c = new tk3(5);
    public static final tk3 d = new tk3(6);
    public static final tk3 e = new tk3(7);
    public static final tk3 f = new tk3(8);
    public final /* synthetic */ int a;

    public /* synthetic */ tk3(int i) {
        this.a = i;
    }

    public static /* synthetic */ void h() {
        throw new NoSuchElementException();
    }

    public static /* synthetic */ void i(long j) {
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + j);
    }

    public static /* synthetic */ void j(Object obj, Object obj2, String str) throws GeneralSecurityException {
        throw new GeneralSecurityException(str + obj + obj2);
    }

    public static /* synthetic */ void k(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void l(String str, float f2) {
        throw new IllegalArgumentException(str + f2);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        switch (this.a) {
            case 22:
                bs1 bs1Var = (bs1) ly2Var.c;
                if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    ki4.f(bs1Var.B(), "Wrong type URL in call to XAesGcmProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    qh4 qh4VarA = qh4.A(bs1Var.C(), jy0.a());
                    if (qh4VarA.y() == 0) {
                        return rh4.b(uh4.b(bs1Var.A()), qh4VarA.x().y());
                    }
                    ki4.s("Only version 0 parameters are accepted");
                    return null;
                } catch (cn1 e2) {
                    throw new GeneralSecurityException("Parsing XAesGcmParameters failed: ", e2);
                }
            default:
                bs1 bs1Var2 = (bs1) ly2Var.c;
                if (!bs1Var2.B().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    ki4.f(bs1Var2.B(), "Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseParameters: ");
                    return null;
                }
                try {
                    if (yh4.y(bs1Var2.C(), jy0.a()).x() == 0) {
                        return new ai4(bi4.b(bs1Var2.A()));
                    }
                    ki4.s("Only version 0 parameters are accepted");
                    return null;
                } catch (cn1 e3) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Parameters failed: ", e3);
                }
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        int i = this.a;
        jr1 jr1Var = jr1.SYMMETRIC;
        switch (i) {
            case 23:
                oh4 oh4Var = (oh4) jwVar;
                mh4 mh4VarB = nh4.B();
                byte[] bArrB = ((my) oh4Var.p.a).b();
                hy hyVarD = ky.d(bArrB, 0, bArrB.length);
                mh4VarB.g();
                nh4.x((nh4) mh4VarB.b, hyVarD);
                sh4 sh4VarZ = th4.z();
                rh4 rh4Var = oh4Var.o;
                int i2 = rh4Var.b;
                sh4VarZ.g();
                th4.w((th4) sh4VarZ.b, i2);
                th4 th4Var = (th4) sh4VarZ.c();
                mh4VarB.g();
                nh4.w((nh4) mh4VarB.b, th4Var);
                return ky2.a("type.googleapis.com/google.crypto.tink.XAesGcmKey", ((nh4) mh4VarB.c()).f(), jr1Var, uh4.a(rh4Var.a), oh4Var.r);
            default:
                xh4 xh4Var = (xh4) jwVar;
                vh4 vh4VarZ = wh4.z();
                byte[] bArrB2 = ((my) xh4Var.p.a).b();
                hy hyVarD2 = ky.d(bArrB2, 0, bArrB2.length);
                vh4VarZ.g();
                wh4.w((wh4) vh4VarZ.b, hyVarD2);
                return ky2.a("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", ((wh4) vh4VarZ.c()).f(), jr1Var, bi4.a(xh4Var.o.a), xh4Var.r);
        }
    }

    @Override // defpackage.y24
    public void c(Exception exc) {
    }

    @Override // defpackage.wp2
    public ly2 d(sp2 sp2Var) {
        switch (this.a) {
            case 21:
                rh4 rh4Var = (rh4) sp2Var;
                as1 as1VarD = bs1.D();
                as1VarD.i("type.googleapis.com/google.crypto.tink.XAesGcmKey");
                ph4 ph4VarZ = qh4.z();
                sh4 sh4VarZ = th4.z();
                int i = rh4Var.b;
                sh4VarZ.g();
                th4.w((th4) sh4VarZ.b, i);
                th4 th4Var = (th4) sh4VarZ.c();
                ph4VarZ.g();
                qh4.w((qh4) ph4VarZ.b, th4Var);
                as1VarD.j(((qh4) ph4VarZ.c()).f());
                as1VarD.h(uh4.a(rh4Var.a));
                return ly2.e((bs1) as1VarD.c());
            default:
                as1 as1VarD2 = bs1.D();
                as1VarD2.i("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
                as1VarD2.j(yh4.w().f());
                as1VarD2.h(bi4.a(((ai4) sp2Var).a));
                return ly2.e((bs1) as1VarD2.c());
        }
    }

    @Override // defpackage.o5
    public void e(Object obj) {
        ((Boolean) obj).getClass();
        int i = TransparentActivity.A;
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        ky2 ky2Var = (ky2) rg3Var;
        switch (this.a) {
            case 24:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.XAesGcmKey")) {
                    xw.l("Wrong type URL in call to XAesGcmProtoSerialization.parseKey");
                    return null;
                }
                try {
                    nh4 nh4VarC = nh4.C(ky2Var.c, jy0.a());
                    if (nh4VarC.A() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    if (nh4VarC.y().size() == 32) {
                        return oh4.H(rh4.b(uh4.b(ky2Var.e), nh4VarC.z().y()), new gj2(my.a(nh4VarC.y().k())), ky2Var.f);
                    }
                    throw new GeneralSecurityException("Only 32 byte key size is accepted");
                } catch (cn1 unused) {
                    ki4.s("Parsing XAesGcmKey failed");
                    return null;
                }
            default:
                if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    xw.l("Wrong type URL in call to XChaCha20Poly1305ProtoSerialization.parseKey");
                    return null;
                }
                try {
                    wh4 wh4VarA = wh4.A(ky2Var.c, jy0.a());
                    if (wh4VarA.y() == 0) {
                        return xh4.H(bi4.b(ky2Var.e), new gj2(my.a(wh4VarA.x().k())), ky2Var.f);
                    }
                    throw new GeneralSecurityException("Only version 0 keys are accepted");
                } catch (cn1 unused2) {
                    ki4.s("Parsing XChaCha20Poly1305Key failed");
                    return null;
                }
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        switch (this.a) {
            case 20:
                oh4 oh4Var = (oh4) jwVar;
                int i = oh4Var.o.b;
                if (i < 8 || i > 12) {
                    ki4.s("invalid salt size");
                    return null;
                }
                byte[] bArrB = ((my) oh4Var.p.a).b();
                my myVar = oh4Var.q;
                x7 x7Var = new x7();
                sg0.q(k8.G(l8.b(bArrB.length), new gj2(my.a(bArrB))));
                myVar.b();
                return x7Var;
            default:
                xh4 xh4Var = (xh4) jwVar;
                int i2 = 1;
                try {
                    q00.a();
                    Cipher cipherA = q00.a();
                    byte[] bArrB2 = ((my) xh4Var.p.a).b();
                    xh4Var.q.b();
                    cipherA.getProvider();
                    x7 x7Var2 = new x7();
                    if (!s82.f(1)) {
                        ki4.s("Can not use ChaCha20Poly1305 in FIPS-mode.");
                        return null;
                    }
                    if (bArrB2.length == 32) {
                        return x7Var2;
                    }
                    throw new InvalidKeyException("The key length in bytes must be 32.");
                } catch (GeneralSecurityException unused) {
                    byte[] bArrB3 = ((my) xh4Var.p.a).b();
                    xh4Var.q.b();
                    x7 x7Var3 = new x7();
                    new dl1(bArrB3, i2);
                    return x7Var3;
                }
        }
    }

    @Override // defpackage.ku3
    public Object get() {
        throw new IllegalStateException();
    }

    @Override // defpackage.t80
    public Object x(q7 q7Var) {
        switch (this.a) {
            case 11:
                return TransportRegistrar.lambda$getComponents$0(q7Var);
            case 12:
                return TransportRegistrar.lambda$getComponents$1(q7Var);
            default:
                return TransportRegistrar.lambda$getComponents$2(q7Var);
        }
    }
}
