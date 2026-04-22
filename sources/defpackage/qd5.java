package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qd5 extends oz4 implements yd5 {
    public qd5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 4);
    }

    @Override // defpackage.yd5
    public final void A(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 18);
    }

    @Override // defpackage.yd5
    public final void C(aw5 aw5Var, ts5 ts5Var, ke5 ke5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        x55.b(parcelH, ts5Var);
        x55.c(parcelH, ke5Var);
        I(parcelH, 29);
    }

    @Override // defpackage.yd5
    public final byte[] D(String str, p55 p55Var) {
        Parcel parcelH = H();
        x55.b(parcelH, p55Var);
        parcelH.writeString(str);
        Parcel parcelG = G(parcelH, 9);
        byte[] bArrCreateByteArray = parcelG.createByteArray();
        parcelG.recycle();
        return bArrCreateByteArray;
    }

    @Override // defpackage.yd5
    public final void E(aw5 aw5Var, f35 f35Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        x55.b(parcelH, f35Var);
        I(parcelH, 30);
    }

    @Override // defpackage.yd5
    public final List b(String str, String str2, String str3, boolean z) {
        Parcel parcelH = H();
        parcelH.writeString(null);
        parcelH.writeString(str2);
        parcelH.writeString(str3);
        ClassLoader classLoader = x55.a;
        parcelH.writeInt(z ? 1 : 0);
        Parcel parcelG = G(parcelH, 15);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(bu5.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.yd5
    public final void d(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 25);
    }

    @Override // defpackage.yd5
    public final List e(String str, String str2, boolean z, aw5 aw5Var) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        ClassLoader classLoader = x55.a;
        parcelH.writeInt(z ? 1 : 0);
        x55.b(parcelH, aw5Var);
        Parcel parcelG = G(parcelH, 14);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(bu5.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.yd5
    public final void g(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 6);
    }

    @Override // defpackage.yd5
    public final void h(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 26);
    }

    @Override // defpackage.yd5
    public final void i(bu5 bu5Var, aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, bu5Var);
        x55.b(parcelH, aw5Var);
        I(parcelH, 2);
    }

    @Override // defpackage.yd5
    public final void j(long j, String str, String str2, String str3) {
        Parcel parcelH = H();
        parcelH.writeLong(j);
        parcelH.writeString(str);
        parcelH.writeString(str2);
        parcelH.writeString(str3);
        I(parcelH, 10);
    }

    @Override // defpackage.yd5
    public final List l(String str, String str2, String str3) {
        Parcel parcelH = H();
        parcelH.writeString(null);
        parcelH.writeString(str2);
        parcelH.writeString(str3);
        Parcel parcelG = G(parcelH, 17);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(n35.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.yd5
    public final e45 m(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        Parcel parcelG = G(parcelH, 21);
        e45 e45Var = (e45) x55.a(parcelG, e45.CREATOR);
        parcelG.recycle();
        return e45Var;
    }

    @Override // defpackage.yd5
    public final void n(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 4);
    }

    @Override // defpackage.yd5
    public final void o(aw5 aw5Var, Bundle bundle, ee5 ee5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        x55.b(parcelH, bundle);
        x55.c(parcelH, ee5Var);
        I(parcelH, 31);
    }

    @Override // defpackage.yd5
    public final List p(String str, String str2, aw5 aw5Var) {
        Parcel parcelH = H();
        parcelH.writeString(str);
        parcelH.writeString(str2);
        x55.b(parcelH, aw5Var);
        Parcel parcelG = G(parcelH, 16);
        ArrayList arrayListCreateTypedArrayList = parcelG.createTypedArrayList(n35.CREATOR);
        parcelG.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // defpackage.yd5
    public final void q(p55 p55Var, aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, p55Var);
        x55.b(parcelH, aw5Var);
        I(parcelH, 1);
    }

    @Override // defpackage.yd5
    public final void r(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 27);
    }

    @Override // defpackage.yd5
    public final void t(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        I(parcelH, 20);
    }

    @Override // defpackage.yd5
    public final void v(n35 n35Var, aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, n35Var);
        x55.b(parcelH, aw5Var);
        I(parcelH, 12);
    }

    @Override // defpackage.yd5
    public final String w(aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, aw5Var);
        Parcel parcelG = G(parcelH, 11);
        String string = parcelG.readString();
        parcelG.recycle();
        return string;
    }

    @Override // defpackage.yd5
    public final void y(Bundle bundle, aw5 aw5Var) {
        Parcel parcelH = H();
        x55.b(parcelH, bundle);
        x55.b(parcelH, aw5Var);
        I(parcelH, 19);
    }
}
