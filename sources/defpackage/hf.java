package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class hf implements qo3 {
    public static final ul5 f = new ul5(12);
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Method e;

    public hf(Class cls) throws NoSuchMethodException {
        this.a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.b = declaredMethod;
        this.c = cls.getMethod("setHostname", String.class);
        this.d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // defpackage.qo3
    public final boolean a() {
        boolean z = ef.e;
        return ef.e;
    }

    @Override // defpackage.qo3
    public final boolean b(SSLSocket sSLSocket) {
        return this.a.isInstance(sSLSocket);
    }

    @Override // defpackage.qo3
    public final String c(SSLSocket sSLSocket) {
        if (this.a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, e20.a);
                }
            } catch (IllegalAccessException e) {
                xw.i(e);
                return null;
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !um1.d(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    xw.i(e2);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // defpackage.qo3
    public final void d(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.a.isInstance(sSLSocket)) {
            try {
                this.b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                Method method = this.e;
                us2 us2Var = us2.a;
                method.invoke(sSLSocket, m51.t(list));
            } catch (IllegalAccessException e) {
                xw.i(e);
            } catch (InvocationTargetException e2) {
                xw.i(e2);
            }
        }
    }
}
