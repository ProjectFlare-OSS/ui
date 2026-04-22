package ads_mobile_sdk;

import defpackage.s82;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np0 extends ip0 {
    public final String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np0(String str) {
        super(h61.NO_FILL, 0);
        str.getClass();
        this.c = str;
    }

    public final String c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof np0) && defpackage.um1.d(this.c, ((np0) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return s82.q("NoFillError(message=", this.c, ")");
    }

    public /* synthetic */ np0() {
        this(th0.c.a());
    }
}
