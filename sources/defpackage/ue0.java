package defpackage;

import dalvik.system.PathClassLoader;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class ue0 extends PathClassLoader {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue0(String str, ClassLoader classLoader, int i) {
        super(str, classLoader);
        this.a = i;
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str) {
        switch (this.a) {
            case 0:
                if (!Object.class.getName().equals(str)) {
                    try {
                    } catch (ClassNotFoundException unused) {
                        return ep.j().getName().equals(str) ? qe1.class : ep.B().getName().equals(str) ? se1.class : Class.class.getName().equals(str) ? pe1.class : super.loadClass(str);
                    }
                    break;
                }
                break;
        }
        return super.loadClass(str);
    }

    @Override // java.lang.ClassLoader
    public Class loadClass(String str, boolean z) {
        switch (this.a) {
            case 1:
                if (!str.startsWith("java.") && !str.startsWith("android.")) {
                    try {
                        break;
                    } catch (ClassNotFoundException unused) {
                    }
                }
                break;
        }
        return super.loadClass(str, z);
    }
}
