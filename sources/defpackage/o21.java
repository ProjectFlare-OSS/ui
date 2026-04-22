package defpackage;

import com.google.android.flexbox.FlexboxLayoutManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class o21 {
    public int a;
    public int b;
    public int c;
    public int d = 0;
    public boolean e;
    public boolean f;
    public boolean g;
    public final /* synthetic */ FlexboxLayoutManager h;

    public o21(FlexboxLayoutManager flexboxLayoutManager) {
        this.h = flexboxLayoutManager;
    }

    public static void a(o21 o21Var) {
        FlexboxLayoutManager flexboxLayoutManager = o21Var.h;
        if (!flexboxLayoutManager.j() && flexboxLayoutManager.t) {
            o21Var.c = o21Var.e ? flexboxLayoutManager.B.i() : flexboxLayoutManager.n - flexboxLayoutManager.B.m();
            return;
        }
        boolean z = o21Var.e;
        zu0 zu0Var = flexboxLayoutManager.B;
        o21Var.c = z ? zu0Var.i() : zu0Var.m();
    }

    public static void b(o21 o21Var) {
        o21Var.a = -1;
        o21Var.b = -1;
        o21Var.c = Integer.MIN_VALUE;
        o21Var.f = false;
        o21Var.g = false;
        FlexboxLayoutManager flexboxLayoutManager = o21Var.h;
        boolean zJ = flexboxLayoutManager.j();
        int i = flexboxLayoutManager.q;
        if (zJ) {
            if (i == 0) {
                o21Var.e = flexboxLayoutManager.p == 1;
                return;
            } else {
                o21Var.e = i == 2;
                return;
            }
        }
        if (i == 0) {
            o21Var.e = flexboxLayoutManager.p == 3;
        } else {
            o21Var.e = i == 2;
        }
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.a + ", mFlexLinePosition=" + this.b + ", mCoordinate=" + this.c + ", mPerpendicularCoordinate=" + this.d + ", mLayoutFromEnd=" + this.e + ", mValid=" + this.f + ", mAssignedFromSavedState=" + this.g + '}';
    }
}
