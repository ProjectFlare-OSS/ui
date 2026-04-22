package ads_mobile_sdk;

import defpackage.as4;
import defpackage.mk5;
import defpackage.y44;
import defpackage.yc2;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q32 extends lz0 {
    public final defpackage.kf0 c;
    public final cm0 d;
    public boolean e;
    public final yc2 f;
    public final LinkedHashMap g;
    public final ReferenceQueue h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q32(defpackage.kf0 kf0Var, cm0 cm0Var) {
        super((iq0) null, 3);
        kf0Var.getClass();
        cm0Var.getClass();
        this.c = kf0Var;
        this.d = cm0Var;
        this.f = defpackage.ll0.a();
        this.g = new LinkedHashMap();
        this.h = new ReferenceQueue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (r5.b(r0) == r10) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
    
        if (defpackage.rx.t(r5, r0) == r10) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x008e -> B:21:0x004f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:22:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c2 -> B:17:0x0041). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ads_mobile_sdk.q32 r9, defpackage.ee0 r10) throws java.lang.Throwable {
        /*
            r9.getClass()
            boolean r0 = r10 instanceof ads_mobile_sdk.m32
            if (r0 == 0) goto L16
            r0 = r10
            ads_mobile_sdk.m32 r0 = (ads_mobile_sdk.m32) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f = r1
            goto L1b
        L16:
            ads_mobile_sdk.m32 r0 = new ads_mobile_sdk.m32
            r0.<init>(r9, r10)
        L1b:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 1
            r3 = 2
            r4 = 0
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L34
            if (r1 != r3) goto L2e
            ads_mobile_sdk.q32 r9 = r0.a
        L2a:
            defpackage.wx4.L(r10)
            goto L41
        L2e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r4
        L34:
            yc2 r9 = r0.c
            ads_mobile_sdk.gp0 r1 = r0.b
            ads_mobile_sdk.q32 r5 = r0.a
            defpackage.wx4.L(r10)
            r8 = r5
            r5 = r9
            r9 = r8
            goto L65
        L41:
            java.lang.ref.ReferenceQueue r10 = r9.h
            java.lang.ref.Reference r10 = r10.poll()
            boolean r1 = r10 instanceof ads_mobile_sdk.gp0
            if (r1 == 0) goto L4e
            ads_mobile_sdk.gp0 r10 = (ads_mobile_sdk.gp0) r10
            goto L4f
        L4e:
            r10 = r4
        L4f:
            r1 = r10
        L50:
            lf0 r10 = defpackage.lf0.a
            if (r1 == 0) goto L98
            yc2 r5 = r9.f
            r0.a = r9
            r0.b = r1
            r0.c = r5
            r0.f = r2
            java.lang.Object r6 = r5.b(r0)
            if (r6 != r10) goto L65
            goto Lc4
        L65:
            java.util.LinkedHashMap r10 = r9.g     // Catch: java.lang.Throwable -> L93
            java.lang.Object r10 = r10.remove(r1)     // Catch: java.lang.Throwable -> L93
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L93
            r5.c(r4)
            kf0 r10 = r9.c
            ads_mobile_sdk.n32 r5 = new ads_mobile_sdk.n32
            r5.<init>(r1, r4)
            r10.getClass()
            ads_mobile_sdk.q33 r1 = new ads_mobile_sdk.q33
            r1.<init>(r5, r4)
            zv0 r5 = defpackage.zv0.a
            defpackage.mk5.T(r10, r5, r1, r3)
            java.lang.ref.ReferenceQueue r10 = r9.h
            java.lang.ref.Reference r10 = r10.poll()
            boolean r1 = r10 instanceof ads_mobile_sdk.gp0
            if (r1 == 0) goto L91
            ads_mobile_sdk.gp0 r10 = (ads_mobile_sdk.gp0) r10
            goto L4f
        L91:
            r1 = r4
            goto L50
        L93:
            r9 = move-exception
            r5.c(r4)
            throw r9
        L98:
            ads_mobile_sdk.cm0 r1 = r9.d
            r1.getClass()
            int r5 = defpackage.es0.d
            gs0 r5 = defpackage.gs0.MINUTES
            long r5 = defpackage.as4.G(r3, r5)
            es0 r7 = new es0
            r7.<init>(r5)
            ads_mobile_sdk.rl r5 = ads_mobile_sdk.vl.l
            java.lang.String r6 = "gads:phantom_reference_interval:seconds"
            java.lang.Object r1 = r1.a(r6, r7, r5)
            es0 r1 = (defpackage.es0) r1
            long r5 = r1.a
            r0.a = r9
            r0.b = r4
            r0.c = r4
            r0.f = r3
            java.lang.Object r1 = defpackage.rx.t(r5, r0)
            if (r1 != r10) goto L41
        Lc4:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.q32.a(ads_mobile_sdk.q32, ee0):java.lang.Object");
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        cm0 cm0Var = this.d;
        cm0Var.getClass();
        int i = defpackage.es0.d;
        boolean z = defpackage.es0.c(((defpackage.es0) cm0Var.a("gads:phantom_reference_interval:seconds", new defpackage.es0(as4.G(2, defpackage.gs0.MINUTES)), vl.l)).a, 0L) > 0;
        this.e = z;
        if (z) {
            defpackage.kf0 kf0Var = this.c;
            p32 p32Var = new p32(this, null);
            kf0Var.getClass();
            mk5.T(kf0Var, defpackage.zv0.a, new q33(p32Var, null), 2);
        }
        return new op0(y44.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.s41 r6, ads_mobile_sdk.zl2 r7, defpackage.ee0 r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof ads_mobile_sdk.o32
            if (r0 == 0) goto L13
            r0 = r8
            ads_mobile_sdk.o32 r0 = (ads_mobile_sdk.o32) r0
            int r1 = r0.g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.g = r1
            goto L18
        L13:
            ads_mobile_sdk.o32 r0 = new ads_mobile_sdk.o32
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.e
            int r1 = r0.g
            y44 r2 = defpackage.y44.a
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L38
            if (r1 != r3) goto L32
            yc2 r5 = r0.d
            rp4 r7 = r0.c
            java.lang.Object r6 = r0.b
            ads_mobile_sdk.q32 r0 = r0.a
            defpackage.wx4.L(r8)
            r8 = r5
            r5 = r0
            goto L55
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r4
        L38:
            defpackage.wx4.L(r8)
            boolean r8 = r5.e
            if (r8 != 0) goto L40
            return r2
        L40:
            yc2 r8 = r5.f
            r0.a = r5
            r0.b = r6
            r0.c = r7
            r0.d = r8
            r0.g = r3
            java.lang.Object r0 = r8.b(r0)
            lf0 r1 = defpackage.lf0.a
            if (r0 != r1) goto L55
            return r1
        L55:
            java.util.LinkedHashMap r0 = r5.g     // Catch: java.lang.Throwable -> L67
            ads_mobile_sdk.gp0 r1 = new ads_mobile_sdk.gp0     // Catch: java.lang.Throwable -> L67
            java.lang.ref.ReferenceQueue r5 = r5.h     // Catch: java.lang.Throwable -> L67
            r1.<init>(r7, r6, r5)     // Catch: java.lang.Throwable -> L67
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L67
            r0.put(r1, r5)     // Catch: java.lang.Throwable -> L67
            r8.c(r4)
            return r2
        L67:
            r5 = move-exception
            r8.c(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.q32.a(ads_mobile_sdk.s41, ads_mobile_sdk.zl2, ee0):java.lang.Object");
    }
}
