package defpackage;

import ads_mobile_sdk.e1;
import ads_mobile_sdk.h1;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.volumepanel.R;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class cf1 implements o72 {
    public static q70 b;
    public static boolean c;
    public static p63 e;
    public static String f;
    public final /* synthetic */ int a;
    public static final Object d = new Object();
    public static final Object g = new Object();
    public static final Object h = new Object();
    public static final ii4 i = new ii4(20);
    public static final String[] j = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] k = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};

    public static g21 A(Context context) {
        try {
            ApplicationInfo applicationInfoY = y(context);
            if (applicationInfoY != null) {
                Log.d("HttpFlagsLoader", "Found application exporting HTTP flags: " + applicationInfoY.packageName);
                File file = new File(new File(new File(applicationInfoY.deviceProtectedDataDir), "app_httpflags"), "flags.binarypb");
                Log.d("HttpFlagsLoader", "HTTP flags file path: " + file.getAbsolutePath());
                g21 g21VarB = B(file);
                if (g21VarB != null) {
                    Log.d("HttpFlagsLoader", "Successfully loaded HTTP flags: " + g21VarB);
                    return g21VarB;
                }
            }
            return null;
        } catch (RuntimeException e2) {
            Log.i("HttpFlagsLoader", "Unable to load HTTP flags file", e2);
            return null;
        }
    }

    public static g21 B(File file) {
        ud3.b("HttpFlagsLoader#loadFlagsFile");
        try {
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    g21 g21VarG = g21.g(fileInputStream);
                    fileInputStream.close();
                    Trace.endSection();
                    return g21VarG;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    Trace.endSection();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (FileNotFoundException unused) {
            Log.i("HttpFlagsLoader", "HTTP flags file `" + file.getPath() + "` is missing. This is expected if HTTP flags functionality is currently disabled in the host system.");
            Trace.endSection();
            return null;
        } catch (IOException e2) {
            throw new RuntimeException("Unable to read HTTP flags file", e2);
        }
    }

    public static double C(double d2, double d3, double d4, double d5, double d6) {
        return ((d6 - d5) * ((d2 - d3) / (d4 - d3))) + d5;
    }

    public static void D(File file, File file2) throws IOException {
        file.getClass();
        file2.getClass();
        if (file.equals(file2)) {
            xw.l(ll0.C("Source %s and destination %s must be different", file, file2));
            return;
        }
        if (file.renameTo(file2)) {
            return;
        }
        if (file.equals(file2)) {
            xw.l(ll0.C("Source %s and destination %s must be different", file, file2));
            return;
        }
        wz0[] wz0VarArr = new wz0[0];
        int i2 = uj1.c;
        int length = wz0VarArr.length;
        Collection collectionQ = length != 0 ? length != 1 ? uj1.q(wz0VarArr.length, (Object[]) wz0VarArr.clone()) : new vj1(wz0VarArr[0]) : u43.j;
        r40 r40Var = new r40(r40.d);
        ArrayDeque arrayDeque = r40Var.b;
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            arrayDeque.addFirst(fileInputStream);
            FileOutputStream fileOutputStream = new FileOutputStream(file2, collectionQ.contains(wz0.a));
            arrayDeque.addFirst(fileOutputStream);
            int i3 = yx.a;
            byte[] bArr = new byte[UserMetadata.MAX_INTERNAL_KEY_SIZE];
            while (true) {
                int i4 = fileInputStream.read(bArr);
                if (i4 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i4);
                }
            }
            r40Var.close();
            if (file.delete()) {
                return;
            }
            if (file2.delete()) {
                zz0.i(file, "Unable to delete ");
            } else {
                zz0.i(file2, "Unable to delete ");
            }
        } catch (Throwable th) {
            try {
                r40Var.c = th;
                qz3.a(th);
                throw new RuntimeException(th);
            } catch (Throwable th2) {
                r40Var.close();
                throw th2;
            }
        }
    }

    public static y52 E(Context context) {
        context.getClass();
        StringBuilder sb = new StringBuilder("AdServicesInfo.version=");
        int i2 = Build.VERSION.SDK_INT;
        j6 j6Var = j6.a;
        sb.append(i2 >= 33 ? j6Var.a() : 0);
        Log.d("MeasurementManager", sb.toString());
        if ((i2 >= 33 ? j6Var.a() : 0) >= 5) {
            Object systemService = context.getSystemService((Class<Object>) ch1.n());
            systemService.getClass();
            return new w52(ch1.f(systemService));
        }
        i6 i6Var = i6.a;
        Object objInvoke = null;
        if (((i2 == 31 || i2 == 32) ? i6Var.a() : 0) < 9) {
            return null;
        }
        try {
            objInvoke = new v52(context, i).invoke(context);
        } catch (NoClassDefFoundError unused) {
            StringBuilder sb2 = new StringBuilder("Unable to find adservices code, check manifest for uses-library tag, versionS=");
            int i3 = Build.VERSION.SDK_INT;
            sb2.append((i3 == 31 || i3 == 32) ? i6Var.a() : 0);
            Log.d("MeasurementManager", sb2.toString());
        }
        return (y52) objInvoke;
    }

    public static void F(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Animator animator = (Animator) arrayList.get(i2);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static final void G(rn3 rn3Var, il ilVar, int i2) {
        while (true) {
            int i3 = rn3Var.v;
            if (i2 > i3 && i2 < rn3Var.u) {
                return;
            }
            if (i3 == 0 && i2 == 0) {
                return;
            }
            rn3Var.L();
            if (rn3Var.y(rn3Var.v)) {
                ilVar.h();
            }
            rn3Var.j();
        }
    }

    public static boolean H(Parcel parcel, int i2) {
        T(parcel, i2, 4);
        return parcel.readInt() != 0;
    }

    public static IBinder I(Parcel parcel, int i2) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iL);
        return strongBinder;
    }

    public static int J(Parcel parcel, int i2) {
        T(parcel, i2, 4);
        return parcel.readInt();
    }

    public static long K(Parcel parcel, int i2) {
        T(parcel, i2, 8);
        return parcel.readLong();
    }

    public static int L(Parcel parcel, int i2) {
        return (i2 & (-65536)) != -65536 ? (char) (i2 >> 16) : parcel.readInt();
    }

    public static BitmapDrawable M(Context context, Drawable drawable, int i2, int i3) {
        Bitmap bitmapCreateBitmap;
        Bitmap bitmap;
        if (drawable instanceof BitmapDrawable) {
            bitmap = ((BitmapDrawable) drawable).getBitmap();
        } else {
            if (drawable instanceof k84) {
                k84 k84Var = (k84) drawable;
                bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                k84Var.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                k84Var.draw(canvas);
            } else {
                if (!(drawable instanceof VectorDrawable)) {
                    xw.l("Unsupported drawable type");
                    return null;
                }
                VectorDrawable vectorDrawable = (VectorDrawable) drawable;
                bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                vectorDrawable.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
                vectorDrawable.draw(canvas2);
            }
            bitmap = bitmapCreateBitmap;
        }
        return new BitmapDrawable(context.getResources(), Bitmap.createScaledBitmap(bitmap, i2, i3, true));
    }

    public static void N(Parcel parcel, int i2) {
        parcel.setDataPosition(parcel.dataPosition() + L(parcel, i2));
    }

    public static final int O(rb2 rb2Var) {
        int iB;
        int i2 = rb2Var.b;
        int iB2 = rb2Var.b(0);
        while (rb2Var.b != 0 && rb2Var.b(0) == iB2) {
            int i3 = rb2Var.b;
            if (i3 == 0) {
                throw new NoSuchElementException("IntList is empty.");
            }
            rb2Var.d(0, rb2Var.a[i3 - 1]);
            rb2Var.c(rb2Var.b - 1);
            int i4 = rb2Var.b;
            int i5 = i4 >>> 1;
            int i6 = 0;
            while (i6 < i5) {
                int iB3 = rb2Var.b(i6);
                int i7 = (i6 + 1) * 2;
                int i8 = i7 - 1;
                int iB4 = rb2Var.b(i8);
                if (i7 >= i4 || (iB = rb2Var.b(i7)) <= iB4) {
                    if (iB4 > iB3) {
                        rb2Var.d(i6, iB4);
                        rb2Var.d(i8, iB3);
                        i6 = i8;
                    }
                } else if (iB > iB3) {
                    rb2Var.d(i6, iB);
                    rb2Var.d(i7, iB3);
                    i6 = i7;
                }
            }
        }
        return iB2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [h13, wq] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList P(nn3 nn3Var, int i2, Integer num) {
        ?? h13Var = new h13(nn3Var);
        int iQ = nn3Var.q(i2);
        pb pbVarA = nn3Var.a(i2);
        while (i2 >= 0) {
            h13Var.o(nn3Var.i(i2), nn3Var.k(i2) ? nn3Var.p(nn3Var.b, i2) : l90.a, nn3Var.a.o(i2), num);
            if (iQ >= 0) {
                pb pbVar = pbVarA;
                pbVarA = nn3Var.a(iQ);
                i2 = iQ;
                iQ = nn3Var.q(iQ);
                num = pbVar;
            } else {
                i2 = iQ;
                num = pbVarA;
            }
        }
        return (ArrayList) h13Var.b;
    }

    public static int Q(Parcel parcel) {
        int i2 = parcel.readInt();
        int iL = L(parcel, i2);
        char c2 = (char) i2;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new ac3("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i2))), parcel);
        }
        int i3 = iL + iDataPosition;
        if (i3 >= iDataPosition && i3 <= parcel.dataSize()) {
            return i3;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iDataPosition).length() + 32 + String.valueOf(i3).length());
        sb.append("Size read is invalid start=");
        sb.append(iDataPosition);
        sb.append(" end=");
        sb.append(i3);
        throw new ac3(sb.toString(), parcel);
    }

    public static void R(File file, byte[] bArr) {
        wz0[] wz0VarArr = new wz0[0];
        file.getClass();
        int i2 = uj1.c;
        int length = wz0VarArr.length;
        Collection collectionQ = length != 0 ? length != 1 ? uj1.q(wz0VarArr.length, (Object[]) wz0VarArr.clone()) : new vj1(wz0VarArr[0]) : u43.j;
        bArr.getClass();
        r40 r40Var = new r40(r40.d);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file, collectionQ.contains(wz0.a));
            r40Var.b.addFirst(fileOutputStream);
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
        } finally {
        }
    }

    public static String S(au5 au5Var) {
        StringBuilder sb = new StringBuilder(au5Var.d());
        for (int i2 = 0; i2 < au5Var.d(); i2++) {
            byte b2 = au5Var.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
                switch (b2) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static void T(Parcel parcel, int i2, int i3) {
        int iL = L(parcel, i2);
        if (iL == i3) {
            return;
        }
        String hexString = Integer.toHexString(iL);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(iL).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(iL);
        throw new ac3(pk4.q(sb, " (0x", hexString, ")"), parcel);
    }

    public static String U(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(W(objArr[i2]));
            i3 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < length) {
            String str2 = " [";
            while (i2 < objArr.length) {
                sb.append(str2);
                sb.append(W(objArr[i2]));
                i2++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static void V(Parcel parcel, int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        String hexString = Integer.toHexString(i2);
        int length = String.valueOf(i3).length();
        StringBuilder sb = new StringBuilder(String.valueOf(hexString).length() + length + 19 + String.valueOf(i2).length() + 4 + 1);
        sb.append("Expected size ");
        sb.append(i3);
        sb.append(" got ");
        sb.append(i2);
        throw new ac3(pk4.q(sb, " (0x", hexString, ")"), parcel);
    }

    public static String W(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String strY = s82.y(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strY), (Throwable) e2);
            return s82.r("<", strY, " threw ", e2.getClass().getName(), ">");
        }
    }

    public static int a(String str) {
        e1[] e1VarArr = e1.a;
        if (str.equals("landscape")) {
            return 6;
        }
        return str.equals("portrait") ? 7 : -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static ads_mobile_sdk.h1 b(defpackage.fq1 r101, int r102) {
        /*
            Method dump skipped, instruction units count: 3766
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf1.b(fq1, int):ads_mobile_sdk.h1");
    }

    public static String c(fq1 fq1Var, String str) {
        str.getClass();
        fq1Var.getClass();
        if (h1.A0.contains(str)) {
            try {
                String strS = fq1Var.A("class_name").s();
                strS.getClass();
                return strS;
            } catch (Exception unused) {
            }
        }
        return str;
    }

    public static void d(Class cls, Object obj) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0082 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0085 -> B:25:0x0065). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(java.util.List r6, defpackage.nk0 r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof defpackage.hk0
            if (r0 == 0) goto L13
            r0 = r8
            hk0 r0 = (defpackage.hk0) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            hk0 r0 = new hk0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            lf0 r5 = defpackage.lf0.a
            if (r1 == 0) goto L41
            if (r1 == r4) goto L39
            if (r1 != r3) goto L33
            java.util.Iterator r6 = r0.u
            java.io.Serializable r7 = r0.t
            v33 r7 = (defpackage.v33) r7
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L31
            goto L65
        L31:
            r8 = move-exception
            goto L7e
        L33:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r6)
            return r2
        L39:
            java.io.Serializable r6 = r0.t
            java.util.List r6 = (java.util.List) r6
            defpackage.wx4.L(r8)
            goto L5a
        L41:
            defpackage.wx4.L(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            jk0 r1 = new jk0
            r1.<init>(r6, r8, r2)
            r0.t = r8
            r0.w = r4
            java.lang.Object r6 = r7.a(r1, r0)
            if (r6 != r5) goto L59
            goto L93
        L59:
            r6 = r8
        L5a:
            v33 r7 = new v33
            r7.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L65:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r6.next()
            q81 r8 = (defpackage.q81) r8
            r0.t = r7     // Catch: java.lang.Throwable -> L31
            r0.u = r6     // Catch: java.lang.Throwable -> L31
            r0.w = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L31
            if (r8 != r5) goto L65
            goto L93
        L7e:
            java.lang.Object r1 = r7.a
            if (r1 != 0) goto L85
            r7.a = r8
            goto L65
        L85:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            defpackage.sg0.f(r1, r8)
            goto L65
        L8b:
            java.lang.Object r6 = r7.a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L94
            y44 r5 = defpackage.y44.a
        L93:
            return r5
        L94:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf1.e(java.util.List, nk0, ge0):java.lang.Object");
    }

    public static final void f(rb2 rb2Var, int i2) {
        if (rb2Var.b == 0 || !(rb2Var.b(0) == i2 || rb2Var.b(rb2Var.b - 1) == i2)) {
            int i3 = rb2Var.b;
            rb2Var.a(i2);
            while (i3 > 0) {
                int i4 = ((i3 + 1) >>> 1) - 1;
                int iB = rb2Var.b(i4);
                if (i2 <= iB) {
                    break;
                }
                rb2Var.d(i3, iB);
                i3 = i4;
            }
            rb2Var.d(i3, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(android.app.Activity r12, defpackage.jo2 r13, defpackage.ge0 r14) throws java.lang.Throwable {
        /*
            boolean r0 = r14 instanceof defpackage.c7
            if (r0 == 0) goto L13
            r0 = r14
            c7 r0 = (defpackage.c7) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            c7 r0 = new c7
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.v
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            y44 r5 = defpackage.y44.a
            r6 = 0
            lf0 r7 = defpackage.lf0.a
            if (r1 == 0) goto L3c
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.wx4.L(r14)
            return r5
        L2e:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r12)
            return r6
        L34:
            jo2 r13 = r0.u
            android.app.Activity r12 = r0.t
            defpackage.wx4.L(r14)
            goto L53
        L3c:
            defpackage.wx4.L(r14)
            d7 r14 = new d7
            r14.<init>(r13, r6, r2)
            r0.t = r12
            r0.u = r13
            r0.w = r4
            r8 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r14 = defpackage.rd.A(r8, r14, r0)
            if (r14 != r7) goto L53
            goto L93
        L53:
            java.lang.Object r13 = r13.d
            k11 r13 = (defpackage.k11) r13
            java.lang.String r14 = "ads_init_delay_seconds"
            long r13 = r13.b(r14)
            r8 = 0
            int r1 = (r13 > r8 ? 1 : (r13 == r8 ? 0 : -1))
            if (r1 > 0) goto L64
            goto L94
        L64:
            r12.getClass()
            java.lang.String r1 = "com.tombayley.volumepanel.private_prefs"
            android.content.SharedPreferences r12 = r12.getSharedPreferences(r1, r2)
            r12.getClass()
            java.lang.String r1 = "key_first_open_time"
            long r1 = r12.getLong(r1, r8)
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r1
            r1 = 1000(0x3e8, double:4.94E-321)
            long r13 = r13 * r1
            long r13 = r13 - r10
            long r12 = java.lang.Math.max(r8, r13)
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 <= 0) goto L94
            r0.t = r6
            r0.u = r6
            r0.w = r3
            java.lang.Object r12 = defpackage.rx.s(r12, r0)
            if (r12 != r7) goto L94
        L93:
            return r7
        L94:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf1.g(android.app.Activity, jo2, ge0):java.lang.Object");
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        ki4.q("Cannot return null from a non- @Provides method");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [h13, wq] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3, types: [pb] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Integer] */
    public static final List i(rn3 rn3Var, Integer num, int i2, Integer num2) {
        int iD;
        int iS;
        ec2 ec2Var;
        if (rn3Var.w || rn3Var.p() == 0) {
            return cw0.a;
        }
        ?? h13Var = new h13(rn3Var);
        if (num2 != null) {
            iD = num2.intValue();
        } else {
            iD = rn3Var.v;
            if (iD < 0) {
                iD = rn3Var.D(rn3Var.b, i2);
            }
        }
        if (num == 0) {
            int iM = rn3Var.i - rn3Var.M(rn3Var.b, rn3Var.r(i2));
            sb2 sb2Var = rn3Var.s;
            num = Integer.valueOf(iM + ((sb2Var == null || (ec2Var = (ec2) sb2Var.b(i2)) == null) ? 0 : ec2Var.b));
        }
        int iR = rn3Var.r(i2) * 5;
        int[] iArr = rn3Var.b;
        if (iR < iArr.length) {
            iS = rn3Var.s(i2);
        } else {
            int iD2 = iD >= 0 ? rn3Var.D(iArr, iD) : iD;
            iS = rn3Var.s(iD);
            int i3 = iD;
            iD = iD2;
            i2 = i3;
        }
        while (i2 >= 0) {
            h13Var.o(iS, (rn3Var.b[(rn3Var.r(i2) * 5) + 1] & 536870912) != 0 ? rn3Var.t(i2) : l90.a, rn3Var.N(i2), num);
            num = rn3Var.b(i2);
            if (iD >= 0) {
                int iD3 = rn3Var.D(rn3Var.b, iD);
                iS = rn3Var.s(iD);
                int i4 = iD;
                iD = iD3;
                i2 = i4;
            } else {
                i2 = iD;
            }
        }
        return (ArrayList) h13Var.b;
    }

    public static byte[] j(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                ki4.s("exceeded size limit");
                return null;
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static Bundle k(Parcel parcel, int i2) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iL);
        return bundle;
    }

    public static byte[] l(Parcel parcel, int i2) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iL);
        return bArrCreateByteArray;
    }

    public static Parcelable m(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iL);
        return parcelable;
    }

    public static void n(File file) throws IOException {
        file.getClass();
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        zz0.i(file, "Unable to create parent directories of ");
    }

    public static String o(Parcel parcel, int i2) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iL);
        return string;
    }

    public static Object[] p(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iL);
        return objArrCreateTypedArray;
    }

    public static ArrayList q(Parcel parcel, int i2, Parcelable.Creator creator) {
        int iL = L(parcel, i2);
        int iDataPosition = parcel.dataPosition();
        if (iL == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iL);
        return arrayListCreateTypedArrayList;
    }

    public static final long r() {
        return Thread.currentThread().getId();
    }

    public static void s(Parcel parcel, int i2) {
        if (parcel.dataPosition() == i2) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 26);
        sb.append("Overread allowed size end=");
        sb.append(i2);
        throw new ac3(sb.toString(), parcel);
    }

    public static final Integer t(nn3 nn3Var, v90 v90Var, int i2, int i3) {
        Integer numT;
        int[] iArr = nn3Var.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (nn3Var.j(i2) && nn3Var.i(i2) == 206 && um1.d(nn3Var.p(iArr, i2), s90.e)) {
                Object objH = nn3Var.h(i2, 0);
                z43 z43Var = objH instanceof z43 ? (z43) objH : null;
                if (z43Var != null) {
                    y43 y43Var = z43Var.a;
                }
            }
            if (nn3Var.d(i2) && (numT = t(nn3Var, v90Var, i2 + 1, i4)) != null) {
                return Integer.valueOf(numT.intValue());
            }
            i2 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object u(defpackage.vh r4, defpackage.ke1 r5, android.app.Application r6, defpackage.vc r7, defpackage.ge0 r8) throws java.lang.Throwable {
        /*
            boolean r0 = r8 instanceof defpackage.e7
            if (r0 == 0) goto L13
            r0 = r8
            e7 r0 = (defpackage.e7) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            e7 r0 = new e7
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.x
            lf0 r1 = defpackage.lf0.a
            int r2 = r0.y
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L35
            f7 r4 = r0.w
            vc r7 = r0.v
            android.app.Application r6 = r0.u
            vh r5 = r0.t
            defpackage.wx4.L(r8)     // Catch: java.lang.Throwable -> L31
            r8 = r4
            r4 = r5
            goto L88
        L31:
            r6 = move-exception
            r8 = r4
            r4 = r5
            goto L96
        L35:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.xw.p(r4)
            r4 = 0
            return r4
        L3c:
            defpackage.wx4.L(r8)
            l35 r8 = defpackage.l35.t(r4)
            java.lang.Object r8 = r8.h
            yx5 r8 = (defpackage.yx5) r8
            java.lang.Object r8 = r8.g()
            wj5 r8 = (defpackage.wj5) r8
            boolean r8 = r8.a()
            if (r8 == 0) goto L5b
            q70 r4 = com.tombayley.volumepanel.VolumeApp.b
            defpackage.ei4.q(r6, r7)
            y44 r4 = defpackage.y44.a
            return r4
        L5b:
            java.lang.Object r8 = defpackage.cf1.d
            monitor-enter(r8)
            q70 r2 = defpackage.cf1.b     // Catch: java.lang.Throwable -> L6a
            if (r2 != 0) goto L6c
            q70 r2 = new q70     // Catch: java.lang.Throwable -> L6a
            r2.<init>()     // Catch: java.lang.Throwable -> L6a
            defpackage.cf1.b = r2     // Catch: java.lang.Throwable -> L6a
            goto L6c
        L6a:
            r4 = move-exception
            goto L9c
        L6c:
            monitor-exit(r8)
            f7 r8 = new f7
            r8.<init>(r5, r4, r2)
            dw1 r5 = r4.a
            r5.a(r8)
            r0.t = r4     // Catch: java.lang.Throwable -> L95
            r0.u = r6     // Catch: java.lang.Throwable -> L95
            r0.v = r7     // Catch: java.lang.Throwable -> L95
            r0.w = r8     // Catch: java.lang.Throwable -> L95
            r0.y = r3     // Catch: java.lang.Throwable -> L95
            java.lang.Object r5 = r2.s(r0)     // Catch: java.lang.Throwable -> L95
            if (r5 != r1) goto L88
            return r1
        L88:
            dw1 r4 = r4.a
            r4.b(r8)
            q70 r4 = com.tombayley.volumepanel.VolumeApp.b
            defpackage.ei4.q(r6, r7)
            y44 r4 = defpackage.y44.a
            return r4
        L95:
            r6 = move-exception
        L96:
            dw1 r4 = r4.a
            r4.b(r8)
            throw r6
        L9c:
            monitor-exit(r8)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cf1.u(vh, ke1, android.app.Application, vc, ge0):java.lang.Object");
    }

    public static p63 v(Context context, String str, boolean z) {
        g21 g21VarA;
        synchronized (g) {
            try {
                String str2 = f;
                if (str2 != null && !str.equals(str2)) {
                    throw new IllegalStateException("getHttpFlags() called multiple times with different versions");
                }
                p63 p63Var = e;
                if (p63Var != null) {
                    return p63Var;
                }
                f = str;
                ud3.b("HttpFlagsLoader#getHttpFlags loading flags");
                try {
                    if (sg0.B(context).getBoolean("android.net.http.ReadHttpFlags", true)) {
                        g21VarA = A(context);
                    } else {
                        Log.d("HttpFlagsLoader", "Not loading HTTP flags because they are disabled in the manifest");
                        g21VarA = null;
                    }
                    if (g21VarA == null) {
                        ka1 ka1VarA = ((e21) ((ea1) g21.f.a(5))).a();
                        ka1VarA.getClass();
                        if (!ka1.d(ka1VarA, true)) {
                            throw new w44();
                        }
                        g21VarA = (g21) ka1VarA;
                    }
                    context.getPackageName();
                    p63 p63VarB = p63.b(g21VarA, str, z);
                    e = p63VarB;
                    if (Collections.unmodifiableMap(p63VarB.a).get("Cronet_log_me") != null) {
                        throw new ClassCastException();
                    }
                    p63 p63Var2 = e;
                    Trace.endSection();
                    return p63Var2;
                } finally {
                    try {
                        Trace.endSection();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static ArrayList w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new oi1(R.drawable.heart_on, R.drawable.heart_off, wi1.a));
        arrayList.add(new oi1(R.drawable.star_on, R.drawable.star_off, wi1.c));
        arrayList.add(new oi1(R.drawable.thumb_on, R.drawable.thumb_off, wi1.b));
        return arrayList;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class x(u30 u30Var) {
        u30Var.getClass();
        Class clsA = u30Var.a();
        if (!clsA.isPrimitive()) {
            return clsA;
        }
        String name = clsA.getName();
        switch (name.hashCode()) {
            case -1325958191:
                if (!name.equals("double")) {
                }
                break;
            case 104431:
                if (!name.equals("int")) {
                }
                break;
            case 3039496:
                if (!name.equals("byte")) {
                }
                break;
            case 3052374:
                if (!name.equals("char")) {
                }
                break;
            case 3327612:
                if (!name.equals("long")) {
                }
                break;
            case 3625364:
                if (!name.equals("void")) {
                }
                break;
            case 64711720:
                if (!name.equals("boolean")) {
                }
                break;
            case 97526364:
                if (!name.equals("float")) {
                }
                break;
            case 109413500:
                if (!name.equals("short")) {
                }
                break;
        }
        return clsA;
    }

    public static ApplicationInfo y(Context context) {
        ud3.b("HttpFlagsLoader#getProviderApplicationInfo");
        try {
            ResolveInfo resolveInfoResolveService = context.getPackageManager().resolveService(new Intent("android.net.http.FLAGS_FILE_PROVIDER"), 1048576);
            if (resolveInfoResolveService == null) {
                Log.i("HttpFlagsLoader", "Unable to resolve the HTTP flags file provider package. This is expected if the host system is not set up to provide HTTP flags.");
                Trace.endSection();
                return null;
            }
            ApplicationInfo applicationInfo = resolveInfoResolveService.serviceInfo.applicationInfo;
            Trace.endSection();
            return applicationInfo;
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final ViewPropertyAnimator z(View view, int i2) {
        switch (this.a) {
            case 0:
                return view.animate().translationY(i2);
            case 1:
                return view.animate().translationX(-i2);
            default:
                return view.animate().translationX(i2);
        }
    }
}
