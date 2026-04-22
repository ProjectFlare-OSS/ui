package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ec extends hp implements n41 {
    public final gj2 a;
    public final rf3 b;
    public final ed c;
    public final h23 d;
    public final String e;
    public final AutofillId f;
    public final tb2 g;
    public boolean h;

    public ec(gj2 gj2Var, rf3 rf3Var, ed edVar, h23 h23Var, String str) {
        this.a = gj2Var;
        this.b = rf3Var;
        this.c = edVar;
        this.d = h23Var;
        this.e = str;
        new Rect();
        edVar.setImportantForAutofill(1);
        t3 t3VarW = qg0.w(edVar);
        AutofillId autofillIdF = t3VarW != null ? ep.f(t3VarW.a) : null;
        if (autofillIdF == null) {
            throw nm4.g("Required value was null.");
        }
        this.f = autofillIdF;
        this.g = new tb2();
    }

    @Override // defpackage.n41
    public final void a(v41 v41Var, v41 v41Var2) {
        du1 du1VarX;
        kf3 kf3VarS;
        du1 du1VarX2;
        kf3 kf3VarS2;
        if (v41Var != null && (du1VarX2 = jg0.x(v41Var)) != null && (kf3VarS2 = du1VarX2.s()) != null) {
            lc2 lc2Var = kf3VarS2.a;
            if (lc2Var.b(jf3.f) || lc2Var.b(jf3.g)) {
                ((AutofillManager) this.a.a).notifyViewExited(this.c, du1VarX2.c);
            }
        }
        if (v41Var2 == null || (du1VarX = jg0.x(v41Var2)) == null || (kf3VarS = du1VarX.s()) == null) {
            return;
        }
        lc2 lc2Var2 = kf3VarS.a;
        if (lc2Var2.b(jf3.f) || lc2Var2.b(jf3.g)) {
            int i = du1VarX.c;
            this.d.a.z(i, new dc(this, i));
        }
    }
}
