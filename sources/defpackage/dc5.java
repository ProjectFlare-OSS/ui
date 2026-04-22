package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class dc5 extends uj5 {
    public final /* synthetic */ int b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public dc5(n85 n85Var, IBinder iBinder) {
        this.c = iBinder;
        this.d = n85Var;
    }

    @Override // defpackage.uj5
    public final void a() {
        HashMap map;
        zb5 b95Var = null;
        int i = 0;
        switch (this.b) {
            case 0:
                try {
                    di5 di5Var = (di5) this.d;
                    zb5 zb5Var = di5Var.a.m;
                    String str = di5Var.b;
                    Bundle bundle = new Bundle();
                    HashMap map2 = yj5.a;
                    synchronized (yj5.class) {
                        map = yj5.a;
                        map.put("java", 20002);
                    }
                    bundle.putInt("playcore_version_code", ((Integer) map.get("java")).intValue());
                    if (map.containsKey("native")) {
                        bundle.putInt("playcore_native_version", ((Integer) map.get("native")).intValue());
                    }
                    if (map.containsKey("unity")) {
                        bundle.putInt("playcore_unity_version", ((Integer) map.get("unity")).intValue());
                    }
                    di5 di5Var2 = (di5) this.d;
                    hx3 hx3Var = (hx3) this.c;
                    String str2 = di5Var2.b;
                    cg5 cg5Var = new cg5(di5Var2, hx3Var);
                    b95 b95Var2 = (b95) zb5Var;
                    b95Var2.getClass();
                    Parcel parcelObtain = Parcel.obtain();
                    parcelObtain.writeInterfaceToken("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    parcelObtain.writeString(str);
                    int i2 = s65.a;
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    parcelObtain.writeStrongBinder(cg5Var);
                    try {
                        b95Var2.a.transact(2, parcelObtain, null, 1);
                        parcelObtain.recycle();
                        return;
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    di5 di5Var3 = (di5) this.d;
                    n9 n9Var = di5.c;
                    Object[] objArr = {di5Var3.b};
                    n9Var.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", n9.c(n9Var.b, "error requesting in-app review for %s", objArr), e);
                    }
                    ((hx3) this.c).b(new RuntimeException(e));
                    return;
                }
            default:
                ux5 ux5Var = (ux5) ((n85) this.d).b;
                IBinder iBinder = (IBinder) this.c;
                int i3 = sa5.b;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
                    b95Var = iInterfaceQueryLocalInterface instanceof zb5 ? (zb5) iInterfaceQueryLocalInterface : new b95(iBinder);
                }
                ux5Var.m = b95Var;
                n9 n9Var2 = ux5Var.b;
                n9Var2.a("linkToDeath", new Object[0]);
                try {
                    ((b95) ux5Var.m).a.linkToDeath(ux5Var.j, 0);
                    break;
                } catch (RemoteException e2) {
                    Object[] objArr2 = new Object[0];
                    n9Var2.getClass();
                    if (Log.isLoggable("PlayCore", 6)) {
                        Log.e("PlayCore", n9.c(n9Var2.b, "linkToDeath failed", objArr2), e2);
                    }
                }
                ux5Var.g = false;
                ArrayList arrayList = ux5Var.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((Runnable) obj).run();
                }
                ux5Var.d.clear();
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc5(di5 di5Var, hx3 hx3Var, hx3 hx3Var2) {
        super(hx3Var);
        this.c = hx3Var2;
        this.d = di5Var;
    }
}
