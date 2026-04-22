package ads_mobile_sdk;

import android.content.Context;
import defpackage.yi4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a93 implements yi4 {
    public final Context a;
    public final x b;

    public a93(Context context, x xVar) {
        context.getClass();
        xVar.getClass();
        this.a = context;
        this.b = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0093 A[RETURN] */
    @Override // defpackage.yi4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(ads_mobile_sdk.bs0 r4, java.util.Map r5, defpackage.ee0 r6) throws java.lang.Throwable {
        /*
            r3 = this;
            fq1 r5 = new fq1
            r5.<init>()
            r0 = 2
            int[] r0 = new int[r0]
            r4.getLocationInWindow(r0)
            r1 = 0
            r1 = r0[r1]
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r1)
            java.lang.String r1 = "xInPixels"
            r5.u(r2, r1)
            r1 = 1
            r0 = r0[r1]
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            java.lang.String r0 = "yInPixels"
            r5.u(r1, r0)
            ads_mobile_sdk.x r0 = r3.b
            android.app.Activity r0 = r0.b()
            if (r0 == 0) goto L2e
            goto L30
        L2e:
            android.content.Context r0 = r3.a
        L30:
            int r3 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            java.lang.Class<android.view.WindowManager> r2 = android.view.WindowManager.class
            if (r3 < r1) goto L58
            java.lang.Object r3 = r0.getSystemService(r2)
            android.view.WindowManager r3 = (android.view.WindowManager) r3
            if (r3 == 0) goto L94
            android.view.WindowMetrics r3 = defpackage.xe4.i(r3)
            if (r3 != 0) goto L47
            goto L94
        L47:
            android.graphics.Rect r0 = defpackage.xe4.f(r3)
            int r0 = r0.width()
            android.graphics.Rect r3 = defpackage.xe4.f(r3)
            int r3 = r3.height()
            goto L75
        L58:
            android.util.DisplayMetrics r3 = new android.util.DisplayMetrics
            r3.<init>()
            java.lang.Object r0 = r0.getSystemService(r2)
            android.view.WindowManager r0 = (android.view.WindowManager) r0
            if (r0 == 0) goto L6a
            android.view.Display r0 = r0.getDefaultDisplay()
            goto L6b
        L6a:
            r0 = 0
        L6b:
            if (r0 != 0) goto L6e
            goto L94
        L6e:
            r0.getMetrics(r3)
            int r0 = r3.widthPixels
            int r3 = r3.heightPixels
        L75:
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            java.lang.String r0 = "windowWidthInPixels"
            r5.u(r1, r0)
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r3)
            java.lang.String r3 = "windowHeightInPixels"
            r5.u(r0, r3)
            java.lang.String r3 = "locationReady"
            java.lang.Object r3 = r4.a(r5, r3, r6)
            lf0 r4 = defpackage.lf0.a
            if (r3 != r4) goto L94
            return r3
        L94:
            y44 r3 = defpackage.y44.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.a93.a(ads_mobile_sdk.bs0, java.util.Map, ee0):java.lang.Object");
    }

    @Override // defpackage.yi4
    public final kq0 b() {
        return kq0.GMSG_VIEW_LOCATION;
    }
}
