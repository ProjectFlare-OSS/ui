package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bl implements View.OnTouchListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bl(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0094  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            r5 = this;
            int r0 = r5.a
            r1 = 1
            java.lang.Object r5 = r5.b
            r2 = 0
            switch(r0) {
                case 0: goto L79;
                case 1: goto L50;
                case 2: goto L41;
                case 3: goto L10;
                default: goto L9;
            }
        L9:
            ads_mobile_sdk.zl2 r5 = (ads_mobile_sdk.zl2) r5
            boolean r5 = ads_mobile_sdk.ox.a(r5, r6, r7)
            return r5
        L10:
            xt r5 = (defpackage.xt) r5
            int r6 = r7.getAction()
            if (r6 != 0) goto L40
            java.lang.Object r5 = r5.a
            l92 r5 = (defpackage.l92) r5
            if (r5 == 0) goto L40
            int r6 = r5.a
            switch(r6) {
                case 10: goto L32;
                default: goto L23;
            }
        L23:
            java.lang.Object r6 = r5.b
            com.tombayley.volumepanel.service.ui.panels.PanelMIUI r6 = (com.tombayley.volumepanel.service.ui.panels.PanelMIUI) r6
            r6.s(r2, r1)
            java.lang.Object r5 = r5.c
            xt r5 = (defpackage.xt) r5
            r5.a(r1)
            goto L40
        L32:
            java.lang.Object r6 = r5.b
            com.tombayley.volumepanel.service.ui.panels.PanelColorOs6 r6 = (com.tombayley.volumepanel.service.ui.panels.PanelColorOs6) r6
            r6.s(r2, r1)
            java.lang.Object r5 = r5.c
            xt r5 = (defpackage.xt) r5
            r5.a(r1)
        L40:
            return r2
        L41:
            mj2 r5 = (defpackage.mj2) r5
            int r6 = r7.getAction()
            r7 = 4
            if (r6 != r7) goto L4e
            r5.a(r2)
            goto L4f
        L4e:
            r1 = r2
        L4f:
            return r1
        L50:
            ds0 r5 = (defpackage.ds0) r5
            int r6 = r7.getAction()
            if (r6 != r1) goto L78
            long r6 = android.os.SystemClock.uptimeMillis()
            long r3 = r5.o
            long r6 = r6 - r3
            r3 = 0
            int r0 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r0 < 0) goto L6b
            r3 = 300(0x12c, double:1.48E-321)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L6d
        L6b:
            r5.m = r2
        L6d:
            r5.t()
            r5.m = r1
            long r6 = android.os.SystemClock.uptimeMillis()
            r5.o = r6
        L78:
            return r2
        L79:
            el r5 = (defpackage.el) r5
            android.view.ViewParent r6 = r6.getParent()
            r6.requestDisallowInterceptTouchEvent(r1)
            int r6 = r7.getAction()
            if (r6 == 0) goto L94
            if (r6 == r1) goto L91
            r7 = 2
            if (r6 == r7) goto L94
            r7 = 3
            if (r6 == r7) goto L91
            goto L96
        L91:
            r5.b = r1
            goto L96
        L94:
            r5.b = r2
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bl.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
