package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class fz0 extends o2 {
    public static final Parcelable.Creator<fz0> CREATOR = new e15(8);
    public final String f;
    public final int g;
    public final long h;
    public final boolean i;

    public fz0(String str, int i, long j, boolean z) {
        this.f = str;
        this.g = i;
        this.h = j;
        this.i = z;
    }

    public final long B() {
        long j = this.h;
        return j == -1 ? this.g : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fz0) {
            fz0 fz0Var = (fz0) obj;
            if (mk5.A(this.f, fz0Var.f) && B() == fz0Var.B() && this.i == fz0Var.i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, Long.valueOf(B()), Boolean.valueOf(this.i)});
    }

    public final String toString() {
        l92 l92Var = new l92(this);
        l92Var.g(this.f, "name");
        l92Var.g(Long.valueOf(B()), "version");
        l92Var.g(Boolean.valueOf(this.i), "is_fully_rolled_out");
        return l92Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 1, this.f);
        rd.J(parcel, 2, 4);
        parcel.writeInt(this.g);
        long jB = B();
        rd.J(parcel, 3, 8);
        parcel.writeLong(jB);
        rd.J(parcel, 4, 4);
        parcel.writeInt(this.i ? 1 : 0);
        rd.M(parcel, iL);
    }

    public fz0(String str) {
        this(str, -1, 1L, false);
    }
}
