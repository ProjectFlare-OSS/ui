package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n35 extends o2 {
    public static final Parcelable.Creator<n35> CREATOR = new e15(5);
    public String f;
    public String g;
    public bu5 h;
    public long i;
    public boolean j;
    public String k;
    public final p55 l;
    public long m;
    public p55 n;
    public final long o;
    public final p55 p;

    public n35(n35 n35Var) {
        n95.j(n35Var);
        this.f = n35Var.f;
        this.g = n35Var.g;
        this.h = n35Var.h;
        this.i = n35Var.i;
        this.j = n35Var.j;
        this.k = n35Var.k;
        this.l = n35Var.l;
        this.m = n35Var.m;
        this.n = n35Var.n;
        this.o = n35Var.o;
        this.p = n35Var.p;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 2, this.f);
        rd.F(parcel, 3, this.g);
        rd.E(parcel, 4, this.h, i);
        long j = this.i;
        rd.J(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z = this.j;
        rd.J(parcel, 6, 4);
        parcel.writeInt(z ? 1 : 0);
        rd.F(parcel, 7, this.k);
        rd.E(parcel, 8, this.l, i);
        long j2 = this.m;
        rd.J(parcel, 9, 8);
        parcel.writeLong(j2);
        rd.E(parcel, 10, this.n, i);
        rd.J(parcel, 11, 8);
        parcel.writeLong(this.o);
        rd.E(parcel, 12, this.p, i);
        rd.M(parcel, iL);
    }

    public n35(String str, String str2, bu5 bu5Var, long j, boolean z, String str3, p55 p55Var, long j2, p55 p55Var2, long j3, p55 p55Var3) {
        this.f = str;
        this.g = str2;
        this.h = bu5Var;
        this.i = j;
        this.j = z;
        this.k = str3;
        this.l = p55Var;
        this.m = j2;
        this.n = p55Var2;
        this.o = j3;
        this.p = p55Var3;
    }
}
