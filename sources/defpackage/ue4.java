package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ue4 {
    public static final ue4 b;
    public final re4 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = qe4.s;
        } else if (i >= 30) {
            b = oe4.r;
        } else {
            b = re4.b;
        }
    }

    public ue4(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            this.a = new qe4(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new pe4(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new oe4(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new ne4(this, windowInsets);
        } else if (i >= 28) {
            this.a = new me4(this, windowInsets);
        } else {
            this.a = new le4(this, windowInsets);
        }
    }

    public static fl1 e(fl1 fl1Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, fl1Var.a - i);
        int iMax2 = Math.max(0, fl1Var.b - i2);
        int iMax3 = Math.max(0, fl1Var.c - i3);
        int iMax4 = Math.max(0, fl1Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? fl1Var : fl1.c(iMax, iMax2, iMax3, iMax4);
    }

    public static ue4 g(WindowInsets windowInsets, View view) {
        windowInsets.getClass();
        ue4 ue4Var = new ue4(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = s94.a;
            ue4 ue4VarA = k94.a(view);
            re4 re4Var = ue4Var.a;
            re4Var.r(ue4VarA);
            re4Var.d(view.getRootView());
            re4Var.t(view.getWindowSystemUiVisibility());
        }
        return ue4Var;
    }

    public final int a() {
        return this.a.k().d;
    }

    public final int b() {
        return this.a.k().a;
    }

    public final int c() {
        return this.a.k().c;
    }

    public final int d() {
        return this.a.k().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ue4) {
            return Objects.equals(this.a, ((ue4) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        re4 re4Var = this.a;
        if (re4Var instanceof ke4) {
            return ((ke4) re4Var).c;
        }
        return null;
    }

    public final int hashCode() {
        re4 re4Var = this.a;
        if (re4Var == null) {
            return 0;
        }
        return re4Var.hashCode();
    }

    public ue4() {
        this.a = new re4(this);
    }
}
