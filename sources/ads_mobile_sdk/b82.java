package ads_mobile_sdk;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import defpackage.dq4;
import defpackage.e25;
import defpackage.hx3;
import defpackage.or4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class b82 extends em2 {
    public final /* synthetic */ u52 b;
    public final /* synthetic */ hx3 c;
    public final /* synthetic */ d82 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b82(d82 d82Var, hx3 hx3Var, u52 u52Var, hx3 hx3Var2) {
        super(hx3Var);
        this.d = d82Var;
        this.b = u52Var;
        this.c = hx3Var2;
    }

    @Override // ads_mobile_sdk.em2
    public final void a() {
        try {
            d82 d82Var = this.d;
            or4 or4Var = (or4) d82Var.a.n;
            String str = d82Var.b;
            ArrayList arrayListA = d82.a(this.b);
            Bundle bundle = new Bundle();
            c82 c82Var = new c82(this.d);
            dq4 dq4Var = (dq4) or4Var;
            dq4Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(dq4Var.b);
            parcelObtain.writeString(str);
            parcelObtain.writeTypedList(arrayListA);
            int i = e25.a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(c82Var);
            try {
                dq4Var.a.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            ce1 ce1Var = d82.c;
            Object[] objArr = {this.d.b};
            ce1Var.getClass();
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", ce1.a(ce1Var.a, "prewarm(%s)", objArr), e);
            }
            this.c.b(new RuntimeException(e));
        }
    }
}
