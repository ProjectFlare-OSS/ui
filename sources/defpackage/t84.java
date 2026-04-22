package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t84 {
    public final xl a;
    public final xl b;
    public final xl c;

    public t84(xl xlVar, xl xlVar2, xl xlVar3) {
        this.a = xlVar;
        this.b = xlVar2;
        this.c = xlVar3;
    }

    public abstract u84 a();

    public final Class b(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        xl xlVar = this.c;
        Class cls2 = (Class) xlVar.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        xlVar.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method c(String str) throws NoSuchMethodException {
        xl xlVar = this.a;
        Method method = (Method) xlVar.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, t84.class.getClassLoader()).getDeclaredMethod("read", t84.class);
        xlVar.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method d(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        xl xlVar = this.b;
        Method method = (Method) xlVar.get(name);
        if (method != null) {
            return method;
        }
        Class clsB = b(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, t84.class);
        xlVar.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public abstract boolean e(int i);

    public final int f(int i, int i2) {
        return !e(i2) ? i : ((u84) this).e.readInt();
    }

    public final Parcelable g(Parcelable parcelable, int i) {
        if (!e(i)) {
            return parcelable;
        }
        return ((u84) this).e.readParcelable(u84.class.getClassLoader());
    }

    public final v84 h() {
        String string = ((u84) this).e.readString();
        if (string == null) {
            return null;
        }
        try {
            return (v84) c(string).invoke(null, a());
        } catch (ClassNotFoundException e) {
            ki4.m("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            ki4.m("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            ki4.m("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            ki4.m("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void i(int i);

    public final void j(int i, int i2) {
        i(i2);
        ((u84) this).e.writeInt(i);
    }

    public final void k(Parcelable parcelable, int i) {
        i(i);
        ((u84) this).e.writeParcelable(parcelable, 0);
    }

    public final void l(v84 v84Var) {
        if (v84Var == null) {
            ((u84) this).e.writeString(null);
            return;
        }
        try {
            ((u84) this).e.writeString(b(v84Var.getClass()).getName());
            u84 u84VarA = a();
            try {
                d(v84Var.getClass()).invoke(null, v84Var, u84VarA);
                Parcel parcel = u84VarA.e;
                int i = u84VarA.i;
                if (i >= 0) {
                    int i2 = u84VarA.d.get(i);
                    int iDataPosition = parcel.dataPosition();
                    parcel.setDataPosition(i2);
                    parcel.writeInt(iDataPosition - i2);
                    parcel.setDataPosition(iDataPosition);
                }
            } catch (ClassNotFoundException e) {
                ki4.m("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                ki4.m("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                ki4.m("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                ki4.m("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            ki4.m(v84Var.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }
}
