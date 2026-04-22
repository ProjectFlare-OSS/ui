package defpackage;

import android.view.VelocityTracker;
import android.view.View;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce1 extends ab4 {
    public rc0 c;
    public OverScroller d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public VelocityTracker i;

    public final void A(CoordinatorLayout coordinatorLayout, View view, int i) {
        z(coordinatorLayout, view, i, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b4  */
    @Override // defpackage.me0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean k(androidx.coordinatorlayout.widget.CoordinatorLayout r8, android.view.View r9, android.view.MotionEvent r10) {
        /*
            r7 = this;
            int r0 = r7.h
            if (r0 >= 0) goto L12
            android.content.Context r0 = r8.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            r7.h = r0
        L12:
            int r0 = r10.getActionMasked()
            r1 = 2
            r2 = 1
            r3 = -1
            r4 = 0
            if (r0 != r1) goto L42
            boolean r0 = r7.e
            if (r0 == 0) goto L42
            int r0 = r7.f
            if (r0 != r3) goto L26
            goto Lb7
        L26:
            int r0 = r10.findPointerIndex(r0)
            if (r0 != r3) goto L2e
            goto Lb7
        L2e:
            float r0 = r10.getY(r0)
            int r0 = (int) r0
            int r1 = r7.g
            int r1 = r0 - r1
            int r1 = java.lang.Math.abs(r1)
            int r5 = r7.h
            if (r1 <= r5) goto L42
            r7.g = r0
            return r2
        L42:
            int r0 = r10.getActionMasked()
            if (r0 != 0) goto Lb0
            r7.f = r3
            float r0 = r10.getX()
            int r0 = (int) r0
            float r1 = r10.getY()
            int r1 = (int) r1
            r5 = r7
            com.google.android.material.appbar.AppBarLayout$BaseBehavior r5 = (com.google.android.material.appbar.AppBarLayout.BaseBehavior) r5
            r6 = r9
            com.google.android.material.appbar.AppBarLayout r6 = (com.google.android.material.appbar.AppBarLayout) r6
            dl r6 = r5.o
            if (r6 == 0) goto L63
            el r3 = r6.a
            boolean r3 = r3.b
            goto L7f
        L63:
            java.lang.ref.WeakReference r5 = r5.n
            if (r5 == 0) goto L7e
            java.lang.Object r5 = r5.get()
            android.view.View r5 = (android.view.View) r5
            if (r5 == 0) goto L7c
            boolean r6 = r5.isShown()
            if (r6 == 0) goto L7c
            boolean r3 = r5.canScrollVertically(r3)
            if (r3 != 0) goto L7c
            goto L7e
        L7c:
            r3 = r4
            goto L7f
        L7e:
            r3 = r2
        L7f:
            if (r3 == 0) goto L89
            boolean r8 = r8.p(r9, r0, r1)
            if (r8 == 0) goto L89
            r8 = r2
            goto L8a
        L89:
            r8 = r4
        L8a:
            r7.e = r8
            if (r8 == 0) goto Lb0
            r7.g = r1
            int r8 = r10.getPointerId(r4)
            r7.f = r8
            android.view.VelocityTracker r8 = r7.i
            if (r8 != 0) goto La0
            android.view.VelocityTracker r8 = android.view.VelocityTracker.obtain()
            r7.i = r8
        La0:
            android.widget.OverScroller r8 = r7.d
            if (r8 == 0) goto Lb0
            boolean r8 = r8.isFinished()
            if (r8 != 0) goto Lb0
            android.widget.OverScroller r7 = r7.d
            r7.abortAnimation()
            return r2
        Lb0:
            android.view.VelocityTracker r7 = r7.i
            if (r7 == 0) goto Lb7
            r7.addMovement(r10)
        Lb7:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce1.k(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0104 A[ADDED_TO_REGION] */
    @Override // defpackage.me0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(androidx.coordinatorlayout.widget.CoordinatorLayout r21, android.view.View r22, android.view.MotionEvent r23) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce1.v(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    public abstract int y();

    public abstract int z(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3);
}
