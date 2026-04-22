package defpackage;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b01 extends t50 {
    public c01 h;
    public int i;
    public int j;

    @Override // defpackage.t50, defpackage.xq
    /* JADX INFO: renamed from: d */
    public final ValueAnimator a() {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(350L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.addUpdateListener(new fv(5, this));
        return valueAnimator;
    }

    public final PropertyValuesHolder g(boolean z) {
        int i;
        String str;
        int i2 = this.i;
        if (z) {
            str = "ANIMATION_RADIUS_REVERSE";
            i = i2;
            i2 /= 2;
        } else {
            i = i2 / 2;
            str = "ANIMATION_RADIUS";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i2, i);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }
}
