package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ka5 extends u55 implements s85 {
    public final /* synthetic */ t91 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka5(x95 x95Var, t91 t91Var) {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
        this.a = t91Var;
    }

    @Override // defpackage.s85
    public final void a() throws Throwable {
        this.a.run();
    }

    @Override // defpackage.u55
    public final boolean u(int i, Parcel parcel, Parcel parcel2) throws Throwable {
        if (i != 2) {
            return false;
        }
        a();
        return true;
    }
}
