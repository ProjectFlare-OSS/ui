package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class pz4 extends rd {
    public final /* synthetic */ int o;

    @Override // defpackage.rd
    public gh h(Context context, Looper looper, q7 q7Var, Object obj, ob1 ob1Var, pb1 pb1Var) {
        switch (this.o) {
            case 0:
                q7Var.getClass();
                Integer num = (Integer) q7Var.f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new kl3(context, looper, q7Var, bundle, ob1Var, pb1Var);
            case 1:
                throw s82.n(obj);
            case 2:
            default:
                return super.h(context, looper, q7Var, obj, ob1Var, pb1Var);
            case 3:
                return new i15(context, looper, q7Var, (j15) obj, (xz4) ob1Var, (xz4) pb1Var);
            case 4:
                return new l15(context, looper, q7Var, (GoogleSignInOptions) obj, (xz4) ob1Var, (xz4) pb1Var);
        }
    }

    @Override // defpackage.rd
    public gh i(Context context, Looper looper, q7 q7Var, Object obj, xz4 xz4Var, xz4 xz4Var2) {
        switch (this.o) {
            case 2:
                return new w05(context, looper, q7Var, (ox3) obj, xz4Var, xz4Var2);
            case 5:
                return new i95(context, looper, 300, q7Var, xz4Var, xz4Var2, 0);
            default:
                return super.i(context, looper, q7Var, obj, xz4Var, xz4Var2);
        }
    }
}
