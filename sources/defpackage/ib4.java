package defpackage;

import android.view.View;
import androidx.recyclerview.widget.a;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ib4 extends a33 {
    public jb4 a;
    public final yn3 b = new yn3(this);
    public il2 c;
    public il2 d;
    public final /* synthetic */ ViewPager2 e;

    public ib4(ViewPager2 viewPager2) {
        this.e = viewPager2;
    }

    public static int b(View view, zu0 zu0Var) {
        return ((zu0Var.e(view) / 2) + zu0Var.g(view)) - ((zu0Var.n() / 2) + zu0Var.m());
    }

    public static View c(a aVar, zu0 zu0Var) {
        int iG = aVar.G();
        View view = null;
        if (iG == 0) {
            return null;
        }
        int iN = (zu0Var.n() / 2) + zu0Var.m();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = aVar.F(i2);
            int iAbs = Math.abs(((zu0Var.e(viewF) / 2) + zu0Var.g(viewF)) - iN);
            if (iAbs < i) {
                view = viewF;
                i = iAbs;
            }
        }
        return view;
    }

    public final int[] a(a aVar, View view) {
        int[] iArr = new int[2];
        if (aVar.o()) {
            iArr[0] = b(view, e(aVar));
        } else {
            iArr[0] = 0;
        }
        if (aVar.p()) {
            iArr[1] = b(view, f(aVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    public final View d(a aVar) {
        Object obj = this.e.n.b;
        if (aVar.p()) {
            return c(aVar, f(aVar));
        }
        if (aVar.o()) {
            return c(aVar, e(aVar));
        }
        return null;
    }

    public final zu0 e(a aVar) {
        il2 il2Var = this.d;
        if (il2Var == null || ((a) il2Var.b) != aVar) {
            this.d = new il2(aVar, 0);
        }
        return this.d;
    }

    public final zu0 f(a aVar) {
        il2 il2Var = this.c;
        if (il2Var == null || ((a) il2Var.b) != aVar) {
            this.c = new il2(aVar, 1);
        }
        return this.c;
    }

    public final void g() {
        a layoutManager;
        View viewD;
        jb4 jb4Var = this.a;
        if (jb4Var == null || (layoutManager = jb4Var.getLayoutManager()) == null || (viewD = d(layoutManager)) == null) {
            return;
        }
        int[] iArrA = a(layoutManager, viewD);
        int i = iArrA[0];
        if (i == 0 && iArrA[1] == 0) {
            return;
        }
        this.a.l0(i, iArrA[1], false);
    }
}
