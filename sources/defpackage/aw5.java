package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aw5 extends o2 {
    public static final Parcelable.Creator<aw5> CREATOR = new e15(24);
    public final boolean A;
    public final long B;
    public final int C;
    public final String D;
    public final int E;
    public final long F;
    public final String G;
    public final String H;
    public final long I;
    public final int J;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final String l;
    public final boolean m;
    public final boolean n;
    public final long o;
    public final String p;
    public final long q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final Boolean u;
    public final long v;
    public final List w;
    public final String x;
    public final String y;
    public final String z;

    public aw5(String str, String str2, String str3, long j, String str4, long j2, long j3, String str5, boolean z, boolean z2, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, List list, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4) {
        n95.g(str);
        this.f = str;
        this.g = true == TextUtils.isEmpty(str2) ? null : str2;
        this.h = str3;
        this.o = j;
        this.i = str4;
        this.j = j2;
        this.k = j3;
        this.l = str5;
        this.m = z;
        this.n = z2;
        this.p = str6;
        this.q = j4;
        this.r = i;
        this.s = z3;
        this.t = z4;
        this.u = bool;
        this.v = j5;
        this.w = list;
        this.x = str7;
        this.y = str8;
        this.z = str9;
        this.A = z5;
        this.B = j6;
        this.C = i2;
        this.D = str10;
        this.E = i3;
        this.F = j7;
        this.G = str11;
        this.H = str12;
        this.I = j8;
        this.J = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iL = rd.L(parcel, 20293);
        rd.F(parcel, 2, this.f);
        rd.F(parcel, 3, this.g);
        rd.F(parcel, 4, this.h);
        rd.F(parcel, 5, this.i);
        rd.J(parcel, 6, 8);
        parcel.writeLong(this.j);
        rd.J(parcel, 7, 8);
        parcel.writeLong(this.k);
        rd.F(parcel, 8, this.l);
        rd.J(parcel, 9, 4);
        parcel.writeInt(this.m ? 1 : 0);
        rd.J(parcel, 10, 4);
        parcel.writeInt(this.n ? 1 : 0);
        rd.J(parcel, 11, 8);
        parcel.writeLong(this.o);
        rd.F(parcel, 12, this.p);
        rd.J(parcel, 14, 8);
        parcel.writeLong(this.q);
        rd.J(parcel, 15, 4);
        parcel.writeInt(this.r);
        rd.J(parcel, 16, 4);
        parcel.writeInt(this.s ? 1 : 0);
        rd.J(parcel, 18, 4);
        parcel.writeInt(this.t ? 1 : 0);
        Boolean bool = this.u;
        if (bool != null) {
            rd.J(parcel, 21, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        rd.J(parcel, 22, 8);
        parcel.writeLong(this.v);
        List<String> list = this.w;
        if (list != null) {
            int iL2 = rd.L(parcel, 23);
            parcel.writeStringList(list);
            rd.M(parcel, iL2);
        }
        rd.F(parcel, 25, this.x);
        rd.F(parcel, 26, this.y);
        rd.F(parcel, 27, this.z);
        rd.J(parcel, 28, 4);
        parcel.writeInt(this.A ? 1 : 0);
        rd.J(parcel, 29, 8);
        parcel.writeLong(this.B);
        rd.J(parcel, 30, 4);
        parcel.writeInt(this.C);
        rd.F(parcel, 31, this.D);
        rd.J(parcel, 32, 4);
        parcel.writeInt(this.E);
        rd.J(parcel, 34, 8);
        parcel.writeLong(this.F);
        rd.F(parcel, 35, this.G);
        rd.F(parcel, 36, this.H);
        rd.J(parcel, 37, 8);
        parcel.writeLong(this.I);
        rd.J(parcel, 38, 4);
        parcel.writeInt(this.J);
        rd.M(parcel, iL);
    }

    public aw5(String str, String str2, String str3, String str4, long j, long j2, String str5, boolean z, boolean z2, long j3, String str6, long j4, int i, boolean z3, boolean z4, Boolean bool, long j5, ArrayList arrayList, String str7, String str8, String str9, boolean z5, long j6, int i2, String str10, int i3, long j7, String str11, String str12, long j8, int i4) {
        this.f = str;
        this.g = str2;
        this.h = str3;
        this.o = j3;
        this.i = str4;
        this.j = j;
        this.k = j2;
        this.l = str5;
        this.m = z;
        this.n = z2;
        this.p = str6;
        this.q = j4;
        this.r = i;
        this.s = z3;
        this.t = z4;
        this.u = bool;
        this.v = j5;
        this.w = arrayList;
        this.x = str7;
        this.y = str8;
        this.z = str9;
        this.A = z5;
        this.B = j6;
        this.C = i2;
        this.D = str10;
        this.E = i3;
        this.F = j7;
        this.G = str11;
        this.H = str12;
        this.I = j8;
        this.J = i4;
    }
}
