package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class e44 extends z34 {
    public static Class f;
    public static Constructor g;
    public static Method h;
    public static Method i;
    public static boolean j;

    public static boolean T(Object obj, String str, int i2, boolean z) throws NoSuchMethodException {
        U();
        try {
            return ((Boolean) h.invoke(obj, str, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            zz0.m(e);
            return false;
        }
    }

    public static void U() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (j) {
            return;
        }
        j = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        g = constructor;
        f = cls;
        h = method2;
        i = method;
    }

    @Override // defpackage.z34
    public Typeface l(Context context, u51 u51Var, Resources resources, int i2) throws NoSuchMethodException {
        U();
        try {
            Object objNewInstance = g.newInstance(null);
            for (v51 v51Var : u51Var.a) {
                File fileZ = q74.z(context);
                if (fileZ == null) {
                    return null;
                }
                try {
                    if (!q74.g(fileZ, resources, v51Var.f)) {
                        return null;
                    }
                    if (!T(objNewInstance, fileZ.getPath(), v51Var.b, v51Var.c)) {
                        return null;
                    }
                    fileZ.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileZ.delete();
                }
            }
            U();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) i.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                zz0.m(e);
                return null;
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
            zz0.m(e2);
            return null;
        }
    }

    @Override // defpackage.z34
    public Typeface m(Context context, f61[] f61VarArr, int i2) {
        Typeface typefaceCreateFromFile;
        String str;
        if (f61VarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(z34.s(f61VarArr, i2).a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                        } finally {
                        }
                    } catch (ErrnoException unused) {
                    }
                    File file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile2;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        File fileZ = q74.z(context);
                        if (fileZ == null) {
                            typefaceCreateFromFile = null;
                        } else {
                            try {
                                if (q74.h(fileInputStream, fileZ)) {
                                    typefaceCreateFromFile = Typeface.createFromFile(fileZ.getPath());
                                    fileZ.delete();
                                }
                            } catch (RuntimeException unused2) {
                            } catch (Throwable th) {
                                fileZ.delete();
                                throw th;
                            }
                            fileZ.delete();
                            typefaceCreateFromFile = null;
                        }
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    } finally {
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused3) {
            }
        }
        return null;
    }
}
