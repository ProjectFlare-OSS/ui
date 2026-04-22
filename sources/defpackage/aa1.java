package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class aa1 implements x82 {
    public static final aa1 b = new aa1(0);
    public final /* synthetic */ int a;

    public /* synthetic */ aa1(int i) {
        this.a = i;
    }

    @Override // defpackage.x82
    public final d13 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!ja1.class.isAssignableFrom(cls)) {
                    xw.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (d13) ja1.j(cls.asSubclass(ja1.class)).i(3);
                } catch (Exception e) {
                    ki4.m("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.x82
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ja1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
