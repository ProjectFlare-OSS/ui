package ads_mobile_sdk;

import android.view.View;
import defpackage.dv3;
import defpackage.y44;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qk0 extends dv3 implements defpackage.e91 {
    public int a;
    public final /* synthetic */ rk0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ WeakReference d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk0(rk0 rk0Var, View view, WeakReference weakReference, defpackage.ee0 ee0Var) {
        super(2, ee0Var);
        this.b = rk0Var;
        this.c = view;
        this.d = weakReference;
    }

    @Override // defpackage.yq
    public final defpackage.ee0 create(Object obj, defpackage.ee0 ee0Var) {
        return new qk0(this.b, this.c, this.d, ee0Var);
    }

    @Override // defpackage.e91
    public final Object invoke(Object obj, Object obj2) {
        return ((qk0) create((defpackage.kf0) obj, (defpackage.ee0) obj2)).invokeSuspend(y44.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (r0.a(r6, r3, (java.lang.String) null, r5) == r4) goto L19;
     */
    @Override // defpackage.yq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            int r0 = r5.a
            r1 = 0
            r2 = 2
            r3 = 1
            lf0 r4 = defpackage.lf0.a
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            defpackage.wx4.L(r6)
            goto L4e
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            return r1
        L17:
            defpackage.wx4.L(r6)
            goto L2d
        L1b:
            defpackage.wx4.L(r6)
            ads_mobile_sdk.rk0 r6 = r5.b
            ads_mobile_sdk.mz1 r6 = r6.s
            android.view.View r0 = r5.c
            r5.a = r3
            java.lang.Object r6 = r6.a(r0, r5)
            if (r6 != r4) goto L2d
            goto L4d
        L2d:
            java.lang.ref.WeakReference r6 = r5.d
            java.lang.Object r6 = r6.get()
            yx4 r6 = (defpackage.yx4) r6
            if (r6 == 0) goto L4e
            ads_mobile_sdk.xn1 r6 = (ads_mobile_sdk.xn1) r6
            android.widget.FrameLayout r6 = r6.d()
            if (r6 == 0) goto L4e
            ads_mobile_sdk.rk0 r0 = r5.b
            ads_mobile_sdk.mz1 r0 = r0.s
            ads_mobile_sdk.om0 r3 = ads_mobile_sdk.om0.OTHER
            r5.a = r2
            java.lang.Object r5 = r0.a(r6, r3, r1, r5)
            if (r5 != r4) goto L4e
        L4d:
            return r4
        L4e:
            y44 r5 = defpackage.y44.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.qk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
