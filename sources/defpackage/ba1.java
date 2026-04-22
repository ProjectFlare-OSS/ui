package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ba1 implements y82 {
    public static final ba1 b = new ba1(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ba1(int i) {
        this.a = i;
    }

    @Override // defpackage.y82
    public final e13 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!ka1.class.isAssignableFrom(cls)) {
                    xw.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (e13) ka1.b(cls.asSubclass(ka1.class)).a(3);
                } catch (Exception e) {
                    ki4.m("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.y82
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ka1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
