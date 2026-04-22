package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sp implements Parcelable {
    public static final Parcelable.Creator<sp> CREATOR = new m5(2);
    public final int[] a;
    public final ArrayList b;
    public final int[] c;
    public final int[] d;
    public final int e;
    public final String f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final int j;
    public final CharSequence k;
    public final ArrayList l;
    public final ArrayList m;
    public final boolean n;

    public sp(rp rpVar) {
        int size = rpVar.a.size();
        this.a = new int[size * 6];
        if (!rpVar.g) {
            xw.p("Not on back stack");
            throw null;
        }
        this.b = new ArrayList(size);
        this.c = new int[size];
        this.d = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            z71 z71Var = (z71) rpVar.a.get(i2);
            int i3 = i + 1;
            this.a[i] = z71Var.a;
            ArrayList arrayList = this.b;
            w61 w61Var = z71Var.b;
            arrayList.add(w61Var != null ? w61Var.e : null);
            int[] iArr = this.a;
            iArr[i3] = z71Var.c ? 1 : 0;
            iArr[i + 2] = z71Var.d;
            iArr[i + 3] = z71Var.e;
            int i4 = i + 5;
            iArr[i + 4] = z71Var.f;
            i += 6;
            iArr[i4] = z71Var.g;
            this.c[i2] = z71Var.h.ordinal();
            this.d[i2] = z71Var.i.ordinal();
        }
        this.e = rpVar.f;
        this.f = rpVar.i;
        this.g = rpVar.s;
        this.h = rpVar.j;
        this.i = rpVar.k;
        this.j = rpVar.l;
        this.k = rpVar.m;
        this.l = rpVar.n;
        this.m = rpVar.o;
        this.n = rpVar.p;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.a);
        parcel.writeStringList(this.b);
        parcel.writeIntArray(this.c);
        parcel.writeIntArray(this.d);
        parcel.writeInt(this.e);
        parcel.writeString(this.f);
        parcel.writeInt(this.g);
        parcel.writeInt(this.h);
        TextUtils.writeToParcel(this.i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.l);
        parcel.writeStringList(this.m);
        parcel.writeInt(this.n ? 1 : 0);
    }

    public sp(Parcel parcel) {
        this.a = parcel.createIntArray();
        this.b = parcel.createStringArrayList();
        this.c = parcel.createIntArray();
        this.d = parcel.createIntArray();
        this.e = parcel.readInt();
        this.f = parcel.readString();
        this.g = parcel.readInt();
        this.h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.l = parcel.createStringArrayList();
        this.m = parcel.createStringArrayList();
        this.n = parcel.readInt() != 0;
    }
}
