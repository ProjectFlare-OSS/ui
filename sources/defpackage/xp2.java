package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xp2 extends ir3 implements Parcelable, jo3, wq3, sc2 {
    public static final Parcelable.Creator<xp2> CREATOR = new m5(28);
    public go3 b;

    public xp2(float f) {
        zn3 zn3VarJ = fo3.j();
        go3 go3Var = new go3(zn3VarJ.g(), f);
        if (!(zn3VarJ instanceof eb1)) {
            go3Var.b = new go3(1L, f);
        }
        this.b = go3Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.getClass();
        this.b = (go3) jr3Var;
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.b;
    }

    @Override // defpackage.hr3
    public final jr3 b(jr3 jr3Var, jr3 jr3Var2, jr3 jr3Var3) {
        if (((go3) jr3Var2).c == ((go3) jr3Var3).c) {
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
        return Float.valueOf(h());
    }

    public final float h() {
        return ((go3) fo3.t(this.b, this)).c;
    }

    public final void i(float f) {
        zn3 zn3VarJ;
        go3 go3Var = (go3) fo3.h(this.b);
        if (go3Var.c == f) {
            return;
        }
        go3 go3Var2 = this.b;
        synchronized (fo3.c) {
            zn3VarJ = fo3.j();
            ((go3) fo3.o(go3Var2, this, zn3VarJ, go3Var)).c = f;
        }
        fo3.n(zn3VarJ, this);
    }

    @Override // defpackage.sc2
    public final void setValue(Object obj) {
        i(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((go3) fo3.h(this.b)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(h());
    }
}
