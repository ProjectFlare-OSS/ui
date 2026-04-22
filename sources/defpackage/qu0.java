package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qu0 {
    public static final int f = (int) Math.round(5.1000000000000005d);
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;

    public qu0(Context context) {
        boolean zA = k85.A(context, R.attr.elevationOverlayEnabled, false);
        TypedValue typedValueZ = k85.z(context, R.attr.elevationOverlayColor);
        Integer numValueOf = typedValueZ != null ? Integer.valueOf(n95.A(context, typedValueZ)) : null;
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        TypedValue typedValueZ2 = k85.z(context, R.attr.elevationOverlayAccentColor);
        Integer numValueOf2 = typedValueZ2 != null ? Integer.valueOf(n95.A(context, typedValueZ2)) : null;
        int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
        TypedValue typedValueZ3 = k85.z(context, R.attr.colorSurface);
        Integer numValueOf3 = typedValueZ3 != null ? Integer.valueOf(n95.A(context, typedValueZ3)) : null;
        int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
        float f2 = context.getResources().getDisplayMetrics().density;
        this.a = zA;
        this.b = iIntValue;
        this.c = iIntValue2;
        this.d = iIntValue3;
        this.e = f2;
    }

    public final int a(int i, float f2) {
        int i2;
        if (!this.a || x60.f(i, 255) != this.d) {
            return i;
        }
        float fMin = (this.e <= 0.0f || f2 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f2 / r1)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i);
        int iZ = n95.z(x60.f(i, 255), fMin, this.b);
        if (fMin > 0.0f && (i2 = this.c) != 0) {
            iZ = x60.d(x60.f(i2, f), iZ);
        }
        return x60.f(iZ, iAlpha);
    }
}
