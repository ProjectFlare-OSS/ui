package defpackage;

import android.os.Bundle;
import com.tombayley.volumepanel.R;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n60 {
    public int a;
    public int b;
    public int[] c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public int j;

    public final o60 a() {
        o60 o60Var = new o60();
        Bundle bundle = new Bundle();
        bundle.putInt("id", this.e);
        bundle.putInt("dialogType", this.b);
        bundle.putInt("color", this.d);
        bundle.putIntArray("presets", this.c);
        bundle.putBoolean("alpha", this.f);
        bundle.putBoolean("allowCustom", this.h);
        bundle.putBoolean("allowPresets", this.g);
        bundle.putInt("dialogTitle", this.a);
        bundle.putBoolean("showColorShades", this.i);
        bundle.putInt("colorShape", this.j);
        bundle.putInt("presetsButtonText", R.string.cpv_presets);
        bundle.putInt("customButtonText", R.string.cpv_custom);
        bundle.putInt("selectedButtonText", R.string.cpv_select);
        o60Var.a0(bundle);
        return o60Var;
    }
}
