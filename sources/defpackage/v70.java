package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class v70 implements ee0 {
    public static final v70 b = new v70(0);
    public static final v70 c = new v70(1);
    public final /* synthetic */ int a;

    public /* synthetic */ v70(int i) {
        this.a = i;
    }

    private final void a(Object obj) {
    }

    @Override // defpackage.ee0
    public final ye0 getContext() {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return zv0.a;
        }
    }

    @Override // defpackage.ee0
    public final void resumeWith(Object obj) {
        switch (this.a) {
            case 0:
                throw new IllegalStateException("This continuation is already complete");
            default:
                return;
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return "This continuation is already complete";
            default:
                return super.toString();
        }
    }
}
