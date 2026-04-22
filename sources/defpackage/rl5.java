package defpackage;

import android.content.Context;
import android.util.Log;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.lang.reflect.Modifier;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class rl5 implements xi2 {
    public static rl5 e;
    public static final rl5 f = new rl5(null, true, null);
    public final /* synthetic */ int a;
    public boolean b;
    public Object c;
    public Object d;

    public rl5(int i) {
        this.a = i;
        switch (i) {
            case 3:
                this.c = new ArrayList();
                this.d = ba2.b;
                this.b = false;
                break;
            case 6:
                this.c = new Object();
                break;
            default:
                this.b = false;
                this.c = null;
                this.d = null;
                break;
        }
    }

    public static String a(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (!Modifier.isAbstract(modifiers)) {
            return null;
        }
        return "Abstract classes can't be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + cls.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("r8-abstract-class");
    }

    public static rl5 d(Context context) {
        rl5 rl5Var;
        synchronized (rl5.class) {
            try {
                if (e == null) {
                    e = n52.n(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new rl5(context) : new rl5(0);
                }
                rl5 rl5Var2 = e;
                if (rl5Var2 != null && ((nl5) rl5Var2.d) != null && !rl5Var2.b) {
                    try {
                        context.getContentResolver().registerContentObserver(kk5.a, true, (nl5) e.d);
                        rl5 rl5Var3 = e;
                        rl5Var3.getClass();
                        rl5Var3.b = true;
                    } catch (SecurityException e2) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e2);
                    }
                }
                rl5Var = e;
                rl5Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return rl5Var;
    }

    public static rl5 h(String str) {
        return new rl5(str, false, null);
    }

    public static rl5 i(String str, Exception exc) {
        return new rl5(str, false, exc);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.tg2 b(defpackage.a44 r9, boolean r10) {
        /*
            Method dump skipped, instruction units count: 421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.b(a44, boolean):tg2");
    }

    public String c() {
        return (String) this.c;
    }

    public void e(uu5 uu5Var) {
        synchronized (this.c) {
            try {
                if (((ArrayDeque) this.d) == null) {
                    this.d = new ArrayDeque();
                }
                ((ArrayDeque) this.d).add(uu5Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0042, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, NullPointerException -> 0x0046, blocks: (B:9:0x0011, B:11:0x0015, B:18:0x001e, B:20:0x0022, B:21:0x002c, B:35:0x0059, B:36:0x005b, B:24:0x0032, B:26:0x0038, B:33:0x0055, B:31:0x0047), top: B:62:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String f(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.c
            android.content.Context r0 = (android.content.Context) r0
            r1 = 0
            if (r0 == 0) goto L91
            boolean r2 = defpackage.vk5.b
            r3 = 0
            r4 = 1
            if (r2 == 0) goto Le
            goto L5d
        Le:
            java.lang.Class<vk5> r2 = defpackage.vk5.class
            monitor-enter(r2)
            boolean r5 = defpackage.vk5.b     // Catch: java.lang.Throwable -> L17
            if (r5 == 0) goto L1a
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            goto L5d
        L17:
            r9 = move-exception
            goto L8f
        L1a:
            r5 = r4
        L1b:
            r6 = 2
            if (r5 > r6) goto L44
            android.os.UserManager r6 = defpackage.vk5.a     // Catch: java.lang.Throwable -> L17
            if (r6 != 0) goto L2c
            java.lang.Class<android.os.UserManager> r6 = android.os.UserManager.class
            java.lang.Object r6 = r0.getSystemService(r6)     // Catch: java.lang.Throwable -> L17
            android.os.UserManager r6 = (android.os.UserManager) r6     // Catch: java.lang.Throwable -> L17
            defpackage.vk5.a = r6     // Catch: java.lang.Throwable -> L17
        L2c:
            android.os.UserManager r6 = defpackage.vk5.a     // Catch: java.lang.Throwable -> L17
            if (r6 != 0) goto L32
            r0 = r4
            goto L57
        L32:
            boolean r7 = r6.isUserUnlocked()     // Catch: java.lang.Throwable -> L17 java.lang.NullPointerException -> L46
            if (r7 != 0) goto L42
            android.os.UserHandle r7 = android.os.Process.myUserHandle()     // Catch: java.lang.Throwable -> L17 java.lang.NullPointerException -> L46
            boolean r0 = r6.isUserRunning(r7)     // Catch: java.lang.Throwable -> L17 java.lang.NullPointerException -> L46
            if (r0 != 0) goto L44
        L42:
            r0 = r4
            goto L53
        L44:
            r0 = r3
            goto L53
        L46:
            r6 = move-exception
            java.lang.String r7 = "DirectBootUtils"
            java.lang.String r8 = "Failed to check if user is unlocked."
            android.util.Log.w(r7, r8, r6)     // Catch: java.lang.Throwable -> L17
            defpackage.vk5.a = r1     // Catch: java.lang.Throwable -> L17
            int r5 = r5 + 1
            goto L1b
        L53:
            if (r0 == 0) goto L57
            defpackage.vk5.a = r1     // Catch: java.lang.Throwable -> L17
        L57:
            if (r0 == 0) goto L5b
            defpackage.vk5.b = r4     // Catch: java.lang.Throwable -> L17
        L5b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            r4 = r0
        L5d:
            if (r4 != 0) goto L60
            goto L91
        L60:
            ol5 r0 = new ol5     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
            r0.<init>(r9, r10, r3)     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
            java.lang.Object r9 = r0.b()     // Catch: java.lang.SecurityException -> L6a java.lang.NullPointerException -> L78 java.lang.IllegalStateException -> L7c
            goto L75
        L6a:
            long r2 = android.os.Binder.clearCallingIdentity()     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
            java.lang.Object r9 = r0.b()     // Catch: java.lang.Throwable -> L7e
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
        L75:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
            return r9
        L78:
            r9 = move-exception
            goto L83
        L7a:
            r9 = move-exception
            goto L83
        L7c:
            r9 = move-exception
            goto L83
        L7e:
            r9 = move-exception
            android.os.Binder.restoreCallingIdentity(r2)     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
            throw r9     // Catch: java.lang.NullPointerException -> L78 java.lang.SecurityException -> L7a java.lang.IllegalStateException -> L7c
        L83:
            java.lang.String r0 = "Unable to read GServices for: "
            java.lang.String r10 = r0.concat(r10)
            java.lang.String r0 = "GservicesLoader"
            android.util.Log.e(r0, r10, r9)
            return r1
        L8f:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L17
            throw r9
        L91:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rl5.f(java.lang.String):java.lang.String");
    }

    public void g(gx3 gx3Var) {
        uu5 uu5Var;
        synchronized (this.c) {
            if (((ArrayDeque) this.d) != null && !this.b) {
                this.b = true;
                while (true) {
                    synchronized (this.c) {
                        try {
                            uu5Var = (uu5) ((ArrayDeque) this.d).poll();
                            if (uu5Var == null) {
                                this.b = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    uu5Var.a(gx3Var);
                }
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                return ((Map) this.c).toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ rl5(Object obj, boolean z, Collection collection, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
        this.d = collection;
    }

    public rl5(String str, boolean z, Exception exc) {
        this.a = 1;
        this.b = z;
        this.c = str;
        this.d = exc;
    }

    public rl5(Context context) {
        this.a = 0;
        this.b = false;
        this.c = context;
        this.d = new nl5(null);
    }

    public rl5(StyleCreatorActivity styleCreatorActivity) {
        this.a = 4;
        this.d = styleCreatorActivity;
    }
}
