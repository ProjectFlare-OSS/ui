package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ne4 extends me4 {
    public fl1 o;
    public fl1 p;
    public fl1 q;

    public ne4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override // defpackage.re4
    public fl1 h() {
        if (this.p == null) {
            this.p = fl1.d(this.c.getMandatorySystemGestureInsets());
        }
        return this.p;
    }

    @Override // defpackage.re4
    public fl1 j() {
        if (this.o == null) {
            this.o = fl1.d(this.c.getSystemGestureInsets());
        }
        return this.o;
    }

    @Override // defpackage.re4
    public fl1 l() {
        if (this.q == null) {
            this.q = fl1.d(this.c.getTappableElementInsets());
        }
        return this.q;
    }

    @Override // defpackage.ke4, defpackage.re4
    public ue4 m(int i, int i2, int i3, int i4) {
        return ue4.g(this.c.inset(i, i2, i3, i4), null);
    }

    @Override // defpackage.le4, defpackage.re4
    public void s(fl1 fl1Var) {
    }
}
