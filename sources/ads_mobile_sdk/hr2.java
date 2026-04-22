package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.as4;
import defpackage.cw0;
import defpackage.ei4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.km4;
import defpackage.mr4;
import defpackage.sr4;
import defpackage.vo4;
import defpackage.yc2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hr2 {
    public final kk2 a;
    public final mr4 b;
    public final long c;
    public final yc2 d;
    public final ArrayList e;
    public final ah0 f;

    public hr2(kk2 kk2Var, mr4 mr4Var, cm0 cm0Var) {
        kk2Var.getClass();
        mr4Var.getClass();
        cm0Var.getClass();
        this.a = kk2Var;
        this.b = mr4Var;
        int iL0 = cm0Var.l0();
        this.c = cm0Var.m0();
        this.d = defpackage.ll0.a();
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ah0(iL0, arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r11, defpackage.ol3 r12, defpackage.pl3 r13, defpackage.ee0 r14) throws java.lang.Throwable {
        /*
            r10 = this;
            boolean r0 = r14 instanceof ads_mobile_sdk.dr2
            if (r0 == 0) goto L13
            r0 = r14
            ads_mobile_sdk.dr2 r0 = (ads_mobile_sdk.dr2) r0
            int r1 = r0.h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.h = r1
            goto L18
        L13:
            ads_mobile_sdk.dr2 r0 = new ads_mobile_sdk.dr2
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.f
            int r1 = r0.h
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L35
            yc2 r10 = r0.e
            pl3 r13 = r0.d
            ol3 r12 = r0.c
            java.lang.String r11 = r0.b
            ads_mobile_sdk.hr2 r0 = r0.a
            defpackage.wx4.L(r14)
            r14 = r10
            r10 = r0
        L31:
            r7 = r11
            r8 = r12
            r9 = r13
            goto L55
        L35:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r10)
            return r3
        L3b:
            defpackage.wx4.L(r14)
            yc2 r14 = r10.d
            r0.a = r10
            r0.b = r11
            r0.c = r12
            r0.d = r13
            r0.e = r14
            r0.h = r2
            java.lang.Object r0 = r14.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L31
            return r1
        L55:
            ads_mobile_sdk.ah0 r11 = r10.f     // Catch: java.lang.Throwable -> L7c
            ads_mobile_sdk.cr2 r4 = new ads_mobile_sdk.cr2     // Catch: java.lang.Throwable -> L7c
            int r12 = defpackage.es0.d     // Catch: java.lang.Throwable -> L7c
            mr4 r12 = r10.b     // Catch: java.lang.Throwable -> L7c
            r12.getClass()     // Catch: java.lang.Throwable -> L7c
            long r12 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L7c
            gs0 r0 = defpackage.gs0.MILLISECONDS     // Catch: java.lang.Throwable -> L7c
            long r5 = defpackage.as4.H(r12, r0)     // Catch: java.lang.Throwable -> L7c
            r4.<init>(r5, r7, r8, r9)     // Catch: java.lang.Throwable -> L7c
            r11.put(r7, r4)     // Catch: java.lang.Throwable -> L7c
            r10.a()     // Catch: java.lang.Throwable -> L7c
            r10.b()     // Catch: java.lang.Throwable -> L7c
            y44 r10 = defpackage.y44.a     // Catch: java.lang.Throwable -> L7c
            r14.c(r3)
            return r10
        L7c:
            r0 = move-exception
            r10 = r0
            r14.c(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.hr2.a(java.lang.String, ol3, pl3, ee0):java.lang.Object");
    }

    public final void b() {
        if (this.e.isEmpty()) {
            return;
        }
        vo4 vo4VarO = jm2.o();
        vo4VarO.getClass();
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            defpackage.gm2 gm2Var = (defpackage.gm2) obj;
            gm2 gm2Var2 = (gm2) gm2Var.a;
            cr2 cr2Var = (cr2) gm2Var.b;
            List listUnmodifiableList = Collections.unmodifiableList(((jm2) vo4VarO.b).evictions_);
            listUnmodifiableList.getClass();
            new rf0(listUnmodifiableList);
            km4 km4VarO = hm2.o();
            km4VarO.getClass();
            gm2Var2.getClass();
            km4VarO.b();
            hm2 hm2Var = (hm2) km4VarO.b;
            hm2Var.getClass();
            hm2Var.evictionReason_ = gm2Var2.getNumber();
            String str = cr2Var.c.B0;
            if (str == null) {
                str = "";
            }
            km4VarO.b();
            hm2 hm2Var2 = (hm2) km4VarO.b;
            hm2Var2.getClass();
            hm2Var2.requestId_ = str;
            String str2 = cr2Var.c.J;
            String str3 = str2 != null ? str2 : "";
            km4VarO.b();
            hm2 hm2Var3 = (hm2) km4VarO.b;
            hm2Var3.getClass();
            hm2Var3.requestAgent_ = str3;
            nq0 nq0Var = cr2Var.b.k;
            nq0Var.getClass();
            km4VarO.b();
            hm2 hm2Var4 = (hm2) km4VarO.b;
            hm2Var4.getClass();
            hm2Var4.scarRequestType_ = nq0Var.getNumber();
            ro0 ro0VarA = km4VarO.a();
            ro0VarA.getClass();
            hm2 hm2Var5 = (hm2) ro0VarA;
            vo4VarO.b();
            jm2 jm2Var = (jm2) vo4VarO.b;
            jm2Var.getClass();
            sr4 sr4Var = jm2Var.evictions_;
            if (!((j) sr4Var).a) {
                jm2Var.evictions_ = ei4.c(sr4Var);
            }
            jm2Var.evictions_.add(hm2Var5);
        }
        ro0 ro0VarA2 = vo4VarO.a();
        ro0VarA2.getClass();
        jm2 jm2Var2 = (jm2) ro0VarA2;
        kk2 kk2Var = this.a;
        iq0 iq0Var = iq0.CUI_NAME_SCAR_CACHE_EVICTION;
        e33 e33Var = new e33(new qd2(), new e91(), new eg2(), new o6());
        p23 p23Var = c33.b().a;
        cw0 cw0Var = cw0.a;
        if (p23Var == null) {
            o82 o82VarA = kk2.a(kk2Var, iq0Var, cw0Var, e33Var);
            try {
                c33.a().e().u = jm2Var2;
                defpackage.t83.g(o82VarA, null);
            } catch (Throwable th) {
                try {
                    o82VarA.b(th);
                    if (th instanceof gm4) {
                        throw th;
                    }
                    o82VarA.a(th);
                    if (th instanceof i04) {
                        throw new xq0(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new vo0(th);
                    }
                    if (!(th instanceof tp0)) {
                        throw new bp0(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            p23 p23VarA = c33.a(iq0Var, cw0Var, true);
            try {
                c33.a().e().u = jm2Var2;
                defpackage.t83.g(p23VarA, null);
            } catch (Throwable th2) {
                try {
                    p23VarA.b(th2);
                    if (th2 instanceof gm4) {
                        throw th2;
                    }
                    p23VarA.a(th2);
                    if (th2 instanceof i04) {
                        throw new xq0(th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new vo0(th2);
                    }
                    if (!(th2 instanceof tp0)) {
                        throw new bp0(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
        this.e.clear();
    }

    public final void a() {
        int i = defpackage.es0.d;
        this.b.getClass();
        long jH = as4.H(SystemClock.elapsedRealtime(), defpackage.gs0.MILLISECONDS);
        Iterator it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            cr2 cr2Var = (cr2) ((Map.Entry) it.next()).getValue();
            if (defpackage.es0.c(jH, defpackage.es0.h(cr2Var.a, this.c)) <= 0) {
                return;
            }
            it.remove();
            this.e.add(new defpackage.gm2(gm2.EVICTION_REASON_EXPIRED, cr2Var));
        }
    }
}
