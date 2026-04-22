package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.q81;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class nz extends dv3 implements q81 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xz c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ AtomicReference e;
    public final /* synthetic */ defpackage.t70 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz(boolean z, xz xzVar, Long l, AtomicReference atomicReference, defpackage.t70 t70Var, defpackage.ee0 ee0Var) {
        super(1, ee0Var);
        this.b = z;
        this.c = xzVar;
        this.d = l;
        this.e = atomicReference;
        this.f = t70Var;
    }

    public final defpackage.ee0 create(defpackage.ee0 ee0Var) {
        return new nz(this.b, this.c, this.d, this.e, this.f, ee0Var);
    }

    @Override // defpackage.q81
    public final Object invoke(Object obj) {
        return ((nz) create((defpackage.ee0) obj)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        if (r10 != r4) goto L35;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            int r0 = r9.a
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L22
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L15
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L12
            goto L8f
        L12:
            r10 = move-exception
            goto Lb7
        L15:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r9)
            return r1
        L1b:
            defpackage.wx4.L(r10)     // Catch: java.lang.Throwable -> L20
            goto Lad
        L20:
            r10 = move-exception
            goto L61
        L22:
            defpackage.wx4.L(r10)
            boolean r10 = r9.b     // Catch: java.lang.Throwable -> L20
            if (r10 != 0) goto L59
            ads_mobile_sdk.xz r10 = r9.c     // Catch: java.lang.Throwable -> L20
            ads_mobile_sdk.cm0 r10 = r10.a     // Catch: java.lang.Throwable -> L20
            if (r10 == 0) goto L43
            java.lang.String r0 = "gads:cronet_init_timeout:seconds"
            long r5 = ads_mobile_sdk.cm0.z     // Catch: java.lang.Throwable -> L20
            es0 r7 = new es0     // Catch: java.lang.Throwable -> L20
            r7.<init>(r5)     // Catch: java.lang.Throwable -> L20
            ads_mobile_sdk.rl r5 = ads_mobile_sdk.vl.l     // Catch: java.lang.Throwable -> L20
            java.lang.Object r10 = r10.a(r0, r7, r5)     // Catch: java.lang.Throwable -> L20
            es0 r10 = (defpackage.es0) r10     // Catch: java.lang.Throwable -> L20
            long r5 = r10.a     // Catch: java.lang.Throwable -> L20
            goto L45
        L43:
            long r5 = ads_mobile_sdk.cm0.z     // Catch: java.lang.Throwable -> L20
        L45:
            ads_mobile_sdk.kz r10 = new ads_mobile_sdk.kz     // Catch: java.lang.Throwable -> L20
            ads_mobile_sdk.xz r0 = r9.c     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.atomic.AtomicReference r7 = r9.e     // Catch: java.lang.Throwable -> L20
            java.lang.Long r8 = r9.d     // Catch: java.lang.Throwable -> L20
            r10.<init>(r0, r7, r8, r1)     // Catch: java.lang.Throwable -> L20
            r9.a = r3     // Catch: java.lang.Throwable -> L20
            java.lang.Object r10 = defpackage.rd.z(r5, r10, r9)     // Catch: java.lang.Throwable -> L20
            if (r10 != r4) goto Lad
            goto L8e
        L59:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L20
            java.lang.String r0 = "Cronet fallback provider forced to use."
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L20
        L61:
            boolean r0 = r9.b     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L6d
            sp3 r10 = ads_mobile_sdk.fp0.a     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.lz r10 = ads_mobile_sdk.lz.a     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.fp0.a(r10)     // Catch: java.lang.Throwable -> L12
            goto L77
        L6d:
            sp3 r0 = ads_mobile_sdk.fp0.a     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.mz r0 = new ads_mobile_sdk.mz     // Catch: java.lang.Throwable -> L12
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.fp0.a(r0)     // Catch: java.lang.Throwable -> L12
        L77:
            ads_mobile_sdk.xz r10 = r9.c     // Catch: java.lang.Throwable -> L12
            org.chromium.net.impl.JavaCronetProvider r0 = new org.chromium.net.impl.JavaCronetProvider     // Catch: java.lang.Throwable -> L12
            android.content.Context r3 = r10.c     // Catch: java.lang.Throwable -> L12
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L12
            org.chromium.net.CronetEngine$Builder r0 = r0.createBuilder()     // Catch: java.lang.Throwable -> L12
            java.lang.Long r3 = r9.d     // Catch: java.lang.Throwable -> L12
            r9.a = r2     // Catch: java.lang.Throwable -> L12
            java.lang.Object r10 = ads_mobile_sdk.xz.a(r10, r0, r3, r9)     // Catch: java.lang.Throwable -> L12
            if (r10 != r4) goto L8f
        L8e:
            return r4
        L8f:
            org.chromium.net.CronetEngine$Builder r10 = (org.chromium.net.CronetEngine.Builder) r10     // Catch: java.lang.Throwable -> L12
            java.util.concurrent.atomic.AtomicReference r0 = r9.e     // Catch: java.lang.Throwable -> L12
            org.chromium.net.CronetEngine r10 = r10.build()     // Catch: java.lang.Throwable -> L12
            r0.set(r10)     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.b33 r10 = ads_mobile_sdk.c33.b()     // Catch: java.lang.Throwable -> L12
            ads_mobile_sdk.p23 r10 = r10.a     // Catch: java.lang.Throwable -> L12
            if (r10 == 0) goto La6
            ads_mobile_sdk.h32 r1 = r10.e()     // Catch: java.lang.Throwable -> L12
        La6:
            if (r1 != 0) goto La9
            goto Lad
        La9:
            java.lang.String r10 = "Fallback-Cronet-Provider"
            r1.z = r10     // Catch: java.lang.Throwable -> L12
        Lad:
            t70 r9 = r9.f
            gp1 r9 = (defpackage.gp1) r9
            r9.a0()
            y44 r9 = defpackage.y44.a
            return r9
        Lb7:
            t70 r9 = r9.f
            gp1 r9 = (defpackage.gp1) r9
            r9.a0()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.nz.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
