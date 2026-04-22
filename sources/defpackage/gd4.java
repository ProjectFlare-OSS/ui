package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gd4 {
    public static final id4 a;

    static {
        id4 ju0Var;
        try {
            ju0Var = new gj2((WebViewProviderFactoryBoundaryInterface) ow.i(WebViewProviderFactoryBoundaryInterface.class, d55.r()));
        } catch (ClassNotFoundException unused) {
            ju0Var = new ju0(13);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            zz0.m(e);
            return;
        }
        a = ju0Var;
    }
}
