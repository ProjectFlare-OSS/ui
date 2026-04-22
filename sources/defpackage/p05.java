package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class p05 extends BasePendingResult {
    public final Status r;

    public p05(Status status) {
        super(null);
        this.r = status;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final k73 V(Status status) {
        return this.r;
    }
}
