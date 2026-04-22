package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yt1 extends nt1 implements o81 {
    public static final yt1 j;
    public static final yt1 k;
    public final /* synthetic */ int i;

    static {
        int i = 0;
        j = new yt1(i, 0);
        k = new yt1(i, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yt1(int i, int i2) {
        super(i);
        this.i = i2;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        switch (this.i) {
            case 0:
                return new du1(3);
            default:
                return Boolean.FALSE;
        }
    }
}
