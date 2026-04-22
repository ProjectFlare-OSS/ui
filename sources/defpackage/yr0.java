package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yr0 extends xg0 {
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yr0(int i, Object obj) {
        super(26);
        this.e = i;
        this.f = obj;
    }

    @Override // defpackage.xg0
    public final Object I(w12 w12Var) {
        int i = this.e;
        Object obj = this.f;
        switch (i) {
            case 0:
                Float f = (Float) ((xg0) obj).I(w12Var);
                if (f == null) {
                    return null;
                }
                return Float.valueOf(f.floatValue() * 2.55f);
            default:
                return new PorterDuffColorFilter(((l63) obj).a, PorterDuff.Mode.SRC_ATOP);
        }
    }
}
