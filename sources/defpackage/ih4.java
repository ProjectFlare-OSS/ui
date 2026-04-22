package defpackage;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ih4 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.ah4 a(defpackage.i0 r6, defpackage.v90 r7, defpackage.z80 r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = defpackage.fb1.a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L43
            r0 = 6
            lx r0 = defpackage.nl1.a(r2, r0, r3)
            aw3 r2 = defpackage.nf.m
            java.lang.Object r2 = r2.getValue()
            ye0 r2 = (defpackage.ye0) r2
            ce0 r2 = defpackage.wx4.e(r2)
            c0 r4 = new c0
            r5 = 8
            r4.<init>(r0, r3, r5)
            r5 = 3
            defpackage.mk5.T(r2, r3, r4, r5)
            eb r2 = new eb
            r4 = 10
            r2.<init>(r4, r0)
            java.lang.Object r0 = defpackage.fo3.c
            monitor-enter(r0)
            java.util.List r4 = defpackage.fo3.i     // Catch: java.lang.Throwable -> L40
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> L40
            java.util.ArrayList r2 = defpackage.l50.Y(r4, r2)     // Catch: java.lang.Throwable -> L40
            defpackage.fo3.i = r2     // Catch: java.lang.Throwable -> L40
            monitor-exit(r0)
            defpackage.fo3.a()
            goto L43
        L40:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L43:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L56
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof defpackage.ed
            if (r1 == 0) goto L54
            ed r0 = (defpackage.ed) r0
            goto L5a
        L54:
            r0 = r3
            goto L5a
        L56:
            r6.removeAllViews()
            goto L54
        L5a:
            if (r0 != 0) goto L72
            ed r0 = new ed
            android.content.Context r1 = r6.getContext()
            ye0 r2 = r7.h()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = defpackage.ih4.a
            r6.addView(r1, r2)
        L72:
            android.view.View r6 = r0.getView()
            r1 = 2131362839(0x7f0a0417, float:1.834547E38)
            java.lang.Object r6 = r6.getTag(r1)
            boolean r2 = r6 instanceof defpackage.ah4
            if (r2 == 0) goto L84
            r3 = r6
            ah4 r3 = (defpackage.ah4) r3
        L84:
            if (r3 != 0) goto La0
            ah4 r3 = new ah4
            x24 r6 = new x24
            du1 r2 = r0.getRoot()
            r6.<init>(r2)
            ca0 r2 = new ca0
            r2.<init>(r7, r6)
            r3.<init>(r0, r2)
            android.view.View r6 = r0.getView()
            r6.setTag(r1, r3)
        La0:
            r3.f(r8)
            ye0 r6 = r0.getCoroutineContext()
            ye0 r8 = r7.h()
            boolean r6 = defpackage.um1.d(r6, r8)
            if (r6 != 0) goto Lb8
            ye0 r6 = r7.h()
            r0.setCoroutineContext(r6)
        Lb8:
            hh4 r6 = new hh4
            r6.<init>(r7)
            r0.setFrameEndScheduler$ui(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih4.a(i0, v90, z80):ah4");
    }
}
