package ads_mobile_sdk;

import defpackage.ev4;
import defpackage.ki4;
import defpackage.ky4;
import defpackage.lj4;
import defpackage.zs4;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cz2 extends l1 {
    public final ky4 k;
    public final ky4 l;
    public final Optional m;
    public final lj4 n;
    public final rd0 o;
    public final defpackage.kf0 p;
    public String q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz2(ky4 ky4Var, ky4 ky4Var2, Optional optional, lj4 lj4Var, rd0 rd0Var, defpackage.kf0 kf0Var, e33 e33Var, defpackage.rr rrVar, rh2 rh2Var, long j, int i, h1 h1Var, qs qsVar, co2 co2Var, String str, t32 t32Var) {
        super(e33Var, rrVar, rh2Var, j, i, h1Var, qsVar, co2Var, str, t32Var);
        ky4Var.getClass();
        ky4Var2.getClass();
        optional.getClass();
        lj4Var.getClass();
        rd0Var.getClass();
        kf0Var.getClass();
        e33Var.getClass();
        rrVar.getClass();
        rh2Var.getClass();
        h1Var.getClass();
        qsVar.getClass();
        co2Var.getClass();
        str.getClass();
        t32Var.getClass();
        this.k = ky4Var;
        this.l = ky4Var2;
        this.m = optional;
        this.n = lj4Var;
        this.o = rd0Var;
        this.p = kf0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.zs4 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cz2.a(zs4, ee0):java.lang.Object");
    }

    @Override // defpackage.ko4
    public final boolean b() {
        return !this.f.b.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.l1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(boolean r8, defpackage.ee0 r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ads_mobile_sdk.bz2
            if (r0 == 0) goto L13
            r0 = r9
            ads_mobile_sdk.bz2 r0 = (ads_mobile_sdk.bz2) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.c = r1
            goto L18
        L13:
            ads_mobile_sdk.bz2 r0 = new ads_mobile_sdk.bz2
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.a
            int r1 = r0.c
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.wx4.L(r9)
            goto L88
        L26:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r2
        L2c:
            defpackage.wx4.L(r9)
            ads_mobile_sdk.h1 r9 = r7.c()
            java.util.List r9 = r9.b
            java.util.Iterator r9 = r9.iterator()
        L39:
            boolean r1 = r9.hasNext()
            if (r1 == 0) goto L53
            java.lang.Object r1 = r9.next()
            java.lang.String r1 = (java.lang.String) r1
            r7.q = r1
            lj4 r4 = r7.n
            ads_mobile_sdk.rh2 r5 = r7.c
            r6 = 4
            zs4 r1 = defpackage.lj4.a(r4, r1, r8, r5, r6)
            if (r1 == 0) goto L39
            goto L54
        L53:
            r1 = r2
        L54:
            if (r1 != 0) goto L7d
            ads_mobile_sdk.lp0 r8 = new ads_mobile_sdk.lp0
            g72 r9 = new g72
            ads_mobile_sdk.h1 r7 = r7.c()
            java.util.List r7 = r7.b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unable to instantiate any mediation adapter class: "
            r0.<init>(r1)
            r0.append(r7)
            java.lang.String r7 = "."
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "undefined"
            r1 = 7
            r9.<init>(r1, r7, r0)
            r8.<init>(r9)
            return r8
        L7d:
            r0.c = r3
            java.lang.Object r9 = r7.a(r1, r0)
            lf0 r7 = defpackage.lf0.a
            if (r9 != r7) goto L88
            return r7
        L88:
            ev4 r9 = (defpackage.ev4) r9
            boolean r7 = r9 instanceof ads_mobile_sdk.ip0
            if (r7 == 0) goto L8f
            return r9
        L8f:
            boolean r7 = r9 instanceof ads_mobile_sdk.op0
            if (r7 == 0) goto L9f
            ads_mobile_sdk.op0 r7 = new ads_mobile_sdk.op0
            kt r8 = new kt
            r0 = 3
            r8.<init>(r0, r9)
            r7.<init>(r8)
            return r7
        L9f:
            defpackage.ki4.a()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.cz2.a(boolean, ee0):java.lang.Object");
    }

    public final ev4 a(zs4 zs4Var) {
        if (zs4Var instanceof ag1) {
            return new op0(this.k.a(d(), c(), zs4Var));
        }
        if (zs4Var instanceof bl2) {
            return new op0(this.l.a(d(), c(), zs4Var));
        }
        if (zs4Var instanceof lw1) {
            if (this.m.isPresent()) {
                return new op0(((ky4) this.m.get()).a(d(), c(), zs4Var));
            }
            return new mp0("OldAdapterWrapper is empty, unable to wrap " + zs4Var + ".");
        }
        ki4.a();
        return null;
    }
}
