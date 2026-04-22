package defpackage;

import android.os.Parcel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class np5 extends u55 implements ke5 {
    public final /* synthetic */ AtomicReference a;
    public final /* synthetic */ yq5 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public np5(yq5 yq5Var, AtomicReference atomicReference) {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
        this.a = atomicReference;
        this.b = yq5Var;
    }

    @Override // defpackage.u55
    public final boolean u(int i, Parcel parcel, Parcel parcel2) {
        if (i != 2) {
            return false;
        }
        ws5 ws5Var = (ws5) x55.a(parcel, ws5.CREATOR);
        x55.d(parcel);
        x(ws5Var);
        return true;
    }

    @Override // defpackage.ke5
    public final void x(ws5 ws5Var) {
        AtomicReference atomicReference = this.a;
        synchronized (atomicReference) {
            if5 if5Var = ((ji5) this.b.b).f;
            ji5.l(if5Var);
            if5Var.o.c(Integer.valueOf(ws5Var.f.size()), "[sgtm] Got upload batches from service. count");
            atomicReference.set(ws5Var);
            atomicReference.notifyAll();
        }
    }
}
