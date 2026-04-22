package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xw implements o0, sz, ww2, wp2, up2, yr1, tr1, mq0, tg2 {
    public final /* synthetic */ int a;

    public /* synthetic */ xw(int i) {
        this.a = i;
    }

    public static /* synthetic */ void i(Object obj) {
        throw new AssertionError(obj);
    }

    public static /* synthetic */ void j(Object obj, Object obj2, Object obj3, Object obj4) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        sb.append(obj4);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new bq1(str + ((Object) obj.toString()));
    }

    public static /* synthetic */ void l(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3, int i) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3 + ((char) i));
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public static /* synthetic */ void o(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static /* synthetic */ void p(String str) {
        throw new IllegalStateException(str);
    }

    @Override // defpackage.up2
    public sp2 a(ly2 ly2Var) throws GeneralSecurityException {
        bs1 bs1Var = (bs1) ly2Var.c;
        if (!bs1Var.B().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            ki4.f(bs1Var.B(), "Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseParameters: ");
            return null;
        }
        try {
            v00.x(bs1Var.C(), jy0.a());
            return new x00(y00.b(bs1Var.A()));
        } catch (cn1 e) {
            throw new GeneralSecurityException("Parsing ChaCha20Poly1305Parameters failed: ", e);
        }
    }

    @Override // defpackage.yr1
    public ky2 b(jw jwVar) {
        t00 t00Var = (t00) jwVar;
        r00 r00VarZ = s00.z();
        byte[] bArrB = ((my) t00Var.p.a).b();
        hy hyVarD = ky.d(bArrB, 0, bArrB.length);
        r00VarZ.g();
        s00.w((s00) r00VarZ.b, hyVarD);
        return ky2.a("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key", ((s00) r00VarZ.c()).f(), jr1.SYMMETRIC, y00.a(t00Var.o.a), t00Var.r);
    }

    @Override // defpackage.o0
    public void c(q7 q7Var) {
        switch (this.a) {
            case 0:
                q7Var.n();
                break;
            case 1:
                q7Var.n();
                break;
            default:
                q7Var.n();
                break;
        }
    }

    @Override // defpackage.sz
    public void cancel() {
    }

    @Override // defpackage.wp2
    public ly2 d(sp2 sp2Var) {
        as1 as1VarD = bs1.D();
        as1VarD.i("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        as1VarD.j(v00.w().f());
        as1VarD.h(y00.a(((x00) sp2Var).a));
        return ly2.e((bs1) as1VarD.c());
    }

    @Override // defpackage.mq0
    public double e(double d) {
        switch (this.a) {
            case 15:
                double d2 = d < 0.0d ? -d : d;
                return Math.copySign(d2 >= 0.0031308049535603718d ? (Math.pow(d2, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d : d2 / 0.07739938080495357d, d);
            case 16:
                double d3 = d < 0.0d ? -d : d;
                return Math.copySign(d3 >= 0.04045d ? Math.pow((0.9478672985781991d * d3) + 0.05213270142180095d, 2.4d) : d3 * 0.07739938080495357d, d);
            case 17:
                float[] fArr = u60.a;
                return u60.b(u60.c, d);
            case 18:
                float[] fArr2 = u60.a;
                return u60.a(u60.c, d);
            case 19:
                float[] fArr3 = u60.a;
                return u60.d(u60.d, d);
            default:
                float[] fArr4 = u60.a;
                return u60.c(u60.d, d);
        }
    }

    @Override // defpackage.tr1
    public jw f(rg3 rg3Var) throws GeneralSecurityException {
        ky2 ky2Var = (ky2) rg3Var;
        if (!ky2Var.a.equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
            l("Wrong type URL in call to ChaCha20Poly1305ProtoSerialization.parseKey");
            return null;
        }
        try {
            s00 s00VarA = s00.A(ky2Var.c, jy0.a());
            if (s00VarA.y() == 0) {
                return t00.H(y00.b(ky2Var.e), new gj2(my.a(s00VarA.x().k())), ky2Var.f);
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (cn1 unused) {
            ki4.s("Parsing ChaCha20Poly1305Key failed");
            return null;
        }
    }

    @Override // defpackage.ww2
    public Object g(jw jwVar) throws GeneralSecurityException {
        t00 t00Var = (t00) jwVar;
        try {
            q00.a();
            Cipher cipherA = q00.a();
            byte[] bArrB = ((my) t00Var.p.a).b();
            t00Var.q.b();
            cipherA.getProvider();
            q00 q00Var = new q00();
            if (!s82.f(1)) {
                ki4.s("Can not use ChaCha20Poly1305 in FIPS-mode.");
                return null;
            }
            if (bArrB.length != 32) {
                throw new InvalidKeyException("The key length in bytes must be 32.");
            }
            new SecretKeySpec(bArrB, "ChaCha20");
            return q00Var;
        } catch (GeneralSecurityException unused) {
            byte[] bArrB2 = ((my) t00Var.p.a).b();
            t00Var.q.b();
            x7 x7Var = new x7();
            new dl1(bArrB2, 0);
            return x7Var;
        }
    }

    @Override // defpackage.tg2
    public Object h() {
        switch (this.a) {
            case 23:
                return new jx1(true);
            case 24:
                return new LinkedHashMap();
            case 25:
                return new TreeMap();
            case 26:
                return new ConcurrentHashMap();
            case 27:
                return new ConcurrentSkipListMap();
            case 28:
                return new ArrayList();
            default:
                return new LinkedHashSet();
        }
    }
}
