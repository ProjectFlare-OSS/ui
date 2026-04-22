package defpackage;

import ads_mobile_sdk.ib;
import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n15 extends q15 {
    public final /* synthetic */ Context r;
    public final /* synthetic */ GoogleSignInOptions s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n15(zz4 zz4Var, Context context, GoogleSignInOptions googleSignInOptions) {
        super(zz4Var);
        this.r = context;
        this.s = googleSignInOptions;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* synthetic */ k73 V(Status status) {
        return new xb1(null, status);
    }

    @Override // defpackage.q15
    public final void Z(gh ghVar) {
        t15 t15Var = (t15) ((l15) ghVar).getService();
        Context context = this.r;
        GoogleSignInOptions googleSignInOptions = this.s;
        m15 m15Var = new m15(this, context, googleSignInOptions);
        t15Var.getClass();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(t15Var.c);
        int i = h15.a;
        parcelObtain.writeStrongBinder(m15Var);
        if (googleSignInOptions == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            googleSignInOptions.writeToParcel(parcelObtain, 0);
        }
        t15Var.u(parcelObtain, ib.T0);
    }
}
