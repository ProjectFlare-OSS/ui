package defpackage;

import ads_mobile_sdk.ib;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p15 extends q15 {
    public final /* synthetic */ int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p15(zz4 zz4Var, int i) {
        super(zz4Var);
        this.r = i;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ k73 V(Status status) {
        int i = this.r;
        return status;
    }

    @Override // defpackage.q15
    public final void Z(gh ghVar) {
        int i = 0;
        int i2 = 1;
        switch (this.r) {
            case 0:
                l15 l15Var = (l15) ghVar;
                t15 t15Var = (t15) l15Var.getService();
                o15 o15Var = new o15(i, this);
                GoogleSignInOptions googleSignInOptions = l15Var.c;
                t15Var.getClass();
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken(t15Var.c);
                int i3 = h15.a;
                parcelObtain.writeStrongBinder(o15Var);
                if (googleSignInOptions == null) {
                    parcelObtain.writeInt(0);
                } else {
                    parcelObtain.writeInt(1);
                    googleSignInOptions.writeToParcel(parcelObtain, 0);
                }
                t15Var.u(parcelObtain, ib.U0);
                break;
            default:
                l15 l15Var2 = (l15) ghVar;
                t15 t15Var2 = (t15) l15Var2.getService();
                o15 o15Var2 = new o15(i2, this);
                GoogleSignInOptions googleSignInOptions2 = l15Var2.c;
                t15Var2.getClass();
                Parcel parcelObtain2 = Parcel.obtain();
                parcelObtain2.writeInterfaceToken(t15Var2.c);
                int i4 = h15.a;
                parcelObtain2.writeStrongBinder(o15Var2);
                if (googleSignInOptions2 == null) {
                    parcelObtain2.writeInt(0);
                } else {
                    parcelObtain2.writeInt(1);
                    googleSignInOptions2.writeToParcel(parcelObtain2, 0);
                }
                t15Var2.u(parcelObtain2, ib.K0);
                break;
        }
    }
}
