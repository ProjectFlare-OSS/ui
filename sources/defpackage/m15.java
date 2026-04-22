package defpackage;

import android.content.Context;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m15 extends c15 {
    public final /* synthetic */ Context b;
    public final /* synthetic */ GoogleSignInOptions c;
    public final /* synthetic */ n15 d;

    public m15(n15 n15Var, Context context, GoogleSignInOptions googleSignInOptions) {
        this.b = context;
        this.c = googleSignInOptions;
        this.d = n15Var;
    }

    @Override // defpackage.c15
    public final void H(GoogleSignInAccount googleSignInAccount, Status status) {
        if (googleSignInAccount != null) {
            Context context = this.b;
            GoogleSignInOptions googleSignInOptions = this.c;
            s15 s15VarI = s15.I(context);
            synchronized (s15VarI) {
                ((qr3) s15VarI.b).c(googleSignInAccount, googleSignInOptions);
                s15VarI.c = googleSignInAccount;
                s15VarI.d = googleSignInOptions;
            }
        }
        this.d.Y(new xb1(googleSignInAccount, status));
    }
}
