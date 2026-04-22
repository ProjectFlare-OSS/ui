package defpackage;

import ads_mobile_sdk.bj2;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.os.Handler;
import android.provider.Settings;
import android.util.Pair;
import android.view.View;
import android.view.WindowManager;
import android.view.autofill.AutofillManager;
import android.webkit.WebView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.cardview.widget.CardView;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.like.LikeButton;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.StyleCreatorActivity;
import com.tombayley.volumepanel.app.ui.stylecreator.views.FavoriteButton;
import com.tombayley.volumepanel.app.ui.views.ArrowAnim;
import com.tombayley.volumepanel.service.ui.panels.PanelIOS;
import com.tombayley.volumepanel.service.ui.panels.extensions.MyCardView;
import com.tombayley.volumepanel.service.ui.shortcuts.ShortcutItemView;
import com.tombayley.volumepanel.service.ui.views.SliderArea;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperCustom;
import com.tombayley.volumepanel.service.ui.wrappers.WrapperOneUi3;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class gj2 implements m7, el3, to2, zh1, rr2, s91, f6, xy0, mi2, f4, qi2, id4, om3, rm3, hr {
    public Object a;

    public gj2(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            this.a = new vm2(13, view);
            return;
        }
        vo3 vo3Var = new vo3(13, view);
        vo3Var.d = view;
        this.a = vo3Var;
    }

    public static gj2 p(View view) {
        int i = R.id.expand_btn;
        if (((ArrowAnim) jg0.l(view, R.id.expand_btn)) != null) {
            i = R.id.expand_btn_card;
            if (((CardView) jg0.l(view, R.id.expand_btn_card)) != null) {
                i = R.id.panel_card;
                if (((MyCardView) jg0.l(view, R.id.panel_card)) != null) {
                    i = R.id.slider_area;
                    if (((SliderArea) jg0.l(view, R.id.slider_area)) != null) {
                        return new gj2(view);
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
        return null;
    }

    public static void r(e81 e81Var) {
        SQLiteDatabase sQLiteDatabase = e81Var.a;
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
    }

    public static v83 t(e81 e81Var) {
        HashMap map = new HashMap(2);
        map.put("work_spec_id", new yw3("work_spec_id", "TEXT", true, 1, null, 1));
        map.put("prerequisite_id", new yw3("prerequisite_id", "TEXT", true, 2, null, 1));
        HashSet hashSet = new HashSet(2);
        hashSet.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        hashSet.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
        HashSet hashSet2 = new HashSet(2);
        hashSet2.add(new ax3("index_Dependency_work_spec_id", Arrays.asList("work_spec_id")));
        hashSet2.add(new ax3("index_Dependency_prerequisite_id", Arrays.asList("prerequisite_id")));
        bx3 bx3Var = new bx3("Dependency", map, hashSet, hashSet2);
        bx3 bx3VarA = bx3.a(e81Var, "Dependency");
        if (!bx3Var.equals(bx3VarA)) {
            return new v83("Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + bx3Var + "\n Found:\n" + bx3VarA, false);
        }
        HashMap map2 = new HashMap(25);
        map2.put("id", new yw3("id", "TEXT", true, 1, null, 1));
        map2.put("state", new yw3("state", "INTEGER", true, 0, null, 1));
        map2.put("worker_class_name", new yw3("worker_class_name", "TEXT", true, 0, null, 1));
        map2.put("input_merger_class_name", new yw3("input_merger_class_name", "TEXT", false, 0, null, 1));
        map2.put("input", new yw3("input", "BLOB", true, 0, null, 1));
        map2.put("output", new yw3("output", "BLOB", true, 0, null, 1));
        map2.put("initial_delay", new yw3("initial_delay", "INTEGER", true, 0, null, 1));
        map2.put("interval_duration", new yw3("interval_duration", "INTEGER", true, 0, null, 1));
        map2.put("flex_duration", new yw3("flex_duration", "INTEGER", true, 0, null, 1));
        map2.put("run_attempt_count", new yw3("run_attempt_count", "INTEGER", true, 0, null, 1));
        map2.put("backoff_policy", new yw3("backoff_policy", "INTEGER", true, 0, null, 1));
        map2.put("backoff_delay_duration", new yw3("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        map2.put("period_start_time", new yw3("period_start_time", "INTEGER", true, 0, null, 1));
        map2.put("minimum_retention_duration", new yw3("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        map2.put("schedule_requested_at", new yw3("schedule_requested_at", "INTEGER", true, 0, null, 1));
        map2.put("run_in_foreground", new yw3("run_in_foreground", "INTEGER", true, 0, null, 1));
        map2.put("out_of_quota_policy", new yw3("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        map2.put("required_network_type", new yw3("required_network_type", "INTEGER", false, 0, null, 1));
        map2.put("requires_charging", new yw3("requires_charging", "INTEGER", true, 0, null, 1));
        map2.put("requires_device_idle", new yw3("requires_device_idle", "INTEGER", true, 0, null, 1));
        map2.put("requires_battery_not_low", new yw3("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        map2.put("requires_storage_not_low", new yw3("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        map2.put("trigger_content_update_delay", new yw3("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        map2.put("trigger_max_content_delay", new yw3("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        map2.put("content_uri_triggers", new yw3("content_uri_triggers", "BLOB", false, 0, null, 1));
        HashSet hashSet3 = new HashSet(0);
        HashSet hashSet4 = new HashSet(2);
        hashSet4.add(new ax3("index_WorkSpec_schedule_requested_at", Arrays.asList("schedule_requested_at")));
        hashSet4.add(new ax3("index_WorkSpec_period_start_time", Arrays.asList("period_start_time")));
        bx3 bx3Var2 = new bx3("WorkSpec", map2, hashSet3, hashSet4);
        bx3 bx3VarA2 = bx3.a(e81Var, "WorkSpec");
        if (!bx3Var2.equals(bx3VarA2)) {
            return new v83("WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + bx3Var2 + "\n Found:\n" + bx3VarA2, false);
        }
        HashMap map3 = new HashMap(2);
        map3.put("tag", new yw3("tag", "TEXT", true, 1, null, 1));
        map3.put("work_spec_id", new yw3("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet5 = new HashSet(1);
        hashSet5.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet6 = new HashSet(1);
        hashSet6.add(new ax3("index_WorkTag_work_spec_id", Arrays.asList("work_spec_id")));
        bx3 bx3Var3 = new bx3("WorkTag", map3, hashSet5, hashSet6);
        bx3 bx3VarA3 = bx3.a(e81Var, "WorkTag");
        if (!bx3Var3.equals(bx3VarA3)) {
            return new v83("WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + bx3Var3 + "\n Found:\n" + bx3VarA3, false);
        }
        HashMap map4 = new HashMap(2);
        map4.put("work_spec_id", new yw3("work_spec_id", "TEXT", true, 1, null, 1));
        map4.put("system_id", new yw3("system_id", "INTEGER", true, 0, null, 1));
        HashSet hashSet7 = new HashSet(1);
        hashSet7.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        bx3 bx3Var4 = new bx3("SystemIdInfo", map4, hashSet7, new HashSet(0));
        bx3 bx3VarA4 = bx3.a(e81Var, "SystemIdInfo");
        if (!bx3Var4.equals(bx3VarA4)) {
            return new v83("SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + bx3Var4 + "\n Found:\n" + bx3VarA4, false);
        }
        HashMap map5 = new HashMap(2);
        map5.put("name", new yw3("name", "TEXT", true, 1, null, 1));
        map5.put("work_spec_id", new yw3("work_spec_id", "TEXT", true, 2, null, 1));
        HashSet hashSet8 = new HashSet(1);
        hashSet8.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        HashSet hashSet9 = new HashSet(1);
        hashSet9.add(new ax3("index_WorkName_work_spec_id", Arrays.asList("work_spec_id")));
        bx3 bx3Var5 = new bx3("WorkName", map5, hashSet8, hashSet9);
        bx3 bx3VarA5 = bx3.a(e81Var, "WorkName");
        if (!bx3Var5.equals(bx3VarA5)) {
            return new v83("WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + bx3Var5 + "\n Found:\n" + bx3VarA5, false);
        }
        HashMap map6 = new HashMap(2);
        map6.put("work_spec_id", new yw3("work_spec_id", "TEXT", true, 1, null, 1));
        map6.put("progress", new yw3("progress", "BLOB", true, 0, null, 1));
        HashSet hashSet10 = new HashSet(1);
        hashSet10.add(new zw3("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
        bx3 bx3Var6 = new bx3("WorkProgress", map6, hashSet10, new HashSet(0));
        bx3 bx3VarA6 = bx3.a(e81Var, "WorkProgress");
        if (!bx3Var6.equals(bx3VarA6)) {
            return new v83("WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + bx3Var6 + "\n Found:\n" + bx3VarA6, false);
        }
        HashMap map7 = new HashMap(2);
        map7.put("key", new yw3("key", "TEXT", true, 1, null, 1));
        map7.put("long_value", new yw3("long_value", "INTEGER", false, 0, null, 1));
        bx3 bx3Var7 = new bx3("Preference", map7, new HashSet(0), new HashSet(0));
        bx3 bx3VarA7 = bx3.a(e81Var, "Preference");
        if (bx3Var7.equals(bx3VarA7)) {
            return new v83(null, true);
        }
        return new v83("Preference(androidx.work.impl.model.Preference).\n Expected:\n" + bx3Var7 + "\n Found:\n" + bx3VarA7, false);
    }

    public static gj2 u(int i) {
        return new gj2(my.a(a13.a(i)));
    }

    @Override // defpackage.om3
    public void a() {
        om3 om3Var = ((WrapperCustom) this.a).K;
        if (om3Var != null) {
            om3Var.a();
        }
    }

    @Override // defpackage.om3
    public void b(int i, boolean z) {
        WrapperCustom wrapperCustom = (WrapperCustom) this.a;
        om3 om3Var = wrapperCustom.K;
        if (om3Var != null) {
            om3Var.b(i, z);
        }
        wrapperCustom.n(i);
        wrapperCustom.k();
    }

    @Override // defpackage.zh1
    public vo2 c() {
        vo2 vo2Var = ((xo2) this.a).g;
        vo2Var.getClass();
        return vo2Var;
    }

    @Override // defpackage.id4
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        return (WebViewProviderBoundaryInterface) ow.i(WebViewProviderBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.a).createWebView(webView));
    }

    @Override // defpackage.rm3
    public void d() {
        WrapperOneUi3 wrapperOneUi3 = (WrapperOneUi3) this.a;
        int i = WrapperOneUi3.m0;
        wrapperOneUi3.n();
    }

    @Override // defpackage.om3
    public void e() {
        om3 om3Var = ((WrapperCustom) this.a).K;
        if (om3Var != null) {
            om3Var.e();
        }
    }

    @Override // defpackage.f4
    public boolean f(View view) {
        SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) this.a;
        if (!swipeDismissBehavior.w(view)) {
            return false;
        }
        boolean z = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.e;
        int width = (!(i == 0 && z) && (i != 1 || z)) ? view.getWidth() : -view.getWidth();
        WeakHashMap weakHashMap = s94.a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        b93 b93Var = swipeDismissBehavior.b;
        if (b93Var != null) {
            b93Var.t(view);
        }
        return true;
    }

    @Override // defpackage.m7
    public void g(int i) {
        ((kh0) this.a).a(i, false);
    }

    @Override // defpackage.zy2
    public Object get() {
        return new pd3(Integer.valueOf(pd3.d).intValue(), (Context) ((zy2) this.a).get(), "com.google.android.datatransport.events");
    }

    @Override // defpackage.id4
    public ProfileStoreBoundaryInterface getProfileStore() {
        return (ProfileStoreBoundaryInterface) ow.i(ProfileStoreBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.a).getProfileStore());
    }

    @Override // defpackage.id4
    public StaticsBoundaryInterface getStatics() {
        return (StaticsBoundaryInterface) ow.i(StaticsBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.a).getStatics());
    }

    @Override // defpackage.id4
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        return (WebkitToCompatConverterBoundaryInterface) ow.i(WebkitToCompatConverterBoundaryInterface.class, ((WebViewProviderFactoryBoundaryInterface) this.a).getWebkitToCompatConverter());
    }

    @Override // defpackage.el3
    public void h(al3 al3Var) {
        PanelIOS panelIOS = (PanelIOS) this.a;
        int i = PanelIOS.n0;
        hn3 hn3Var = new hn3();
        v50 v50Var = panelIOS.l0;
        if (v50Var == null) {
            um1.w("colorData");
            throw null;
        }
        hn3Var.b(v50Var);
        panelIOS.k0.add(hn3Var);
        View view = al3Var.a;
        view.getClass();
        ((ShortcutItemView) view).getCustomShortcut().setBackground(hn3Var);
    }

    @Override // defpackage.qi2
    public void i(LikeButton likeButton) {
        la4 la4Var = (la4) this.a;
        e14 e14Var = la4Var.u;
        FavoriteButton favoriteButton = (FavoriteButton) e14Var.d;
        int i = favoriteButton.b + 1;
        favoriteButton.b = i;
        ((AppCompatTextView) favoriteButton.a.c).setText(String.valueOf(i));
        ((FavoriteButton) e14Var.d).setFavorited(true);
        ys3 ys3Var = la4Var.v;
        if (ys3Var != null) {
            ys3Var.i(true);
        } else {
            um1.w("styleEntity");
            throw null;
        }
    }

    @Override // defpackage.rr2
    public boolean j() {
        PermissionActivity permissionActivity = (PermissionActivity) this.a;
        boolean zCanDrawOverlays = Settings.canDrawOverlays(permissionActivity);
        if (Build.VERSION.SDK_INT != 26 || zCanDrawOverlays) {
            return zCanDrawOverlays;
        }
        try {
            Object systemService = permissionActivity.getSystemService("window");
            systemService.getClass();
            WindowManager windowManager = (WindowManager) systemService;
            View view = new View(permissionActivity);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2032, 24, -2);
            view.setLayoutParams(layoutParams);
            windowManager.addView(view, layoutParams);
            windowManager.removeView(view);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // defpackage.qi2
    public void k(LikeButton likeButton) {
        la4 la4Var = (la4) this.a;
        e14 e14Var = la4Var.u;
        FavoriteButton favoriteButton = (FavoriteButton) e14Var.d;
        int i = favoriteButton.b - 1;
        favoriteButton.b = i;
        if (i < 0) {
            favoriteButton.b = 0;
        }
        ((AppCompatTextView) favoriteButton.a.c).setText(String.valueOf(favoriteButton.b));
        ((FavoriteButton) e14Var.d).setFavorited(false);
        ys3 ys3Var = la4Var.v;
        if (ys3Var != null) {
            ys3Var.i(false);
        } else {
            um1.w("styleEntity");
            throw null;
        }
    }

    @Override // defpackage.id4
    public void l(rl5 rl5Var, qs3 qs3Var) {
        ((WebViewProviderFactoryBoundaryInterface) this.a).startUpWebView(new nw(new io2(22, rl5Var)), new nw(new tc4(1, qs3Var)));
    }

    @Override // defpackage.m7
    public void m(int i) {
        ((kh0) this.a).a(i, false);
    }

    @Override // defpackage.f6
    public void n(Object obj) {
        bj2 bj2Var = (bj2) obj;
        bj2Var.getClass();
        co0 co0Var = (co0) this.a;
        co0Var.f = bj2Var;
        bj2Var.setAdEventCallback((a83) co0Var.e);
        co0Var.a = false;
        if (co0Var.b) {
            ((Handler) co0Var.g).removeCallbacksAndMessages(null);
            co0Var.b = false;
            bj2 bj2Var2 = (bj2) co0Var.f;
            bj2Var2.getClass();
            StyleCreatorActivity styleCreatorActivity = (StyleCreatorActivity) co0Var.d;
            xi2 xi2Var = (xi2) co0Var.h;
            xi2Var.getClass();
            bj2Var2.show(styleCreatorActivity, xi2Var);
            co0Var.h = null;
        }
    }

    @Override // defpackage.f6
    public void o(zy1 zy1Var) {
        zy1Var.getClass();
        co0 co0Var = (co0) this.a;
        co0Var.f = null;
        co0Var.a = false;
        Objects.toString(zy1Var.k);
    }

    @Override // defpackage.s91
    public void onFailure(Throwable th) {
        l64 l64Var = ((x53) this.a).b;
        l64Var.c.set(th);
        Pair pair = (Pair) l64Var.a.poll();
        if (pair != null) {
            ((ai3) pair.second).n(th);
        }
    }

    @Override // defpackage.s91
    public void onSuccess(Object obj) {
    }

    @Override // defpackage.id4
    public String[] q() {
        return ((WebViewProviderFactoryBoundaryInterface) this.a).getSupportedFeatures();
    }

    public void s(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            ((AutofillManager) this.a).notifyViewVisibilityChanged(view, i, z);
        }
    }

    public /* synthetic */ gj2(Object obj) {
        this.a = obj;
    }
}
