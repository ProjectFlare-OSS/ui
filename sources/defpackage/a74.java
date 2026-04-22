package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.tombayley.volumepanel.R;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ServiceConfigurationError;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class a74 {
    public static final u11 b = new u11(0);
    public static final e01 c;
    public static final ii4 d;
    public static final fz0 e;
    public static final fz0[] f;
    public static boolean g;
    public final /* synthetic */ int a;

    static {
        new e01(ip0.b);
        c = new e01(ip0.c);
        d = new ii4(17);
        fz0 fz0Var = new fz0("app_set_id");
        e = fz0Var;
        f = new fz0[]{fz0Var};
    }

    public static final Object A(Object obj) {
        return obj instanceof w70 ? wx4.v(((w70) obj).a) : obj;
    }

    public static final Object B(e91 e91Var) {
        Thread.interrupted();
        return mk5.d0(zv0.a, new fl(e91Var, null, 11));
    }

    public static int C(int i) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i) * (-862048943)), 15)) * 461845907);
    }

    public static int D(Object obj) {
        return C(obj == null ? 0 : obj.hashCode());
    }

    public static final void E(s20 s20Var, Number number) {
        s20.m(s20Var, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
        throw null;
    }

    public static int F(byte[] bArr, int i, long j, int i2) {
        if (i2 == 0) {
            a74 a74Var = f74.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return f74.c(i, e64.g(bArr, j));
        }
        if (i2 == 2) {
            return f74.d(i, e64.g(bArr, j), e64.g(bArr, j + 1));
        }
        throw new AssertionError();
    }

    public static final x92 G(x92 x92Var, float f2) {
        return x92Var.c(new fm3(f2, 0.0f, f2, 0.0f, 10));
    }

    public static void H(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void I(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        H(byteArrayOutputStream, i, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0082 A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc A[Catch: SQLiteException -> 0x00b7, LOOP:1: B:38:0x00bc->B:43:0x00ce, LOOP_START, PHI: r1
      0x00bc: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:37:0x00ba, B:43:0x00ce] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7 A[Catch: SQLiteException -> 0x00b7, TryCatch #1 {SQLiteException -> 0x00b7, blocks: (B:26:0x0044, B:28:0x0074, B:30:0x0082, B:32:0x008a, B:33:0x008d, B:34:0x00b6, B:38:0x00bc, B:40:0x00bf, B:42:0x00c7, B:43:0x00ce, B:44:0x00d1, B:46:0x00d7, B:49:0x00e6, B:50:0x00ea, B:27:0x006d), top: B:60:0x0044, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void J(defpackage.if5 r10, android.database.sqlite.SQLiteDatabase r11, java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String[] r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a74.J(if5, android.database.sqlite.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    public static oo5 K() {
        String str;
        ClassLoader classLoader = a74.class.getClassLoader();
        if (oo5.class.equals(oo5.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!oo5.class.getPackage().equals(a74.class.getPackage())) {
                xw.l(oo5.class.getName());
                return null;
            }
            str = oo5.class.getPackage().getName() + ".BlazeGenerated" + oo5.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    try {
                        nm4.m(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                        throw null;
                    } catch (InvocationTargetException e2) {
                        throw new IllegalStateException(e2);
                    }
                } catch (NoSuchMethodException e3) {
                    throw new IllegalStateException(e3);
                }
            } catch (IllegalAccessException e4) {
                throw new IllegalStateException(e4);
            } catch (InstantiationException e5) {
                throw new IllegalStateException(e5);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new a74[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e6) {
                        Logger.getLogger(fo5.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(oo5.class.getSimpleName()), (Throwable) e6);
                    }
                }
                if (arrayList.size() == 1) {
                    return (oo5) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (oo5) oo5.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e7) {
                    throw new IllegalStateException(e7);
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException(e8);
                } catch (InvocationTargetException e9) {
                    throw new IllegalStateException(e9);
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }

    public static void L(if5 if5Var, SQLiteDatabase sQLiteDatabase) {
        if (if5Var == null) {
            xw.l("Monitor must not be null");
            return;
        }
        sb0 sb0Var = if5Var.j;
        File file = new File(sQLiteDatabase.getPath());
        if (!file.setReadable(false, false)) {
            sb0Var.b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            sb0Var.b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            sb0Var.b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        sb0Var.b("Failed to turn on database write permission for owner");
    }

    public static boolean M(byte b2) {
        return b2 > -65;
    }

    public static final vp1 a(Number number, String str) {
        return new vp1("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) s(str, -1)));
    }

    public static final vp1 b(ng3 ng3Var) {
        return new vp1("Value of type '" + ng3Var.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + ng3Var.e() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final vp1 c(int i, CharSequence charSequence, String str) {
        charSequence.getClass();
        String str2 = str + "\nJSON input: " + ((Object) s(charSequence, i));
        if (i >= 0) {
            str2 = "Unexpected JSON token at offset " + i + ": " + str2;
        }
        return new vp1(str2);
    }

    public static /* synthetic */ int d(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static final int e(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public static final Bundle f(gm2... gm2VarArr) {
        Bundle bundle = new Bundle(gm2VarArr.length);
        for (gm2 gm2Var : gm2VarArr) {
            String str = (String) gm2Var.a;
            Object obj = gm2Var.b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        xw.m("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, 34);
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    xw.m("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, 34);
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static float g(float f2, float f3, float f4) {
        return f2 < f3 ? f3 : f2 > f4 ? f4 : f2;
    }

    public static int h(int i, int i2, int i3) {
        return i < i2 ? i2 : i > i3 ? i3 : i;
    }

    public static byte[] i(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    public static LinkedList j(Context context, String[] strArr, eh4 eh4Var) {
        String string;
        int i;
        LinkedList linkedList = new LinkedList();
        if (strArr != null) {
            for (String str : strArr) {
                if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_percent))) {
                    string = context.getString(R.string.wrapper_item_percent);
                    string.getClass();
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_current_max))) {
                    string = context.getString(R.string.wrapper_item_current_max);
                    string.getClass();
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_name))) {
                    string = context.getString(R.string.wrapper_item_name);
                    string.getClass();
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_icon))) {
                    string = context.getString(R.string.wrapper_item_icon);
                    string.getClass();
                } else {
                    Exception exc = new Exception(s82.p("Should never happen. Key=", str));
                    nm4.n("VolumeStyles", "", exc, exc);
                    string = "";
                }
                if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_percent))) {
                    i = R.drawable.ic_percent;
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_current_max))) {
                    i = R.drawable.ic_current_max_value_indicator;
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_name))) {
                    i = R.drawable.ic_text;
                } else if (um1.d(str, context.getString(R.string.value_custom_style_wrapper_item_icon))) {
                    i = R.drawable.android_volume_media;
                } else {
                    Exception exc2 = new Exception(s82.p("Should never happen. Key=", str));
                    nm4.n("VolumeStyles", "", exc2, exc2);
                    i = 0;
                }
                linkedList.add(new fh4(str, 0, eh4Var, string, context.getDrawable(i)));
            }
        }
        return linkedList;
    }

    public static String[] m(List list, eh4 eh4Var) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            fh4 fh4Var = (fh4) obj;
            if (fh4Var.b == 0 && fh4Var.c == eh4Var) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(m50.E(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            Object obj3 = ((fh4) obj2).a;
            obj3.getClass();
            arrayList2.add((String) obj3);
        }
        return (String[]) arrayList2.toArray(new String[0]);
    }

    public static od1 n(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(lv2.b(context), 0);
        sharedPreferences.getClass();
        String string = sharedPreferences.getString("handle_top_bottom_pos", "handle_top_bottom_pos_right");
        boolean zD = um1.d(string, "handle_top_bottom_pos_left");
        od1 od1Var = od1.a;
        return (!zD && um1.d(string, "handle_top_bottom_pos_right")) ? od1.b : od1Var;
    }

    public static long o(Context context) {
        return s82.m(context, 0).getInt(context.getString(R.string.key_panel_timeout), context.getResources().getInteger(R.integer.default_panel_timeout));
    }

    public static float p(Context context) {
        return s82.m(context, 0).getInt(context.getString(R.string.key_panel_position_vertical_pct), context.getResources().getInteger(R.integer.default_panel_position_vertical_pct));
    }

    public static final long q(int i) {
        return v(4294967296L, i);
    }

    public static final void r(s20 s20Var, String str) {
        s20Var.l(s20Var.b - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static final CharSequence s(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sb.append(charSequence.subSequence(i2, i3).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static void t(sl2 sl2Var, ov2 ov2Var) {
        View view = ov2Var.a;
        if (sl2Var.getOverlayData().a && view.findViewById(R.id.premium_overlay_widget) == null) {
            Context context = view.getContext();
            ViewGroup viewGroup = (ViewGroup) view.findViewById(android.R.id.widget_frame);
            if (viewGroup != null) {
                ViewParent parent = viewGroup.getParent();
                parent.getClass();
                ViewGroup viewGroup2 = (ViewGroup) parent;
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                int i = 0;
                for (int i2 = 0; i2 < childCount; i2++) {
                    arrayList.add(viewGroup.getChildAt(i2));
                }
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setId(android.R.id.widget_frame);
                frameLayout.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                viewGroup.removeAllViews();
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    frameLayout.addView((View) obj);
                }
                viewGroup2.removeView(viewGroup);
                viewGroup2.addView(frameLayout);
                sl2Var.getOverlayData().b = frameLayout;
            } else {
                sl2Var.getOverlayData().b = (ViewGroup) view.findViewById(R.id.widget_frame);
            }
            sl2Var.e();
            ViewGroup viewGroup3 = sl2Var.getOverlayData().b;
            viewGroup3.getClass();
            viewGroup3.requestLayout();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void u(hf3 hf3Var, long j, q81 q81Var) {
        wi2 wi2Var = new wi2(j);
        vi2 vi2Var = vi2.a;
        z34.g(3, vi2Var);
        ff3 ff3Var = new ff3(hf3Var, wi2Var, vi2Var, if3.a, n95.g, (dv3) q81Var, null);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = hf3.f;
        hf3Var.f(ff3Var, false);
    }

    public static final long v(long j, float f2) {
        long jFloatToRawIntBits = j | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        uy3[] uy3VarArr = ty3.b;
        return jFloatToRawIntBits;
    }

    public static byte[] x(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                xw.p(pk4.k(i, "Not enough bytes to read: "));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] y(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e2) {
                    throw new IllegalStateException(e2.getMessage());
                }
            }
            if (i3 == i) {
                if (inflater.finished()) {
                    return bArr;
                }
                throw new IllegalStateException("Inflater did not finish");
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } finally {
            inflater.end();
        }
    }

    public static long z(InputStream inputStream, int i) throws IOException {
        byte[] bArrX = x(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrX[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String k(byte[] r10, int r11, int r12) throws defpackage.cn1 {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a74.k(byte[], int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l(java.lang.String r26, byte[] r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a74.l(java.lang.String, byte[], int, int):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x00f8, code lost:
    
        return -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int w(byte[] r22, int r23, int r24) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a74.w(byte[], int, int):int");
    }
}
