package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 implements Runnable {
    public final /* synthetic */ ve0 a;

    public ue0(ve0 ve0Var) {
        this.a = ve0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float f;
        ve0 ve0Var = this.a;
        int streamVolume = ve0Var.c.getStreamVolume(3);
        int streamMaxVolume = ve0Var.c.getStreamMaxVolume(3);
        ve0Var.d.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            f = 0.0f;
        } else {
            f = streamVolume / streamMaxVolume;
            if (f > 1.0f) {
                f = 1.0f;
            }
        }
        this.a.g.set(false);
        if (((Float) this.a.f.getAndSet(Float.valueOf(f))).floatValue() != f) {
            this.a.a.post(new te0(this, f));
        }
    }
}
