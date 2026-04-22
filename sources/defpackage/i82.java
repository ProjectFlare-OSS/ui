package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class i82 {
    public final Context a;
    public final y72 b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public boolean h;
    public n82 i;
    public g82 j;
    public PopupWindow.OnDismissListener k;
    public int g = 8388611;
    public final h82 l = new h82(this);

    public i82(int i, int i2, y72 y72Var, Context context, View view, boolean z) {
        this.a = context;
        this.b = y72Var;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final g82 a() {
        g82 pq3Var;
        if (this.j == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (iMin >= dimensionPixelSize) {
                pq3Var = new i00(context2, this.f, this.d, this.e, this.c);
            } else {
                View view = this.f;
                pq3Var = new pq3(this.d, this.e, this.b, context2, view, this.c);
            }
            pq3Var.l(this.b);
            pq3Var.r(this.l);
            pq3Var.n(this.f);
            pq3Var.g(this.i);
            pq3Var.o(this.h);
            pq3Var.p(this.g);
            this.j = pq3Var;
        }
        return this.j;
    }

    public final boolean b() {
        g82 g82Var = this.j;
        return g82Var != null && g82Var.a();
    }

    public void c() {
        this.j = null;
        PopupWindow.OnDismissListener onDismissListener = this.k;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        g82 g82VarA = a();
        g82VarA.s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.g, this.f.getLayoutDirection()) & 7) == 5) {
                i -= this.f.getWidth();
            }
            g82VarA.q(i);
            g82VarA.t(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            g82VarA.a = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        g82VarA.f();
    }
}
