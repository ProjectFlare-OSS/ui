package ads_mobile_sdk;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import defpackage.dq4;
import defpackage.ki4;
import defpackage.lm4;
import defpackage.or4;
import defpackage.rq4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class go2 extends em2 {
    public final /* synthetic */ IBinder b;
    public final /* synthetic */ io2 c;

    public go2(io2 io2Var, IBinder iBinder) {
        this.c = io2Var;
        this.b = iBinder;
    }

    @Override // ads_mobile_sdk.em2
    public final void a() {
        or4 dq4Var;
        jo2 jo2Var = this.c.a;
        lm4 lm4Var = jo2Var.i;
        IBinder iBinder = this.b;
        ((ki4) lm4Var).getClass();
        int i = rq4.i;
        if (iBinder == null) {
            dq4Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.prewarm.protocol.IPrewarmService");
            dq4Var = iInterfaceQueryLocalInterface instanceof or4 ? (or4) iInterfaceQueryLocalInterface : new dq4(iBinder, "com.google.android.play.core.prewarm.protocol.IPrewarmService");
        }
        jo2Var.n = dq4Var;
        jo2 jo2Var2 = this.c.a;
        int i2 = 0;
        jo2Var2.b.a("linkToDeath", new Object[0]);
        try {
            jo2Var2.n.asBinder().linkToDeath(jo2Var2.k, 0);
        } catch (RemoteException e) {
            ce1 ce1Var = jo2Var2.b;
            Object[] objArr = new Object[0];
            ce1Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", ce1.a(ce1Var.a, "linkToDeath failed", objArr), e);
            }
        }
        jo2 jo2Var3 = this.c.a;
        jo2Var3.g = false;
        ArrayList arrayList = jo2Var3.d;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        this.c.a.d.clear();
    }
}
