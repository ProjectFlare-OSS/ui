package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bu5 extends o2 {
    public static final Parcelable.Creator<bu5> CREATOR = new e15(23);
    public final int f;
    public final String g;
    public final long h;
    public final Long i;
    public final String j;
    public final String k;
    public final Double l;

    public bu5(long j, Object obj, String str, String str2) {
        n95.g(str);
        this.f = 2;
        this.g = str;
        this.h = j;
        this.k = str2;
        if (obj == null) {
            this.i = null;
            this.l = null;
            this.j = null;
            return;
        }
        if (obj instanceof Long) {
            this.i = (Long) obj;
            this.l = null;
            this.j = null;
        } else if (obj instanceof String) {
            this.i = null;
            this.l = null;
            this.j = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                xw.l("User attribute given of un-supported type");
                throw null;
            }
            this.i = null;
            this.l = (Double) obj;
            this.j = null;
        }
    }

    public final Object f() {
        Long l = this.i;
        if (l != null) {
            return l;
        }
        Double d = this.l;
        if (d != null) {
            return d;
        }
        String str = this.j;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        e15.c(this, parcel);
    }

    public bu5(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.f = i;
        this.g = str;
        this.h = j;
        this.i = l;
        this.l = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.j = str2;
        this.k = str3;
    }

    public bu5(du5 du5Var) {
        this(du5Var.d, du5Var.e, du5Var.c, du5Var.b);
    }
}
