package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class qa0 implements si2, oi2, ji2 {
    public final /* synthetic */ int a;
    public final CountDownLatch b;

    public qa0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new CountDownLatch(1);
                break;
            default:
                this.b = new CountDownLatch(1);
                break;
        }
    }

    @Override // defpackage.ji2
    public final void b() {
        switch (this.a) {
            case 0:
                this.b.countDown();
                break;
            default:
                this.b.countDown();
                break;
        }
    }

    @Override // defpackage.oi2
    public final void c(Exception exc) {
        switch (this.a) {
            case 0:
                this.b.countDown();
                break;
            default:
                this.b.countDown();
                break;
        }
    }

    @Override // defpackage.si2
    public final void onSuccess(Object obj) {
        switch (this.a) {
            case 0:
                this.b.countDown();
                break;
            default:
                this.b.countDown();
                break;
        }
    }
}
