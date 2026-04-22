package defpackage;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class hz implements iz {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ hz(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.iz
    public final void b(Throwable th) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((q81) obj).invoke(th);
                break;
            default:
                ((vp0) obj).a();
                break;
        }
    }

    public final String toString() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((q81) obj).getClass().getSimpleName() + '@' + ll0.w(this) + ']';
            default:
                return "DisposeOnCancel[" + ((vp0) obj) + ']';
        }
    }
}
