package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ke4 extends re4 {
    public static boolean i;
    public static Method j;
    public static Class k;
    public static Field l;
    public static Field m;
    public final WindowInsets c;
    public fl1[] d;
    public fl1 e;
    public ue4 f;
    public fl1 g;
    public int h;

    public ke4(ue4 ue4Var, WindowInsets windowInsets) {
        super(ue4Var);
        this.e = null;
        this.c = windowInsets;
    }

    public static boolean B(int i2, int i3) {
        return (i2 & 6) == (i3 & 6);
    }

    private fl1 u(int i2, boolean z) {
        fl1 fl1VarA = fl1.e;
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                fl1VarA = fl1.a(fl1VarA, v(i3, z));
            }
        }
        return fl1VarA;
    }

    private fl1 w() {
        ue4 ue4Var = this.f;
        return ue4Var != null ? ue4Var.a.i() : fl1.e;
    }

    private fl1 x(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            ki4.t("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!i) {
            z();
        }
        Method method = j;
        if (method != null && k != null && l != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) l.get(m.get(objInvoke));
                if (rect != null) {
                    return fl1.c(rect.left, rect.top, rect.right, rect.bottom);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void z() {
        try {
            j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            k = cls;
            l = cls.getDeclaredField("mVisibleInsets");
            m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            l.setAccessible(true);
            m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        i = true;
    }

    public void A(fl1 fl1Var) {
        this.g = fl1Var;
    }

    @Override // defpackage.re4
    public void d(View view) {
        fl1 fl1VarX = x(view);
        if (fl1VarX == null) {
            fl1VarX = fl1.e;
        }
        A(fl1VarX);
    }

    @Override // defpackage.re4
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        ke4 ke4Var = (ke4) obj;
        return Objects.equals(this.g, ke4Var.g) && B(this.h, ke4Var.h);
    }

    @Override // defpackage.re4
    public fl1 f(int i2) {
        return u(i2, false);
    }

    @Override // defpackage.re4
    public fl1 g(int i2) {
        return u(i2, true);
    }

    @Override // defpackage.re4
    public final fl1 k() {
        if (this.e == null) {
            WindowInsets windowInsets = this.c;
            this.e = fl1.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // defpackage.re4
    public ue4 m(int i2, int i3, int i4, int i5) {
        ue4 ue4VarG = ue4.g(this.c, null);
        int i6 = Build.VERSION.SDK_INT;
        je4 ie4Var = i6 >= 34 ? new ie4(ue4VarG) : i6 >= 31 ? new he4(ue4VarG) : i6 >= 30 ? new ge4(ue4VarG) : i6 >= 29 ? new fe4(ue4VarG) : new ee4(ue4VarG);
        ie4Var.g(ue4.e(k(), i2, i3, i4, i5));
        ie4Var.e(ue4.e(i(), i2, i3, i4, i5));
        return ie4Var.b();
    }

    @Override // defpackage.re4
    public boolean o() {
        return this.c.isRound();
    }

    @Override // defpackage.re4
    public boolean p(int i2) {
        for (int i3 = 1; i3 <= 512; i3 <<= 1) {
            if ((i2 & i3) != 0 && !y(i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.re4
    public void q(fl1[] fl1VarArr) {
        this.d = fl1VarArr;
    }

    @Override // defpackage.re4
    public void r(ue4 ue4Var) {
        this.f = ue4Var;
    }

    @Override // defpackage.re4
    public void t(int i2) {
        this.h = i2;
    }

    public fl1 v(int i2, boolean z) {
        fl1 fl1VarI;
        int i3;
        fl1 fl1Var = fl1.e;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 8) {
                    fl1[] fl1VarArr = this.d;
                    fl1VarI = fl1VarArr != null ? fl1VarArr[n95.x(8)] : null;
                    if (fl1VarI != null) {
                        return fl1VarI;
                    }
                    fl1 fl1VarK = k();
                    fl1 fl1VarW = w();
                    int i4 = fl1VarK.d;
                    if (i4 > fl1VarW.d) {
                        return fl1.c(0, 0, 0, i4);
                    }
                    fl1 fl1Var2 = this.g;
                    if (fl1Var2 != null && !fl1Var2.equals(fl1Var) && (i3 = this.g.d) > fl1VarW.d) {
                        return fl1.c(0, 0, 0, i3);
                    }
                } else {
                    if (i2 == 16) {
                        return j();
                    }
                    if (i2 == 32) {
                        return h();
                    }
                    if (i2 == 64) {
                        return l();
                    }
                    if (i2 == 128) {
                        ue4 ue4Var = this.f;
                        qp0 qp0VarE = ue4Var != null ? ue4Var.a.e() : e();
                        if (qp0VarE != null) {
                            int i5 = Build.VERSION.SDK_INT;
                            return fl1.c(i5 >= 28 ? be0.k(qp0VarE.a) : 0, i5 >= 28 ? be0.m(qp0VarE.a) : 0, i5 >= 28 ? be0.l(qp0VarE.a) : 0, i5 >= 28 ? be0.j(qp0VarE.a) : 0);
                        }
                    }
                }
            } else {
                if (z) {
                    fl1 fl1VarW2 = w();
                    fl1 fl1VarI2 = i();
                    return fl1.c(Math.max(fl1VarW2.a, fl1VarI2.a), 0, Math.max(fl1VarW2.c, fl1VarI2.c), Math.max(fl1VarW2.d, fl1VarI2.d));
                }
                if ((this.h & 2) == 0) {
                    fl1 fl1VarK2 = k();
                    ue4 ue4Var2 = this.f;
                    fl1VarI = ue4Var2 != null ? ue4Var2.a.i() : null;
                    int iMin = fl1VarK2.d;
                    if (fl1VarI != null) {
                        iMin = Math.min(iMin, fl1VarI.d);
                    }
                    return fl1.c(fl1VarK2.a, 0, fl1VarK2.c, iMin);
                }
            }
        } else {
            if (z) {
                return fl1.c(0, Math.max(w().b, k().b), 0, 0);
            }
            if ((this.h & 4) == 0) {
                return fl1.c(0, k().b, 0, 0);
            }
        }
        return fl1Var;
    }

    public boolean y(int i2) {
        if (i2 != 1 && i2 != 2) {
            if (i2 == 4) {
                return false;
            }
            if (i2 != 8 && i2 != 128) {
                return true;
            }
        }
        return !v(i2, false).equals(fl1.e);
    }
}
