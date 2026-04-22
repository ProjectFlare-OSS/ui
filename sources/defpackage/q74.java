package defpackage;

import ads_mobile_sdk.n1;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.preference.Preference;
import com.airbnb.lottie.LottieAnimationView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.tombayley.preferences.AdvancedSeekBarLayout;
import com.tombayley.preferences.AdvancedSeekBarPreference;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q74 {
    public static Class a = null;
    public static int b = -1;
    public static final Class[] c = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final byte[] d = {112, 114, 111, 0};
    public static final byte[] e = {112, 114, 109, 0};
    public static final ii4 f;
    public static final wv4 g;
    public static boolean h = true;
    public static Field i;
    public static boolean j;

    static {
        int i2 = 6;
        f = new ii4(i2);
        g = new wv4(i2);
    }

    public static final String E(Collection collection) {
        return cs3.A(l50.T(collection, ",", null, null, 0, null, 62)).concat(cs3.A(" }"));
    }

    public static final String F(Collection collection) {
        return cs3.A(l50.T(collection, ",", null, null, 0, null, 62)).concat(cs3.A("},"));
    }

    public static MappedByteBuffer G(Context context, Uri uri) {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        try {
            parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                parcelFileDescriptorOpenFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    public static final ye0 H(kf0 kf0Var, ye0 ye0Var) {
        ye0 ye0VarK = k(kf0Var.j(), ye0Var, true);
        nm0 nm0Var = pp0.a;
        return (ye0VarK == nm0Var || ye0VarK.get(ju0.f) != null) ? ye0VarK : ye0VarK.plus(nm0Var);
    }

    public static void I(Context context, String str) {
        context.getClass();
        Intent intentAddFlags = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=".concat(str))).addFlags(1208483840);
        intentAddFlags.getClass();
        try {
            context.startActivity(intentAddFlags);
        } catch (ActivityNotFoundException e2) {
            e2.printStackTrace();
            try {
                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=".concat(str))));
            } catch (ActivityNotFoundException e3) {
                e3.printStackTrace();
            }
        }
    }

    public static void J(Context context, String str) {
        context.getClass();
        try {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (ActivityNotFoundException e2) {
            Toast.makeText(context, "No app found to open link", 0).show();
            Log.e("VolumeStyles", "", e2);
            FirebaseCrashlytics.getInstance().recordException(e2);
        } catch (SecurityException e3) {
            Toast.makeText(context, "No app found to open link", 0).show();
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
        }
    }

    public static final long K(long j2, long j3) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static int[] L(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iZ = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iZ += (int) a74.z(byteArrayInputStream, 2);
            iArr[i3] = iZ;
        }
        return iArr;
    }

    public static lo0[] M(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, lo0[] lo0VarArr) throws IOException {
        byte[] bArr3 = ei4.g;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, ei4.h)) {
                xw.p("Unsupported meta version");
                return null;
            }
            int iZ = (int) a74.z(fileInputStream, 2);
            byte[] bArrY = a74.y(fileInputStream, (int) a74.z(fileInputStream, 4), (int) a74.z(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                xw.p("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrY);
            try {
                lo0[] lo0VarArrO = O(byteArrayInputStream, bArr2, iZ, lo0VarArr);
                byteArrayInputStream.close();
                return lo0VarArrO;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(ei4.b, bArr2)) {
            xw.p("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            xw.p("Unsupported meta version");
            return null;
        }
        int iZ2 = (int) a74.z(fileInputStream, 1);
        byte[] bArrY2 = a74.y(fileInputStream, (int) a74.z(fileInputStream, 4), (int) a74.z(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            xw.p("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrY2);
        try {
            lo0[] lo0VarArrN = N(byteArrayInputStream2, iZ2, lo0VarArr);
            byteArrayInputStream2.close();
            return lo0VarArrN;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static lo0[] N(ByteArrayInputStream byteArrayInputStream, int i2, lo0[] lo0VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new lo0[0];
        }
        if (i2 != lo0VarArr.length) {
            xw.p("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iZ = (int) a74.z(byteArrayInputStream, 2);
            iArr[i3] = (int) a74.z(byteArrayInputStream, 2);
            strArr[i3] = new String(a74.x(byteArrayInputStream, iZ), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            lo0 lo0Var = lo0VarArr[i4];
            if (!lo0Var.b.equals(strArr[i4])) {
                xw.p("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            lo0Var.e = i5;
            lo0Var.h = L(byteArrayInputStream, i5);
        }
        return lo0VarArr;
    }

    public static lo0[] O(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, lo0[] lo0VarArr) throws IOException {
        lo0 lo0Var;
        if (byteArrayInputStream.available() == 0) {
            return new lo0[0];
        }
        if (i2 != lo0VarArr.length) {
            xw.p("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            a74.z(byteArrayInputStream, 2);
            String str = new String(a74.x(byteArrayInputStream, (int) a74.z(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jZ = a74.z(byteArrayInputStream, 4);
            int iZ = (int) a74.z(byteArrayInputStream, 2);
            if (lo0VarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i4 = 0; i4 < lo0VarArr.length; i4++) {
                    if (lo0VarArr[i4].b.equals(strSubstring)) {
                        lo0Var = lo0VarArr[i4];
                        break;
                    }
                }
                lo0Var = null;
            } else {
                lo0Var = null;
            }
            if (lo0Var == null) {
                xw.p("Missing profile key: ".concat(str));
                return null;
            }
            lo0Var.d = jZ;
            int[] iArrL = L(byteArrayInputStream, iZ);
            if (Arrays.equals(bArr, ei4.f)) {
                lo0Var.e = iZ;
                lo0Var.h = iArrL;
            }
        }
        return lo0VarArr;
    }

    public static lo0[] P(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, ei4.c)) {
            xw.p("Unsupported version");
            return null;
        }
        int iZ = (int) a74.z(fileInputStream, 1);
        byte[] bArrY = a74.y(fileInputStream, (int) a74.z(fileInputStream, 4), (int) a74.z(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            xw.p("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrY);
        try {
            lo0[] lo0VarArrQ = Q(byteArrayInputStream, str, iZ);
            byteArrayInputStream.close();
            return lo0VarArrQ;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static lo0[] Q(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new lo0[0];
        }
        lo0[] lo0VarArr = new lo0[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iZ = (int) a74.z(byteArrayInputStream, 2);
            int iZ2 = (int) a74.z(byteArrayInputStream, 2);
            lo0VarArr[i4] = new lo0(str, new String(a74.x(byteArrayInputStream, iZ), StandardCharsets.UTF_8), a74.z(byteArrayInputStream, 4), iZ2, (int) a74.z(byteArrayInputStream, 4), (int) a74.z(byteArrayInputStream, 4), new int[iZ2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            lo0 lo0Var = lo0VarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = lo0Var.f;
            int i7 = lo0Var.g;
            TreeMap treeMap = lo0Var.i;
            int i8 = iAvailable - i6;
            int iZ3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iZ3 += (int) a74.z(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iZ3), 1);
                int iZ4 = (int) a74.z(byteArrayInputStream, 2);
                while (iZ4 > 0) {
                    a74.z(byteArrayInputStream, 2);
                    int iZ5 = (int) a74.z(byteArrayInputStream, 1);
                    if (iZ5 != 6 && iZ5 != 7) {
                        while (iZ5 > 0) {
                            a74.z(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iZ6 = (int) a74.z(byteArrayInputStream, 1); iZ6 > 0; iZ6--) {
                                a74.z(byteArrayInputStream, 2);
                            }
                            iZ5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iZ4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                xw.p("Read too much data during profile line parse");
                return null;
            }
            lo0Var.h = L(byteArrayInputStream, lo0Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(a74.x(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return lo0VarArr;
    }

    public static void R(StyleCreatorActivity styleCreatorActivity, Preference preference, f91 f91Var) throws Exception {
        preference.getClass();
        if (!(preference instanceof AdvancedSeekBarPreference)) {
            throw new Exception("Unexpected preference");
        }
        AdvancedSeekBarPreference advancedSeekBarPreference = (AdvancedSeekBarPreference) preference;
        advancedSeekBarPreference.N = new xg0(18, styleCreatorActivity, f91Var);
        te2 te2Var = new te2(23, f91Var);
        advancedSeekBarPreference.O = te2Var;
        AdvancedSeekBarLayout advancedSeekBarLayout = advancedSeekBarPreference.M;
        if (advancedSeekBarLayout != null) {
            advancedSeekBarLayout.setAdjustClickListener(te2Var);
        }
    }

    public static final long S(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final void T(v3 v3Var, of3 of3Var) {
        Object objG = of3Var.k().a.g(sf3.f);
        if (objG == null) {
            objG = null;
        }
        if (objG != null) {
            ki4.p();
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object objG2 = of3Var.k().a.g(sf3.e);
        if ((objG2 != null ? objG2 : null) != null) {
            List listI = of3Var.i((4 & 1) != 0 ? !of3Var.b : false, (4 & 2) == 0);
            int size = listI.size();
            for (int i2 = 0; i2 < size; i2++) {
                of3 of3Var2 = (of3) listI.get(i2);
                if (of3Var2.k().a.c(sf3.D)) {
                    arrayList.add(of3Var2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zC = c(arrayList);
        v3Var.a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) t3.a(zC ? 1 : arrayList.size(), zC ? arrayList.size() : 1, 0).a);
    }

    public static void U(Outline outline, Path path) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            fr0.a(outline, path);
            return;
        }
        if (i2 >= 29) {
            try {
                er0.a(outline, path);
            } catch (IllegalArgumentException unused) {
            }
        } else if (path.isConvex()) {
            er0.a(outline, path);
        }
    }

    public static void X(z61 z61Var, Runnable runnable) {
        f52 f52Var = new f52(z61Var);
        f52Var.e(z61Var.getString(R.string.reset_dialog_title));
        int i2 = 1;
        f52Var.d = true;
        f52Var.g = R.raw.lottie_reset;
        f52Var.d(z61Var.getString(android.R.string.ok), R.drawable.ic_check, new j00(2, runnable));
        f52Var.c(z61Var.getString(android.R.string.cancel), R.drawable.ic_close, new m23(i2));
        q7 q7VarA = f52Var.a();
        int color = z61Var.getColor(R.color.colorPrimary);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) q7VarA.d;
        lottieAnimationView.h.a(new ur1("**"), z12.I, new yr0(i2, new l63(color)));
        q7VarA.v();
    }

    public static final void Y(int i2, int i3, ng3 ng3Var) {
        ng3Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i4 = (~i2) & i3;
        for (int i5 = 0; i5 < 32; i5++) {
            if ((i4 & 1) != 0) {
                arrayList.add(ng3Var.g(i5));
            }
            i4 >>>= 1;
        }
        throw new s92(ng3Var.a(), arrayList);
    }

    /* JADX WARN: Finally extract failed */
    public static boolean Z(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, lo0[] lo0VarArr) throws IOException {
        int i2;
        long j2;
        int length;
        byte[] bArr2 = ei4.f;
        byte[] bArr3 = ei4.e;
        byte[] bArr4 = ei4.b;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = ei4.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrI = i(lo0VarArr, bArr5);
                a74.H(byteArrayOutputStream, lo0VarArr.length, 1);
                a74.H(byteArrayOutputStream, bArrI.length, 4);
                byte[] bArrI2 = a74.i(bArrI);
                a74.H(byteArrayOutputStream, bArrI2.length, 4);
                byteArrayOutputStream.write(bArrI2);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                a74.H(byteArrayOutputStream, lo0VarArr.length, 1);
                for (lo0 lo0Var : lo0VarArr) {
                    int size = lo0Var.i.size() * 4;
                    String strM = m(lo0Var.a, lo0Var.b, bArr3);
                    Charset charset = StandardCharsets.UTF_8;
                    a74.I(byteArrayOutputStream, strM.getBytes(charset).length);
                    a74.I(byteArrayOutputStream, lo0Var.h.length);
                    a74.H(byteArrayOutputStream, size, 4);
                    a74.H(byteArrayOutputStream, lo0Var.c, 4);
                    byteArrayOutputStream.write(strM.getBytes(charset));
                    Iterator it = lo0Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        a74.I(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        a74.I(byteArrayOutputStream, 0);
                    }
                    for (int i4 : lo0Var.h) {
                        a74.I(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr6 = ei4.d;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrI3 = i(lo0VarArr, bArr6);
                a74.H(byteArrayOutputStream, lo0VarArr.length, 1);
                a74.H(byteArrayOutputStream, bArrI3.length, 4);
                byte[] bArrI4 = a74.i(bArrI3);
                a74.H(byteArrayOutputStream, bArrI4.length, 4);
                byteArrayOutputStream.write(bArrI4);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            a74.I(byteArrayOutputStream, lo0VarArr.length);
            for (lo0 lo0Var2 : lo0VarArr) {
                String str = lo0Var2.a;
                TreeMap treeMap = lo0Var2.i;
                String strM2 = m(str, lo0Var2.b, bArr2);
                Charset charset2 = StandardCharsets.UTF_8;
                a74.I(byteArrayOutputStream, strM2.getBytes(charset2).length);
                a74.I(byteArrayOutputStream, treeMap.size());
                a74.I(byteArrayOutputStream, lo0Var2.h.length);
                a74.H(byteArrayOutputStream, lo0Var2.c, 4);
                byteArrayOutputStream.write(strM2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    a74.I(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i5 : lo0Var2.h) {
                    a74.I(byteArrayOutputStream, i5);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            a74.I(byteArrayOutputStream2, lo0VarArr.length);
            int i6 = 2;
            int i7 = 2;
            for (lo0 lo0Var3 : lo0VarArr) {
                a74.H(byteArrayOutputStream2, lo0Var3.c, 4);
                a74.H(byteArrayOutputStream2, lo0Var3.d, 4);
                a74.H(byteArrayOutputStream2, lo0Var3.g, 4);
                String strM3 = m(lo0Var3.a, lo0Var3.b, bArr4);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strM3.getBytes(charset3).length;
                a74.I(byteArrayOutputStream2, length2);
                i7 = i7 + 14 + length2;
                byteArrayOutputStream2.write(strM3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i7 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray.length);
            }
            kh4 kh4Var = new kh4(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList.add(kh4Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < lo0VarArr.length) {
                try {
                    lo0 lo0Var4 = lo0VarArr[i8];
                    a74.I(byteArrayOutputStream3, i8);
                    a74.I(byteArrayOutputStream3, lo0Var4.e);
                    i9 = i9 + 4 + (lo0Var4.e * i6);
                    int[] iArr = lo0Var4.h;
                    int length3 = iArr.length;
                    int i10 = i3;
                    while (i3 < length3) {
                        int i11 = iArr[i3];
                        a74.I(byteArrayOutputStream3, i11 - i10);
                        i3++;
                        i6 = i6;
                        i10 = i11;
                    }
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                }
            }
            int i12 = i6;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            kh4 kh4Var2 = new kh4(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList.add(kh4Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i13 = 0;
            for (int i14 = 0; i14 < lo0VarArr.length; i14++) {
                try {
                    lo0 lo0Var5 = lo0VarArr[i14];
                    Iterator it3 = lo0Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        f0(byteArrayOutputStream4, iIntValue, lo0Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            g0(byteArrayOutputStream4, lo0Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            a74.I(byteArrayOutputStream3, i14);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i15 = i13 + 6;
                            a74.H(byteArrayOutputStream3, length4, 4);
                            a74.I(byteArrayOutputStream3, iIntValue);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i13 = i15 + length4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            kh4 kh4Var3 = new kh4(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList.add(kh4Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            a74.H(byteArrayOutputStream, arrayList.size(), 4);
            int i16 = 0;
            while (i16 < arrayList.size()) {
                kh4 kh4Var4 = (kh4) arrayList.get(i16);
                int i17 = kh4Var4.a;
                byte[] bArr7 = kh4Var4.b;
                if (i17 != 1) {
                    i2 = i12;
                    if (i17 == i2) {
                        j2 = 1;
                    } else if (i17 == 3) {
                        j2 = 2;
                    } else if (i17 == 4) {
                        j2 = 3;
                    } else {
                        if (i17 != 5) {
                            throw null;
                        }
                        j2 = 4;
                    }
                } else {
                    i2 = i12;
                    j2 = 0;
                }
                a74.H(byteArrayOutputStream, j2, 4);
                a74.H(byteArrayOutputStream, size2, 4);
                if (kh4Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrI5 = a74.i(bArr7);
                    arrayList2.add(bArrI5);
                    a74.H(byteArrayOutputStream, bArrI5.length, 4);
                    a74.H(byteArrayOutputStream, length5, 4);
                    length = bArrI5.length;
                } else {
                    arrayList2.add(bArr7);
                    a74.H(byteArrayOutputStream, bArr7.length, 4);
                    a74.H(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i16++;
                i12 = i2;
            }
            for (int i18 = 0; i18 < arrayList2.size(); i18++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i18));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static n1 a(fq1 fq1Var) {
        try {
            int iE = fq1Var.A("width").e();
            int iE2 = fq1Var.A("height").e();
            xp1 xp1VarA = fq1Var.A("is_fluid_height");
            return new n1(iE, iE2, xp1VarA != null ? xp1VarA.b() : false);
        } catch (Exception e2) {
            List list = n95.a(e2, e2).s;
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b1 A[PHI: r1
      0x00b1: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String) binds: [B:14:0x003c, B:31:0x0090, B:33:0x00a0, B:35:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final android.webkit.WebResourceResponse b(ads_mobile_sdk.wv0 r12) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q74.b(ads_mobile_sdk.wv0):android.webkit.WebResourceResponse");
    }

    public static final boolean c(ArrayList arrayList) {
        List list;
        long j2;
        if (arrayList.size() >= 2) {
            if (arrayList.size() <= 1) {
                list = cw0.a;
            } else {
                ArrayList arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i2 = 0;
                while (i2 < size) {
                    i2++;
                    Object obj2 = arrayList.get(i2);
                    of3 of3Var = (of3) obj2;
                    of3 of3Var2 = (of3) obj;
                    arrayList2.add(new hh2((((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (of3Var2.g().a() >> 32)) - Float.intBitsToFloat((int) (of3Var.g().a() >> 32))))) << 32) | (((long) Float.floatToRawIntBits(Math.abs(Float.intBitsToFloat((int) (of3Var2.g().a() & 4294967295L)) - Float.intBitsToFloat((int) (of3Var.g().a() & 4294967295L))))) & 4294967295L)));
                    obj = obj2;
                }
                list = arrayList2;
            }
            if (list.size() == 1) {
                j2 = ((hh2) l50.O(list)).a;
            } else {
                if (list.isEmpty()) {
                    ky1.b("Empty collection can't be reduced.");
                }
                Object objO = l50.O(list);
                int size2 = list.size() - 1;
                if (1 <= size2) {
                    int i3 = 1;
                    while (true) {
                        objO = new hh2(hh2.c(((hh2) objO).a, ((hh2) list.get(i3)).a));
                        if (i3 == size2) {
                            break;
                        }
                        i3++;
                    }
                }
                j2 = ((hh2) objO).a;
            }
            if (Float.intBitsToFloat((int) (4294967295L & j2)) >= Float.intBitsToFloat((int) (j2 >> 32))) {
                return false;
            }
        }
        return true;
    }

    public static final t44 c0(ee0 ee0Var, ye0 ye0Var, Object obj) {
        t44 t44Var = null;
        if ((ee0Var instanceof mf0) && ye0Var.get(u83.c) != null) {
            mf0 callerFrame = (mf0) ee0Var;
            while (true) {
                if ((callerFrame instanceof lp0) || (callerFrame = callerFrame.getCallerFrame()) == null) {
                    break;
                }
                if (callerFrame instanceof t44) {
                    t44Var = (t44) callerFrame;
                    break;
                }
            }
            if (t44Var != null) {
                t44Var.g0(ye0Var, obj);
            }
        }
        return t44Var;
    }

    public static void d0(ByteArrayOutputStream byteArrayOutputStream, lo0 lo0Var) throws IOException {
        g0(byteArrayOutputStream, lo0Var);
        int i2 = lo0Var.g;
        int[] iArr = lo0Var.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            a74.I(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : lo0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, lo0 lo0Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        a74.I(byteArrayOutputStream, str.getBytes(charset).length);
        a74.I(byteArrayOutputStream, lo0Var.e);
        a74.H(byteArrayOutputStream, lo0Var.f, 4);
        a74.H(byteArrayOutputStream, lo0Var.c, 4);
        a74.H(byteArrayOutputStream, lo0Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static final boolean f(Object obj) {
        if (obj instanceof jo3) {
            jo3 jo3Var = (jo3) obj;
            if (jo3Var.e() == tx.A || jo3Var.e() == ke1.s || jo3Var.e() == ju0.p) {
                Object value = jo3Var.getValue();
                if (value == null) {
                    return true;
                }
                return f(value);
            }
        } else if (!(obj instanceof a91) || !(obj instanceof Serializable)) {
            for (int i2 = 0; i2 < 7; i2++) {
                if (c[i2].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void f0(ByteArrayOutputStream byteArrayOutputStream, int i2, lo0 lo0Var) throws IOException {
        int i3 = lo0Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : lo0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static boolean g(File file, Resources resources, int i2) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i2);
        } catch (Throwable th) {
            th = th;
            inputStreamOpenRawResource = null;
        }
        try {
            boolean zH = h(inputStreamOpenRawResource, file);
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused) {
                }
            }
            return zH;
        } catch (Throwable th2) {
            th = th2;
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static void g0(ByteArrayOutputStream byteArrayOutputStream, lo0 lo0Var) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : lo0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                a74.I(byteArrayOutputStream, iIntValue - i2);
                a74.I(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static boolean h(InputStream inputStream, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file, false);
            } catch (IOException e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr = new byte[UserMetadata.MAX_ATTRIBUTE_SIZE];
            while (true) {
                int i2 = inputStream.read(bArr);
                if (i2 != -1) {
                    fileOutputStream.write(bArr, 0, i2);
                } else {
                    try {
                        break;
                    } catch (IOException unused) {
                    }
                }
            }
            fileOutputStream.close();
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return true;
        } catch (IOException e3) {
            e = e3;
            fileOutputStream2 = fileOutputStream;
            Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            return false;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
            throw th;
        }
    }

    public static void h0(String str, int i2, List list) {
        if (list.size() == i2) {
            return;
        }
        ki4.e(str, i2, list.size(), " operation requires ");
    }

    public static byte[] i(lo0[] lo0VarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (lo0 lo0Var : lo0VarArr) {
            length += ((((lo0Var.g * 2) + 7) & (-8)) / 8) + (lo0Var.e * 2) + m(lo0Var.a, lo0Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + lo0Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, ei4.d)) {
            int length2 = lo0VarArr.length;
            while (i2 < length2) {
                lo0 lo0Var2 = lo0VarArr[i2];
                e0(byteArrayOutputStream, lo0Var2, m(lo0Var2.a, lo0Var2.b, bArr));
                d0(byteArrayOutputStream, lo0Var2);
                i2++;
            }
        } else {
            for (lo0 lo0Var3 : lo0VarArr) {
                e0(byteArrayOutputStream, lo0Var3, m(lo0Var3.a, lo0Var3.b, bArr));
            }
            int length3 = lo0VarArr.length;
            while (i2 < length3) {
                d0(byteArrayOutputStream, lo0VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static void i0(String str, int i2, List list) {
        if (list.size() >= i2) {
            return;
        }
        ki4.e(str, i2, list.size(), " operation requires at least ");
    }

    public static final boolean j(String str, String str2) {
        str.getClass();
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char cCharAt = str.charAt(i2);
                    int i5 = i4 + 1;
                    if (i4 == 0 && cCharAt != '(') {
                        break;
                    }
                    if (cCharAt == '(') {
                        i3++;
                    } else if (cCharAt == ')' && i3 - 1 == 0 && i4 != str.length() - 1) {
                        break;
                    }
                    i2++;
                    i4 = i5;
                } else if (i3 == 0) {
                    return um1.d(bs3.i0(str.substring(1, str.length() - 1)).toString(), str2);
                }
            }
        }
        return false;
    }

    public static void j0(String str, int i2, ArrayList arrayList) {
        if (arrayList.size() <= i2) {
            return;
        }
        ki4.e(str, i2, arrayList.size(), " operation requires at most ");
    }

    public static final ye0 k(ye0 ye0Var, ye0 ye0Var2, final boolean z) {
        Boolean bool = Boolean.FALSE;
        int i2 = 2;
        boolean zBooleanValue = ((Boolean) ye0Var.fold(bool, new z60(i2))).booleanValue();
        boolean zBooleanValue2 = ((Boolean) ye0Var2.fold(bool, new z60(i2))).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return ye0Var.plus(ye0Var2);
        }
        final v33 v33Var = new v33();
        v33Var.a = ye0Var2;
        e91 e91Var = new e91() { // from class: ze0
            @Override // defpackage.e91
            public final Object invoke(Object obj, Object obj2) {
                ye0 ye0Var3 = (ye0) obj;
                we0 we0Var = (we0) obj2;
                if (!(we0Var instanceof te0)) {
                    return ye0Var3.plus(we0Var);
                }
                v33 v33Var2 = v33Var;
                we0 we0Var2 = ((ye0) v33Var2.a).get(we0Var.getKey());
                if (we0Var2 == null) {
                    return ye0Var3.plus(z ? ((te0) we0Var).copyForChild() : (te0) we0Var);
                }
                v33Var2.a = ((ye0) v33Var2.a).minusKey(we0Var.getKey());
                return ye0Var3.plus(((te0) we0Var).mergeForChild(we0Var2));
            }
        };
        zv0 zv0Var = zv0.a;
        ye0 ye0Var3 = (ye0) ye0Var.fold(zv0Var, e91Var);
        if (zBooleanValue2) {
            v33Var.a = ((ye0) v33Var.a).fold(zv0Var, new z60(3));
        }
        return ye0Var3.plus((ye0) v33Var.a);
    }

    public static boolean k0(c45 c45Var) {
        if (c45Var == null) {
            return false;
        }
        Double dP = c45Var.p();
        return !dP.isNaN() && dP.doubleValue() >= 0.0d && dP.equals(Double.valueOf(Math.floor(dP.doubleValue())));
    }

    public static final String l(Collection collection) {
        collection.getClass();
        return !collection.isEmpty() ? cs3.A(l50.T(collection, ",\n", "\n", "\n", 0, null, 56)).concat("},") : " }";
    }

    public static r55 l0(String str) {
        r55 r55Var;
        if (str == null || str.isEmpty()) {
            r55Var = null;
        } else {
            r55Var = (r55) r55.l0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (r55Var != null) {
            return r55Var;
        }
        xw.l(s82.p("Unsupported commandId ", str));
        return null;
    }

    public static String m(String str, String str2, byte[] bArr) {
        byte[] bArr2 = ei4.e;
        byte[] bArr3 = ei4.f;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return pk4.p(sb, (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static boolean m0(c45 c45Var, c45 c45Var2) {
        if (!c45Var.getClass().equals(c45Var2.getClass())) {
            return false;
        }
        if ((c45Var instanceof o45) || (c45Var instanceof w35)) {
            return true;
        }
        if (!(c45Var instanceof m35)) {
            return c45Var instanceof m45 ? c45Var.h().equals(c45Var2.h()) : c45Var instanceof e35 ? c45Var.a().equals(c45Var2.a()) : c45Var == c45Var2;
        }
        if (Double.isNaN(c45Var.p().doubleValue()) || Double.isNaN(c45Var2.p().doubleValue())) {
            return false;
        }
        return c45Var.p().equals(c45Var2.p());
    }

    public static ColorStateList n(Drawable drawable) {
        if (drawable instanceof ColorDrawable) {
            return ColorStateList.valueOf(((ColorDrawable) drawable).getColor());
        }
        if (Build.VERSION.SDK_INT < 29 || !ic.v(drawable)) {
            return null;
        }
        return ic.f(drawable).getColorStateList();
    }

    public static int n0(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2) || d2 == 0.0d) {
            return 0;
        }
        return (int) ((((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2))) % 4.294967296E9d);
    }

    public static double o0(double d2) {
        if (Double.isNaN(d2)) {
            return 0.0d;
        }
        if (Double.isInfinite(d2) || d2 == 0.0d || d2 == 0.0d) {
            return d2;
        }
        return ((double) (d2 > 0.0d ? 1 : -1)) * Math.floor(Math.abs(d2));
    }

    public static Object p0(c45 c45Var) {
        if (c45.qo.equals(c45Var)) {
            return null;
        }
        if (c45.po.equals(c45Var)) {
            return "";
        }
        if (c45Var instanceof v35) {
            return q0((v35) c45Var);
        }
        if (!(c45Var instanceof a35)) {
            return !c45Var.p().isNaN() ? c45Var.p() : c45Var.h();
        }
        ArrayList arrayList = new ArrayList();
        a35 a35Var = (a35) c45Var;
        int i2 = 0;
        while (i2 < a35Var.t()) {
            if (i2 >= a35Var.t()) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21);
                sb.append("Out of bounds index: ");
                sb.append(i2);
                throw new NoSuchElementException(sb.toString());
            }
            int i3 = i2 + 1;
            Object objP0 = p0(a35Var.u(i2));
            if (objP0 != null) {
                arrayList.add(objP0);
            }
            i2 = i3;
        }
        return arrayList;
    }

    public static HashMap q0(v35 v35Var) {
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList(v35Var.a.keySet());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            Object objP0 = p0(v35Var.b(str));
            if (objP0 != null) {
                map.put(str, objP0);
            }
        }
        return map;
    }

    public static void r0(k24 k24Var) {
        int iN0 = n0(k24Var.q("runtime.counter").p().doubleValue() + 1.0d);
        if (iN0 <= 1000000) {
            k24Var.o("runtime.counter", new m35(Double.valueOf(iN0)));
        } else {
            xw.p("Instructions allowed exceeded");
        }
    }

    public static long v(Context context) {
        int integer = context.getResources().getInteger(R.integer.default_android_16_rgb_anim_speed);
        return ((long) ((context.getResources().getInteger(R.integer.android_16_rgb_anim_speed_max) + context.getResources().getInteger(R.integer.android_16_rgb_anim_speed_min)) - s82.m(context, 0).getInt(context.getString(R.string.key_android_16_rgb_anim_speed), integer))) * 300;
    }

    public static float w(Context context) {
        return d55.o(context, Integer.valueOf(s82.m(context, 0).getInt(context.getString(R.string.key_android_16_rgb_border_thickness), context.getResources().getInteger(R.integer.default_android_16_rgb_border_thickness))));
    }

    public static ArrayList x(Context context) {
        SharedPreferences sharedPreferencesM = s82.m(context, 0);
        String string = context.getString(R.string.key_android_16_rgb_colors);
        string.getClass();
        return um1.o(sharedPreferencesM, string, ei4.e(Integer.valueOf(context.getColor(R.color.android_16_rgb_color_1)), Integer.valueOf(context.getColor(R.color.android_16_rgb_color_2)), Integer.valueOf(context.getColor(R.color.android_16_rgb_color_3))));
    }

    public static File z(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i2 = 0; i2 < 100; i2++) {
            File file = new File(cacheDir, str + i2);
            if (file.createNewFile()) {
                return file;
            }
        }
        return null;
    }

    public float A(View view) {
        if (h) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        return view.getAlpha();
    }

    public abstract boolean B(float f2);

    public abstract boolean C(View view);

    public abstract boolean D(float f2, float f3);

    public void V(View view, float f2) {
        if (h) {
            try {
                view.setTransitionAlpha(f2);
                return;
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        view.setAlpha(f2);
    }

    public abstract boolean W(View view, float f2);

    public abstract void a0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2);

    public abstract void b0(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3);

    public abstract int d(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract float e(int i2);

    public abstract int o(ViewGroup.MarginLayoutParams marginLayoutParams);

    public abstract int p();

    public abstract int q();

    public abstract int r();

    public abstract int s();

    public abstract int t(View view);

    public abstract int u(CoordinatorLayout coordinatorLayout);

    public abstract int y();
}
