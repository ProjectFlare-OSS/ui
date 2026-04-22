package ads_mobile_sdk;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import defpackage.ey5;
import defpackage.qx4;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class xh {
    public final Context a;
    public final qx4 b;

    public xh(Context context, qx4 qx4Var) {
        this.a = context;
        this.b = qx4Var;
    }

    public final wh a() {
        wh whVar;
        FileInputStream fileInputStream;
        byte[] bArr;
        String[] strArr;
        File file = new File(new File(this.a.getApplicationInfo().dataDir), "lib");
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles(new defpackage.cr2(Pattern.compile(".*\\.so$", 2)));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                qx4 qx4Var = this.b;
                if (qx4Var != null) {
                    ((fe1) ((x4) qx4Var).a).a(5017, -1L, null, "No .so");
                    new ey5().m(Boolean.TRUE);
                }
                whVar = wh.UNKNOWN;
            } else {
                try {
                    fileInputStream = new FileInputStream(fileArrListFiles[0]);
                    try {
                        bArr = new byte[20];
                    } finally {
                    }
                } catch (IOException e) {
                    a(e.toString(), null);
                }
                if (fileInputStream.read(bArr) == 20) {
                    byte[] bArr2 = {0, 0};
                    if (bArr[5] == 2) {
                        a(null, bArr);
                        whVar = wh.UNSUPPORTED;
                    } else {
                        bArr2[0] = bArr[19];
                        bArr2[1] = bArr[18];
                        short s = ByteBuffer.wrap(bArr2).getShort();
                        if (s == 3) {
                            whVar = wh.X86;
                        } else if (s == 40) {
                            whVar = wh.ARM7;
                        } else if (s == 62) {
                            whVar = wh.X86_64;
                        } else if (s == 183) {
                            whVar = wh.ARM64;
                        } else if (s != 243) {
                            a(null, bArr);
                            whVar = wh.UNSUPPORTED;
                        } else {
                            whVar = wh.RISCV64;
                        }
                    }
                    fileInputStream.close();
                } else {
                    fileInputStream.close();
                    whVar = wh.UNSUPPORTED;
                }
            }
        } else {
            qx4 qx4Var2 = this.b;
            if (qx4Var2 != null) {
                ((fe1) ((x4) qx4Var2).a).a(5017, -1L, null, "No lib/");
                new ey5().m(Boolean.TRUE);
            }
            whVar = wh.UNKNOWN;
        }
        if (whVar == wh.UNKNOWN) {
            HashSet hashSet = new HashSet(Arrays.asList("i686", "armv71"));
            String property = System.getProperty("os.arch");
            if (TextUtils.isEmpty(property) || !hashSet.contains(property)) {
                try {
                    strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
                } catch (IllegalAccessException e2) {
                    qx4 qx4Var3 = this.b;
                    if (qx4Var3 != null) {
                        qx4Var3.a(2024, 0L, e2);
                    }
                } catch (NoSuchFieldException e3) {
                    qx4 qx4Var4 = this.b;
                    if (qx4Var4 != null) {
                        qx4Var4.a(2024, 0L, e3);
                    }
                }
                if (strArr == null || strArr.length <= 0) {
                    property = Build.CPU_ABI;
                    if (property == null) {
                        property = Build.CPU_ABI2;
                    }
                } else {
                    property = strArr[0];
                }
            }
            if (TextUtils.isEmpty(property)) {
                a("Empty dev arch", null);
                whVar = wh.UNSUPPORTED;
            } else if (property.equalsIgnoreCase("i686") || property.equalsIgnoreCase("x86")) {
                whVar = wh.X86;
            } else if (property.equalsIgnoreCase("x86_64")) {
                whVar = wh.X86_64;
            } else if (property.equalsIgnoreCase("arm64-v8a")) {
                whVar = wh.ARM64;
            } else if (property.equalsIgnoreCase("armeabi-v7a") || property.equalsIgnoreCase("armv71")) {
                whVar = wh.ARM7;
            } else if (property.equalsIgnoreCase("riscv64")) {
                whVar = wh.RISCV64;
            } else {
                a(property, null);
                whVar = wh.UNSUPPORTED;
            }
        }
        qx4 qx4Var5 = this.b;
        if (qx4Var5 != null) {
            ((fe1) ((x4) qx4Var5).a).a(5018, -1L, null, whVar.name());
            new ey5().m(Boolean.TRUE);
        }
        return whVar;
    }

    public final void a(String str, byte[] bArr) {
        if (this.b == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("os.arch:");
        sb.append(System.getProperty("os.arch"));
        sb.append(";");
        try {
            String[] strArr = (String[]) Build.class.getField("SUPPORTED_ABIS").get(null);
            if (strArr != null) {
                sb.append("supported_abis:");
                sb.append(Arrays.toString(strArr));
                sb.append(";");
            }
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
        sb.append("CPU_ABI:");
        sb.append(Build.CPU_ABI);
        sb.append(";CPU_ABI2:");
        sb.append(Build.CPU_ABI2);
        sb.append(";");
        if (bArr != null) {
            sb.append("ELF:");
            sb.append(Arrays.toString(bArr));
            sb.append(";");
        }
        if (str != null) {
            sb.append("dbg:");
            sb.append(str);
            sb.append(";");
        }
        qx4 qx4Var = this.b;
        ((fe1) ((x4) qx4Var).a).a(4007, -1L, null, sb.toString());
        new ey5().m(Boolean.TRUE);
    }
}
