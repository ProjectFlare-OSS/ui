package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class g10 extends d24 {
    public static final String[] A = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    public static final c10 B = new c10(PointF.class, "topLeft", 0);
    public static final c10 C = new c10(PointF.class, "bottomRight", 1);
    public static final c10 D = new c10(PointF.class, "bottomRight", 2);
    public static final c10 E = new c10(PointF.class, "topLeft", 3);
    public static final c10 F = new c10(PointF.class, "position", 4);

    public static void K(j24 j24Var) {
        View view = j24Var.b;
        HashMap map = j24Var.a;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", view.getParent());
    }

    @Override // defpackage.d24
    public final void e(j24 j24Var) {
        K(j24Var);
    }

    @Override // defpackage.d24
    public final void h(j24 j24Var) {
        K(j24Var);
    }

    @Override // defpackage.d24
    public final Animator l(ViewGroup viewGroup, j24 j24Var, j24 j24Var2) {
        int i;
        g10 g10Var;
        Animator animatorOfObject;
        if (j24Var == null) {
            return null;
        }
        HashMap map = j24Var.a;
        if (j24Var2 == null) {
            return null;
        }
        HashMap map2 = j24Var2.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = j24Var2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i2 = rect.left;
        int i3 = rect2.left;
        int i4 = rect.top;
        int i5 = rect2.top;
        int i6 = rect.right;
        int i7 = rect2.right;
        int i8 = rect.bottom;
        int i9 = rect2.bottom;
        int i10 = i6 - i2;
        int i11 = i8 - i4;
        int i12 = i7 - i3;
        int i13 = i9 - i5;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if ((i10 == 0 || i11 == 0) && (i12 == 0 || i13 == 0)) {
            i = 0;
        } else {
            i = (i2 == i3 && i4 == i5) ? 0 : 1;
            if (i6 != i7 || i8 != i9) {
                i++;
            }
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i++;
        }
        int i14 = i;
        if (i14 <= 0) {
            return null;
        }
        sb4.a(view, i2, i4, i6, i8);
        if (i14 != 2) {
            g10Var = this;
            if (i2 == i3 && i4 == i5) {
                g10Var.v.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, D, (TypeConverter) null, z14.b(i6, i8, i7, i9));
            } else {
                g10Var.v.getClass();
                animatorOfObject = ObjectAnimator.ofObject(view, E, (TypeConverter) null, z14.b(i2, i4, i3, i5));
            }
        } else if (i10 == i12 && i11 == i13) {
            g10Var = this;
            g10Var.v.getClass();
            animatorOfObject = ObjectAnimator.ofObject(view, F, (TypeConverter) null, z14.b(i2, i4, i3, i5));
        } else {
            g10Var = this;
            f10 f10Var = new f10(view);
            g10Var.v.getClass();
            ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(f10Var, B, (TypeConverter) null, z14.b(i2, i4, i3, i5));
            g10Var.v.getClass();
            ObjectAnimator objectAnimatorOfObject2 = ObjectAnimator.ofObject(f10Var, C, (TypeConverter) null, z14.b(i6, i8, i7, i9));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfObject, objectAnimatorOfObject2);
            animatorSet.addListener(new d10(f10Var));
            animatorOfObject = animatorSet;
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            yi1.x(viewGroup4, true);
            g10Var.q().a(new e10(viewGroup4));
        }
        return animatorOfObject;
    }

    @Override // defpackage.d24
    public final String[] s() {
        return A;
    }
}
