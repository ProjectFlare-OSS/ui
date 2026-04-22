package com.tombayley.volumepanel.app.ui.permissions;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.media.projection.MediaProjectionManager;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import cdflynn.android.library.checkview.CheckView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.tombayley.volumepanel.R;
import com.tombayley.volumepanel.app.ui.permissions.PermissionActivity;
import com.tombayley.volumepanel.app.ui.views.PermissionSwitch;
import defpackage.d55;
import defpackage.ei4;
import defpackage.gj2;
import defpackage.io2;
import defpackage.jg0;
import defpackage.ki4;
import defpackage.nm4;
import defpackage.q04;
import defpackage.s42;
import defpackage.sr2;
import defpackage.tq;
import defpackage.tr2;
import defpackage.u11;
import defpackage.um1;
import defpackage.ur2;
import defpackage.vr2;
import defpackage.vv;
import defpackage.xr2;
import defpackage.z51;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class PermissionActivity extends tq {
    public static final /* synthetic */ int D = 0;
    public final HashMap C = new HashMap();

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        tr2 tr2Var;
        super.onActivityResult(i, i2, intent);
        HashMap map = this.C;
        if (i == 1) {
            Object obj = map.get(vr2.a);
            obj.getClass();
            tr2Var = (tr2) obj;
        } else if (i == 3) {
            Object obj2 = map.get(vr2.b);
            obj2.getClass();
            tr2Var = (tr2) obj2;
        } else if (i == 4) {
            Object obj3 = map.get(vr2.c);
            obj3.getClass();
            tr2Var = (tr2) obj3;
        } else if (i == 6) {
            Object obj4 = map.get(vr2.d);
            obj4.getClass();
            tr2Var = (tr2) obj4;
        } else {
            if (i != 7) {
                return;
            }
            um1.p(this, i2, intent);
            Object obj5 = map.get(vr2.e);
            obj5.getClass();
            tr2Var = (tr2) obj5;
        }
        if (tr2Var.a.e.j()) {
            u(tr2Var);
        } else {
            tr2Var.b.setSwitchChecked(false);
        }
    }

    @Override // defpackage.tq, defpackage.z61, defpackage.n80, defpackage.m80, android.app.Activity
    public final void onCreate(Bundle bundle) {
        sr2 sr2Var;
        z51.z(this);
        super.onCreate(bundle);
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_permissions, (ViewGroup) null, false);
        int i = R.id.content;
        if (((ScrollView) jg0.l(viewInflate, R.id.content)) != null) {
            i = R.id.help_text;
            AppCompatTextView appCompatTextView = (AppCompatTextView) jg0.l(viewInflate, R.id.help_text);
            if (appCompatTextView != null) {
                i = R.id.permission_list;
                LinearLayout linearLayout = (LinearLayout) jg0.l(viewInflate, R.id.permission_list);
                if (linearLayout != null) {
                    i = R.id.privacy_policy;
                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) jg0.l(viewInflate, R.id.privacy_policy);
                    if (appCompatTextView2 != null) {
                        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) viewInflate;
                        AppCompatTextView appCompatTextView3 = (AppCompatTextView) jg0.l(viewInflate, R.id.textView);
                        if (appCompatTextView3 != null) {
                            setContentView(coordinatorLayout);
                            coordinatorLayout.getClass();
                            z51.D(this, coordinatorLayout, ei4.r(appCompatTextView3), ei4.r(appCompatTextView2), null, 112);
                            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra("extra_permissions");
                            if (arrayList == null) {
                                FirebaseCrashlytics.getInstance().recordException(nm4.h("INTENT_EXTRA_PERMISSIONS was null", "VolumeStyles", ""));
                                q04.b(this, R.string.error_message, 0).show();
                                finish();
                                return;
                            }
                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
                            int iO = d55.o(this, 24);
                            int size = arrayList.size();
                            int i2 = 0;
                            while (true) {
                                HashMap map = this.C;
                                final int i3 = 1;
                                if (i2 >= size) {
                                    final int i4 = 0;
                                    appCompatTextView.setOnClickListener(new View.OnClickListener(this) { // from class: or2
                                        public final /* synthetic */ PermissionActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i5 = i4;
                                            PermissionActivity permissionActivity = this.b;
                                            switch (i5) {
                                                case 0:
                                                    int i6 = PermissionActivity.D;
                                                    q74.J(permissionActivity, "https://tombayley.dev/apps/volume-styles/faq/");
                                                    break;
                                                default:
                                                    int i7 = PermissionActivity.D;
                                                    q74.J(permissionActivity, "https://tombayley.dev/apps/volume-styles/privacy-policy/");
                                                    break;
                                            }
                                        }
                                    });
                                    appCompatTextView2.setOnClickListener(new View.OnClickListener(this) { // from class: or2
                                        public final /* synthetic */ PermissionActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            int i5 = i3;
                                            PermissionActivity permissionActivity = this.b;
                                            switch (i5) {
                                                case 0:
                                                    int i6 = PermissionActivity.D;
                                                    q74.J(permissionActivity, "https://tombayley.dev/apps/volume-styles/faq/");
                                                    break;
                                                default:
                                                    int i7 = PermissionActivity.D;
                                                    q74.J(permissionActivity, "https://tombayley.dev/apps/volume-styles/privacy-policy/");
                                                    break;
                                            }
                                        }
                                    });
                                    Collection<tr2> collectionValues = map.values();
                                    collectionValues.getClass();
                                    for (tr2 tr2Var : collectionValues) {
                                        if (tr2Var.a.e.j()) {
                                            u(tr2Var);
                                        } else {
                                            tr2Var.b.setSwitchChecked(false);
                                        }
                                    }
                                    return;
                                }
                                Object obj = arrayList.get(i2);
                                i2++;
                                obj.getClass();
                                vr2 vr2Var = (vr2) obj;
                                int iOrdinal = vr2Var.ordinal();
                                final int i5 = 3;
                                if (iOrdinal == 0) {
                                    sr2Var = new sr2(R.drawable.ic_permission_accessibility, R.string.permission_accessibility_service, R.string.permission_accessibility_service_short_desc, new Runnable(this) { // from class: qr2
                                        public final /* synthetic */ PermissionActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i6 = i5;
                                            int i7 = 4;
                                            PermissionActivity permissionActivity = this.b;
                                            switch (i6) {
                                                case 0:
                                                    int i8 = PermissionActivity.D;
                                                    permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                    break;
                                                case 1:
                                                    int i9 = PermissionActivity.D;
                                                    try {
                                                        rj2.F(permissionActivity, 4);
                                                    } catch (ActivityNotFoundException unused) {
                                                        q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                        return;
                                                    }
                                                    break;
                                                case 2:
                                                    int i10 = PermissionActivity.D;
                                                    Object systemService = permissionActivity.getSystemService("media_projection");
                                                    systemService.getClass();
                                                    try {
                                                        permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                    } catch (ActivityNotFoundException e) {
                                                        Log.e("VolumeStyles", "", e);
                                                        FirebaseCrashlytics.getInstance().recordException(e);
                                                        q04.c(permissionActivity, R.string.error_message, 0).show();
                                                        return;
                                                    }
                                                    break;
                                                case 3:
                                                    int i11 = PermissionActivity.D;
                                                    d42 d42Var = new d42(permissionActivity);
                                                    d42Var.y(R.string.permission_accessibility_service);
                                                    d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                    d42Var.v(android.R.string.ok, new n(i7, permissionActivity));
                                                    d42Var.t(android.R.string.cancel, new k(10));
                                                    pr2 pr2Var = new pr2();
                                                    wa waVar = (wa) d42Var.c;
                                                    waVar.n = pr2Var;
                                                    waVar.o = new kv1();
                                                    d42Var.o();
                                                    break;
                                                case 4:
                                                    int i12 = PermissionActivity.D;
                                                    try {
                                                        Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                        data.getClass();
                                                        permissionActivity.startActivityForResult(data, 3);
                                                    } catch (ActivityNotFoundException unused2) {
                                                        q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                        return;
                                                    }
                                                    break;
                                                default:
                                                    int i13 = PermissionActivity.D;
                                                    rj2.E(permissionActivity, 6);
                                                    break;
                                            }
                                        }
                                    }, new ur2(this, 0));
                                } else if (iOrdinal != 1) {
                                    final int i6 = 4;
                                    final int i7 = 2;
                                    if (iOrdinal == 2) {
                                        sr2Var = new sr2(R.drawable.ic_permission_write_settings, R.string.permission_write_settings, R.string.permission_write_settings_desc, new Runnable(this) { // from class: qr2
                                            public final /* synthetic */ PermissionActivity b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i62 = i6;
                                                int i72 = 4;
                                                PermissionActivity permissionActivity = this.b;
                                                switch (i62) {
                                                    case 0:
                                                        int i8 = PermissionActivity.D;
                                                        permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                        break;
                                                    case 1:
                                                        int i9 = PermissionActivity.D;
                                                        try {
                                                            rj2.F(permissionActivity, 4);
                                                        } catch (ActivityNotFoundException unused) {
                                                            q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                            return;
                                                        }
                                                        break;
                                                    case 2:
                                                        int i10 = PermissionActivity.D;
                                                        Object systemService = permissionActivity.getSystemService("media_projection");
                                                        systemService.getClass();
                                                        try {
                                                            permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                        } catch (ActivityNotFoundException e) {
                                                            Log.e("VolumeStyles", "", e);
                                                            FirebaseCrashlytics.getInstance().recordException(e);
                                                            q04.c(permissionActivity, R.string.error_message, 0).show();
                                                            return;
                                                        }
                                                        break;
                                                    case 3:
                                                        int i11 = PermissionActivity.D;
                                                        d42 d42Var = new d42(permissionActivity);
                                                        d42Var.y(R.string.permission_accessibility_service);
                                                        d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                        d42Var.v(android.R.string.ok, new n(i72, permissionActivity));
                                                        d42Var.t(android.R.string.cancel, new k(10));
                                                        pr2 pr2Var = new pr2();
                                                        wa waVar = (wa) d42Var.c;
                                                        waVar.n = pr2Var;
                                                        waVar.o = new kv1();
                                                        d42Var.o();
                                                        break;
                                                    case 4:
                                                        int i12 = PermissionActivity.D;
                                                        try {
                                                            Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                            data.getClass();
                                                            permissionActivity.startActivityForResult(data, 3);
                                                        } catch (ActivityNotFoundException unused2) {
                                                            q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                            return;
                                                        }
                                                        break;
                                                    default:
                                                        int i13 = PermissionActivity.D;
                                                        rj2.E(permissionActivity, 6);
                                                        break;
                                                }
                                            }
                                        }, new s42(10, this));
                                    } else if (iOrdinal != 3) {
                                        final int i8 = 5;
                                        if (iOrdinal == 4) {
                                            sr2Var = new sr2(R.drawable.ic_notification_bell_active, R.string.permission_cast_notification_listener, R.string.permission_cast_notification_listener_desc, new Runnable(this) { // from class: qr2
                                                public final /* synthetic */ PermissionActivity b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i62 = i8;
                                                    int i72 = 4;
                                                    PermissionActivity permissionActivity = this.b;
                                                    switch (i62) {
                                                        case 0:
                                                            int i82 = PermissionActivity.D;
                                                            permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                            break;
                                                        case 1:
                                                            int i9 = PermissionActivity.D;
                                                            try {
                                                                rj2.F(permissionActivity, 4);
                                                            } catch (ActivityNotFoundException unused) {
                                                                q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                                return;
                                                            }
                                                            break;
                                                        case 2:
                                                            int i10 = PermissionActivity.D;
                                                            Object systemService = permissionActivity.getSystemService("media_projection");
                                                            systemService.getClass();
                                                            try {
                                                                permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                            } catch (ActivityNotFoundException e) {
                                                                Log.e("VolumeStyles", "", e);
                                                                FirebaseCrashlytics.getInstance().recordException(e);
                                                                q04.c(permissionActivity, R.string.error_message, 0).show();
                                                                return;
                                                            }
                                                            break;
                                                        case 3:
                                                            int i11 = PermissionActivity.D;
                                                            d42 d42Var = new d42(permissionActivity);
                                                            d42Var.y(R.string.permission_accessibility_service);
                                                            d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                            d42Var.v(android.R.string.ok, new n(i72, permissionActivity));
                                                            d42Var.t(android.R.string.cancel, new k(10));
                                                            pr2 pr2Var = new pr2();
                                                            wa waVar = (wa) d42Var.c;
                                                            waVar.n = pr2Var;
                                                            waVar.o = new kv1();
                                                            d42Var.o();
                                                            break;
                                                        case 4:
                                                            int i12 = PermissionActivity.D;
                                                            try {
                                                                Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                                data.getClass();
                                                                permissionActivity.startActivityForResult(data, 3);
                                                            } catch (ActivityNotFoundException unused2) {
                                                                q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                                return;
                                                            }
                                                            break;
                                                        default:
                                                            int i13 = PermissionActivity.D;
                                                            rj2.E(permissionActivity, 6);
                                                            break;
                                                    }
                                                }
                                            }, new ur2(this, i3));
                                        } else {
                                            if (iOrdinal != 5) {
                                                ki4.a();
                                                return;
                                            }
                                            sr2Var = new sr2(R.drawable.ic_screenshot, R.string.permission_screen_capture_blur, R.string.permission_screen_capture_blur_summary, new Runnable(this) { // from class: qr2
                                                public final /* synthetic */ PermissionActivity b;

                                                {
                                                    this.b = this;
                                                }

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    int i62 = i7;
                                                    int i72 = 4;
                                                    PermissionActivity permissionActivity = this.b;
                                                    switch (i62) {
                                                        case 0:
                                                            int i82 = PermissionActivity.D;
                                                            permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                            break;
                                                        case 1:
                                                            int i9 = PermissionActivity.D;
                                                            try {
                                                                rj2.F(permissionActivity, 4);
                                                            } catch (ActivityNotFoundException unused) {
                                                                q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                                return;
                                                            }
                                                            break;
                                                        case 2:
                                                            int i10 = PermissionActivity.D;
                                                            Object systemService = permissionActivity.getSystemService("media_projection");
                                                            systemService.getClass();
                                                            try {
                                                                permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                            } catch (ActivityNotFoundException e) {
                                                                Log.e("VolumeStyles", "", e);
                                                                FirebaseCrashlytics.getInstance().recordException(e);
                                                                q04.c(permissionActivity, R.string.error_message, 0).show();
                                                                return;
                                                            }
                                                            break;
                                                        case 3:
                                                            int i11 = PermissionActivity.D;
                                                            d42 d42Var = new d42(permissionActivity);
                                                            d42Var.y(R.string.permission_accessibility_service);
                                                            d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                            d42Var.v(android.R.string.ok, new n(i72, permissionActivity));
                                                            d42Var.t(android.R.string.cancel, new k(10));
                                                            pr2 pr2Var = new pr2();
                                                            wa waVar = (wa) d42Var.c;
                                                            waVar.n = pr2Var;
                                                            waVar.o = new kv1();
                                                            d42Var.o();
                                                            break;
                                                        case 4:
                                                            int i12 = PermissionActivity.D;
                                                            try {
                                                                Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                                data.getClass();
                                                                permissionActivity.startActivityForResult(data, 3);
                                                            } catch (ActivityNotFoundException unused2) {
                                                                q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                                return;
                                                            }
                                                            break;
                                                        default:
                                                            int i13 = PermissionActivity.D;
                                                            rj2.E(permissionActivity, 6);
                                                            break;
                                                    }
                                                }
                                            }, new u11(16));
                                        }
                                    } else {
                                        sr2Var = new sr2(R.drawable.ic_permission_do_not_disturb, R.string.permission_do_not_disturb, R.string.permission_do_not_disturb_desc, new Runnable(this) { // from class: qr2
                                            public final /* synthetic */ PermissionActivity b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                int i62 = i3;
                                                int i72 = 4;
                                                PermissionActivity permissionActivity = this.b;
                                                switch (i62) {
                                                    case 0:
                                                        int i82 = PermissionActivity.D;
                                                        permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                        break;
                                                    case 1:
                                                        int i9 = PermissionActivity.D;
                                                        try {
                                                            rj2.F(permissionActivity, 4);
                                                        } catch (ActivityNotFoundException unused) {
                                                            q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                            return;
                                                        }
                                                        break;
                                                    case 2:
                                                        int i10 = PermissionActivity.D;
                                                        Object systemService = permissionActivity.getSystemService("media_projection");
                                                        systemService.getClass();
                                                        try {
                                                            permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                        } catch (ActivityNotFoundException e) {
                                                            Log.e("VolumeStyles", "", e);
                                                            FirebaseCrashlytics.getInstance().recordException(e);
                                                            q04.c(permissionActivity, R.string.error_message, 0).show();
                                                            return;
                                                        }
                                                        break;
                                                    case 3:
                                                        int i11 = PermissionActivity.D;
                                                        d42 d42Var = new d42(permissionActivity);
                                                        d42Var.y(R.string.permission_accessibility_service);
                                                        d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                        d42Var.v(android.R.string.ok, new n(i72, permissionActivity));
                                                        d42Var.t(android.R.string.cancel, new k(10));
                                                        pr2 pr2Var = new pr2();
                                                        wa waVar = (wa) d42Var.c;
                                                        waVar.n = pr2Var;
                                                        waVar.o = new kv1();
                                                        d42Var.o();
                                                        break;
                                                    case 4:
                                                        int i12 = PermissionActivity.D;
                                                        try {
                                                            Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                            data.getClass();
                                                            permissionActivity.startActivityForResult(data, 3);
                                                        } catch (ActivityNotFoundException unused2) {
                                                            q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                            return;
                                                        }
                                                        break;
                                                    default:
                                                        int i13 = PermissionActivity.D;
                                                        rj2.E(permissionActivity, 6);
                                                        break;
                                                }
                                            }
                                        }, new io2(i5, this));
                                    }
                                } else {
                                    final int i9 = 0;
                                    sr2Var = new sr2(R.drawable.ic_draw_overlay, R.string.permission_draw_overlay, 0, new Runnable(this) { // from class: qr2
                                        public final /* synthetic */ PermissionActivity b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            int i62 = i9;
                                            int i72 = 4;
                                            PermissionActivity permissionActivity = this.b;
                                            switch (i62) {
                                                case 0:
                                                    int i82 = PermissionActivity.D;
                                                    permissionActivity.startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:com.tombayley.volumepanel")), 5);
                                                    break;
                                                case 1:
                                                    int i92 = PermissionActivity.D;
                                                    try {
                                                        rj2.F(permissionActivity, 4);
                                                    } catch (ActivityNotFoundException unused) {
                                                        q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                        return;
                                                    }
                                                    break;
                                                case 2:
                                                    int i10 = PermissionActivity.D;
                                                    Object systemService = permissionActivity.getSystemService("media_projection");
                                                    systemService.getClass();
                                                    try {
                                                        permissionActivity.startActivityForResult(((MediaProjectionManager) systemService).createScreenCaptureIntent(), 7);
                                                    } catch (ActivityNotFoundException e) {
                                                        Log.e("VolumeStyles", "", e);
                                                        FirebaseCrashlytics.getInstance().recordException(e);
                                                        q04.c(permissionActivity, R.string.error_message, 0).show();
                                                        return;
                                                    }
                                                    break;
                                                case 3:
                                                    int i11 = PermissionActivity.D;
                                                    d42 d42Var = new d42(permissionActivity);
                                                    d42Var.y(R.string.permission_accessibility_service);
                                                    d42Var.r(R.string.permission_accessibility_service_short_desc);
                                                    d42Var.v(android.R.string.ok, new n(i72, permissionActivity));
                                                    d42Var.t(android.R.string.cancel, new k(10));
                                                    pr2 pr2Var = new pr2();
                                                    wa waVar = (wa) d42Var.c;
                                                    waVar.n = pr2Var;
                                                    waVar.o = new kv1();
                                                    d42Var.o();
                                                    break;
                                                case 4:
                                                    int i12 = PermissionActivity.D;
                                                    try {
                                                        Intent data = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS").setData(Uri.parse("package:com.tombayley.volumepanel"));
                                                        data.getClass();
                                                        permissionActivity.startActivityForResult(data, 3);
                                                    } catch (ActivityNotFoundException unused2) {
                                                        q04.c(permissionActivity, R.string.permission_error_grant_manually, 1).show();
                                                        return;
                                                    }
                                                    break;
                                                default:
                                                    int i13 = PermissionActivity.D;
                                                    rj2.E(permissionActivity, 6);
                                                    break;
                                            }
                                        }
                                    }, new gj2(this));
                                }
                                layoutInflaterFrom.getClass();
                                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.permission_switch, (ViewGroup) null);
                                viewInflate2.getClass();
                                PermissionSwitch permissionSwitch = (PermissionSwitch) viewInflate2;
                                permissionSwitch.setIcon(sr2Var.a);
                                permissionSwitch.setTitle(sr2Var.b);
                                int i10 = sr2Var.c;
                                if (i10 != 0) {
                                    permissionSwitch.setSummary(i10);
                                }
                                permissionSwitch.setOnClickListener(new vv(25, sr2Var));
                                permissionSwitch.setCheckChangedRunnable(sr2Var.d);
                                linearLayout.addView(permissionSwitch);
                                ViewGroup.LayoutParams layoutParams = permissionSwitch.getLayoutParams();
                                layoutParams.getClass();
                                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iO;
                                map.put(vr2Var, new tr2(sr2Var, permissionSwitch));
                            }
                        } else {
                            i = R.id.textView;
                        }
                    }
                }
            }
        }
        ki4.q("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // defpackage.vh, defpackage.z61, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        um1.d = new xr2(false, 0L, null);
    }

    @Override // defpackage.z61, android.app.Activity
    public final void onResume() {
        super.onResume();
        um1.d = new xr2(false, 0L, null);
    }

    @Override // defpackage.vh
    public final boolean q() {
        j().c();
        return true;
    }

    public final void u(tr2 tr2Var) {
        TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{new Integer[]{Integer.valueOf(R.attr.colorTextOpposite)}[0].intValue()});
        typedArrayObtainStyledAttributes.getClass();
        int color = typedArrayObtainStyledAttributes.getColor(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = getDrawable(R.drawable.button_solid);
        PermissionSwitch permissionSwitch = tr2Var.b;
        permissionSwitch.setBackground(drawable);
        permissionSwitch.setAccentColor(color);
        permissionSwitch.setSwitchChecked(true);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.permission_activity_check, (ViewGroup) null);
        viewInflate.getClass();
        permissionSwitch.setStateContainerView((CheckView) viewInflate);
        permissionSwitch.setOnClickListener(null);
        Iterator it = this.C.entrySet().iterator();
        while (it.hasNext()) {
            if (!((tr2) ((Map.Entry) it.next()).getValue()).a.e.j()) {
                return;
            }
        }
        setResult(-1);
        finish();
    }
}
