package defpackage;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ca1 implements z82 {
    public static final ca1 b = new ca1(0);
    public final /* synthetic */ int a;

    public /* synthetic */ ca1(int i) {
        this.a = i;
    }

    @Override // defpackage.z82
    public final f13 a(Class cls) {
        switch (this.a) {
            case 0:
                if (!la1.class.isAssignableFrom(cls)) {
                    xw.l("Unsupported message type: ".concat(cls.getName()));
                    return null;
                }
                try {
                    return (f13) la1.d(cls.asSubclass(la1.class)).c(3);
                } catch (Exception e) {
                    ki4.m("Unable to get message info for ".concat(cls.getName()), e);
                    return null;
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override // defpackage.z82
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return la1.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
