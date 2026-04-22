package ads_mobile_sdk;

import defpackage.d25;
import defpackage.pl3;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g23 implements d25 {
    public final Integer a;
    public final String b;

    public /* synthetic */ g23(int i, Integer num) {
        this((i & 1) != 0 ? null : num, (String) null);
    }

    @Override // defpackage.d25
    public final void a(pl3 pl3Var) {
        pl3Var.getClass();
        pl3Var.x1 = this.b;
        pl3Var.y1 = this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g23)) {
            return false;
        }
        g23 g23Var = (g23) obj;
        return defpackage.um1.d(this.a, g23Var.a) && defpackage.um1.d(this.b, g23Var.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "TopicsSignal(topicsApiStatus=" + this.a + ", topics=" + this.b + ")";
    }

    public g23(Integer num, String str) {
        this.a = num;
        this.b = str;
    }
}
