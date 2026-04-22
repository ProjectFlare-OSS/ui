package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hv extends ll0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ me0 f;

    public /* synthetic */ hv(me0 me0Var, int i) {
        this.e = i;
        this.f = me0Var;
    }

    @Override // defpackage.ll0
    public final void G(int i) {
        int i2 = this.e;
        me0 me0Var = this.f;
        switch (i2) {
            case 0:
                if (i == 1) {
                    BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) me0Var;
                    if (bottomSheetBehavior.L) {
                        bottomSheetBehavior.N(1);
                    }
                }
                break;
            default:
                if (i == 1) {
                    SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) me0Var;
                    if (sideSheetBehavior.g) {
                        sideSheetBehavior.x(1);
                    }
                }
                break;
        }
    }

    @Override // defpackage.ll0
    public final void H(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3 = this.e;
        me0 me0Var = this.f;
        switch (i3) {
            case 0:
                ((BottomSheetBehavior) me0Var).A(i2);
                return;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) me0Var;
                WeakReference weakReference = sideSheetBehavior.q;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                    sideSheetBehavior.a.b0(marginLayoutParams, view.getLeft(), view.getRight());
                    view2.setLayoutParams(marginLayoutParams);
                }
                LinkedHashSet linkedHashSet = sideSheetBehavior.v;
                if (linkedHashSet.isEmpty()) {
                    return;
                }
                sideSheetBehavior.a.e(i);
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw pk4.i(it);
                }
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    @Override // defpackage.ll0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I(android.view.View r7, float r8, float r9) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv.I(android.view.View, float, float):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    @Override // defpackage.ll0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean P(android.view.View r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.e
            r1 = 1
            me0 r4 = r4.f
            r2 = 0
            switch(r0) {
                case 0: goto L1d;
                default: goto L9;
            }
        L9:
            com.google.android.material.sidesheet.SideSheetBehavior r4 = (com.google.android.material.sidesheet.SideSheetBehavior) r4
            int r6 = r4.h
            if (r6 != r1) goto L10
            goto L1b
        L10:
            java.lang.ref.WeakReference r4 = r4.p
            if (r4 == 0) goto L1b
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L1b
            goto L1c
        L1b:
            r1 = r2
        L1c:
            return r1
        L1d:
            com.google.android.material.bottomsheet.BottomSheetBehavior r4 = (com.google.android.material.bottomsheet.BottomSheetBehavior) r4
            int r0 = r4.O
            if (r0 != r1) goto L24
            goto L6e
        L24:
            boolean r3 = r4.f0
            if (r3 == 0) goto L29
            goto L6e
        L29:
            r3 = 3
            if (r0 != r3) goto L60
            int r0 = r4.c0
            if (r0 != r6) goto L60
            boolean r6 = r4.e
            r0 = 0
            if (r6 == 0) goto L41
            java.lang.ref.WeakReference r6 = r4.e0
            if (r6 == 0) goto L56
            java.lang.Object r6 = r6.get()
            r0 = r6
            android.view.View r0 = (android.view.View) r0
            goto L56
        L41:
            java.util.ArrayList r6 = r4.Y
            boolean r3 = r6.isEmpty()
            if (r3 != 0) goto L56
            java.lang.Object r6 = r6.get(r2)
            java.lang.ref.WeakReference r6 = (java.lang.ref.WeakReference) r6
            java.lang.Object r6 = r6.get()
            r0 = r6
            android.view.View r0 = (android.view.View) r0
        L56:
            if (r0 == 0) goto L60
            r6 = -1
            boolean r6 = r0.canScrollVertically(r6)
            if (r6 == 0) goto L60
            goto L6e
        L60:
            android.os.SystemClock.uptimeMillis()
            java.lang.ref.WeakReference r4 = r4.X
            if (r4 == 0) goto L6e
            java.lang.Object r4 = r4.get()
            if (r4 != r5) goto L6e
            goto L6f
        L6e:
            r1 = r2
        L6f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hv.P(android.view.View, int):boolean");
    }

    @Override // defpackage.ll0
    public final int k(View view, int i) {
        switch (this.e) {
            case 0:
                return view.getLeft();
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f;
                return a74.h(i, sideSheetBehavior.a.s(), sideSheetBehavior.a.r());
        }
    }

    @Override // defpackage.ll0
    public final int l(View view, int i) {
        switch (this.e) {
            case 0:
                return a74.h(i, ((BottomSheetBehavior) this.f).E(), z());
            default:
                return view.getTop();
        }
    }

    @Override // defpackage.ll0
    public int y(View view) {
        switch (this.e) {
            case 1:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f;
                return sideSheetBehavior.l + sideSheetBehavior.o;
            default:
                return super.y(view);
        }
    }

    @Override // defpackage.ll0
    public int z() {
        switch (this.e) {
            case 0:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f;
                return bottomSheetBehavior.J ? bottomSheetBehavior.W : bottomSheetBehavior.H;
            default:
                return super.z();
        }
    }
}
