package defpackage;

import ads_mobile_sdk.e33;
import ads_mobile_sdk.e91;
import ads_mobile_sdk.eg2;
import ads_mobile_sdk.o6;
import ads_mobile_sdk.qd2;
import android.app.ActionBar;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.Dialog;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.os.Process;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import com.tombayley.volumepanel.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ow {
    public static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    public static final uk5 b = new uk5(24);
    public static final n9 c = new n9("NO_THREAD_ELEMENTS", 7);
    public static final vc3 d = new vc3(11);
    public static final vc3 e = new vc3(12);
    public static final vc3 f = new vc3(13);
    public static final ii4 g = new ii4(23);
    public static Constructor h;
    public static boolean i;
    public static Method j;
    public static boolean k;
    public static Field l;

    public static final void A(np1 np1Var, ng3 ng3Var) {
        ng3Var.getClass();
        np1Var.getClass();
        if (um1.d(ng3Var.e(), ls3.g)) {
            np1Var.a.getClass();
        }
    }

    public static void B(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static final void E(ye0 ye0Var, Object obj) {
        if (obj == c) {
            return;
        }
        if (!(obj instanceof nz3)) {
            Object objFold = ye0Var.fold(null, e);
            objFold.getClass();
            ((hz3) objFold).restoreThreadContext(ye0Var, obj);
            return;
        }
        nz3 nz3Var = (nz3) obj;
        hz3[] hz3VarArr = nz3Var.c;
        int length = hz3VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            hz3 hz3Var = hz3VarArr[length];
            hz3Var.getClass();
            hz3Var.restoreThreadContext(ye0Var, nz3Var.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    public static byte[] F(bk1 bk1Var) throws GeneralSecurityException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ls1 ls1VarR = bk1Var.r();
            try {
                int iB = ls1VarR.b(null);
                Logger logger = d50.b;
                if (iB > 4096) {
                    iB = 4096;
                }
                b50 b50Var = new b50(byteArrayOutputStream, iB);
                ls1VarR.g(b50Var);
                if (b50Var.f > 0) {
                    b50Var.D();
                }
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                byteArrayOutputStream.close();
                throw th;
            }
        } catch (IOException unused) {
            ki4.s("Serialize keyset failed");
            return null;
        }
    }

    public static final void G(Spannable spannable, long j2, un0 un0Var, int i2, int i3) {
        long jB = ty3.b(j2);
        if (uy3.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(n52.A(un0Var.M(j2)), false), i2, i3, 33);
        } else if (uy3.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(ty3.c(j2)), i2, i3, 33);
        }
    }

    public static final Object H(ye0 ye0Var) {
        Object objFold = ye0Var.fold(0, d);
        objFold.getClass();
        return objFold;
    }

    public static final Object I(ye0 ye0Var, Object obj) {
        if (obj == null) {
            obj = H(ye0Var);
        }
        return obj == 0 ? c : obj instanceof Integer ? ye0Var.fold(new nz3(((Number) obj).intValue(), ye0Var), f) : ((hz3) obj).updateThreadContext(ye0Var);
    }

    public static int J(int i2) {
        int[] iArr = {1, 2, 3};
        for (int i3 = 0; i3 < 3; i3++) {
            int i4 = iArr[i3];
            int i5 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i5 == i2) {
                return i4;
            }
        }
        return 1;
    }

    public static int K(int i2) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i3 = 0; i3 < 6; i3++) {
            int i4 = iArr[i3];
            int i5 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i5 == i2) {
                return i4;
            }
        }
        return 1;
    }

    public static final void a(x92 x92Var, q81 q81Var, q90 q90Var, int i2) {
        int i3;
        q90Var.O(-932836462);
        if ((i2 & 6) == 0) {
            i3 = (q90Var.c(x92Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | (q90Var.d(q81Var) ? 32 : 16);
        int i5 = 0;
        if (q90Var.G(i4 & 1, (i4 & 19) != 18)) {
            jw.a(q90Var, as4.m(x92Var, q81Var));
        } else {
            q90Var.J();
        }
        x13 x13VarM = q90Var.m();
        if (x13VarM != null) {
            x13VarM.d = new b00(x92Var, i2, i5, q81Var);
        }
    }

    public static e33 b() {
        return new e33(new qd2(), new e91(), new eg2(), new o6());
    }

    public static boolean c(Context context) {
        PowerManager powerManager;
        ActivityManager activityManager;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        context.getClass();
        KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        if (keyguardManager == null || (powerManager = (PowerManager) context.getSystemService(PowerManager.class)) == null || (activityManager = (ActivityManager) context.getSystemService(ActivityManager.class)) == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return false;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ActivityManager.RunningAppProcessInfo next = it.next();
            if (Process.myPid() == next.pid) {
                if (!powerManager.isInteractive() || keyguardManager.isKeyguardLocked() || next.importance != 100) {
                    break;
                }
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(defpackage.tx2 r4, defpackage.q r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.rx2
            if (r0 == 0) goto L13
            r0 = r6
            rx2 r0 = (defpackage.rx2) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            rx2 r0 = new rx2
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.u
            int r1 = r0.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            q r5 = r0.t
            defpackage.wx4.L(r6)     // Catch: java.lang.Throwable -> L28
            goto L63
        L28:
            r4 = move-exception
            goto L69
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L30:
            defpackage.wx4.L(r6)
            ye0 r6 = r0.getContext()
            tx r1 = defpackage.tx.y
            we0 r6 = r6.get(r1)
            if (r6 != r4) goto L6d
            r0.t = r5     // Catch: java.lang.Throwable -> L28
            r0.v = r3     // Catch: java.lang.Throwable -> L28
            rz r6 = new rz     // Catch: java.lang.Throwable -> L28
            ee0 r0 = defpackage.y25.t(r0)     // Catch: java.lang.Throwable -> L28
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L28
            r6.t()     // Catch: java.lang.Throwable -> L28
            zw r0 = new zw     // Catch: java.lang.Throwable -> L28
            r1 = 2
            r0.<init>(r1, r6)     // Catch: java.lang.Throwable -> L28
            sx2 r4 = (defpackage.sx2) r4     // Catch: java.lang.Throwable -> L28
            r4.d0(r0)     // Catch: java.lang.Throwable -> L28
            java.lang.Object r4 = r6.s()     // Catch: java.lang.Throwable -> L28
            lf0 r6 = defpackage.lf0.a
            if (r4 != r6) goto L63
            return r6
        L63:
            r5.invoke()
            y44 r4 = defpackage.y44.a
            return r4
        L69:
            r5.invoke()
            throw r4
        L6d:
            java.lang.String r4 = "awaitClose() can only be invoked from the producer context"
            defpackage.xw.p(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.d(tx2, q, ge0):java.lang.Object");
    }

    public static i31 e(i31 i31Var, int i2) {
        gx gxVar;
        if (i2 < 0 && i2 != -2 && i2 != -1) {
            xw.o(pk4.k(i2, "Buffer size should be non-negative, BUFFERED, or CONFLATED, but was "));
            return null;
        }
        if (i2 == -1) {
            i2 = 0;
            gxVar = gx.b;
        } else {
            gxVar = gx.a;
        }
        boolean z = i31Var instanceof r91;
        zv0 zv0Var = zv0.a;
        return z ? ((r91) i31Var).a(zv0Var, i2, gxVar) : new o10(i2, gxVar, zv0Var, i31Var);
    }

    public static Object i(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(ow.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x007e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.io.Serializable j(defpackage.i31 r4, defpackage.j31 r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.q31
            if (r0 == 0) goto L13
            r0 = r6
            q31 r0 = (defpackage.q31) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            q31 r0 = new q31
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.u
            int r1 = r0.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            v33 r4 = r0.t
            defpackage.wx4.L(r6)     // Catch: java.lang.Throwable -> L28
            goto L4a
        L28:
            r5 = move-exception
            goto L4d
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            return r2
        L30:
            defpackage.wx4.L(r6)
            v33 r6 = new v33
            r6.<init>()
            aq0 r1 = new aq0     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r5, r6)     // Catch: java.lang.Throwable -> L4b
            r0.t = r6     // Catch: java.lang.Throwable -> L4b
            r0.v = r3     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = r4.collect(r1, r0)     // Catch: java.lang.Throwable -> L4b
            lf0 r5 = defpackage.lf0.a
            if (r4 != r5) goto L4a
            return r5
        L4a:
            return r2
        L4b:
            r5 = move-exception
            r4 = r6
        L4d:
            java.lang.Object r4 = r4.a
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L59
            boolean r6 = r4.equals(r5)
            if (r6 != 0) goto L7b
        L59:
            ye0 r6 = r0.getContext()
            tx r0 = defpackage.tx.y
            we0 r6 = r6.get(r0)
            ep1 r6 = (defpackage.ep1) r6
            if (r6 == 0) goto L7c
            boolean r0 = r6.isCancelled()
            if (r0 != 0) goto L6e
            goto L7c
        L6e:
            java.util.concurrent.CancellationException r6 = r6.q()
            if (r6 == 0) goto L7c
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L7b
            goto L7c
        L7b:
            throw r5
        L7c:
            if (r4 != 0) goto L7f
            return r5
        L7f:
            boolean r6 = r5 instanceof java.util.concurrent.CancellationException
            if (r6 == 0) goto L87
            defpackage.sg0.f(r4, r5)
            throw r4
        L87:
            defpackage.sg0.f(r5, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.j(i31, j31, ge0):java.io.Serializable");
    }

    public static final Object k(v41 v41Var, xy2 xy2Var) {
        if (!v41Var.b.o) {
            mk1.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        zr2 zr2Var = (zr2) jg0.x(v41Var).B;
        zr2Var.getClass();
        return jg0.s(zr2Var, xy2Var);
    }

    public static boolean l(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = s94.a;
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList2 = r94.d;
            r94 r94Var = (r94) view.getTag(R.id.tag_unhandled_key_event_manager);
            WeakReference weakReference = null;
            if (r94Var == null) {
                r94Var = new r94();
                r94Var.a = null;
                r94Var.b = null;
                r94Var.c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, r94Var);
            }
            WeakReference weakReference2 = r94Var.c;
            if (weakReference2 == null || weakReference2.get() != keyEvent) {
                r94Var.c = new WeakReference(keyEvent);
                if (r94Var.b == null) {
                    r94Var.b = new SparseArray();
                }
                SparseArray sparseArray = r94Var.b;
                if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
                    weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
                    sparseArray.removeAt(iIndexOfKey);
                }
                if (weakReference == null) {
                    weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
                }
                if (weakReference != null) {
                    View view2 = (View) weakReference.get();
                    if (view2 == null || !view2.isAttachedToWindow() || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
                        return true;
                    }
                    arrayList.get(size).getClass();
                    ki4.p();
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean m(lr1 lr1Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (lr1Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return lr1Var.d(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!i) {
                            try {
                                j = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            i = true;
                        }
                        Method method = j;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (s94.d(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!k) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        l = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    k = true;
                }
                Field field = l;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (s94.d(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && s94.d(view, keyEvent)) || lr1Var.d(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static final i31 n(i31 i31Var) {
        return ((i31Var instanceof xq3) || (i31Var instanceof bq0)) ? i31Var : new bq0(i31Var);
    }

    public static final boolean o(long j2, long j3) {
        return j2 == j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object p(defpackage.i31 r6, defpackage.ge0 r7) {
        /*
            n9 r0 = defpackage.yi1.b
            boolean r1 = r7 instanceof defpackage.b41
            if (r1 == 0) goto L15
            r1 = r7
            b41 r1 = (defpackage.b41) r1
            int r2 = r1.w
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.w = r2
            goto L1a
        L15:
            b41 r1 = new b41
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.v
            int r2 = r1.w
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            z31 r6 = r1.u
            v33 r2 = r1.t
            defpackage.wx4.L(r7)     // Catch: defpackage.g -> L2b
            goto L62
        L2b:
            r7 = move-exception
            goto L57
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            r6 = 0
            return r6
        L34:
            defpackage.wx4.L(r7)
            v33 r2 = new v33
            r2.<init>()
            r2.a = r0
            z31 r7 = new z31
            r4 = 0
            r7.<init>(r2, r4)
            r1.t = r2     // Catch: defpackage.g -> L53
            r1.u = r7     // Catch: defpackage.g -> L53
            r1.w = r3     // Catch: defpackage.g -> L53
            java.lang.Object r6 = r6.collect(r7, r1)     // Catch: defpackage.g -> L53
            lf0 r7 = defpackage.lf0.a
            if (r6 != r7) goto L62
            return r7
        L53:
            r6 = move-exception
            r5 = r7
            r7 = r6
            r6 = r5
        L57:
            java.lang.Object r3 = r7.a
            if (r3 != r6) goto L6f
            ye0 r6 = r1.getContext()
            defpackage.vl5.n(r6)
        L62:
            java.lang.Object r6 = r2.a
            if (r6 == r0) goto L67
            return r6
        L67:
            java.util.NoSuchElementException r6 = new java.util.NoSuchElementException
            java.lang.String r7 = "Expected at least one element"
            r6.<init>(r7)
            throw r6
        L6f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.p(i31, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object q(defpackage.i31 r5, defpackage.e91 r6, defpackage.ge0 r7) throws java.lang.Throwable {
        /*
            n9 r0 = defpackage.yi1.b
            boolean r1 = r7 instanceof defpackage.c41
            if (r1 == 0) goto L15
            r1 = r7
            c41 r1 = (defpackage.c41) r1
            int r2 = r1.w
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.w = r2
            goto L1a
        L15:
            c41 r1 = new c41
            r1.<init>(r7)
        L1a:
            java.lang.Object r7 = r1.v
            int r2 = r1.w
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2d
            w31 r5 = r1.u
            v33 r6 = r1.t
            defpackage.wx4.L(r7)     // Catch: defpackage.g -> L2b
            goto L63
        L2b:
            r7 = move-exception
            goto L58
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L34:
            defpackage.wx4.L(r7)
            v33 r7 = new v33
            r7.<init>()
            r7.a = r0
            w31 r2 = new w31
            r2.<init>(r3, r6, r7)
            r1.t = r7     // Catch: defpackage.g -> L54
            r1.u = r2     // Catch: defpackage.g -> L54
            r1.w = r3     // Catch: defpackage.g -> L54
            java.lang.Object r5 = r5.collect(r2, r1)     // Catch: defpackage.g -> L54
            lf0 r6 = defpackage.lf0.a
            if (r5 != r6) goto L52
            return r6
        L52:
            r6 = r7
            goto L63
        L54:
            r5 = move-exception
            r6 = r7
            r7 = r5
            r5 = r2
        L58:
            java.lang.Object r2 = r7.a
            if (r2 != r5) goto L70
            ye0 r5 = r1.getContext()
            defpackage.vl5.n(r5)
        L63:
            java.lang.Object r5 = r6.a
            if (r5 == r0) goto L68
            return r5
        L68:
            java.util.NoSuchElementException r5 = new java.util.NoSuchElementException
            java.lang.String r6 = "Expected at least one element matching the predicate"
            r5.<init>(r6)
            throw r5
        L70:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.q(i31, e91, ge0):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object r(defpackage.i31 r5, defpackage.ge0 r6) throws java.lang.Throwable {
        /*
            boolean r0 = r6 instanceof defpackage.d41
            if (r0 == 0) goto L13
            r0 = r6
            d41 r0 = (defpackage.d41) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            d41 r0 = new d41
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.w
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            z31 r5 = r0.u
            v33 r1 = r0.t
            defpackage.wx4.L(r6)     // Catch: defpackage.g -> L29
            goto L5d
        L29:
            r6 = move-exception
            goto L52
        L2b:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r5)
            r5 = 0
            return r5
        L32:
            defpackage.wx4.L(r6)
            v33 r1 = new v33
            r1.<init>()
            z31 r6 = new z31
            r6.<init>(r1, r2)
            r0.t = r1     // Catch: defpackage.g -> L4e
            r0.u = r6     // Catch: defpackage.g -> L4e
            r0.w = r2     // Catch: defpackage.g -> L4e
            java.lang.Object r5 = r5.collect(r6, r0)     // Catch: defpackage.g -> L4e
            lf0 r6 = defpackage.lf0.a
            if (r5 != r6) goto L5d
            return r6
        L4e:
            r5 = move-exception
            r4 = r6
            r6 = r5
            r5 = r4
        L52:
            java.lang.Object r2 = r6.a
            if (r2 != r5) goto L60
            ye0 r5 = r0.getContext()
            defpackage.vl5.n(r5)
        L5d:
            java.lang.Object r5 = r1.a
            return r5
        L60:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ow.r(i31, ge0):java.lang.Object");
    }

    public static final int u(ng3 ng3Var, np1 np1Var, String str) {
        ng3Var.getClass();
        np1Var.getClass();
        str.getClass();
        j20 j20Var = np1Var.a;
        j20Var.getClass();
        A(np1Var, ng3Var);
        int iD = ng3Var.d(str);
        if (iD != -3 || !j20Var.c) {
            return iD;
        }
        te2 te2Var = np1Var.c;
        z90 z90Var = new z90(1, ng3Var, np1Var);
        te2Var.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) te2Var.b;
        Map map = (Map) concurrentHashMap.get(ng3Var);
        uk5 uk5Var = b;
        Object obj = map != null ? map.get(uk5Var) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = z90Var.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(ng3Var);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(ng3Var, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(uk5Var, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final Object v(Optional optional, Object obj) {
        return optional.isPresent() ? optional.get() : obj;
    }

    public static final Object w(Optional optional) {
        optional.getClass();
        return optional.orElse(null);
    }

    public static final Bundle x(String str, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        xw.l(s82.q("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    public static Object y(Method method, Object obj, Object[] objArr) throws NoSuchMethodException {
        Constructor declaredConstructor = h;
        if (declaredConstructor == null) {
            declaredConstructor = ep.D().getDeclaredConstructor(Class.class, Integer.TYPE);
            declaredConstructor.setAccessible(true);
            h = declaredConstructor;
        }
        return ep.n(declaredConstructor.newInstance(s73.class, -1)).unreflectSpecial(method, s73.class).bindTo(obj).invokeWithArguments(objArr);
    }

    public static int z(int i2, int i3, int i4) throws IOException {
        if ((i3 & 8) != 0) {
            i2--;
        }
        if (i4 <= i2) {
            return i2 - i4;
        }
        zz0.j(pk4.j(i4, i2, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    public abstract void C(k1 k1Var, k1 k1Var2);

    public abstract void D(k1 k1Var, Thread thread);

    public abstract boolean f(m1 m1Var, v0 v0Var, v0 v0Var2);

    public abstract boolean g(m1 m1Var, Object obj, Object obj2);

    public abstract boolean h(m1 m1Var, k1 k1Var, k1 k1Var2);

    public abstract v0 s(m1 m1Var);

    public abstract k1 t(m1 m1Var);
}
