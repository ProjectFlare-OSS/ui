package defpackage;

import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class tc extends w92 implements mf3, vt1, a34, gn0 {
    public final eb p = new eb(2, this);
    public final /* synthetic */ ed q;

    public tc(ed edVar) {
        this.q = edVar;
    }

    @Override // defpackage.mf3
    public final void N(wf3 wf3Var) {
    }

    public final boolean Z(KeyEvent keyEvent) {
        k41 k41Var;
        int[] iArr = l41.a;
        long jA = jg0.a(keyEvent.getKeyCode());
        Integer num = null;
        int i = 1;
        if (hr1.a(jA, hr1.b)) {
            k41Var = new k41(2);
        } else if (hr1.a(jA, hr1.c)) {
            k41Var = new k41(1);
        } else if (hr1.a(jA, hr1.i)) {
            k41Var = new k41(keyEvent.isShiftPressed() ? 2 : 1);
        } else {
            k41Var = hr1.a(jA, hr1.g) ? new k41(4) : hr1.a(jA, hr1.f) ? new k41(3) : (hr1.a(jA, hr1.d) || hr1.a(jA, hr1.l)) ? new k41(5) : (hr1.a(jA, hr1.e) || hr1.a(jA, hr1.m)) ? new k41(6) : (hr1.a(jA, hr1.h) || hr1.a(jA, hr1.j) || hr1.a(jA, hr1.n)) ? new k41(7) : (hr1.a(jA, hr1.a) || hr1.a(jA, hr1.k)) ? new k41(8) : null;
        }
        if (k41Var != null) {
            int i2 = k41Var.a;
            if (rx.B(keyEvent) == 2) {
                ed edVar = this.q;
                ((xa0) edVar.getFocusOwner()).getClass();
                Boolean boolK = ((xa0) edVar.getFocusOwner()).k(i2, edVar.getEmbeddedViewFocusRect(), new eb(i, k41Var));
                if (boolK != null ? boolK.booleanValue() : true) {
                    return true;
                }
                if (i2 == 1 || i2 == 2) {
                    if (i2 == 5) {
                        num = 33;
                    } else if (i2 == 6) {
                        num = 130;
                    } else if (i2 == 3) {
                        num = 17;
                    } else if (i2 == 4) {
                        num = 66;
                    } else if (i2 == 1) {
                        num = 2;
                    } else if (i2 == 2) {
                        num = 1;
                    }
                    int iIntValue = num != null ? num.intValue() : 2;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View rootView = edVar.getRootView();
                    rootView.getClass();
                    View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, edVar.getView(), iIntValue);
                    if (viewFindNextFocus == null || viewFindNextFocus.equals(edVar)) {
                        return ((xa0) edVar.getFocusOwner()).n(i2);
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.a34
    public final Object c() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.vt1
    public final s02 l(t02 t02Var, p52 p52Var, long j) {
        rs2 rs2VarP = p52Var.p(j);
        return t02Var.l0(rs2VarP.b, rs2VarP.c, dw0.a, this.p, new sc(rs2VarP, 0));
    }
}
