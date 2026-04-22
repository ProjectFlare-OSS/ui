package ads_mobile_sdk;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cd1 {
    public Object a;

    public final Object a(String str) {
        Object obj;
        str.getClass();
        synchronized (this) {
            obj = this.a;
            if (obj == null) {
                throw new IllegalStateException(str.toString());
            }
        }
        return obj;
    }

    public final boolean b() {
        return this.a != null;
    }

    public final Object a() {
        return a("The backing field has not yet been initialized.");
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this) {
            this.a = obj;
        }
    }
}
