package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class wn3 extends ks {
    public static final int[] C = {R.attr.snackbarButtonStyle, R.attr.snackbarTextViewStyle};
    public final AccessibilityManager A;
    public boolean B;

    public wn3(Context context, ViewGroup viewGroup, SnackbarContentLayout snackbarContentLayout, SnackbarContentLayout snackbarContentLayout2) {
        super(context, viewGroup, snackbarContentLayout, snackbarContentLayout2);
        this.A = (AccessibilityManager) viewGroup.getContext().getSystemService("accessibility");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x002c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x002a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[LOOP:0: B:3:0x0002->B:35:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.wn3 f(android.view.View r7, java.lang.CharSequence r8, int r9) {
        /*
            r0 = 0
            r1 = r0
        L2:
            boolean r2 = r7 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout
            if (r2 == 0) goto L9
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L2d
        L9:
            boolean r2 = r7 instanceof android.widget.FrameLayout
            if (r2 == 0) goto L1c
            int r1 = r7.getId()
            r2 = 16908290(0x1020002, float:2.3877235E-38)
            if (r1 != r2) goto L19
            android.view.ViewGroup r7 = (android.view.ViewGroup) r7
            goto L2d
        L19:
            r1 = r7
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
        L1c:
            if (r7 == 0) goto L2a
            android.view.ViewParent r7 = r7.getParent()
            boolean r2 = r7 instanceof android.view.View
            if (r2 == 0) goto L29
            android.view.View r7 = (android.view.View) r7
            goto L2a
        L29:
            r7 = r0
        L2a:
            if (r7 != 0) goto L2
            r7 = r1
        L2d:
            if (r7 == 0) goto L73
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            int[] r2 = defpackage.wn3.C
            android.content.res.TypedArray r2 = r0.obtainStyledAttributes(r2)
            r3 = 0
            r4 = -1
            int r5 = r2.getResourceId(r3, r4)
            r6 = 1
            int r6 = r2.getResourceId(r6, r4)
            r2.recycle()
            if (r5 == r4) goto L53
            if (r6 == r4) goto L53
            r2 = 2131558568(0x7f0d00a8, float:1.8742455E38)
            goto L56
        L53:
            r2 = 2131558461(0x7f0d003d, float:1.8742238E38)
        L56:
            android.view.View r1 = r1.inflate(r2, r7, r3)
            com.google.android.material.snackbar.SnackbarContentLayout r1 = (com.google.android.material.snackbar.SnackbarContentLayout) r1
            wn3 r2 = new wn3
            r2.<init>(r0, r7, r1, r1)
            js r7 = r2.i
            android.view.View r7 = r7.getChildAt(r3)
            com.google.android.material.snackbar.SnackbarContentLayout r7 = (com.google.android.material.snackbar.SnackbarContentLayout) r7
            android.widget.TextView r7 = r7.getMessageView()
            r7.setText(r8)
            r2.k = r9
            return r2
        L73:
            java.lang.String r7 = "No suitable parent found from the given view. Please provide a valid view."
            defpackage.xw.l(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn3.f(android.view.View, java.lang.CharSequence, int):wn3");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g() {
        /*
            r9 = this;
            o14 r0 = defpackage.o14.A()
            android.view.accessibility.AccessibilityManager r1 = r9.A
            int r2 = r9.k
            r3 = 0
            r4 = 4
            r5 = -2
            if (r2 != r5) goto Lf
        Ld:
            r2 = r5
            goto L2c
        Lf:
            int r6 = android.os.Build.VERSION.SDK_INT
            boolean r7 = r9.B
            r8 = 29
            if (r6 < r8) goto L23
            if (r7 == 0) goto L1b
            r5 = r4
            goto L1c
        L1b:
            r5 = r3
        L1c:
            r5 = r5 | 3
            int r2 = defpackage.ie1.c(r1, r2, r5)
            goto L2c
        L23:
            if (r7 == 0) goto L2c
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L2c
            goto Ld
        L2c:
            hs r9 = r9.t
            java.lang.Object r1 = r0.b
            monitor-enter(r1)
            boolean r5 = r0.C(r9)     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L4f
            java.lang.Object r9 = r0.d     // Catch: java.lang.Throwable -> L4d
            xn3 r9 = (defpackage.xn3) r9     // Catch: java.lang.Throwable -> L4d
            r9.b = r2     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r2 = r0.c     // Catch: java.lang.Throwable -> L4d
            android.os.Handler r2 = (android.os.Handler) r2     // Catch: java.lang.Throwable -> L4d
            r2.removeCallbacksAndMessages(r9)     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r9 = r0.d     // Catch: java.lang.Throwable -> L4d
            xn3 r9 = (defpackage.xn3) r9     // Catch: java.lang.Throwable -> L4d
            r0.L(r9)     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4d
            return
        L4d:
            r9 = move-exception
            goto L84
        L4f:
            java.lang.Object r5 = r0.e     // Catch: java.lang.Throwable -> L4d
            xn3 r5 = (defpackage.xn3) r5     // Catch: java.lang.Throwable -> L4d
            if (r5 == 0) goto L5e
            java.lang.ref.WeakReference r5 = r5.a     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r5 = r5.get()     // Catch: java.lang.Throwable -> L4d
            if (r5 != r9) goto L5e
            r3 = 1
        L5e:
            if (r3 == 0) goto L67
            java.lang.Object r9 = r0.e     // Catch: java.lang.Throwable -> L4d
            xn3 r9 = (defpackage.xn3) r9     // Catch: java.lang.Throwable -> L4d
            r9.b = r2     // Catch: java.lang.Throwable -> L4d
            goto L6e
        L67:
            xn3 r3 = new xn3     // Catch: java.lang.Throwable -> L4d
            r3.<init>(r2, r9)     // Catch: java.lang.Throwable -> L4d
            r0.e = r3     // Catch: java.lang.Throwable -> L4d
        L6e:
            java.lang.Object r9 = r0.d     // Catch: java.lang.Throwable -> L4d
            xn3 r9 = (defpackage.xn3) r9     // Catch: java.lang.Throwable -> L4d
            if (r9 == 0) goto L7c
            boolean r9 = r0.o(r9, r4)     // Catch: java.lang.Throwable -> L4d
            if (r9 == 0) goto L7c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4d
            return
        L7c:
            r9 = 0
            r0.d = r9     // Catch: java.lang.Throwable -> L4d
            r0.R()     // Catch: java.lang.Throwable -> L4d
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4d
            return
        L84:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L4d
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn3.g():void");
    }
}
