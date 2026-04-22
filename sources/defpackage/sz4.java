package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sz4 implements kr2 {
    public final /* synthetic */ BasePendingResult a;
    public final /* synthetic */ dx0 b;

    public sz4(dx0 dx0Var, BasePendingResult basePendingResult) {
        this.b = dx0Var;
        this.a = basePendingResult;
    }

    @Override // defpackage.kr2
    public final void a(Status status) {
        this.b.a.remove(this.a);
    }
}
