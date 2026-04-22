package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class m54 extends q54 {
    public final /* synthetic */ Method b;
    public final /* synthetic */ Object c;

    public m54(Method method, Object obj) {
        this.b = method;
        this.c = obj;
    }

    @Override // defpackage.q54
    public final Object a(Class cls) {
        String strA = rl5.a(cls);
        if (strA == null) {
            return this.b.invoke(this.c, cls);
        }
        xw.i("UnsafeAllocator is used for non-instantiable type: ".concat(strA));
        return null;
    }
}
