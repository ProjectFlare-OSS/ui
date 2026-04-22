package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class j90 extends i0 {
    public final cq2 i;
    public boolean j;

    public j90(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        ne neVar = new ne(8, this);
        addOnAttachStateChangeListener(neVar);
        t94 t94Var = new t94(this);
        d55.t(this).a.add(t94Var);
        this.e = new s13(this, neVar, t94Var, 1);
        this.i = sg0.L(null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // defpackage.i0
    public final void a(q90 q90Var, int i) {
        q90Var.O(420213850);
        int i2 = (q90Var.d(this) ? 4 : 2) | i;
        if (q90Var.G(i2 & 1, (i2 & 3) != 2)) {
            e91 e91Var = (e91) this.i.getValue();
            if (e91Var == null) {
                q90Var.N(-1238823553);
            } else {
                q90Var.N(98585282);
                e91Var.invoke(q90Var, 0);
            }
            q90Var.l(false);
        } else {
            q90Var.J();
        }
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new h0(this, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return j90.class.getName();
    }

    @Override // defpackage.i0
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.j;
    }

    public final void setContent(e91 e91Var) {
        this.j = true;
        this.i.setValue(e91Var);
        if (isAttachedToWindow()) {
            if (this.d != null || isAttachedToWindow()) {
                d();
            } else {
                xw.p("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
            }
        }
    }
}
