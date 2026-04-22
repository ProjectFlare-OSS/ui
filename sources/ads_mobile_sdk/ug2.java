package ads_mobile_sdk;

import defpackage.cw4;
import defpackage.j10;
import defpackage.mk5;
import defpackage.nv4;
import defpackage.uy4;
import defpackage.vl4;
import defpackage.y44;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ug2 {
    public final nv4 a;
    public final vl4 b;
    public final cm0 c;
    public final uy4 d;
    public fw e;
    public defpackage.kf0 f;
    public rp g;
    public Object h;
    public final j10 i;
    public final LinkedList j;

    public ug2(cw4 cw4Var, vl4 vl4Var, cm0 cm0Var, uy4 uy4Var) {
        cw4Var.getClass();
        vl4Var.getClass();
        cm0Var.getClass();
        uy4Var.getClass();
        this.a = cw4Var;
        this.b = vl4Var;
        this.c = cm0Var;
        this.d = uy4Var;
        this.i = defpackage.nl1.a(0, 7, null);
        this.j = new LinkedList();
    }

    public abstract Object a(defpackage.ee0 ee0Var);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(byte[] r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.qg2
            if (r0 == 0) goto L14
            r0 = r9
            ads_mobile_sdk.qg2 r0 = (ads_mobile_sdk.qg2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.c = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            ads_mobile_sdk.qg2 r0 = new ads_mobile_sdk.qg2
            r0.<init>(r7, r9)
            goto L12
        L1a:
            java.lang.Object r9 = r5.a
            int r0 = r5.c
            r1 = 1
            if (r0 == 0) goto L2e
            if (r0 != r1) goto L27
            defpackage.wx4.L(r9)     // Catch: java.io.IOException -> L5c
            goto L71
        L27:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            r7 = 0
            return r7
        L2e:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.tv0 r9 = new ads_mobile_sdk.tv0     // Catch: java.io.IOException -> L5c
            r9.<init>()     // Catch: java.io.IOException -> L5c
            ads_mobile_sdk.cm0 r0 = r7.c     // Catch: java.io.IOException -> L5c
            java.lang.String r0 = r0.b0()     // Catch: java.io.IOException -> L5c
            ads_mobile_sdk.tv0 r9 = r9.b(r0)     // Catch: java.io.IOException -> L5c
            java.lang.String r0 = "application/x-protobuf"
            ads_mobile_sdk.tv0 r8 = r9.b(r0, r8)     // Catch: java.io.IOException -> L5c
            ads_mobile_sdk.uv0 r2 = r8.a()     // Catch: java.io.IOException -> L5c
            vl4 r7 = r7.b     // Catch: java.io.IOException -> L5c
            r5.c = r1     // Catch: java.io.IOException -> L5c
            r3 = 0
            r4 = 0
            r6 = 14
            r1 = r7
            java.lang.Object r7 = defpackage.vl4.a(r1, r2, r3, r4, r5, r6)     // Catch: java.io.IOException -> L5c
            lf0 r8 = defpackage.lf0.a
            if (r7 != r8) goto L71
            return r8
        L5c:
            r0 = move-exception
            r7 = r0
            sp3 r8 = ads_mobile_sdk.fp0.a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Failed to ping RCS payload: "
            r8.<init>(r9)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            ads_mobile_sdk.fp0.b(r7)
        L71:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ug2.a(byte[], ee0):java.lang.Object");
    }

    public abstract boolean a();

    public abstract long b();

    public static String a(String str) {
        str.getClass();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = str.getBytes(defpackage.e20.a);
            bytes.getClass();
            messageDigest.update(bytes);
            return String.format(Locale.US, "%032X", Arrays.copyOf(new Object[]{new BigInteger(1, messageDigest.digest())}, 1));
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a(defpackage.kf0 kf0Var, ro0 ro0Var, rp rpVar) {
        kf0Var.getClass();
        ro0Var.getClass();
        rpVar.getClass();
        this.f = kf0Var;
        this.h = ro0Var;
        Object obj = this.a.get();
        obj.getClass();
        this.e = (fw) obj;
        this.g = rpVar;
        defpackage.kf0 kf0Var2 = this.f;
        if (kf0Var2 != null) {
            mk5.T(kf0Var2, defpackage.zv0.a, new q33(new tg2(this, null), null), 2);
        } else {
            defpackage.um1.w("backgroundScope");
            throw null;
        }
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this) {
            this.j.add(obj);
        }
        if (a()) {
            this.i.l(y44.a);
        }
    }
}
