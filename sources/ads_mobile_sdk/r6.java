package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class r6 implements d25 {
    public final List a;

    public r6(ArrayList arrayList) {
        arrayList.getClass();
        this.a = arrayList;
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.O.addAll(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r6) && defpackage.um1.d(this.a, ((r6) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "AdTypeSignal(adTypes=" + this.a + ")";
    }
}
