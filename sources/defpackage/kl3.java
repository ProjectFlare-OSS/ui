package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class kl3 extends hb1 {
    public final boolean c;
    public final q7 d;
    public final Bundle e;
    public final Integer f;

    public kl3(Context context, Looper looper, q7 q7Var, Bundle bundle, ob1 ob1Var, pb1 pb1Var) {
        super(context, looper, 44, q7Var, ob1Var, pb1Var, 0);
        this.c = true;
        this.d = q7Var;
        this.e = bundle;
        this.f = (Integer) q7Var.f;
    }

    @Override // defpackage.ir
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        return iInterfaceQueryLocalInterface instanceof m05 ? (m05) iInterfaceQueryLocalInterface : new m05(iBinder, "com.google.android.gms.signin.internal.ISignInService", 0);
    }

    @Override // defpackage.ir
    public final Bundle getGetServiceRequestExtraArgs() {
        q7 q7Var = this.d;
        boolean zEquals = getContext().getPackageName().equals((String) q7Var.c);
        Bundle bundle = this.e;
        if (!zEquals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) q7Var.c);
        }
        return bundle;
    }

    @Override // defpackage.ir
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // defpackage.ir
    public final String getServiceDescriptor() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override // defpackage.ir
    public final String getStartServiceAction() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override // defpackage.ir, defpackage.gh
    public final boolean requiresSignIn() {
        return this.c;
    }
}
