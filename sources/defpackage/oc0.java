package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc0 {
    public final ConstraintLayout a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public final /* synthetic */ ConstraintLayout h;

    public oc0(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.h = constraintLayout;
        this.a = constraintLayout2;
    }

    public static boolean a(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    public final void b(ad0 ad0Var, ps psVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        boolean z;
        int baseline;
        int i;
        ic0 ic0Var = ad0Var.J;
        ic0 ic0Var2 = ad0Var.H;
        if (ad0Var.f0 == 8) {
            psVar.e = 0;
            psVar.f = 0;
            psVar.g = 0;
            return;
        }
        if (ad0Var.S == null) {
            return;
        }
        jk3 jk3Var = ConstraintLayout.p;
        int i2 = psVar.a;
        int i3 = psVar.b;
        int i4 = psVar.c;
        int i5 = psVar.d;
        int i6 = this.b + this.c;
        int i7 = this.d;
        View view = ad0Var.e0;
        int iQ = nm4.q(i2);
        if (iQ == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i4, 1073741824);
        } else if (iQ == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
        } else if (iQ == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f, i7, -2);
            boolean z2 = ad0Var.r == 1;
            int i8 = psVar.j;
            if (i8 == 1 || i8 == 2) {
                boolean z3 = view.getMeasuredHeight() == ad0Var.i();
                if (psVar.j == 2 || !z2 || ((z2 && z3) || ad0Var.y())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ad0Var.o(), 1073741824);
                }
            }
        } else if (iQ != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i9 = this.f;
            int i10 = ic0Var2 != null ? ic0Var2.g : 0;
            if (ic0Var != null) {
                i10 += ic0Var.g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i9, i7 + i10, -1);
        }
        int iQ2 = nm4.q(i3);
        if (iQ2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        } else if (iQ2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
        } else if (iQ2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.g, i6, -2);
            boolean z4 = ad0Var.s == 1;
            int i11 = psVar.j;
            if (i11 == 1 || i11 == 2) {
                boolean z5 = view.getMeasuredWidth() == ad0Var.o();
                if (psVar.j == 2 || !z4 || ((z4 && z5) || ad0Var.z())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ad0Var.i(), 1073741824);
                }
            }
        } else if (iQ2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i12 = this.g;
            int i13 = ic0Var2 != null ? ad0Var.I.g : 0;
            if (ic0Var != null) {
                i13 += ad0Var.K.g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, i6 + i13, -1);
        }
        bd0 bd0Var = (bd0) ad0Var.S;
        ConstraintLayout constraintLayout = this.h;
        if (bd0Var != null && nl1.q(constraintLayout.i, 256) && view.getMeasuredWidth() == ad0Var.o() && view.getMeasuredWidth() < bd0Var.o() && view.getMeasuredHeight() == ad0Var.i() && view.getMeasuredHeight() < bd0Var.i() && view.getBaseline() == ad0Var.Z && !ad0Var.x() && a(ad0Var.F, iMakeMeasureSpec, ad0Var.o()) && a(ad0Var.G, iMakeMeasureSpec2, ad0Var.i())) {
            psVar.e = ad0Var.o();
            psVar.f = ad0Var.i();
            psVar.g = ad0Var.Z;
            return;
        }
        boolean z6 = i2 == 3;
        boolean z7 = i3 == 3;
        boolean z8 = i3 == 4 || i3 == 1;
        boolean z9 = i2 == 4 || i2 == 1;
        boolean z10 = z6 && ad0Var.V > 0.0f;
        boolean z11 = z7 && ad0Var.V > 0.0f;
        if (view == null) {
            return;
        }
        nc0 nc0Var = (nc0) view.getLayoutParams();
        int i14 = psVar.j;
        if (i14 != 1 && i14 != 2 && z6 && ad0Var.r == 0 && z7 && ad0Var.s == 0) {
            i = -1;
            z = false;
            baseline = 0;
            iMax2 = 0;
            iMax = 0;
        } else {
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            ad0Var.F = iMakeMeasureSpec;
            ad0Var.G = iMakeMeasureSpec2;
            ad0Var.g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i15 = ad0Var.u;
            iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = ad0Var.v;
            if (i16 > 0) {
                iMax = Math.min(i16, iMax);
            }
            int i17 = ad0Var.x;
            iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = iMakeMeasureSpec2;
            int i19 = ad0Var.y;
            if (i19 > 0) {
                iMax2 = Math.min(i19, iMax2);
            }
            if (!nl1.q(constraintLayout.i, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * ad0Var.V) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / ad0Var.V) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                baseline = baseline2;
                i = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                ad0Var.F = iMakeMeasureSpec;
                ad0Var.G = iMakeMeasureSpec3;
                z = false;
                ad0Var.g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        psVar.i = (iMax == psVar.c && iMax2 == psVar.d) ? z : true;
        boolean z13 = nc0Var.c0 ? true : z12;
        if (z13 && baseline != -1 && ad0Var.Z != baseline) {
            psVar.i = true;
        }
        psVar.e = iMax;
        psVar.f = iMax2;
        psVar.h = z13;
        psVar.g = baseline;
    }
}
