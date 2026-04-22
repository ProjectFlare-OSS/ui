package ads_mobile_sdk;

import defpackage.as4;
import defpackage.pk4;
import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sr {
    public final int a;
    public final int b;
    public final int c;

    public sr(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sr)) {
            return false;
        }
        sr srVar = (sr) obj;
        return this.a == srVar.a && this.b == srVar.b && this.c == srVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(50) + as4.b(this.c, as4.b(0, as4.b(this.b, Integer.hashCode(this.a) * 31)));
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        return pk4.n(s82.v(i, i2, "CloseButtonConfig(paddingLeft=", ", paddingRight=", ", paddingTop=0, paddingBottom="), this.c, ", size=50)");
    }
}
