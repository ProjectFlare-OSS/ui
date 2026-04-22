package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oj0 extends h52 {
    public final RectF s;

    public oj0(oj0 oj0Var) {
        super(oj0Var);
        this.s = oj0Var.s;
    }

    @Override // defpackage.h52, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        pj0 pj0Var = new pj0(this);
        pj0Var.H = this;
        pj0Var.invalidateSelf();
        return pj0Var;
    }

    public oj0(oi3 oi3Var, RectF rectF) {
        super(oi3Var);
        this.s = rectF;
    }
}
