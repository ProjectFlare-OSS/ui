package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p55 extends o2 {
    public static final Parcelable.Creator<p55> CREATOR = new e15(10);
    public final String f;
    public final n55 g;
    public final String h;
    public final long i;

    public p55(p55 p55Var, long j) {
        n95.j(p55Var);
        this.f = p55Var.f;
        this.g = p55Var.g;
        this.h = p55Var.h;
        this.i = j;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.g);
        String str = this.h;
        int length = String.valueOf(str).length();
        String str2 = this.f;
        StringBuilder sb = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        pk4.u(sb, "origin=", str, ",name=", str2);
        return pk4.p(sb, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        e15.b(this, parcel, i);
    }

    public p55(String str, n55 n55Var, String str2, long j) {
        this.f = str;
        this.g = n55Var;
        this.h = str2;
        this.i = j;
    }
}
