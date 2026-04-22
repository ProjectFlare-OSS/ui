package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yp2 extends ir3 implements Parcelable, jo3, wq3, sc2 {
    public static final Parcelable.Creator<yp2> CREATOR = new m5(29);
    public ho3 b;

    public yp2(int i) {
        zn3 zn3VarJ = fo3.j();
        ho3 ho3Var = new ho3(i, zn3VarJ.g());
        if (!(zn3VarJ instanceof eb1)) {
            ho3Var.b = new ho3(i, 1L);
        }
        this.b = ho3Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.getClass();
        this.b = (ho3) jr3Var;
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.b;
    }

    @Override // defpackage.hr3
    public final jr3 b(jr3 jr3Var, jr3 jr3Var2, jr3 jr3Var3) {
        if (((ho3) jr3Var2).c == ((ho3) jr3Var3).c) {
            return jr3Var2;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.jo3
    public final lo3 e() {
        return ke1.s;
    }

    @Override // defpackage.wq3
    public final Object getValue() {
        return Integer.valueOf(h());
    }

    public final int h() {
        return ((ho3) fo3.t(this.b, this)).c;
    }

    public final void i(int i) {
        zn3 zn3VarJ;
        ho3 ho3Var = (ho3) fo3.h(this.b);
        if (ho3Var.c != i) {
            ho3 ho3Var2 = this.b;
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                ((ho3) fo3.o(ho3Var2, this, zn3VarJ, ho3Var)).c = i;
            }
            fo3.n(zn3VarJ, this);
        }
    }

    @Override // defpackage.sc2
    public final void setValue(Object obj) {
        i(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((ho3) fo3.h(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(h());
    }
}
