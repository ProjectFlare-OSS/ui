package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class vu1 extends q74 {
    public final /* synthetic */ int k;
    public final SideSheetBehavior l;

    public /* synthetic */ vu1(SideSheetBehavior sideSheetBehavior, int i) {
        this.k = i;
        this.l = sideSheetBehavior;
    }

    @Override // defpackage.q74
    public final boolean B(float f) {
        switch (this.k) {
            case 0:
                if (f > 0.0f) {
                }
                break;
            default:
                if (f < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.q74
    public final boolean C(View view) {
        switch (this.k) {
            case 0:
                if (view.getRight() < (p() - q()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (p() + this.l.m) / 2) {
                }
                break;
        }
        return true;
    }

    @Override // defpackage.q74
    public final boolean D(float f, float f2) {
        switch (this.k) {
            case 0:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
            default:
                if (Math.abs(f) <= Math.abs(f2) || Math.abs(f) <= 500.0f) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.q74
    public final boolean W(View view, float f) {
        int i = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i) {
            case 0:
                if (Math.abs((f * sideSheetBehavior.k) + view.getLeft()) > 0.5f) {
                }
                break;
            default:
                if (Math.abs((f * sideSheetBehavior.k) + view.getRight()) > 0.5f) {
                }
                break;
        }
        return true;
    }

    @Override // defpackage.q74
    public final void a0(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        switch (this.k) {
            case 0:
                marginLayoutParams.leftMargin = i;
                break;
            default:
                marginLayoutParams.rightMargin = i;
                break;
        }
    }

    @Override // defpackage.q74
    public final void b0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        int i3 = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i3) {
            case 0:
                if (i <= sideSheetBehavior.m) {
                    marginLayoutParams.leftMargin = i2;
                }
                break;
            default:
                int i4 = sideSheetBehavior.m;
                if (i <= i4) {
                    marginLayoutParams.rightMargin = i4 - i;
                }
                break;
        }
    }

    @Override // defpackage.q74
    public final int d(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.q74
    public final float e(int i) {
        switch (this.k) {
            case 0:
                float fQ = q();
                return (i - fQ) / (p() - fQ);
            default:
                float f = this.l.m;
                return (f - i) / (f - p());
        }
    }

    @Override // defpackage.q74
    public final int o(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // defpackage.q74
    public final int p() {
        int i = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i) {
            case 0:
                return Math.max(0, sideSheetBehavior.n + sideSheetBehavior.o);
            default:
                return Math.max(0, (sideSheetBehavior.m - sideSheetBehavior.l) - sideSheetBehavior.o);
        }
    }

    @Override // defpackage.q74
    public final int q() {
        int i = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i) {
            case 0:
                return (-sideSheetBehavior.l) - sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    @Override // defpackage.q74
    public final int r() {
        int i = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i) {
            case 0:
                return sideSheetBehavior.o;
            default:
                return sideSheetBehavior.m;
        }
    }

    @Override // defpackage.q74
    public final int s() {
        switch (this.k) {
            case 0:
                return -this.l.l;
            default:
                return p();
        }
    }

    @Override // defpackage.q74
    public final int t(View view) {
        int i = this.k;
        SideSheetBehavior sideSheetBehavior = this.l;
        switch (i) {
            case 0:
                return view.getRight() + sideSheetBehavior.o;
            default:
                return view.getLeft() - sideSheetBehavior.o;
        }
    }

    @Override // defpackage.q74
    public final int u(CoordinatorLayout coordinatorLayout) {
        switch (this.k) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // defpackage.q74
    public final int y() {
        switch (this.k) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }
}
