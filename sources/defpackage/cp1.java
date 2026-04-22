package defpackage;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cp1 extends us2 {
    public final Method c;
    public final Method d;
    public final Method e;
    public final Class f;
    public final Class g;

    public cp1(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.c = method;
        this.d = method2;
        this.e = method3;
        this.f = cls;
        this.g = cls2;
    }

    @Override // defpackage.us2
    public final void a(SSLSocket sSLSocket) {
        try {
            this.e.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            ki4.h("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            ki4.h("failed to remove ALPN", e2);
        }
    }

    @Override // defpackage.us2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((wy2) obj) != wy2.b) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(m50.E(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            arrayList2.add(((wy2) obj2).a);
        }
        try {
            this.c.invoke(null, sSLSocket, Proxy.newProxyInstance(us2.class.getClassLoader(), new Class[]{this.f, this.g}, new bp1(arrayList2)));
        } catch (IllegalAccessException e) {
            ki4.h("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            ki4.h("failed to set ALPN", e2);
        }
    }

    @Override // defpackage.us2
    public final String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.d.invoke(null, sSLSocket));
            invocationHandler.getClass();
            bp1 bp1Var = (bp1) invocationHandler;
            boolean z = bp1Var.b;
            if (!z && bp1Var.c == null) {
                us2.i("ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 4, null);
                return null;
            }
            if (z) {
                return null;
            }
            return bp1Var.c;
        } catch (IllegalAccessException e) {
            ki4.h("failed to get ALPN selected protocol", e);
            return null;
        } catch (InvocationTargetException e2) {
            ki4.h("failed to get ALPN selected protocol", e2);
            return null;
        }
    }
}
