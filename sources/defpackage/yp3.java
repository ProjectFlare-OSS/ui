package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class yp3 extends x21 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yp3(String str, int i) {
        super(str, 0);
        this.b = i;
    }

    @Override // defpackage.x21
    public final void b(Object obj, float f) {
        switch (this.b) {
            case 0:
                ((aq3) obj).g(f);
                break;
            case 1:
                ((aq3) obj).l = f;
                break;
            case 2:
                ((aq3) obj).m = f;
                break;
            case 3:
                ((aq3) obj).b = f;
                break;
            default:
                ((aq3) obj).c = f;
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((aq3) obj).a);
            case 1:
                return Float.valueOf(((aq3) obj).l);
            case 2:
                return Float.valueOf(((aq3) obj).m);
            case 3:
                return Float.valueOf(((aq3) obj).b);
            default:
                return Float.valueOf(((aq3) obj).c);
        }
    }
}
