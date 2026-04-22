package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cq2 extends ir3 implements Parcelable, jo3 {
    public static final Parcelable.Creator<cq2> CREATOR = new bq2(0);
    public final lo3 b;
    public ko3 c;

    public cq2(Object obj, lo3 lo3Var) {
        this.b = lo3Var;
        zn3 zn3VarJ = fo3.j();
        ko3 ko3Var = new ko3(obj, zn3VarJ.g());
        if (!(zn3VarJ instanceof eb1)) {
            ko3Var.b = new ko3(obj, 1L);
        }
        this.c = ko3Var;
    }

    @Override // defpackage.hr3
    public final void B(jr3 jr3Var) {
        jr3Var.getClass();
        this.c = (ko3) jr3Var;
    }

    @Override // defpackage.hr3
    public final jr3 a() {
        return this.c;
    }

    @Override // defpackage.hr3
    public final jr3 b(jr3 jr3Var, jr3 jr3Var2, jr3 jr3Var3) {
        if (this.b.o(((ko3) jr3Var2).c, ((ko3) jr3Var3).c)) {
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
        return this.b;
    }

    @Override // defpackage.wq3
    public final Object getValue() {
        return ((ko3) fo3.t(this.c, this)).c;
    }

    @Override // defpackage.sc2
    public final void setValue(Object obj) {
        zn3 zn3VarJ;
        ko3 ko3Var = (ko3) fo3.h(this.c);
        if (this.b.o(ko3Var.c, obj)) {
            return;
        }
        ko3 ko3Var2 = this.c;
        synchronized (fo3.c) {
            zn3VarJ = fo3.j();
            ((ko3) fo3.o(ko3Var2, this, zn3VarJ, ko3Var)).c = obj;
        }
        fo3.n(zn3VarJ, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((ko3) fo3.h(this.c)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        tx txVar = tx.A;
        lo3 lo3Var = this.b;
        if (um1.d(lo3Var, txVar)) {
            i2 = 0;
        } else if (um1.d(lo3Var, ke1.s)) {
            i2 = 1;
        } else {
            if (!um1.d(lo3Var, ju0.p)) {
                xw.p("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
