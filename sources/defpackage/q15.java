package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q15 extends BasePendingResult {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q15(zz4 zz4Var) {
        super(zz4Var);
        n95.k(zz4Var, "GoogleApiClient must not be null");
        n95.k(sm.a, "Api must not be null");
    }

    public abstract void Z(gh ghVar);

    public final void a0(Status status) {
        n95.d("Failed result must not be success", !(status.f <= 0));
        Y(V(status));
    }
}
