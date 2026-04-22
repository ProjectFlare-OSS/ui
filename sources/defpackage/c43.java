package defpackage;

import com.google.gson.b;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class c43 {
    public final String a;
    public final Field b;
    public final String c;
    public final /* synthetic */ Method d;
    public final /* synthetic */ b e;
    public final /* synthetic */ b f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ boolean h;

    public c43(String str, Field field, Method method, b bVar, b bVar2, boolean z, boolean z2) {
        this.d = method;
        this.e = bVar;
        this.f = bVar2;
        this.g = z;
        this.h = z2;
        this.a = str;
        this.b = field;
        this.c = field.getName();
    }

    public final void a(uq1 uq1Var, Object obj) throws IllegalAccessException {
        Object objInvoke;
        Method method = this.d;
        if (method != null) {
            try {
                objInvoke = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new bq1(s82.q("Accessor ", b43.d(method, false), " threw exception"), e.getCause());
            }
        } else {
            objInvoke = this.b.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        uq1Var.p(this.a);
        this.e.c(uq1Var, objInvoke);
    }
}
