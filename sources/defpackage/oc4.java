package defpackage;

import android.animation.ValueAnimator;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class oc4 extends m30 {
    public final int F;

    public oc4(int i) {
        super(1);
        this.F = i;
    }

    @Override // defpackage.aq3
    public final ValueAnimator d() {
        float[] fArr = {0.0f, 0.25f, 0.5f, 0.51f, 0.75f, 1.0f};
        u13 u13Var = new u13(this);
        int i = 0;
        u13Var.e(fArr, aq3.u, new Integer[]{0, -90, -179, -180, -270, -360});
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(0.75f);
        u13Var.d(fArr, aq3.w, new Float[]{fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf, fValueOf});
        u13Var.d(fArr, aq3.x, new Float[]{fValueOf, fValueOf, fValueOf2, fValueOf2, fValueOf2, fValueOf});
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(0.5f);
        u13Var.d(fArr, aq3.z, new Float[]{fValueOf3, fValueOf4, fValueOf3, fValueOf3, fValueOf4, fValueOf3});
        u13Var.a = 1800L;
        u13Var.c(fArr);
        int i2 = this.F;
        if (i2 < 0) {
            Log.w("SpriteAnimatorBuilder", "startFrame should always be non-negative");
        } else {
            i = i2;
        }
        u13Var.b = i;
        return u13Var.a();
    }
}
