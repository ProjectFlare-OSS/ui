package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zp3 extends x21 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zp3(String str, int i) {
        super(str, 1);
        this.b = i;
    }

    @Override // defpackage.x21
    public final void a(int i, Object obj) {
        switch (this.b) {
            case 0:
                ((aq3) obj).setAlpha(i);
                break;
            case 1:
                ((aq3) obj).g = i;
                break;
            case 2:
                ((aq3) obj).k = i;
                break;
            case 3:
                ((aq3) obj).h = i;
                break;
            case 4:
                ((aq3) obj).i = i;
                break;
            default:
                ((aq3) obj).j = i;
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Integer.valueOf(((aq3) obj).o);
            case 1:
                return Integer.valueOf(((aq3) obj).g);
            case 2:
                return Integer.valueOf(((aq3) obj).k);
            case 3:
                return Integer.valueOf(((aq3) obj).h);
            case 4:
                return Integer.valueOf(((aq3) obj).i);
            default:
                return Integer.valueOf(((aq3) obj).j);
        }
    }
}
