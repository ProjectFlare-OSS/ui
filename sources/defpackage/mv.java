package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class mv extends iv {
    public final Boolean a;
    public final ue4 b;
    public Window c;
    public boolean d;

    public mv(View view, ue4 ue4Var) {
        this.b = ue4Var;
        j52 j52Var = BottomSheetBehavior.C(view).j;
        ColorStateList backgroundTintList = j52Var != null ? j52Var.b.c : view.getBackgroundTintList();
        boolean z = false;
        if (backgroundTintList != null) {
            int defaultColor = backgroundTintList.getDefaultColor();
            if (defaultColor != 0 && x60.c(defaultColor) > 0.5d) {
                z = true;
            }
            this.a = Boolean.valueOf(z);
            return;
        }
        ColorStateList colorStateListN = q74.n(view.getBackground());
        Integer numValueOf = colorStateListN != null ? Integer.valueOf(colorStateListN.getDefaultColor()) : null;
        if (numValueOf == null) {
            this.a = null;
            return;
        }
        int iIntValue = numValueOf.intValue();
        if (iIntValue != 0 && x60.c(iIntValue) > 0.5d) {
            z = true;
        }
        this.a = Boolean.valueOf(z);
    }

    @Override // defpackage.iv
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.iv
    public final void b(View view) {
        d(view);
    }

    @Override // defpackage.iv
    public final void c(View view, int i) {
        d(view);
    }

    public final void d(View view) {
        int top = view.getTop();
        ue4 ue4Var = this.b;
        if (top < ue4Var.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                boolean zBooleanValue = bool == null ? this.d : bool.booleanValue();
                gj2 gj2Var = new gj2(window.getDecorView());
                int i = Build.VERSION.SDK_INT;
                (i >= 35 ? new ze4(window, gj2Var) : i >= 30 ? new ye4(window, gj2Var) : i >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var)).g0(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), ue4Var.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z = this.d;
                gj2 gj2Var2 = new gj2(window2.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                (i2 >= 35 ? new ze4(window2, gj2Var2) : i2 >= 30 ? new ye4(window2, gj2Var2) : i2 >= 26 ? new we4(window2, gj2Var2) : new ve4(window2, gj2Var2)).g0(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            gj2 gj2Var = new gj2(window.getDecorView());
            int i = Build.VERSION.SDK_INT;
            this.d = (i >= 35 ? new ze4(window, gj2Var) : i >= 30 ? new ye4(window, gj2Var) : i >= 26 ? new we4(window, gj2Var) : new ve4(window, gj2Var)).M();
        }
    }
}
