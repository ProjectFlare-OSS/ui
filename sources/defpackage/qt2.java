package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qt2 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final long k;

    public qt2(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, long j6) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qt2)) {
            return false;
        }
        qt2 qt2Var = (qt2) obj;
        return wx4.y(this.a, qt2Var.a) && this.b == qt2Var.b && hh2.a(this.c, qt2Var.c) && hh2.a(this.d, qt2Var.d) && this.e == qt2Var.e && Float.compare(this.f, qt2Var.f) == 0 && this.g == qt2Var.g && this.h == qt2Var.h && this.i.equals(qt2Var.i) && hh2.a(this.j, qt2Var.j) && hh2.a(this.k, qt2Var.k);
    }

    public final int hashCode() {
        return Long.hashCode(this.k) + pk4.h((this.i.hashCode() + nm4.e(pk4.e(this.g, s82.j(nm4.e(pk4.h(pk4.h(pk4.h(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), 31, this.e), this.f, 31), 31), 31, this.h)) * 31, this.j, 31);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) wx4.P(this.a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) hh2.d(this.c)) + ", position=" + ((Object) hh2.d(this.d)) + ", down=" + this.e + ", pressure=" + this.f + ", type=" + ((Object) y25.A(this.g)) + ", activeHover=" + this.h + ", historical=" + this.i + ", scrollDelta=" + ((Object) hh2.d(this.j)) + ", originalEventPosition=" + ((Object) hh2.d(this.k)) + ')';
    }
}
