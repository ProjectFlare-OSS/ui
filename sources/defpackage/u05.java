package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class u05 extends oz4 {
    public final wh1 M(zg2 zg2Var, b15 b15Var) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.c);
        int i = d05.a;
        parcelObtain.writeStrongBinder(zg2Var);
        parcelObtain.writeInt(1);
        b15Var.writeToParcel(parcelObtain, 0);
        parcelObtain = Parcel.obtain();
        try {
            this.b.transact(2, parcelObtain, parcelObtain, 0);
            parcelObtain.readException();
            parcelObtain.recycle();
            return zg2.H(parcelObtain.readStrongBinder());
        } catch (RuntimeException e) {
            throw e;
        } finally {
            parcelObtain.recycle();
        }
    }
}
