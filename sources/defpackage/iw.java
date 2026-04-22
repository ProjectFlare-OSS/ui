package defpackage;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class iw implements Interpolator {
    public final /* synthetic */ int a;

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        switch (this.a) {
            case 0:
                return (float) ((Math.cos(16.0d * ((double) f)) * Math.pow(2.718281828459045d, ((double) (-f)) / 0.2d) * (-1.0d)) + 1.0d);
            case 1:
                return f * f * f * f * f;
            case 2:
            case 3:
            default:
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    }
}
