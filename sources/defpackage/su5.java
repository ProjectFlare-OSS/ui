package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class su5 extends oz4 {
    public final wh1 M(zg2 zg2Var, String str, int i, zg2 zg2Var2) {
        Parcel parcelH = H();
        x65.b(parcelH, zg2Var);
        parcelH.writeString(str);
        parcelH.writeInt(i);
        x65.b(parcelH, zg2Var2);
        Parcel parcelF = F(parcelH, 2);
        wh1 wh1VarH = zg2.H(parcelF.readStrongBinder());
        parcelF.recycle();
        return wh1VarH;
    }

    public final wh1 N(zg2 zg2Var, String str, int i, zg2 zg2Var2) {
        Parcel parcelH = H();
        x65.b(parcelH, zg2Var);
        parcelH.writeString(str);
        parcelH.writeInt(i);
        x65.b(parcelH, zg2Var2);
        Parcel parcelF = F(parcelH, 3);
        wh1 wh1VarH = zg2.H(parcelF.readStrongBinder());
        parcelF.recycle();
        return wh1VarH;
    }
}
