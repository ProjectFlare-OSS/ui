package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k12 {
    public static final HashMap a = new HashMap();
    public static final HashSet b = new HashSet();
    public static final byte[] c = {80, 75, 3, 4};
    public static final byte[] d = {31, -117, 8};

    public static c22 a(final String str, Callable callable, d5 d5Var) {
        f12 f12VarA = str == null ? null : g12.b.a(str);
        c22 c22Var = f12VarA != null ? new c22(f12VarA) : null;
        HashMap map = a;
        if (str != null && map.containsKey(str)) {
            c22Var = (c22) map.get(str);
        }
        if (c22Var != null) {
            if (d5Var != null) {
                d5Var.run();
            }
            return c22Var;
        }
        final int i = 0;
        c22 c22Var2 = new c22(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c22Var2.b(new y12() { // from class: i12
                @Override // defpackage.y12
                public final void onResult(Object obj) {
                    int i2 = i;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i2) {
                        case 0:
                            HashMap map2 = k12.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                k12.j();
                            }
                            break;
                        default:
                            HashMap map3 = k12.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                k12.j();
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            c22Var2.a(new y12() { // from class: i12
                @Override // defpackage.y12
                public final void onResult(Object obj) {
                    int i22 = i2;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    String str2 = str;
                    switch (i22) {
                        case 0:
                            HashMap map2 = k12.a;
                            map2.remove(str2);
                            atomicBoolean2.set(true);
                            if (map2.size() == 0) {
                                k12.j();
                            }
                            break;
                        default:
                            HashMap map3 = k12.a;
                            map3.remove(str2);
                            atomicBoolean2.set(true);
                            if (map3.size() == 0) {
                                k12.j();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, c22Var2);
                if (map.size() == 1) {
                    j();
                }
            }
        }
        return c22Var2;
    }

    public static a22 b(Context context, String str, String str2) {
        f12 f12VarA = str2 == null ? null : g12.b.a(str2);
        if (f12VarA != null) {
            return new a22(f12VarA);
        }
        try {
            return c(context, context.getAssets().open(str), str2);
        } catch (IOException e) {
            return new a22(e);
        }
    }

    public static a22 c(Context context, InputStream inputStream, String str) {
        f12 f12VarA = str == null ? null : g12.b.a(str);
        if (f12VarA != null) {
            return new a22(f12VarA);
        }
        try {
            m13 m13Var = new m13(vl5.F(inputStream));
            int i = 1;
            if (i(m13Var, c).booleanValue()) {
                return g(context, new ZipInputStream(new cx(m13Var, i)), str);
            }
            if (i(m13Var, d).booleanValue()) {
                return d(new GZIPInputStream(new cx(m13Var, i)), str);
            }
            String[] strArr = kq1.e;
            return e(new rq1(m13Var), str, true);
        } catch (IOException e) {
            return new a22(e);
        }
    }

    public static a22 d(InputStream inputStream, String str) {
        m13 m13Var = new m13(vl5.F(inputStream));
        String[] strArr = kq1.e;
        return e(new rq1(m13Var), str, true);
    }

    public static a22 e(rq1 rq1Var, String str, boolean z) {
        f12 f12VarA;
        try {
            if (str == null) {
                f12VarA = null;
            } else {
                try {
                    f12VarA = g12.b.a(str);
                } catch (Exception e) {
                    a22 a22Var = new a22(e);
                    if (z) {
                        r74.b(rq1Var);
                    }
                    return a22Var;
                }
            }
            if (f12VarA != null) {
                a22 a22Var2 = new a22(f12VarA);
                if (z) {
                    r74.b(rq1Var);
                }
                return a22Var2;
            }
            f12 f12VarA2 = l12.a(rq1Var);
            if (str != null) {
                g12.b.a.l(str, f12VarA2);
            }
            a22 a22Var3 = new a22(f12VarA2);
            if (z) {
                r74.b(rq1Var);
            }
            return a22Var3;
        } catch (Throwable th) {
            if (z) {
                r74.b(rq1Var);
            }
            throw th;
        }
    }

    public static a22 f(int i, Context context, String str) {
        f12 f12VarA = str == null ? null : g12.b.a(str);
        if (f12VarA != null) {
            return new a22(f12VarA);
        }
        try {
            m13 m13Var = new m13(vl5.F(context.getResources().openRawResource(i)));
            int i2 = 1;
            if (i(m13Var, c).booleanValue()) {
                return g(context, new ZipInputStream(new cx(m13Var, i2)), str);
            }
            if (!i(m13Var, d).booleanValue()) {
                String[] strArr = kq1.e;
                return e(new rq1(m13Var), str, true);
            }
            try {
                return d(new GZIPInputStream(new cx(m13Var, i2)), str);
            } catch (IOException e) {
                return new a22(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new a22(e2);
        }
    }

    public static a22 g(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return h(context, zipInputStream, str);
        } finally {
            r74.b(zipInputStream);
        }
    }

    public static a22 h(Context context, ZipInputStream zipInputStream, String str) {
        f12 f12VarA;
        x12 x12Var;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            f12VarA = null;
        } else {
            try {
                f12VarA = g12.b.a(str);
            } catch (IOException e) {
                return new a22(e);
            }
        }
        if (f12VarA != null) {
            return new a22(f12VarA);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        f12 f12Var = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                m13 m13Var = new m13(vl5.F(zipInputStream));
                String[] strArr = kq1.e;
                f12Var = e(new rq1(m13Var), null, false).a;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new a22(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    h02.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    h02.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (f12Var == null) {
            return new a22(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = ((HashMap) f12Var.c()).values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    x12Var = null;
                    break;
                }
                x12Var = (x12) it.next();
                if (x12Var.d.equals(str4)) {
                    break;
                }
            }
            if (x12Var != null) {
                x12Var.f = r74.d((Bitmap) entry.getValue(), x12Var.a, x12Var.b);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (z41 z41Var : f12Var.f.values()) {
                if (z41Var.a.equals(entry2.getKey())) {
                    z41Var.d = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                h02.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = ((HashMap) f12Var.c()).entrySet().iterator();
            while (it2.hasNext()) {
                x12 x12Var2 = (x12) ((Map.Entry) it2.next()).getValue();
                if (x12Var2 == null) {
                    return null;
                }
                String str5 = x12Var2.d;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        if (bitmapDecodeByteArray != null) {
                            x12Var2.f = r74.d(bitmapDecodeByteArray, x12Var2.a, x12Var2.b);
                        }
                    } catch (IllegalArgumentException e2) {
                        h02.c("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            g12.b.a.l(str, f12Var);
        }
        return new a22(f12Var);
    }

    public static Boolean i(m13 m13Var, byte[] bArr) {
        try {
            m13 m13Var2 = new m13(new gr2(m13Var));
            for (byte b2 : bArr) {
                if (m13Var2.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            m13Var2.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            h02.a.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void j() {
        ArrayList arrayList = new ArrayList(b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        ki4.p();
    }

    public static String k(Context context, int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }
}
