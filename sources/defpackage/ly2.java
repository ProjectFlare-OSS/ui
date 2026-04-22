package defpackage;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Looper;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.a;
import com.like.LikeButton;
import com.tombayley.volumepanel.app.ui.home.MainActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.FavoriteButton;
import com.tombayley.volumepanel.room.AppDatabase;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import soup.neumorphism.NeumorphCardView;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public class ly2 implements rg3, mb3, qi2 {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final tk2 e = new tk2();
    public static final sk2 f = new sk2();
    public static ly2 g;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public ly2(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = Choreographer.getInstance();
                this.c = Looper.myLooper();
                break;
            case 11:
            default:
                this.b = new wb2();
                this.c = new bi3();
                z(f);
                break;
            case 12:
                this.b = new Rect();
                this.c = new Rect();
                break;
        }
    }

    public static void d(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static ly2 e(bs1 bs1Var) {
        return new ly2(0, bs1Var, j74.c(bs1Var.B()));
    }

    public void A() {
        q04.b((Activity) this.b, com.tombayley.volumepanel.R.string.error_message, 0).show();
    }

    public Drawable B(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = B(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    public void C() {
        synchronized (this) {
            ((AtomicInteger) this.b).decrementAndGet();
            if (((AtomicInteger) this.b).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public void a(File file) {
        Activity activity = (Activity) this.b;
        SharedPreferences sharedPreferences = activity.getSharedPreferences(lv2.b(activity), 0);
        sharedPreferences.getClass();
        Map<String, ?> all = sharedPreferences.getAll();
        HashMap map = new HashMap();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                map.put(key, new eq(value, ul5.f(value)));
            }
        }
        nm0 nm0Var = pp0.a;
        mk5.T(cb1.a, v22.a, new c0(map, file, this, null, 1), 2);
    }

    public boolean b() {
        synchronized (this) {
            if (((AtomicBoolean) this.c).get()) {
                return false;
            }
            ((AtomicInteger) this.b).incrementAndGet();
            return true;
        }
    }

    public ja c() throws GeneralSecurityException {
        Integer num = (Integer) this.b;
        if (num == null) {
            ki4.s("Key size is not set");
            return null;
        }
        if (((u8) this.c) != null) {
            return new ja(num.intValue(), (u8) this.c);
        }
        ki4.s("Variant is not set");
        return null;
    }

    public File f(String str) throws IOException {
        if (str == null || str.length() == 0) {
            str = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
            str.getClass();
        }
        String strConcat = str.concat(".vs_backup");
        File file = new File(((Activity) this.b).getFilesDir().getPath(), "backups");
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file, strConcat);
        file2.createNewFile();
        return file2;
    }

    public KeyListener g(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((xg0) ((ye2) this.c).b).getClass();
        if (keyListener instanceof mv0) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new mv0(keyListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004e A[Catch: all -> 0x00a4, TRY_LEAVE, TryCatch #3 {all -> 0x00a4, blocks: (B:20:0x004a, B:22:0x004e, B:25:0x005f, B:29:0x0066, B:31:0x0073, B:33:0x007e, B:32:0x0079, B:27:0x0063, B:28:0x0065, B:45:0x009c, B:46:0x00a3, B:24:0x005a), top: B:73:0x004a, outer: #5, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009c A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #3 {all -> 0x00a4, blocks: (B:20:0x004a, B:22:0x004e, B:25:0x005f, B:29:0x0066, B:31:0x0073, B:33:0x007e, B:32:0x0079, B:27:0x0063, B:28:0x0065, B:45:0x009c, B:46:0x00a3, B:24:0x005a), top: B:73:0x004a, outer: #5, inners: #0 }] */
    @Override // defpackage.mb3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.lb3 h(java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly2.h(java.lang.String):lb3");
    }

    @Override // defpackage.qi2
    public void i(LikeButton likeButton) {
        cw cwVar = (cw) this.b;
        x43 x43Var = cwVar.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        FavoriteButton favoriteButton = (FavoriteButton) x43Var.e;
        int i = favoriteButton.b + 1;
        favoriteButton.b = i;
        ((AppCompatTextView) favoriteButton.a.c).setText(String.valueOf(i));
        ((ys3) this.c).i(true);
        qi2 qi2Var = cwVar.n0;
        if (qi2Var != null) {
            qi2Var.i(likeButton);
        }
    }

    public TextView j() {
        TextView textView = new TextView((Activity) this.b);
        textView.setText(com.tombayley.volumepanel.R.string.no_backups);
        Context context = textView.getContext();
        context.getClass();
        int iO = d55.o(context, 12);
        int i = iO * 2;
        textView.setPadding(i, iO, i, iO);
        return textView;
    }

    @Override // defpackage.qi2
    public void k(LikeButton likeButton) {
        cw cwVar = (cw) this.b;
        x43 x43Var = cwVar.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        FavoriteButton favoriteButton = (FavoriteButton) x43Var.e;
        int i = favoriteButton.b - 1;
        favoriteButton.b = i;
        if (i < 0) {
            favoriteButton.b = 0;
        }
        ((AppCompatTextView) favoriteButton.a.c).setText(String.valueOf(favoriteButton.b));
        ((ys3) this.c).i(false);
        qi2 qi2Var = cwVar.n0;
        if (qi2Var != null) {
            qi2Var.k(likeButton);
        }
    }

    public void l(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                jo2 jo2VarV = jo2.v(i, 0, absSeekBar.getContext(), attributeSet, d);
                Drawable drawableR = jo2VarV.r(0);
                if (drawableR != null) {
                    if (drawableR instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableR;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableB = B(animationDrawable.getFrame(i2), true);
                            drawableB.setLevel(10000);
                            animationDrawable2.addFrame(drawableB, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableR = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableR);
                }
                Drawable drawableR2 = jo2VarV.r(1);
                if (drawableR2 != null) {
                    absSeekBar.setProgressDrawable(B(drawableR2, false));
                }
                jo2VarV.A();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, w03.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    w(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public AutofillId m(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionH = ic.h(this.b);
        t3 t3VarW = qg0.w((View) this.c);
        Objects.requireNonNull(t3VarW);
        return wk.d(contentCaptureSessionH, ep.f(t3VarW.a), j);
    }

    public jv0 n(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        ye2 ye2Var = (ye2) this.c;
        if (inputConnection == null) {
            ye2Var.getClass();
            inputConnection2 = null;
        } else {
            xg0 xg0Var = (xg0) ye2Var.b;
            xg0Var.getClass();
            if (!(inputConnection instanceof jv0)) {
                inputConnection = new jv0(editorInfo, inputConnection, (EditText) xg0Var.b);
            }
            inputConnection2 = inputConnection;
        }
        return (jv0) inputConnection2;
    }

    public void o(c5 c5Var) {
        o14 o14Var = (o14) this.b;
        ((ActionMode.Callback) o14Var.b).onDestroyActionMode(o14Var.w(c5Var));
        qi qiVar = (qi) this.c;
        if (qiVar.v != null) {
            qiVar.l.getDecorView().removeCallbacks(qiVar.w);
        }
        if (qiVar.u != null) {
            mb4 mb4Var = qiVar.x;
            if (mb4Var != null) {
                mb4Var.b();
            }
            mb4 mb4VarB = s94.b(qiVar.u);
            mb4VarB.a(0.0f);
            qiVar.x = mb4VarB;
            mb4VarB.d(new gi(2, this));
        }
        qiVar.t = null;
        ViewGroup viewGroup = qiVar.z;
        WeakHashMap weakHashMap = s94.a;
        h94.c(viewGroup);
        qiVar.H();
    }

    public void p() {
        cw cwVar = (cw) this.b;
        x43 x43Var = cwVar.q0;
        if (x43Var == null) {
            um1.w("binding");
            throw null;
        }
        ((ShimmerFrameLayout) x43Var.i).setVisibility(8);
        View viewInflate = cwVar.r().inflate(com.tombayley.volumepanel.R.layout.style_creator_view_holder_load_failed, (ViewGroup) null, false);
        int i = com.tombayley.volumepanel.R.id.desc;
        if (((AppCompatTextView) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.desc)) != null) {
            i = com.tombayley.volumepanel.R.id.lottie_animation_view;
            if (((LottieAnimationView) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.lottie_animation_view)) != null) {
                i = com.tombayley.volumepanel.R.id.retry_btn;
                MaterialButton materialButton = (MaterialButton) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.retry_btn);
                if (materialButton != null) {
                    i = com.tombayley.volumepanel.R.id.title;
                    AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.title);
                    if (appCompatTextView != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
                        io2 io2Var = new io2(constraintLayout, materialButton, appCompatTextView);
                        appCompatTextView.setText(cwVar.v(com.tombayley.volumepanel.R.string.feed_load_style_title));
                        x43 x43Var2 = cwVar.q0;
                        if (x43Var2 == null) {
                            um1.w("binding");
                            throw null;
                        }
                        ((NeumorphCardView) x43Var2.d).addView(constraintLayout);
                        materialButton.setOnClickListener(new bq(cwVar, io2Var, (String) this.c, 2));
                        return;
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.mb3
    public boolean q() {
        return ((mb3) this.b).q();
    }

    public boolean r(c5 c5Var, Menu menu) {
        ViewGroup viewGroup = ((qi) this.c).z;
        WeakHashMap weakHashMap = s94.a;
        h94.c(viewGroup);
        o14 o14Var = (o14) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) o14Var.b;
        ou3 ou3VarW = o14Var.w(c5Var);
        ul3 ul3Var = (ul3) o14Var.e;
        Menu r82Var = (Menu) ul3Var.get(menu);
        if (r82Var == null) {
            r82Var = new r82((Context) o14Var.c, (y72) menu);
            ul3Var.put(menu, r82Var);
        }
        return callback.onPrepareActionMode(ou3VarW, r82Var);
    }

    public void s(r51 r51Var) {
        ye yeVar = (ye) this.c;
        gj2 gj2Var = (gj2) this.b;
        int i = r51Var.b;
        if (i != 0) {
            yeVar.execute(new vr(i, 1, gj2Var));
        } else {
            yeVar.execute(new q85(3, gj2Var, r51Var.a));
        }
    }

    public void t(MainActivity mainActivity) {
        Activity activity = (Activity) this.b;
        int i = 0;
        View viewInflate = LayoutInflater.from(activity).inflate(com.tombayley.volumepanel.R.layout.dialog_backup_restore, (ViewGroup) null, false);
        int i2 = com.tombayley.volumepanel.R.id.backup;
        LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.backup);
        if (linearLayout != null) {
            i2 = com.tombayley.volumepanel.R.id.restore;
            LinearLayout linearLayout2 = (LinearLayout) jg0.l(viewInflate, com.tombayley.volumepanel.R.id.restore);
            if (linearLayout2 != null) {
                d42 d42Var = new d42(activity);
                wa waVar = (wa) d42Var.c;
                waVar.d = activity.getString(com.tombayley.volumepanel.R.string.backup_restore);
                waVar.t = (LinearLayout) viewInflate;
                waVar.m = true;
                d42Var.t(R.string.cancel, null);
                ab abVarD = d42Var.d();
                linearLayout.setOnClickListener(new o4(3, abVarD, this));
                linearLayout2.setOnClickListener(new bq(abVarD, this, mainActivity, i));
                abVarD.show();
                return;
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:145:0x0209, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0109 A[Catch: IOException -> 0x0091, XmlPullParserException -> 0x0094, TryCatch #2 {IOException -> 0x0091, XmlPullParserException -> 0x0094, blocks: (B:20:0x0062, B:97:0x0209, B:28:0x0074, B:29:0x0082, B:31:0x0087, B:38:0x0097, B:46:0x00b1, B:41:0x00a0, B:44:0x00a9, B:47:0x00bf, B:51:0x00ce, B:53:0x00d6, B:54:0x00e0, B:63:0x0109, B:64:0x0110, B:65:0x0128, B:57:0x00e9, B:59:0x00f1, B:60:0x00ff, B:66:0x0129, B:68:0x0131, B:69:0x013f, B:72:0x0149, B:73:0x0154, B:74:0x016c, B:75:0x016d, B:78:0x0177, B:79:0x0182, B:80:0x019a, B:81:0x019b, B:83:0x01a3, B:84:0x01ac, B:87:0x01b6, B:88:0x01c0, B:89:0x01d8, B:90:0x01d9, B:93:0x01e3, B:94:0x01ed, B:95:0x0205, B:96:0x0206), top: B:105:0x0062 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(android.content.Context r12, android.content.res.XmlResourceParser r13) {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly2.u(android.content.Context, android.content.res.XmlResourceParser):void");
    }

    public boolean v(InputStream inputStream) {
        dq dqVar;
        zk3[] zk3VarArr;
        try {
            try {
                byte[] bArrU = w22.u(inputStream);
                d(inputStream);
                String str = new String(bArrU, e20.a);
                if (str.length() == 0) {
                    FirebaseCrashlytics.getInstance().recordException(nm4.h("Backup file contents was empty", "VolumeStyles", ""));
                    A();
                    return false;
                }
                ee0 ee0Var = null;
                try {
                    dqVar = (dq) new a().d(str, new a44(dq.class));
                } catch (mq1 e2) {
                    Log.e("VolumeStyles", "", e2);
                    FirebaseCrashlytics.getInstance().recordException(e2);
                    a aVar = new a();
                    try {
                        fq1 fq1Var = (fq1) aVar.d(str, new a44(fq1.class));
                        xp1 xp1VarA = fq1Var.A("prefs");
                        xp1 xp1VarA2 = fq1Var.A("shortcuts");
                        Object objB = aVar.b(xp1VarA, Map.class);
                        objB.getClass();
                        Map map = (Map) objB;
                        try {
                            zk3VarArr = (zk3[]) aVar.b(xp1VarA2, zk3[].class);
                        } catch (Exception unused) {
                            zk3VarArr = null;
                        }
                        HashMap map2 = new HashMap();
                        for (Map.Entry entry : map.entrySet()) {
                            String str2 = (String) entry.getKey();
                            Object value = entry.getValue();
                            map2.put(str2, new eq(value, ul5.f(value)));
                        }
                        dqVar = new dq(1, map2, zk3VarArr);
                    } catch (mq1 | Exception unused2) {
                        dqVar = null;
                    }
                }
                if (dqVar == null) {
                    FirebaseCrashlytics.getInstance().recordException(nm4.h("BackupData is null and could not be created", "VolumeStyles", ""));
                    A();
                    return false;
                }
                nm0 nm0Var = pp0.a;
                mk5.T(cb1.a, v22.a, new i5(this, dqVar, ee0Var, 2), 2);
                return true;
            } catch (Throwable th) {
                d(inputStream);
                throw th;
            }
        } catch (IOException e3) {
            Log.e("VolumeStyles", "", e3);
            FirebaseCrashlytics.getInstance().recordException(e3);
            A();
            d(inputStream);
            return false;
        }
    }

    public void w(boolean z) {
        uv0 uv0Var = (uv0) ((xg0) ((ye2) this.c).b).c;
        if (uv0Var.c != z) {
            if (uv0Var.b != null) {
                cv0 cv0VarA = cv0.a();
                tv0 tv0Var = uv0Var.b;
                cv0VarA.getClass();
                vl5.l(tv0Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = cv0VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    cv0VarA.b.remove(tv0Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            uv0Var.c = z;
            if (z) {
                uv0.a(uv0Var.a, cv0.a().b());
            }
        }
    }

    public void x(int i) throws InvalidAlgorithmParameterException {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.b = Integer.valueOf(i);
    }

    public void y(int i, int i2, int i3, int i4) {
        CardView cardView = (CardView) this.c;
        cardView.d.set(i, i2, i3, i4);
        Rect rect = cardView.c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public void z(w22 w22Var) {
        bi3 bi3Var = (bi3) this.c;
        ((wb2) this.b).h(w22Var);
        if (w22Var instanceof tk2) {
            bi3Var.j((tk2) w22Var);
        } else if (w22Var instanceof rk2) {
            bi3Var.k(((rk2) w22Var).m);
        }
    }

    public /* synthetic */ ly2(int i, Object obj, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ly2(int i, Object obj, Object obj2, boolean z) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ly2(int i, boolean z) {
        this.a = i;
    }

    public ly2(String str, rd rdVar, uk5 uk5Var) {
        this.a = 11;
        this.c = str;
        this.b = rdVar;
    }

    public ly2(Context context) {
        this.a = 4;
        this.b = context;
        this.c = z51.w(context);
    }

    public ly2(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, ProgressBar progressBar, RecyclerView recyclerView) {
        this.a = 5;
        this.b = progressBar;
        this.c = recyclerView;
    }

    public ly2(vc vcVar) {
        this.a = 26;
        this.b = new AtomicInteger(0);
        this.c = new AtomicBoolean(false);
    }

    public /* synthetic */ ly2(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    public ly2(Activity activity) {
        AppDatabase appDatabase;
        this.a = 2;
        this.b = activity;
        AppDatabase appDatabase2 = AppDatabase.k;
        if (appDatabase2 == null) {
            synchronized (AppDatabase.l) {
                AppDatabase appDatabase3 = AppDatabase.k;
                if (appDatabase3 == null) {
                    appDatabase = (AppDatabase) n95.o(activity, AppDatabase.class, "app-database.db").b();
                    AppDatabase.k = appDatabase;
                } else {
                    appDatabase = appDatabase3;
                }
            }
            appDatabase2 = appDatabase;
        }
        this.c = appDatabase2;
    }

    public ly2(AbsSeekBar absSeekBar) {
        this.a = 1;
        this.b = absSeekBar;
    }

    public ly2(EditText editText) {
        this.a = 14;
        this.b = editText;
        this.c = new ye2(editText);
    }

    public ly2(CoordinatorLayout coordinatorLayout, MaterialButton materialButton, CoordinatorLayout coordinatorLayout2) {
        this.a = 6;
        this.b = materialButton;
        this.c = coordinatorLayout2;
    }

    public ly2(a11 a11Var, g11 g11Var, xa0 xa0Var, ra0 ra0Var, Context context, eb0 eb0Var, ScheduledExecutorService scheduledExecutorService) {
        this.a = 27;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.b = linkedHashSet;
        this.c = new cb0(a11Var, g11Var, xa0Var, ra0Var, context, linkedHashSet, eb0Var, scheduledExecutorService);
    }

    public ly2(co0 co0Var, mb3 mb3Var) {
        this.a = 16;
        mb3Var.getClass();
        this.c = co0Var;
        this.b = mb3Var;
    }
}
