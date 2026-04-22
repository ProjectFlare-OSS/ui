package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import defpackage.e25;
import defpackage.eo4;
import defpackage.pp4;
import defpackage.vl5;
import defpackage.xw;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n31 {
    public int a = 0;
    public final Context b;
    public final String c;
    public pp4 d;
    public m31 e;

    public n31(Context context) {
        this.b = context.getApplicationContext();
        this.c = a(context);
    }

    public final df2 a() throws RemoteException {
        Parcelable parcelable = null;
        if (this.a != 2 || this.d == null || this.e == null) {
            xw.p("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.c);
        try {
            eo4 eo4Var = (eo4) this.d;
            eo4Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(eo4Var.b);
            int i = e25.a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            Parcel parcelA = eo4Var.a(parcelObtain, 1);
            Parcelable.Creator creator = Bundle.CREATOR;
            if (parcelA.readInt() != 0) {
                parcelable = (Parcelable) creator.createFromParcel(parcelA);
            }
            parcelA.recycle();
            return new df2((Bundle) parcelable);
        } catch (RemoteException e) {
            vl5.i("RemoteException getting install referrer information");
            this.a = 0;
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r2) {
        /*
            int r0 = defpackage.qx.a
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 >= r1) goto L19
            r1 = 33
            if (r0 < r1) goto L3d
            java.lang.String r0 = android.os.Build.VERSION.CODENAME
            r0.getClass()
            java.lang.String r0 = "UpsideDownCake"
            boolean r0 = defpackage.qx.a(r0)
            if (r0 == 0) goto L3d
        L19:
            int r0 = defpackage.xe4.B()
            r1 = 8
            if (r0 < r1) goto L3d
            boolean r0 = defpackage.o3.t()
            if (r0 == 0) goto L38
            java.lang.Class r0 = defpackage.ch1.x()
            java.lang.Object r2 = r2.getSystemService(r0)
            android.app.sdksandbox.sdkprovider.SdkSandboxController r2 = defpackage.ch1.l(r2)
            java.lang.String r2 = defpackage.va1.c(r2)
            return r2
        L38:
            java.lang.String r2 = r2.getPackageName()
            return r2
        L3d:
            java.lang.String r2 = r2.getPackageName()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.n31.a(android.content.Context):java.lang.String");
    }
}
