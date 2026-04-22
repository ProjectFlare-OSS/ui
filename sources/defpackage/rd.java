package defpackage;

import ads_mobile_sdk.ib;
import ads_mobile_sdk.r8;
import android.R;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.media.MediaRoute2Info;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.util.TypedValue;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rd {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData, R.attr.fillType};
    public static final int[] e = {R.attr.drawable};
    public static final int[] f = {R.attr.name, R.attr.animation};
    public static final md4 g = new md4(0.31006f, 0.31616f);
    public static final md4 h = new md4(0.34567f, 0.3585f);
    public static final md4 i = new md4(0.32168f, 0.33767f);
    public static final md4 j = new md4(0.31271f, 0.32902f);
    public static final float[] k = {0.964212f, 1.0f, 0.825188f};
    public static final n9 l = new n9("NONE", 7);
    public static final n9 m = new n9("PENDING", 7);
    public static final ii4 n = new ii4(21);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(long r6, defpackage.e91 r8, defpackage.ge0 r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof defpackage.k04
            if (r0 == 0) goto L13
            r0 = r9
            k04 r0 = (defpackage.k04) r0
            int r1 = r0.v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.v = r1
            goto L18
        L13:
            k04 r0 = new k04
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.u
            int r1 = r0.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            v33 r6 = r0.t
            defpackage.wx4.L(r9)     // Catch: defpackage.i04 -> L28
            return r9
        L28:
            r7 = move-exception
            goto L56
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L30:
            defpackage.wx4.L(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3a
            goto L5c
        L3a:
            v33 r9 = new v33
            r9.<init>()
            r0.t = r9     // Catch: defpackage.i04 -> L54
            r0.v = r3     // Catch: defpackage.i04 -> L54
            j04 r1 = new j04     // Catch: defpackage.i04 -> L54
            r1.<init>(r6, r0)     // Catch: defpackage.i04 -> L54
            r9.a = r1     // Catch: defpackage.i04 -> L54
            java.lang.Object r6 = w(r1, r8)     // Catch: defpackage.i04 -> L54
            lf0 r7 = defpackage.lf0.a
            if (r6 != r7) goto L53
            return r7
        L53:
            return r6
        L54:
            r7 = move-exception
            r6 = r9
        L56:
            ep1 r8 = r7.a
            java.lang.Object r6 = r6.a
            if (r8 != r6) goto L5d
        L5c:
            return r2
        L5d:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.A(long, e91, ge0):java.lang.Object");
    }

    public static void B(Parcel parcel, int i2, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iL = L(parcel, i2);
        parcel.writeBundle(bundle);
        M(parcel, iL);
    }

    public static void C(Parcel parcel, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        int iL = L(parcel, 2);
        parcel.writeByteArray(bArr);
        M(parcel, iL);
    }

    public static void D(Parcel parcel, int i2, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iL = L(parcel, i2);
        parcel.writeStrongBinder(iBinder);
        M(parcel, iL);
    }

    public static void E(Parcel parcel, int i2, Parcelable parcelable, int i3) {
        if (parcelable == null) {
            return;
        }
        int iL = L(parcel, i2);
        parcelable.writeToParcel(parcel, i3);
        M(parcel, iL);
    }

    public static void F(Parcel parcel, int i2, String str) {
        if (str == null) {
            return;
        }
        int iL = L(parcel, i2);
        parcel.writeString(str);
        M(parcel, iL);
    }

    public static void G(Parcel parcel, int i2, Parcelable[] parcelableArr, int i3) {
        if (parcelableArr == null) {
            return;
        }
        int iL = L(parcel, i2);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i3);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        M(parcel, iL);
    }

    public static void H(Parcel parcel, int i2, List list) {
        if (list == null) {
            return;
        }
        int iL = L(parcel, i2);
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            Parcelable parcelable = (Parcelable) list.get(i3);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        M(parcel, iL);
    }

    public static void J(Parcel parcel, int i2, int i3) {
        parcel.writeInt(i2 | (i3 << 16));
    }

    public static void K(Object obj) {
        if (obj != null) {
            return;
        }
        ki4.q("Cannot return null from a non-@Nullable @Provides method");
    }

    public static int L(Parcel parcel, int i2) {
        parcel.writeInt(i2 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void M(Parcel parcel, int i2) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i2 - 4);
        parcel.writeInt(iDataPosition - i2);
        parcel.setDataPosition(iDataPosition);
    }

    public static final long a(float f2, boolean z, boolean z2) {
        return (((z ? 1L : 0L) | (z2 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static final zq3 b(Object obj) {
        if (obj == null) {
            obj = yi1.b;
        }
        return new zq3(obj);
    }

    public static int c(String str, int i2) {
        return s82.k(i2, str, 31);
    }

    public static r8 d(w6 w6Var, String str, int i2) {
        w6Var.getClass();
        str.getClass();
        return new r8(w6Var, str, i2);
    }

    public static final long e(long j2, float f2) {
        int iM = (wx4.M(j2) >> 24) & 255;
        return wx4.b(((int) ll0.n((r3 & 255) * f2, 0.0f, 255.0f)) | (iM << 24) | (((int) ll0.n(((r3 >> 16) & 255) * f2, 0.0f, 255.0f)) << 16) | (((int) ll0.n(((r3 >> 8) & 255) * f2, 0.0f, 255.0f)) << 8));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long f(long r12, float r14) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.f(long, float):long");
    }

    public static /* synthetic */ r8 g(w6 w6Var, String str, int i2) {
        if ((i2 & 1) != 0) {
            w6Var = w6.a;
        }
        if ((i2 & 2) != 0) {
            str = "";
        }
        return d(w6Var, str, 0);
    }

    public static final float j(Context context, float f2) {
        return TypedValue.applyDimension(1, f2, context.getResources().getDisplayMetrics());
    }

    public static ta4 k(Class cls) throws InvocationTargetException {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object objNewInstance = declaredConstructor.newInstance(null);
                objNewInstance.getClass();
                return (ta4) objNewInstance;
            } catch (IllegalAccessException e2) {
                m23.o("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                m23.o("Cannot create an instance of ", cls, e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            m23.o("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    public static final File l(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static final float m(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final ArrayList n(f90 f90Var) {
        int[] iArr = {ib.d1, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = f90Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < size) {
            int i3 = i2 + 1;
            g90 g90Var = (g90) list.get(i2);
            if (!bm.V(iArr, g90Var.a)) {
                if (g90Var.a == 100) {
                    int i4 = i2 + 2;
                    if (i4 < size && ((g90) list.get(i4)).a == 1000) {
                        break;
                    }
                    q50.I(arrayList);
                } else {
                    arrayList.add(g90Var);
                }
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static ArrayList o(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        context.getClass();
        int i2 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            runningAppProcesses = cw0.a;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : runningAppProcesses) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj2 = arrayList.get(i4);
            i4++;
            if (((ActivityManager.RunningAppProcessInfo) obj2).uid == i2) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(m50.E(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj3;
            String str2 = runningAppProcessInfo.processName;
            str2.getClass();
            arrayList3.add(new lx2(str2, runningAppProcessInfo.pid, runningAppProcessInfo.importance, um1.d(runningAppProcessInfo.processName, str)));
        }
        return arrayList3;
    }

    public static lx2 p(Context context) {
        Object obj;
        String strQ;
        context.getClass();
        int iMyPid = Process.myPid();
        ArrayList arrayListO = o(context);
        int size = arrayListO.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayListO.get(i2);
            i2++;
            if (((lx2) obj).b == iMyPid) {
                break;
            }
        }
        lx2 lx2Var = (lx2) obj;
        if (lx2Var != null) {
            return lx2Var;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 33) {
            strQ = Process.myProcessName();
            strQ.getClass();
        } else if ((i3 < 28 || (strQ = Application.getProcessName()) == null) && (strQ = jw.q()) == null) {
            strQ = "";
        }
        return new lx2(strQ, iMyPid, 0, false);
    }

    public static ArrayList q(List list) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaRoute2Info mediaRoute2InfoC = m3.c(it.next());
            if (mediaRoute2InfoC != null) {
                arrayList.add(mediaRoute2InfoC.getId());
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.oy r(defpackage.ge1 r26) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.r(ge1):oy");
    }

    public static final void s(float[] fArr, float[] fArr2) {
        float fM = m(fArr2, 0, fArr, 0);
        float fM2 = m(fArr2, 0, fArr, 1);
        float fM3 = m(fArr2, 0, fArr, 2);
        float fM4 = m(fArr2, 0, fArr, 3);
        float fM5 = m(fArr2, 1, fArr, 0);
        float fM6 = m(fArr2, 1, fArr, 1);
        float fM7 = m(fArr2, 1, fArr, 2);
        float fM8 = m(fArr2, 1, fArr, 3);
        float fM9 = m(fArr2, 2, fArr, 0);
        float fM10 = m(fArr2, 2, fArr, 1);
        float fM11 = m(fArr2, 2, fArr, 2);
        float fM12 = m(fArr2, 2, fArr, 3);
        float fM13 = m(fArr2, 3, fArr, 0);
        float fM14 = m(fArr2, 3, fArr, 1);
        float fM15 = m(fArr2, 3, fArr, 2);
        float fM16 = m(fArr2, 3, fArr, 3);
        fArr[0] = fM;
        fArr[1] = fM2;
        fArr[2] = fM3;
        fArr[3] = fM4;
        fArr[4] = fM5;
        fArr[5] = fM6;
        fArr[6] = fM7;
        fArr[7] = fM8;
        fArr[8] = fM9;
        fArr[9] = fM10;
        fArr[10] = fM11;
        fArr[11] = fM12;
        fArr[12] = fM13;
        fArr[13] = fM14;
        fArr[14] = fM15;
        fArr[15] = fM16;
    }

    public static final int t(ef3 ef3Var, int i2) {
        int i3;
        int[] iArr = ef3Var.f;
        int i4 = i2 + 1;
        int length = ef3Var.e.length;
        iArr.getClass();
        int i5 = length - 1;
        int i6 = 0;
        while (true) {
            if (i6 <= i5) {
                i3 = (i6 + i5) >>> 1;
                int i7 = iArr[i3];
                if (i7 >= i4) {
                    if (i7 <= i4) {
                        break;
                    }
                    i5 = i3 - 1;
                } else {
                    i6 = i3 + 1;
                }
            } else {
                i3 = (-i6) - 1;
                break;
            }
        }
        return i3 >= 0 ? i3 : ~i3;
    }

    public static final void u(bl2 bl2Var, int i2, Object obj) {
        bl2Var.s[(bl2Var.t - bl2Var.o[bl2Var.p - 1].b) + i2] = obj;
    }

    public static final void v(bl2 bl2Var, int i2, Object obj, int i3, Object obj2) {
        int i4 = bl2Var.t - bl2Var.o[bl2Var.p - 1].b;
        Object[] objArr = bl2Var.s;
        objArr[i2 + i4] = obj;
        objArr[i4 + i3] = obj2;
    }

    public static final Object w(j04 j04Var, e91 e91Var) {
        vl5.y(j04Var, true, new yp0(0, rx.x(j04Var.d.getContext()).u(j04Var.e, j04Var, j04Var.c)));
        return y25.z(j04Var, false, j04Var, e91Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.l62 x(android.media.MediaRoute2Info r13) {
        /*
            Method dump skipped, instruction units count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rd.x(android.media.MediaRoute2Info):l62");
    }

    public static final boolean y(Throwable th, o81 o81Var) {
        List listAsList;
        Object objInvoke;
        th.getClass();
        Integer num = vn1.a;
        mo0 mo0Var = null;
        if (num == null || num.intValue() >= 19) {
            Throwable[] suppressed = th.getSuppressed();
            suppressed.getClass();
            listAsList = Arrays.asList(suppressed);
            listAsList.getClass();
        } else {
            Method method = xs2.b;
            if (method == null || (objInvoke = method.invoke(th, null)) == null) {
                listAsList = cw0.a;
            } else {
                listAsList = Arrays.asList((Throwable[]) objInvoke);
                listAsList.getClass();
            }
        }
        int size = listAsList.size();
        boolean z = false;
        for (int i2 = 0; i2 < size; i2++) {
            if (((Throwable) listAsList.get(i2)) instanceof mo0) {
                return false;
            }
        }
        try {
            f90 f90Var = (f90) o81Var.invoke();
            if (f90Var != null && !f90Var.a.isEmpty()) {
                z = true;
            }
            if (z) {
                f90Var.getClass();
                mo0Var = new mo0(f90Var);
            }
        } catch (Throwable th2) {
            mo0Var = th2;
        }
        if (mo0Var != null) {
            sg0.f(th, mo0Var);
        }
        return z;
    }

    public static final Object z(long j2, e91 e91Var, ge0 ge0Var) {
        long jN = rx.N(j2);
        if (jN > 0) {
            return w(new j04(jN, ge0Var), e91Var);
        }
        throw new i04("Timed out immediately", null);
    }

    public abstract long I();

    public gh h(Context context, Looper looper, q7 q7Var, Object obj, ob1 ob1Var, pb1 pb1Var) {
        return i(context, looper, q7Var, obj, (xz4) ob1Var, (xz4) pb1Var);
    }

    public gh i(Context context, Looper looper, q7 q7Var, Object obj, xz4 xz4Var, xz4 xz4Var2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }
}
