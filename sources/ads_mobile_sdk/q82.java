package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import defpackage.wx4;
import defpackage.xk4;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class q82 {
    public final File a;
    public final File b;
    public final SharedPreferences c;
    public final xk4 d;
    public final n33 e;

    public q82(Context context, SharedPreferences sharedPreferences, xk4 xk4Var, n33 n33Var) {
        this.c = sharedPreferences;
        File dir = context.getDir("pccache2", 0);
        wx4.i(dir, false);
        this.a = dir;
        File dir2 = context.getDir("tmppccache2", 0);
        wx4.i(dir2, true);
        this.b = dir2;
        this.d = xk4Var;
        this.e = n33Var;
    }

    public final void a(b92 b92Var, byte[] bArr, byte[] bArr2) {
        File file;
        File file2;
        String strR = b92Var.r().r();
        if (!TextUtils.isEmpty(strR) && bArr2.length != 0) {
            wx4.k(this.b);
            this.b.mkdirs();
            File file3 = this.b;
            if (TextUtils.isEmpty(strR)) {
                file = null;
            } else {
                file = new File(file3, strR);
                wx4.i(file, false);
            }
            file.getClass();
            file.mkdirs();
            File fileH = wx4.h(strR, this.b, "pcam.jar");
            fileH.getClass();
            if (bArr == null || bArr.length <= 0 || wx4.l(fileH, bArr)) {
                File fileH2 = wx4.h(strR, this.b, "pcbc");
                fileH2.getClass();
                if (wx4.l(fileH2, bArr2)) {
                    String strR2 = b92Var.r().r();
                    if (!TextUtils.isEmpty(strR2)) {
                        File fileH3 = wx4.h(strR2, this.b, "pcam.jar");
                        fileH3.getClass();
                        File fileH4 = wx4.h(strR2, this.b, "pcbc");
                        fileH4.getClass();
                        File fileH5 = wx4.h(strR2, a(), "pcam.jar");
                        fileH5.getClass();
                        File fileH6 = wx4.h(strR2, a(), "pcbc");
                        fileH6.getClass();
                        if (fileH3.exists() && !fileH3.renameTo(fileH5)) {
                            this.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_VM_RENAME_FAILED);
                        } else if (fileH4.exists() && fileH4.renameTo(fileH6)) {
                            b92 b92VarA = a(1);
                            SharedPreferences.Editor editorEdit = this.c.edit();
                            if (b92VarA != null && !b92Var.r().r().equals(b92VarA.r().r())) {
                                editorEdit.putString("FBAMTD" + ((wh) this.d.get()).a, defpackage.w22.f(b92VarA.a()));
                            }
                            editorEdit.putString("LATMTD" + ((wh) this.d.get()).a, defpackage.w22.f(b92Var.a()));
                            if (!editorEdit.commit()) {
                                this.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PUSH_METADATA_FAILURE);
                            }
                        } else {
                            this.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PROGRAM_BYTECODE_RENAME_FAILED);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    b92 b92VarA2 = a(1);
                    if (b92VarA2 != null) {
                        hashSet.add(b92VarA2.r().r());
                    }
                    b92 b92VarA3 = a(2);
                    if (b92VarA3 != null) {
                        hashSet.add(b92VarA3.r().r());
                    }
                    File[] fileArrListFiles = a().listFiles();
                    if (fileArrListFiles == null) {
                        return;
                    }
                    for (File file4 : fileArrListFiles) {
                        String name = file4.getName();
                        if (!hashSet.contains(name)) {
                            File fileA = a();
                            if (TextUtils.isEmpty(name)) {
                                file2 = null;
                            } else {
                                file2 = new File(fileA, name);
                                wx4.i(file2, false);
                            }
                            file2.getClass();
                            wx4.k(file2);
                        }
                    }
                    return;
                }
            }
        }
        this.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_SAVE_TEMP_PROGRAM_FAILURE);
    }

    public final boolean a(String str) {
        File fileH = wx4.h(str, a(), "pcam.jar");
        fileH.getClass();
        if (!fileH.exists()) {
            fileH = wx4.h(str, a(), "pcam");
            fileH.getClass();
        }
        File fileH2 = wx4.h(str, a(), "pcbc");
        fileH2.getClass();
        return fileH.exists() && fileH2.exists();
    }

    public final b92 a(int i) {
        String string;
        int length;
        if (i == 1) {
            string = this.c.getString("LATMTD" + ((wh) this.d.get()).a, null);
        } else if (i == 2) {
            string = this.c.getString("FBAMTD" + ((wh) this.d.get()).a, null);
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            length = string.length();
        } catch (sa1 unused) {
            this.e.b(zg0.EVENT_ID_DG_STORAGE_PROGRAM_CACHE_PARSE_METADATA_EXCEPTION);
        }
        if (length % 2 == 0) {
            int i2 = length / 2;
            byte[] bArr = new byte[i2];
            int i3 = 0;
            while (i3 < length) {
                int i4 = i3 + 2;
                bArr[i3 / 2] = (byte) Integer.parseInt(string.substring(i3, i4), 16);
                i3 = i4;
            }
            b92 b92VarA = b92.a(go.a(bArr, 0, i2));
            if (a(b92VarA.r().r())) {
                return b92VarA;
            }
            return null;
        }
        throw new IllegalArgumentException("Hex string has odd number of characters");
    }

    public final File a() {
        File file = new File(this.a, Integer.toString(((wh) this.d.get()).a));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }
}
