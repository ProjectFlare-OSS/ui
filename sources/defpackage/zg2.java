package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zg2 extends uz4 implements wh1 {
    public final Object b;

    public zg2(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 4);
        this.b = obj;
    }

    public static wh1 H(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof wh1 ? (wh1) iInterfaceQueryLocalInterface : new c55(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 2);
    }

    public static Object I(wh1 wh1Var) {
        if (wh1Var instanceof zg2) {
            return ((zg2) wh1Var).b;
        }
        IBinder iBinderAsBinder = wh1Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            int length = declaredFields.length;
            ki4.c(String.valueOf(length).length() + 53, length, "Unexpected number of IObjectWrapper declared fields: ");
            return null;
        }
        n95.j(field);
        if (field.isAccessible()) {
            xw.l("IObjectWrapper declared field not private!");
            return null;
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
