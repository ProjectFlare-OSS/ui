package defpackage;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class bz1 implements ch2 {
    public final v15 a;
    public boolean b = false;

    public bz1(g15 g15Var, v15 v15Var) {
        this.a = v15Var;
    }

    @Override // defpackage.ch2
    public final void b(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) this.a.a;
        signInHubActivity.setResult(signInHubActivity.C, signInHubActivity.D);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.a.toString();
    }
}
