package defpackage;

import android.os.Looper;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class sd extends nt1 implements o81 {
    public static final sd A;
    public static final sd B;
    public static final sd C;
    public static final sd D;
    public static final sd E;
    public static final sd F;
    public static final sd G;
    public static final sd H;
    public static final sd I;
    public static final sd J;
    public static final sd K;
    public static final sd L;
    public static final sd j;
    public static final sd k;
    public static final sd l;
    public static final sd m;
    public static final sd n;
    public static final sd o;
    public static final sd p;
    public static final sd q;
    public static final sd r;
    public static final sd s;
    public static final sd t;
    public static final sd u;
    public static final sd v;
    public static final sd w;
    public static final sd x;
    public static final sd y;
    public static final sd z;
    public final /* synthetic */ int i;

    static {
        int i = 0;
        j = new sd(i, 0);
        k = new sd(i, 1);
        l = new sd(i, 2);
        m = new sd(i, 3);
        n = new sd(i, 4);
        o = new sd(i, 5);
        p = new sd(i, 6);
        q = new sd(i, 7);
        r = new sd(i, 8);
        s = new sd(i, 9);
        t = new sd(i, 10);
        u = new sd(i, 11);
        v = new sd(i, 12);
        w = new sd(i, 13);
        x = new sd(i, 14);
        y = new sd(i, 15);
        z = new sd(i, 16);
        A = new sd(i, 17);
        B = new sd(i, 18);
        C = new sd(i, 19);
        D = new sd(i, 20);
        E = new sd(i, 21);
        F = new sd(i, 22);
        G = new sd(i, 23);
        H = new sd(i, 24);
        I = new sd(i, 25);
        J = new sd(i, 26);
        K = new sd(i, 27);
        L = new sd(i, 28);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sd(int i, int i2) {
        super(i);
        this.i = i2;
    }

    @Override // defpackage.o81
    public final Object invoke() {
        Choreographer choreographer;
        ee0 ee0Var = null;
        switch (this.i) {
            case 0:
                ae.b("LocalConfiguration");
                throw null;
            case 1:
                ae.b("LocalContext");
                throw null;
            case 2:
                ae.b("LocalImageVectorCache");
                throw null;
            case 3:
                ae.b("LocalResourceIdCache");
                throw null;
            case 4:
                ae.b("LocalView");
                throw null;
            case 5:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    nm0 nm0Var = pp0.a;
                    choreographer = (Choreographer) mk5.d0(v22.a, new lf(2, ee0Var, 0));
                }
                nf nfVar = new nf(choreographer, vk5.h(Looper.getMainLooper()));
                return nfVar.plus(nfVar.l);
            case 6:
            case 7:
                return null;
            case 8:
                ga0.b("LocalAutofillManager");
                throw null;
            case 9:
                ga0.b("LocalAutofillTree");
                throw null;
            case 10:
                ga0.b("LocalClipboard");
                throw null;
            case 11:
                ga0.b("LocalClipboardManager");
                throw null;
            case 12:
                return Boolean.TRUE;
            case 13:
                ga0.b("LocalDensity");
                throw null;
            case 14:
                ga0.b("LocalFocusManager");
                throw null;
            case 15:
                ga0.b("LocalFontFamilyResolver");
                throw null;
            case 16:
                ga0.b("LocalFontLoader");
                throw null;
            case 17:
                ga0.b("LocalGraphicsContext");
                throw null;
            case 18:
                ga0.b("LocalHapticFeedback");
                throw null;
            case 19:
                ga0.b("LocalInputManager");
                throw null;
            case 20:
                ga0.b("LocalLayoutDirection");
                throw null;
            case 21:
                return null;
            case 22:
                return Boolean.FALSE;
            case 23:
            case 24:
                return null;
            case 25:
                ga0.b("LocalTextToolbar");
                throw null;
            case 26:
                ga0.b("LocalUriHandler");
                throw null;
            case 27:
                ga0.b("LocalViewConfiguration");
                throw null;
            default:
                ga0.b("LocalWindowInfo");
                throw null;
        }
    }
}
