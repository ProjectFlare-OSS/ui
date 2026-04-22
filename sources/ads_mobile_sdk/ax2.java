package ads_mobile_sdk;

import defpackage.cw0;
import defpackage.ev4;
import defpackage.gm4;
import defpackage.i04;
import defpackage.zi4;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ax2 extends lz0 implements zi4 {
    public ev4 c;

    public /* synthetic */ ax2() {
        this(null);
    }

    @Override // defpackage.zi4
    public final Object a(defpackage.ee0 ee0Var) {
        iq0 iq0Var = iq0.CUI_NAME_SIGNAL;
        WeakHashMap weakHashMap = c33.a;
        p23 p23VarA = c33.a(iq0Var, cw0.a, true);
        try {
            c33.a().e().t = new ps2(a(), hq0.CACHED, 4);
            ev4 ev4Var = this.c;
            if (ev4Var == null) {
                defpackage.um1.w("result");
                throw null;
            }
            if (ev4Var instanceof ip0) {
                r33.a((ip0) ev4Var, false);
            }
            defpackage.t83.g(p23VarA, null);
            return ev4Var;
        } catch (Throwable th) {
            try {
                p23VarA.b(th);
                if (th instanceof gm4) {
                    throw th;
                }
                p23VarA.a(th);
                if (th instanceof i04) {
                    throw new xq0(th);
                }
                if (th instanceof CancellationException) {
                    throw new vo0(th);
                }
                if (th instanceof tp0) {
                    throw th;
                }
                throw new bp0(th);
            } finally {
            }
        }
    }

    @Override // ads_mobile_sdk.lz0
    public final Object e(defpackage.ee0 ee0Var) {
        return a(this, ee0Var);
    }

    public ax2(iq0 iq0Var) {
        super(iq0Var, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(ads_mobile_sdk.ax2 r4, defpackage.ee0 r5) throws java.lang.Throwable {
        /*
            boolean r0 = r5 instanceof ads_mobile_sdk.zw2
            if (r0 == 0) goto L13
            r0 = r5
            ads_mobile_sdk.zw2 r0 = (ads_mobile_sdk.zw2) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ads_mobile_sdk.zw2 r0 = new ads_mobile_sdk.zw2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.b
            int r1 = r0.d
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ads_mobile_sdk.ax2 r4 = r0.a
            defpackage.wx4.L(r5)
            goto L3e
        L27:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L2e:
            defpackage.wx4.L(r5)
            r0.a = r4
            r0.d = r2
            java.lang.Object r5 = r4.c(r0)
            lf0 r0 = defpackage.lf0.a
            if (r5 != r0) goto L3e
            return r0
        L3e:
            ev4 r5 = (defpackage.ev4) r5
            r4.c = r5
            ads_mobile_sdk.op0 r4 = new ads_mobile_sdk.op0
            y44 r5 = defpackage.y44.a
            r4.<init>(r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.ax2.a(ads_mobile_sdk.ax2, ee0):java.lang.Object");
    }
}
