package defpackage;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a7 implements ve0 {
    public final ve0 a;
    public final float b;

    public a7(float f, ve0 ve0Var) {
        while (ve0Var instanceof a7) {
            ve0Var = ((a7) ve0Var).a;
            f += ((a7) ve0Var).b;
        }
        this.a = ve0Var;
        this.b = f;
    }

    @Override // defpackage.ve0
    public final float a(RectF rectF) {
        return Math.max(0.0f, this.a.a(rectF) + this.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7)) {
            return false;
        }
        a7 a7Var = (a7) obj;
        return this.a.equals(a7Var.a) && this.b == a7Var.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Float.valueOf(this.b)});
    }
}
