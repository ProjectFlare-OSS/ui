package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class th implements nc3 {
    public final /* synthetic */ int a;
    public final Object b;

    public th(oc3 oc3Var) {
        this.a = 1;
        this.b = new LinkedHashSet();
        oc3Var.c("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.nc3
    public final Bundle a() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                Bundle bundle = new Bundle();
                ((vh) obj).o().getClass();
                return bundle;
            default:
                Bundle bundleF = a74.f((gm2[]) Arrays.copyOf(new gm2[0], 0));
                List listE0 = l50.e0((LinkedHashSet) obj);
                bundleF.putStringArrayList("classes_to_restore", listE0 instanceof ArrayList ? (ArrayList) listE0 : new ArrayList<>(listE0));
                return bundleF;
        }
    }

    public th(vh vhVar) {
        this.a = 0;
        this.b = vhVar;
    }
}
