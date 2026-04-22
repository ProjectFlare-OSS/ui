package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class be4 extends ce4 {
    public final WindowInsetsAnimation e;

    public be4(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.ce4
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.ce4
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.ce4
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.ce4
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.ce4
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
