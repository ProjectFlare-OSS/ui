package defpackage;

import android.animation.IntEvaluator;
import android.animation.PropertyValuesHolder;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dd3 extends bd3 {
    @Override // defpackage.bd3
    public final PropertyValuesHolder g(boolean z) {
        int i;
        String str;
        int i2 = this.h;
        float f = this.i;
        if (z) {
            str = "ANIMATION_SCALE_REVERSE";
            i2 = (int) (i2 * f);
            i = i2;
        } else {
            i = (int) (i2 * f);
            str = "ANIMATION_SCALE";
        }
        PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, i2, i);
        propertyValuesHolderOfInt.setEvaluator(new IntEvaluator());
        return propertyValuesHolderOfInt;
    }
}
