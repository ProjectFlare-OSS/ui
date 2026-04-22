package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class yi1 {
    public static final bg4 d;
    public static final bg4 e;
    public static final bg4 f;
    public static final bg4 g;
    public static final bg4 h;
    public static boolean k = true;
    public static final n9 a = new n9("CLOSED", 7);
    public static final n9 b = new n9("NULL", 7);
    public static final bg4 c = new bg4(1, 2, 0);
    public static final bg4 i = new bg4(11, 12, 6);
    public static final ii4 j = new ii4(29);

    static {
        int i2 = 4;
        d = new bg4(3, i2, 1);
        e = new bg4(i2, 5, 2);
        int i3 = 7;
        f = new bg4(6, i3, 3);
        int i4 = 8;
        g = new bg4(i3, i4, 4);
        h = new bg4(i4, 9, 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005f A[LOOP:0: B:4:0x000d->B:35:0x005f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0062 A[EDGE_INSN: B:43:0x0062->B:36:0x0062 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x005f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.of3 a(defpackage.du1 r8, boolean r9) {
        /*
            eo r0 = r8.F
            java.lang.Object r0 = r0.g
            w92 r0 = (defpackage.w92) r0
            int r1 = r0.e
            r1 = r1 & 8
            r2 = 0
            if (r1 == 0) goto L62
        Ld:
            if (r0 == 0) goto L62
            int r1 = r0.d
            r1 = r1 & 8
            if (r1 == 0) goto L59
            r1 = r0
            r3 = r2
        L17:
            if (r1 == 0) goto L59
            boolean r4 = r1 instanceof defpackage.mf3
            if (r4 == 0) goto L1f
            r2 = r1
            goto L62
        L1f:
            int r4 = r1.d
            r4 = r4 & 8
            if (r4 == 0) goto L54
            boolean r4 = r1 instanceof defpackage.hn0
            if (r4 == 0) goto L54
            r4 = 0
            r5 = r2
        L2b:
            r6 = 1
            if (r5 == 0) goto L51
            int r7 = r5.d
            r7 = r7 & 8
            if (r7 == 0) goto L4e
            int r4 = r4 + 1
            if (r4 != r6) goto L3a
            r1 = r5
            goto L4e
        L3a:
            if (r3 != 0) goto L45
            wc2 r3 = new wc2
            r6 = 16
            w92[] r6 = new defpackage.w92[r6]
            r3.<init>(r6)
        L45:
            if (r1 == 0) goto L4b
            r3.b(r1)
            r1 = r2
        L4b:
            r3.b(r5)
        L4e:
            w92 r5 = r5.g
            goto L2b
        L51:
            if (r4 != r6) goto L54
            goto L17
        L54:
            w92 r1 = defpackage.jg0.g(r3)
            goto L17
        L59:
            int r1 = r0.e
            r1 = r1 & 8
            if (r1 == 0) goto L62
            w92 r0 = r0.g
            goto Ld
        L62:
            r2.getClass()
            mf3 r2 = (defpackage.mf3) r2
            w92 r2 = (defpackage.w92) r2
            w92 r0 = r2.b
            kf3 r1 = r8.s()
            if (r1 != 0) goto L76
            kf3 r1 = new kf3
            r1.<init>()
        L76:
            of3 r2 = new of3
            r2.<init>(r0, r9, r8, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.a(du1, boolean):of3");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair b(java.io.RandomAccessFile r10, int r11) {
        /*
            r0 = 0
            if (r11 < 0) goto L8e
            r1 = 65535(0xffff, float:9.1834E-41)
            if (r11 > r1) goto L8e
            long r2 = r10.length()
            r4 = 22
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 >= 0) goto L13
            goto L70
        L13:
            long r6 = (long) r11
            long r4 = r2 - r4
            long r4 = java.lang.Math.min(r6, r4)
            int r11 = (int) r4
            r4 = 22
            int r11 = r11 + r4
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.allocate(r11)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r11.order(r5)
            int r6 = r11.capacity()
            long r6 = (long) r6
            long r2 = r2 - r6
            r10.seek(r2)
            byte[] r6 = r11.array()
            int r7 = r11.arrayOffset()
            int r8 = r11.capacity()
            r10.readFully(r6, r7, r8)
            java.nio.ByteOrder r10 = r11.order()
            if (r10 != r5) goto L88
            int r10 = r11.capacity()
            r5 = -1
            if (r10 >= r4) goto L4d
            goto L6d
        L4d:
            int r10 = r10 - r4
            int r4 = java.lang.Math.min(r10, r1)
            r6 = 0
        L53:
            if (r6 >= r4) goto L6d
            int r7 = r10 - r6
            int r8 = r11.getInt(r7)
            r9 = 101010256(0x6054b50, float:2.506985E-35)
            if (r8 != r9) goto L6a
            int r8 = r7 + 20
            short r8 = r11.getShort(r8)
            r8 = r8 & r1
            if (r8 != r6) goto L6a
            goto L6e
        L6a:
            int r6 = r6 + 1
            goto L53
        L6d:
            r7 = r5
        L6e:
            if (r7 != r5) goto L71
        L70:
            return r0
        L71:
            r11.position(r7)
            java.nio.ByteBuffer r10 = r11.slice()
            java.nio.ByteOrder r11 = java.nio.ByteOrder.LITTLE_ENDIAN
            r10.order(r11)
            long r0 = (long) r7
            long r2 = r2 + r0
            java.lang.Long r11 = java.lang.Long.valueOf(r2)
            android.util.Pair r10 = android.util.Pair.create(r10, r11)
            return r10
        L88:
            java.lang.String r10 = "ByteBuffer byte order must be little endian"
            defpackage.xw.l(r10)
            return r0
        L8e:
            java.lang.String r10 = "maxCommentSize: "
            java.lang.String r10 = defpackage.rj2.c(r11, r10)
            defpackage.xw.l(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.b(java.io.RandomAccessFile, int):android.util.Pair");
    }

    public static final byte[] c(byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
        messageDigest.update(new byte[]{0, 0, 0, 16});
        messageDigest.update(bArr);
        messageDigest.update(bArr2);
        byte[] bArrDigest = messageDigest.digest();
        if (bArrDigest.length < 4) {
            return null;
        }
        return new byte[]{0, bArrDigest[0], bArrDigest[1], bArrDigest[2], bArrDigest[3]};
    }

    public static final int d(t02 t02Var, vf1 vf1Var) {
        t02 t02VarZ = t02Var.Z();
        if (t02VarZ == null) {
            mk1.b("Child of " + t02Var + " cannot be null when calculating alignment line");
        }
        if (t02Var.e0().a().containsKey(vf1Var)) {
            Integer num = (Integer) t02Var.e0().a().get(vf1Var);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iY = t02VarZ.Y(vf1Var);
            if (iY != Integer.MIN_VALUE) {
                t02VarZ.j = true;
                t02Var.k = true;
                t02Var.n0();
                t02VarZ.j = false;
                t02Var.k = false;
                return iY + ((int) (vf1Var instanceof vf1 ? t02VarZ.g0() & 4294967295L : t02VarZ.g0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static void e(rn3 rn3Var, List list, ca0 ca0Var) {
        List list2 = list;
        if (list2.isEmpty()) {
            return;
        }
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            int iC = rn3Var.c((pb) list.get(i2));
            int iM = rn3Var.M(rn3Var.b, rn3Var.r(iC));
            Object obj = iM < rn3Var.g(rn3Var.b, rn3Var.r(iC + 1)) ? rn3Var.c[rn3Var.h(iM)] : l90.a;
            x13 x13Var = obj instanceof x13 ? (x13) obj : null;
            if (x13Var != null) {
                x13Var.a = ca0Var;
            }
        }
    }

    public static void f(StringBuilder sb, Object obj, q81 q81Var) {
        if (q81Var != null) {
            sb.append((CharSequence) q81Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static int g(Context context, String str) {
        if (str != null) {
            return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : new ng2(context).a.areNotificationsEnabled() ? 0 : -1;
        }
        ki4.q("permission must be non-null");
        return 0;
    }

    public static final boolean h(v41 v41Var, boolean z) {
        int iOrdinal = v41Var.d0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                v41 v41VarU = nl1.u(v41Var);
                if (!(v41VarU != null ? h(v41VarU, z) : true)) {
                    return false;
                }
                v41Var.a0(t41.b, t41.c);
                return true;
            }
            if (iOrdinal == 2) {
                return z;
            }
            if (iOrdinal != 3) {
                ki4.a();
                return false;
            }
        }
        return true;
    }

    public static boolean i(int[] iArr, int i2) {
        if (iArr != null) {
            for (int i3 : iArr) {
                if (i3 == i2) {
                    return true;
                }
            }
        }
        return false;
    }

    public static float[] j(float[] fArr, int i2) {
        if (i2 < 0) {
            m23.h();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:44:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0095 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.br2[] l(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.l(java.lang.String):br2[]");
    }

    public static ArrayList m(ArrayList arrayList, int i2, Context context, pi1 pi1Var) {
        String strO;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ut3 ut3Var = (ut3) obj;
            ut3 ut3Var2 = xt3.a;
            int[] iArrE = pi1Var.e(xt3.l(ut3Var));
            if (wt3.a[ut3Var.ordinal()] == 5) {
                strO = context.getString(R.string.style_android_base);
                strO.getClass();
            } else {
                strO = xt3.o(ut3Var, context);
            }
            arrayList2.add(new si1(i2, strO, iArrE, ut3Var));
        }
        return arrayList2;
    }

    public static final Object n(cf3 cf3Var, long j2, e91 e91Var) {
        while (true) {
            if (cf3Var.c >= j2 && !cf3Var.d()) {
                return cf3Var;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = la0.a;
            Object obj = atomicReferenceFieldUpdater.get(cf3Var);
            n9 n9Var = a;
            if (obj == n9Var) {
                return n9Var;
            }
            cf3 cf3Var2 = (cf3) ((la0) obj);
            if (cf3Var2 == null) {
                cf3Var2 = (cf3) e91Var.invoke(Long.valueOf(cf3Var.c + 1), cf3Var);
                while (!atomicReferenceFieldUpdater.compareAndSet(cf3Var, null, cf3Var2)) {
                    if (atomicReferenceFieldUpdater.get(cf3Var) != null) {
                        break;
                    }
                }
                if (cf3Var.d()) {
                    cf3Var.e();
                }
            }
            cf3Var = cf3Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList o(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            v63 r1 = new v63
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.w63.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.w63.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            u63 r5 = (defpackage.u63) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = defpackage.w63.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.v60.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = defpackage.w63.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.w63.b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            u63 r0 = new u63     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L9f
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.o(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static boolean q(MotionEvent motionEvent, int i2) {
        return (motionEvent.getSource() & i2) == i2;
    }

    public static final eh0 s(v41 v41Var) {
        int iOrdinal = v41Var.d0().ordinal();
        eh0 eh0Var = eh0.a;
        if (iOrdinal != 0) {
            eh0 eh0Var2 = eh0.b;
            if (iOrdinal == 1) {
                v41 v41VarU = nl1.u(v41Var);
                if (v41VarU == null) {
                    xw.l("ActiveParent with no focused child");
                    return null;
                }
                eh0 eh0VarS = s(v41VarU);
                eh0 eh0Var3 = eh0VarS != eh0Var ? eh0VarS : null;
                if (eh0Var3 != null) {
                    return eh0Var3;
                }
                if (v41Var.q) {
                    return eh0Var;
                }
                v41Var.q = true;
                try {
                    r41 r41VarB0 = v41Var.b0();
                    xa0 xa0Var = (xa0) jg0.y(v41Var).getFocusOwner();
                    v41 v41VarL = xa0Var.l();
                    r41VarB0.k.getClass();
                    v41 v41VarL2 = xa0Var.l();
                    return (v41VarL == v41VarL2 || v41VarL2 == null) ? eh0Var : s41.d == s41.c ? eh0Var2 : eh0.c;
                } finally {
                    v41Var.q = false;
                }
            }
            if (iOrdinal == 2) {
                return eh0Var2;
            }
            if (iOrdinal != 3) {
                ki4.a();
                return null;
            }
        }
        return eh0Var;
    }

    public static final eh0 t(v41 v41Var) {
        if (!v41Var.r) {
            v41Var.r = true;
            try {
                r41 r41VarB0 = v41Var.b0();
                xa0 xa0Var = (xa0) jg0.y(v41Var).getFocusOwner();
                v41 v41VarL = xa0Var.l();
                r41VarB0.j.getClass();
                v41 v41VarL2 = xa0Var.l();
                if (v41VarL != v41VarL2 && v41VarL2 != null) {
                    return s41.d == s41.c ? eh0.b : eh0.c;
                }
            } finally {
                v41Var.r = false;
            }
        }
        return eh0.a;
    }

    public static final eh0 u(v41 v41Var) {
        w92 w92VarG;
        eo eoVar;
        int iOrdinal = v41Var.d0().ordinal();
        eh0 eh0Var = eh0.a;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                v41 v41VarU = nl1.u(v41Var);
                if (v41VarU != null) {
                    return s(v41VarU);
                }
                xw.l("ActiveParent with no focused child");
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    ki4.a();
                    return null;
                }
                if (!v41Var.b.o) {
                    mk1.b("visitAncestors called on an unattached node");
                }
                w92 w92Var = v41Var.b.f;
                du1 du1VarX = jg0.x(v41Var);
                loop0: while (true) {
                    if (du1VarX == null) {
                        w92VarG = null;
                        break;
                    }
                    if ((((w92) du1VarX.F.g).e & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                        while (w92Var != null) {
                            if ((w92Var.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                w92VarG = w92Var;
                                wc2 wc2Var = null;
                                while (w92VarG != null) {
                                    if (w92VarG instanceof v41) {
                                        break loop0;
                                    }
                                    if ((w92VarG.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0 && (w92VarG instanceof hn0)) {
                                        int i2 = 0;
                                        for (w92 w92Var2 = null; w92Var2 != null; w92Var2 = w92Var2.g) {
                                            if ((w92Var2.d & UserMetadata.MAX_ATTRIBUTE_SIZE) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    w92VarG = w92Var2;
                                                } else {
                                                    if (wc2Var == null) {
                                                        wc2Var = new wc2(new w92[16]);
                                                    }
                                                    if (w92VarG != null) {
                                                        wc2Var.b(w92VarG);
                                                        w92VarG = null;
                                                    }
                                                    wc2Var.b(w92Var2);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    w92VarG = jg0.g(wc2Var);
                                }
                            }
                            w92Var = w92Var.f;
                        }
                    }
                    du1VarX = du1VarX.q();
                    w92Var = (du1VarX == null || (eoVar = du1VarX.F) == null) ? null : (dx3) eoVar.f;
                }
                v41 v41Var2 = (v41) w92VarG;
                if (v41Var2 == null) {
                    return eh0Var;
                }
                int iOrdinal2 = v41Var2.d0().ordinal();
                if (iOrdinal2 == 0) {
                    return t(v41Var2);
                }
                if (iOrdinal2 == 1) {
                    return u(v41Var2);
                }
                if (iOrdinal2 == 2) {
                    return eh0.b;
                }
                if (iOrdinal2 != 3) {
                    ki4.a();
                    return null;
                }
                eh0 eh0VarU = u(v41Var2);
                eh0 eh0Var2 = eh0VarU != eh0Var ? eh0VarU : null;
                return eh0Var2 == null ? t(v41Var2) : eh0Var2;
            }
        }
        return eh0Var;
    }

    public static final void v(rz rzVar, ee0 ee0Var, boolean z) {
        Object obj = rz.g.get(rzVar);
        Throwable thE = rzVar.e(obj);
        Object i73Var = thE != null ? new i73(thE) : rzVar.f(obj);
        if (!z) {
            ee0Var.resumeWith(i73Var);
            return;
        }
        ee0Var.getClass();
        kp0 kp0Var = (kp0) ee0Var;
        ge0 ge0Var = kp0Var.e;
        Object obj2 = kp0Var.g;
        ye0 context = ge0Var.getContext();
        Object objI = ow.I(context, obj2);
        t44 t44VarC0 = objI != ow.c ? q74.c0(ge0Var, context, objI) : null;
        try {
            ge0Var.resumeWith(i73Var);
            if (t44VarC0 == null || t44VarC0.e0()) {
                ow.E(context, objI);
            }
        } catch (Throwable th) {
            if (t44VarC0 == null || t44VarC0.e0()) {
                ow.E(context, objI);
            }
            throw th;
        }
    }

    public static void w(Context context, s15 s15Var, int i2, String str) throws Exception {
        ArrayList arrayListM;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_icon_styles_recyclerview, (ViewGroup) null, false);
        if (viewInflate == null) {
            ki4.q("rootView");
            return;
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate;
        d42 d42Var = new d42(context);
        d42Var.y(R.string.icon_style);
        ((wa) d42Var.c).t = recyclerView;
        d42Var.t(android.R.string.cancel, null);
        ab abVarD = d42Var.d();
        ut3 ut3Var = xt3.a;
        ArrayList arrayListE = ei4.e(ut3.y, ut3.c, ut3.d, ut3.f, ut3.g, ut3.h, ut3.l, ut3.p, ut3.q, ut3.s, ut3.v, ut3.w, ut3.C, ut3.D);
        int i3 = 2;
        if (str == null) {
            arrayListM = m(arrayListE, i2, context, new z51(i3));
        } else {
            int i4 = 3;
            if (str.equals(context.getString(R.string.key_custom_style_icon_style_brightness))) {
                arrayListM = m(arrayListE, i2, context, new u11(i4));
            } else if (str.equals(context.getString(R.string.key_custom_style_icon_style_media))) {
                arrayListM = m(arrayListE, i2, context, new m51(i4));
            } else if (str.equals(context.getString(R.string.key_custom_style_icon_style_ring))) {
                arrayListM = m(arrayListE, i2, context, new z51(i4));
            } else {
                int i5 = 4;
                if (str.equals(context.getString(R.string.key_custom_style_icon_style_alarm))) {
                    arrayListM = m(arrayListE, i2, context, new u11(i5));
                } else if (str.equals(context.getString(R.string.key_custom_style_icon_style_voice_call))) {
                    arrayListM = m(arrayListE, i2, context, new m51(i5));
                } else if (str.equals(context.getString(R.string.key_custom_style_icon_style_voice_call_bt))) {
                    arrayListM = m(arrayListE, i2, context, new z51(i5));
                } else {
                    int i6 = 5;
                    if (str.equals(context.getString(R.string.key_custom_style_icon_style_notification))) {
                        arrayListM = m(arrayListE, i2, context, new u11(i6));
                    } else if (str.equals(context.getString(R.string.key_custom_style_icon_style_cast))) {
                        arrayListM = m(arrayListE, i2, context, new m51(i6));
                    } else {
                        if (!str.equals(context.getString(R.string.key_custom_style_icon_style_system))) {
                            throw new Exception("Unexpected iconStyleKey: ".concat(str));
                        }
                        arrayListM = m(arrayListE, i2, context, new m51(i3));
                    }
                }
            }
        }
        if (arrayListM.size() > 1) {
            p50.F(arrayListM, new w41(14));
        }
        xg0 xg0Var = new xg0(22, s15Var, abVarD);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorText, typedValue, true);
        recyclerView.setAdapter(new qi1(arrayListM, xg0Var, typedValue.data));
        recyclerView.setLayoutManager(new LinearLayoutManager(false));
        abVarD.show();
    }

    public static void x(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT >= 29) {
            wk.s(viewGroup, z);
        } else if (k) {
            try {
                wk.s(viewGroup, z);
            } catch (NoSuchMethodError unused) {
                k = false;
            }
        }
    }

    public static final Object y(ye0 ye0Var, Object obj, Object obj2, e91 e91Var, ee0 ee0Var) {
        Object objInvoke;
        Object objI = ow.I(ye0Var, obj2);
        try {
            gq3 gq3Var = new gq3(ee0Var, ye0Var);
            if (e91Var == null) {
                objInvoke = y25.C(e91Var, obj, gq3Var);
            } else {
                z34.g(2, e91Var);
                objInvoke = e91Var.invoke(obj, gq3Var);
            }
            ow.E(ye0Var, objI);
            if (objInvoke == lf0.a) {
                ee0Var.getClass();
            }
            return objInvoke;
        } catch (Throwable th) {
            ow.E(ye0Var, objI);
            throw th;
        }
    }

    public static boolean z() {
        if (Build.VERSION.SDK_INT < 31) {
            return Build.DEVICE.startsWith("generic");
        }
        String str = Build.FINGERPRINT;
        return str.contains("generic") || str.contains("emulator") || Build.HARDWARE.contains("ranchu");
    }

    public abstract Intent k(Context context, Object obj);

    public wa1 p(Context context, Object obj) {
        return null;
    }

    public abstract Object r(Intent intent, int i2);
}
