package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ww1 {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public List k;
    public boolean l;

    public final void a(View view) {
        int iD;
        int size = this.k.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((o33) this.k.get(i2)).a;
            y23 y23Var = (y23) view3.getLayoutParams();
            if (view3 != view && !y23Var.a.j() && (iD = (y23Var.a.d() - this.d) * this.e) >= 0 && iD < i) {
                view2 = view3;
                if (iD == 0) {
                    break;
                } else {
                    i = iD;
                }
            }
        }
        if (view2 == null) {
            this.d = -1;
        } else {
            this.d = ((y23) view2.getLayoutParams()).a.d();
        }
    }

    public final View b(f33 f33Var) {
        List list = this.k;
        if (list == null) {
            View viewD = f33Var.d(this.d);
            this.d += this.e;
            return viewD;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            View view = ((o33) this.k.get(i)).a;
            y23 y23Var = (y23) view.getLayoutParams();
            if (!y23Var.a.j() && this.d == y23Var.a.d()) {
                a(view);
                return view;
            }
        }
        return null;
    }
}
