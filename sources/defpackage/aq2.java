package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aq2 extends ir3 implements Parcelable, jo3, wq3, sc2 {
    public static final Parcelable.Creator<aq2> CREATOR = new zp2(0);
    public io3 b;

    public aq2(long j) {
        zn3 zn3VarJ = fo3.j();
        io3 io3Var = new io3(zn3VarJ.g(), j);
        if (!(zn3VarJ instanceof eb1)) {
            io3Var.b = new io3(1L, j);
        }
        this.b = io3Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.getClass();
        this.b = (io3) jr3Var;
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.b;
    }

    @Override // defpackage.hr3
    public final jr3 b(jr3 jr3Var, jr3 jr3Var2, jr3 jr3Var3) {
        if (((io3) jr3Var2).c == ((io3) jr3Var3).c) {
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
        return Long.valueOf(((io3) fo3.t(this.b, this)).c);
    }

    public final void h(long j) {
        zn3 zn3VarJ;
        io3 io3Var = (io3) fo3.h(this.b);
        if (io3Var.c != j) {
            io3 io3Var2 = this.b;
            synchronized (fo3.c) {
                zn3VarJ = fo3.j();
                ((io3) fo3.o(io3Var2, this, zn3VarJ, io3Var)).c = j;
            }
            fo3.n(zn3VarJ, this);
        }
    }

    @Override // defpackage.sc2
    public final void setValue(Object obj) {
        h(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((io3) fo3.h(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(((io3) fo3.t(this.b, this)).c);
    }
}
