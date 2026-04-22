package defpackage;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class w33 extends m51 {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w33(int i) {
        super(22);
        this.c = i;
    }

    @Override // defpackage.m51
    public String u(Method method, int i) {
        switch (this.c) {
            case 1:
                Parameter parameter = method.getParameters()[i];
                if (!parameter.isNamePresent()) {
                }
                break;
        }
        return super.u(method, i);
    }

    @Override // defpackage.m51
    public final Object v(Method method, Object obj, Object[] objArr) {
        switch (this.c) {
            case 0:
                if (Build.VERSION.SDK_INT >= 26) {
                    return ow.y(method, obj, objArr);
                }
                ki4.t("Calling default methods on API 24 and 25 is not supported");
                return null;
            default:
                return ow.y(method, obj, objArr);
        }
    }

    @Override // defpackage.m51
    public final boolean x(Method method) {
        switch (this.c) {
        }
        return method.isDefault();
    }
}
