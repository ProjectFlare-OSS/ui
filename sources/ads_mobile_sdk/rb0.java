package ads_mobile_sdk;

import defpackage.dv3;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class rb0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ AtomicInteger b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ cc0 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb0(AtomicInteger atomicInteger, int i, int i2, cc0 cc0Var, int i3, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = atomicInteger;
        this.c = i;
        this.d = i2;
        this.e = cc0Var;
        this.f = i3;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new rb0(this.b, this.c, this.d, this.e, this.f, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((rb0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007a, code lost:
    
        if (r8.a((android.app.Activity) null, r7) == r6) goto L29;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            int r0 = r7.a
            r1 = 0
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            lf0 r6 = defpackage.lf0.a
            if (r0 == 0) goto L21
            if (r0 == r5) goto L1d
            if (r0 == r4) goto L1d
            if (r0 == r3) goto L1d
            if (r0 != r2) goto L17
            defpackage.wx4.L(r8)
            goto L7d
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r7)
            return r1
        L1d:
            defpackage.wx4.L(r8)
            goto L70
        L21:
            defpackage.wx4.L(r8)
            java.util.concurrent.atomic.AtomicInteger r8 = r7.b
            int r8 = r8.get()
            int r0 = r7.c
            if (r8 == r0) goto L70
            java.util.concurrent.atomic.AtomicInteger r8 = r7.b
            int r8 = r8.get()
            int r0 = r7.d
            if (r8 != r0) goto L4a
            ads_mobile_sdk.cc0 r8 = r7.e
            ads_mobile_sdk.t11 r8 = r8.j
            ads_mobile_sdk.k01 r0 = ads_mobile_sdk.k01.FLICK
            r7.a = r5
            r8.getClass()
            java.lang.Object r8 = ads_mobile_sdk.t11.a(r8, r0, r7)
            if (r8 != r6) goto L70
            goto L7c
        L4a:
            int r0 = r7.f
            ads_mobile_sdk.cc0 r5 = r7.e
            if (r8 != r0) goto L60
            ads_mobile_sdk.t11 r8 = r5.j
            ads_mobile_sdk.k01 r0 = ads_mobile_sdk.k01.SHAKE
            r7.a = r4
            r8.getClass()
            java.lang.Object r8 = ads_mobile_sdk.t11.a(r8, r0, r7)
            if (r8 != r6) goto L70
            goto L7c
        L60:
            ads_mobile_sdk.t11 r8 = r5.j
            ads_mobile_sdk.k01 r0 = ads_mobile_sdk.k01.NONE
            r7.a = r3
            r8.getClass()
            java.lang.Object r8 = ads_mobile_sdk.t11.a(r8, r0, r7)
            if (r8 != r6) goto L70
            goto L7c
        L70:
            ads_mobile_sdk.cc0 r8 = r7.e
            r7.a = r2
            android.net.Uri r0 = ads_mobile_sdk.cc0.q
            java.lang.Object r7 = r8.a(r1, r7)
            if (r7 != r6) goto L7d
        L7c:
            return r6
        L7d:
            y44 r7 = defpackage.y44.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.rb0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
