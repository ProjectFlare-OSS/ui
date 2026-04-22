package defpackage;

import android.animation.ObjectAnimator;
import android.view.View;
import com.tombayley.volumepanel.R;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class zy0 extends d24 {
    public static final String[] B = {"android:visibility:visibility", "android:visibility:parent"};
    public final int A;

    public zy0() {
        this.A = 3;
    }

    public static void K(j24 j24Var) {
        View view = j24Var.b;
        int visibility = view.getVisibility();
        HashMap map = j24Var.a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    public static float M(j24 j24Var, float f) {
        Float f2;
        return (j24Var == null || (f2 = (Float) j24Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ww N(defpackage.j24 r8, defpackage.j24 r9) {
        /*
            ww r0 = new ww
            r0.<init>()
            r1 = 0
            r0.a = r1
            r0.b = r1
            r2 = 0
            r3 = -1
            java.lang.String r4 = "android:visibility:parent"
            java.lang.String r5 = "android:visibility:visibility"
            if (r8 == 0) goto L2f
            java.util.HashMap r6 = r8.a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L2f
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r0.c = r7
            java.lang.Object r6 = r6.get(r4)
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r0.e = r6
            goto L33
        L2f:
            r0.c = r3
            r0.e = r2
        L33:
            if (r9 == 0) goto L52
            java.util.HashMap r6 = r9.a
            boolean r7 = r6.containsKey(r5)
            if (r7 == 0) goto L52
            java.lang.Object r2 = r6.get(r5)
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r0.d = r2
            java.lang.Object r2 = r6.get(r4)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r0.f = r2
            goto L56
        L52:
            r0.d = r3
            r0.f = r2
        L56:
            r2 = 1
            if (r8 == 0) goto L92
            if (r9 == 0) goto L92
            int r8 = r0.c
            int r9 = r0.d
            if (r8 != r9) goto L6c
            java.lang.Object r3 = r0.e
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            java.lang.Object r4 = r0.f
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            if (r3 != r4) goto L6c
            goto La7
        L6c:
            if (r8 == r9) goto L7c
            if (r8 != 0) goto L75
            r0.b = r1
            r0.a = r2
            return r0
        L75:
            if (r9 != 0) goto La7
            r0.b = r2
            r0.a = r2
            return r0
        L7c:
            java.lang.Object r8 = r0.f
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            if (r8 != 0) goto L87
            r0.b = r1
            r0.a = r2
            return r0
        L87:
            java.lang.Object r8 = r0.e
            android.view.ViewGroup r8 = (android.view.ViewGroup) r8
            if (r8 != 0) goto La7
            r0.b = r2
            r0.a = r2
            return r0
        L92:
            if (r8 != 0) goto L9d
            int r8 = r0.d
            if (r8 != 0) goto L9d
            r0.b = r2
            r0.a = r2
            return r0
        L9d:
            if (r9 != 0) goto La7
            int r8 = r0.c
            if (r8 != 0) goto La7
            r0.b = r1
            r0.a = r2
        La7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy0.N(j24, j24):ww");
    }

    public final ObjectAnimator L(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        sb4.a.V(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, sb4.b, f2);
        yy0 yy0Var = new yy0(view);
        objectAnimatorOfFloat.addListener(yy0Var);
        q().a(yy0Var);
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.d24
    public final void e(j24 j24Var) {
        K(j24Var);
    }

    @Override // defpackage.d24
    public final void h(j24 j24Var) {
        K(j24Var);
        View view = j24Var.b;
        Float fValueOf = (Float) view.getTag(R.id.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = view.getVisibility() == 0 ? Float.valueOf(sb4.a.A(view)) : Float.valueOf(0.0f);
        }
        j24Var.a.put("android:fade:transitionAlpha", fValueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (N(o(r3, false), t(r3, false)).a != false) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0215  */
    @Override // defpackage.d24
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator l(android.view.ViewGroup r25, defpackage.j24 r26, defpackage.j24 r27) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy0.l(android.view.ViewGroup, j24, j24):android.animation.Animator");
    }

    @Override // defpackage.d24
    public final String[] s() {
        return B;
    }

    @Override // defpackage.d24
    public final boolean u(j24 j24Var, j24 j24Var2) {
        if (j24Var == null && j24Var2 == null) {
            return false;
        }
        if (j24Var != null && j24Var2 != null && j24Var2.a.containsKey("android:visibility:visibility") != j24Var.a.containsKey("android:visibility:visibility")) {
            return false;
        }
        ww wwVarN = N(j24Var, j24Var2);
        if (wwVarN.a) {
            return wwVarN.c == 0 || wwVarN.d == 0;
        }
        return false;
    }

    public zy0(int i) {
        this();
        this.A = i;
    }
}
