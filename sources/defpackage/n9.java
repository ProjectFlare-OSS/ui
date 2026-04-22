package defpackage;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import java.util.IllegalFormatException;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class n9 implements nv0 {
    public static final n9 c;
    public static final n9 d;
    public static final n9 e;
    public static final n9 f;
    public static final n9 g;
    public static final n9 h;
    public static final n9 i;
    public static final n9 j;
    public static final n9 k;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i2 = 0;
        c = new n9("TINK", i2);
        d = new n9("CRUNCHY", i2);
        e = new n9("NO_PREFIX", i2);
        int i3 = 1;
        f = new n9("ENABLED", i3);
        g = new n9("DISABLED", i3);
        h = new n9("DESTROYED", i3);
        int i4 = 2;
        i = new n9("TINK", i4);
        j = new n9("CRUNCHY", i4);
        k = new n9("NO_PREFIX", i4);
    }

    public n9(String str) {
        this.a = 8;
        this.b = ("UID: [" + Process.myUid() + "]  PID: [" + Process.myPid() + "] ").concat(str);
    }

    public static String c(String str, String str2, Object... objArr) {
        if (objArr.length > 0) {
            try {
                str2 = String.format(Locale.US, str2, objArr);
            } catch (IllegalFormatException e2) {
                Log.e("PlayCore", "Unable to format ".concat(str2), e2);
                str2 = str2 + " [" + TextUtils.join(", ", objArr) + "]";
            }
        }
        return s82.y(str, " : ", str2);
    }

    public void a(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 4)) {
            Log.i("PlayCore", c(this.b, str, objArr));
        }
    }

    public void b(String str, Object... objArr) {
        if (Log.isLoggable("PlayCore", 5)) {
            Log.w("PlayCore", c(this.b, str, objArr));
        }
    }

    @Override // defpackage.nv0
    public Object d() {
        return this;
    }

    @Override // defpackage.nv0
    public boolean e(CharSequence charSequence, int i2, int i3, k44 k44Var) {
        if (!TextUtils.equals(charSequence.subSequence(i2, i3), this.b)) {
            return true;
        }
        k44Var.c = (k44Var.c & 3) | 4;
        return false;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            case 7:
                return s82.t(new StringBuilder("<"), this.b, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n9(String str, int i2) {
        this.a = i2;
        this.b = str;
    }
}
