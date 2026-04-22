package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kc3 implements nc3 {
    public final oc3 a;
    public boolean b;
    public Bundle c;
    public final aw3 d;

    public kc3(oc3 oc3Var, za4 za4Var) {
        oc3Var.getClass();
        this.a = oc3Var;
        this.d = new aw3(new b7(10, za4Var));
    }

    @Override // defpackage.nc3
    public final Bundle a() {
        Bundle bundleF = a74.f((gm2[]) Arrays.copyOf(new gm2[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleF.putAll(bundle);
        }
        for (Map.Entry entry : ((lc3) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((h80) ((hc3) entry.getValue()).a.f).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleF.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleF;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleA = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleF = a74.f((gm2[]) Arrays.copyOf(new gm2[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleF.putAll(bundle);
        }
        if (bundleA != null) {
            bundleF.putAll(bundleA);
        }
        this.c = bundleF;
        this.b = true;
    }
}
