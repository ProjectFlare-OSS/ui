package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public final class s45 extends ys5 {
    public static final String[] g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    public static final String[] h = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    public static final String[] i = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    public static final String[] j = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;", "gmp_version_for_remote_config", "ALTER TABLE apps ADD COLUMN gmp_version_for_remote_config INTEGER;"};
    public static final String[] k = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    public static final String[] l = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    public static final String[] m = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] n = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] o = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] p = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] q = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};
    public final q45 e;
    public final r20 f;

    public s45(ut5 ut5Var) {
        super(ut5Var);
        this.f = new r20(((ji5) this.b).k);
        ((ji5) this.b).getClass();
        this.e = new q45(this, ((ji5) this.b).a);
    }

    public static final String S(List list) {
        return list.isEmpty() ? "" : s82.q(" AND (upload_type IN (", TextUtils.join(", ", list), "))");
    }

    public static final void Y(ContentValues contentValues, Object obj) {
        n95.g("value");
        n95.j(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            xw.l("Invalid value type");
        }
    }

    public final void A(ArrayList arrayList) {
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        n95.j(arrayList);
        if (arrayList.size() == 0) {
            xw.l("Given Integer is zero");
            return;
        }
        if (W()) {
            String strJoin = TextUtils.join(",", arrayList);
            String strQ = pk4.q(new StringBuilder(String.valueOf(strJoin).length() + 2), "(", strJoin, ")");
            if (Z(pk4.q(new StringBuilder(strQ.length() + 80), "SELECT COUNT(1) FROM queue WHERE rowid IN ", strQ, " AND retry_count =  2147483647 LIMIT 1"), null) > 0) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseE0 = e0();
                StringBuilder sb = new StringBuilder(strQ.length() + 127);
                sb.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb.append(strQ);
                sb.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                sQLiteDatabaseE0.execSQL(sb.toString());
            } catch (SQLiteException e) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.g.c(e, "Error incrementing retry count. error");
            }
        }
    }

    public final void B(Long l2) {
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        if (W()) {
            StringBuilder sb = new StringBuilder(l2.toString().length() + 86);
            sb.append("SELECT COUNT(1) FROM upload_queue WHERE rowid = ");
            sb.append(l2);
            sb.append(" AND retry_count =  2147483647 LIMIT 1");
            if (Z(sb.toString(), null) > 0) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseE0 = e0();
                ji5Var.k.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder(String.valueOf(jCurrentTimeMillis).length() + 60);
                sb2.append(" SET retry_count = retry_count + 1, last_upload_timestamp = ");
                sb2.append(jCurrentTimeMillis);
                String string = sb2.toString();
                StringBuilder sb3 = new StringBuilder(string.length() + 34 + l2.toString().length() + 29);
                sb3.append("UPDATE upload_queue");
                sb3.append(string);
                sb3.append(" WHERE rowid = ");
                sb3.append(l2);
                sb3.append(" AND retry_count < 2147483647");
                sQLiteDatabaseE0.execSQL(sb3.toString());
            } catch (SQLiteException e) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.g.c(e, "Error incrementing retry count. error");
            }
        }
    }

    public final Object C(Cursor cursor, int i2) {
        ji5 ji5Var = (ji5) this.b;
        int type = cursor.getType(i2);
        if (type == 0) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
            return null;
        }
        if5 if5Var3 = ji5Var.f;
        ji5.l(if5Var3);
        if5Var3.g.b("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0093 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a6 A[Catch: all -> 0x006d, SQLiteException -> 0x00a4, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x00a4, blocks: (B:15:0x0072, B:17:0x0093, B:20:0x00a6), top: B:30:0x0072 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long D(java.lang.String r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.b
            ji5 r0 = (defpackage.ji5) r0
            java.lang.String r1 = "select first_open_count from app2 where app_id=?"
            defpackage.n95.g(r14)
            java.lang.String r2 = "first_open_count"
            defpackage.n95.g(r2)
            r13.p()
            r13.q()
            android.database.sqlite.SQLiteDatabase r3 = r13.e0()
            r3.beginTransaction()
            r4 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = 48
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r6.append(r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String[] r6 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r7 = -1
            long r9 = r13.a0(r1, r6, r7)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r13 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            java.lang.String r1 = "app2"
            java.lang.String r6 = "app_id"
            if (r13 != 0) goto L72
            android.content.ContentValues r13 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r13.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r13.put(r6, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r13.put(r2, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r10 = "previous_install_count"
            r13.put(r10, r9)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r9 = 0
            r10 = 5
            long r9 = r3.insertWithOnConflict(r1, r9, r13, r10)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            int r13 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r13 != 0) goto L71
            if5 r13 = r0.f     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            defpackage.ji5.l(r13)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            sb0 r13 = r13.g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r1 = "Failed to insert column (got -1). appId"
            gf5 r6 = defpackage.if5.x(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            r13.d(r6, r2, r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            goto Lbd
        L6d:
            r13 = move-exception
            goto Lc1
        L6f:
            r13 = move-exception
            goto Lac
        L71:
            r9 = r4
        L72:
            android.content.ContentValues r13 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r13.<init>()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r13.put(r6, r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r11 = 1
            long r11 = r11 + r9
            java.lang.Long r6 = java.lang.Long.valueOf(r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r13.put(r2, r6)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r6 = "app_id = ?"
            java.lang.String[] r11 = new java.lang.String[]{r14}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r13 = r3.update(r1, r13, r6, r11)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            long r11 = (long) r13     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            int r13 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r13 != 0) goto La6
            if5 r13 = r0.f     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            defpackage.ji5.l(r13)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            sb0 r13 = r13.g     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            java.lang.String r1 = "Failed to update column (got 0). appId"
            gf5 r4 = defpackage.if5.x(r14)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r13.d(r4, r2, r1)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            goto Lbd
        La4:
            r13 = move-exception
            goto Lab
        La6:
            r3.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> La4
            r7 = r9
            goto Lbd
        Lab:
            r4 = r9
        Lac:
            if5 r0 = r0.f     // Catch: java.lang.Throwable -> L6d
            defpackage.ji5.l(r0)     // Catch: java.lang.Throwable -> L6d
            sb0 r0 = r0.g     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = "Error inserting column. appId"
            gf5 r14 = defpackage.if5.x(r14)     // Catch: java.lang.Throwable -> L6d
            r0.e(r1, r14, r2, r13)     // Catch: java.lang.Throwable -> L6d
            r7 = r4
        Lbd:
            r3.endTransaction()
            return r7
        Lc1:
            r3.endTransaction()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.D(java.lang.String):long");
    }

    public final boolean E(String str, String str2) {
        return Z("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final long F(String str) {
        n95.g(str);
        return a0("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void G(String str, Long l2, long j2, oh5 oh5Var) {
        p();
        q();
        n95.j(oh5Var);
        n95.g(str);
        ji5 ji5Var = (ji5) this.b;
        byte[] bArrA = oh5Var.a();
        if5 if5Var = ji5Var.f;
        if5 if5Var2 = ji5Var.f;
        ji5.l(if5Var);
        if5Var.o.d(ji5Var.j.a(str), Integer.valueOf(bArrA.length), "Saving complex main event, appId, data size");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrA);
        try {
            if (e0().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                ji5.l(if5Var2);
                if5Var2.g.c(if5.x(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            ji5.l(if5Var2);
            if5Var2.g.d(if5.x(str), e, "Error storing complex main event. appId");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H(java.lang.String r26, java.lang.Long r27, java.lang.String r28, android.os.Bundle r29) {
        /*
            Method dump skipped, instruction units count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.H(java.lang.String, java.lang.Long, java.lang.String, android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064  */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v0, types: [s45, wq, ys5] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.tk5 I(java.lang.String r4) throws java.lang.Throwable {
        /*
            r3 = this;
            java.lang.Object r0 = r3.b
            ji5 r0 = (defpackage.ji5) r0
            defpackage.n95.j(r4)
            r3.p()
            r3.q()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            java.lang.String r1 = "select consent_state, consent_source from consent_settings where app_id=? limit 1;"
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r3.e0()     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            android.database.Cursor r3 = r3.rawQuery(r1, r4)     // Catch: java.lang.Throwable -> L47 android.database.sqlite.SQLiteException -> L4a
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            if (r4 != 0) goto L36
            if5 r4 = r0.f     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            defpackage.ji5.l(r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            sb0 r4 = r4.o     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            java.lang.String r1 = "No data found"
            r4.b(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
        L2e:
            r3.close()
            goto L5c
        L32:
            r4 = move-exception
            goto L45
        L34:
            r4 = move-exception
            goto L4d
        L36:
            r4 = 0
            java.lang.String r4 = r3.getString(r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            r1 = 1
            int r1 = r3.getInt(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            tk5 r2 = defpackage.tk5.c(r1, r4)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L34
            goto L2e
        L45:
            r2 = r3
            goto L62
        L47:
            r3 = move-exception
            r4 = r3
            goto L62
        L4a:
            r3 = move-exception
            r4 = r3
            r3 = r2
        L4d:
            if5 r0 = r0.f     // Catch: java.lang.Throwable -> L32
            defpackage.ji5.l(r0)     // Catch: java.lang.Throwable -> L32
            sb0 r0 = r0.g     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = "Error querying database."
            r0.c(r4, r1)     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L5c
            goto L2e
        L5c:
            if (r2 != 0) goto L61
            tk5 r3 = defpackage.tk5.c
            return r3
        L61:
            return r2
        L62:
            if (r2 == 0) goto L67
            r2.close()
        L67:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.I(java.lang.String):tk5");
    }

    public final void J(String str, is5 is5Var) {
        p();
        q();
        n95.g(str);
        ji5 ji5Var = (ji5) this.b;
        ke1 ke1Var = ji5Var.k;
        if5 if5Var = ji5Var.f;
        ke1Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ld5 ld5Var = nd5.v0;
        long jLongValue = jCurrentTimeMillis - ((Long) ld5Var.a(null)).longValue();
        long j2 = is5Var.g;
        if (j2 < jLongValue || j2 > ((Long) ld5Var.a(null)).longValue() + jCurrentTimeMillis) {
            ji5.l(if5Var);
            if5Var.j.e("Storing trigger URI outside of the max retention time span. appId, now, timestamp", if5.x(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j2));
        }
        ji5.l(if5Var);
        if5Var.o.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", is5Var.f);
        contentValues.put("source", Integer.valueOf(is5Var.h));
        contentValues.put("timestamp_millis", Long.valueOf(j2));
        try {
            if (e0().insert("trigger_uris", null, contentValues) == -1) {
                ji5.l(if5Var);
                if5Var.g.c(if5.x(str), "Failed to insert trigger URI (got -1). appId");
            }
        } catch (SQLiteException e) {
            ji5.l(if5Var);
            if5Var.g.d(if5.x(str), e, "Error storing trigger URI. appId");
        }
    }

    public final void K(String str, tk5 tk5Var) {
        n95.j(str);
        n95.j(tk5Var);
        p();
        q();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", tk5Var.g());
        contentValues.put("consent_source", Integer.valueOf(tk5Var.b));
        M(contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String L(java.lang.String r3, java.lang.String[] r4) {
        /*
            r2 = this;
            android.database.sqlite.SQLiteDatabase r0 = r2.e0()
            r1 = 0
            android.database.Cursor r1 = r0.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L1e android.database.sqlite.SQLiteException -> L20
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1e android.database.sqlite.SQLiteException -> L20
            if (r4 == 0) goto L18
            r4 = 0
            java.lang.String r2 = r1.getString(r4)     // Catch: java.lang.Throwable -> L1e android.database.sqlite.SQLiteException -> L20
            r1.close()
            return r2
        L18:
            r1.close()
            java.lang.String r2 = ""
            return r2
        L1e:
            r2 = move-exception
            goto L32
        L20:
            r4 = move-exception
            java.lang.Object r2 = r2.b     // Catch: java.lang.Throwable -> L1e
            ji5 r2 = (defpackage.ji5) r2     // Catch: java.lang.Throwable -> L1e
            if5 r2 = r2.f     // Catch: java.lang.Throwable -> L1e
            defpackage.ji5.l(r2)     // Catch: java.lang.Throwable -> L1e
            sb0 r2 = r2.g     // Catch: java.lang.Throwable -> L1e
            java.lang.String r0 = "Database error"
            r2.d(r3, r4, r0)     // Catch: java.lang.Throwable -> L1e
            throw r4     // Catch: java.lang.Throwable -> L1e
        L32:
            if (r1 == 0) goto L37
            r1.close()
        L37:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.L(java.lang.String, java.lang.String[]):java.lang.String");
    }

    public final void M(ContentValues contentValues) {
        ji5 ji5Var = (ji5) this.b;
        try {
            SQLiteDatabase sQLiteDatabaseE0 = e0();
            if (contentValues.getAsString("app_id") == null) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.i.c(if5.x("app_id"), "Value of the primary key is not set.");
                return;
            }
            new StringBuilder(10).append("app_id = ?");
            if (sQLiteDatabaseE0.update("consent_settings", contentValues, r5.toString(), new String[]{r4}) == 0 && sQLiteDatabaseE0.insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.g.d(if5.x("consent_settings"), if5.x("app_id"), "Failed to insert/update table (got -1). key");
            }
        } catch (SQLiteException e) {
            if5 if5Var3 = ji5Var.f;
            ji5.l(if5Var3);
            if5Var3.g.e("Error storing into table. key", if5.x("consent_settings"), if5.x("app_id"), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129  */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.k55 N(java.lang.String r24, java.lang.String r25, java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.N(java.lang.String, java.lang.String, java.lang.String):k55");
    }

    public final void O(String str, k55 k55Var) {
        ji5 ji5Var = (ji5) this.b;
        n95.j(k55Var);
        p();
        q();
        ContentValues contentValues = new ContentValues();
        String str2 = k55Var.a;
        contentValues.put("app_id", str2);
        contentValues.put("name", k55Var.b);
        contentValues.put("lifetime_count", Long.valueOf(k55Var.c));
        contentValues.put("current_bundle_count", Long.valueOf(k55Var.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(k55Var.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(k55Var.g));
        contentValues.put("last_bundled_day", k55Var.h);
        contentValues.put("last_sampled_complex_event_id", k55Var.i);
        contentValues.put("last_sampling_rate", k55Var.j);
        contentValues.put("current_session_count", Long.valueOf(k55Var.e));
        Boolean bool = k55Var.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (e0().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.g.c(if5.x(str2), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.d(if5.x(str2), e, "Error storing event aggregates. appId");
        }
    }

    public final void P(String str, String str2) {
        n95.g(str2);
        p();
        q();
        try {
            e0().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.d(if5.x(str2), e, "Error deleting snapshot. appId");
        }
    }

    public final yt5 Q(String str, long j2, byte[] bArr, String str2, String str3, int i2, int i3, long j3, long j4, long j5) {
        qo5 qo5Var;
        ji5 ji5Var = (ji5) this.b;
        if (TextUtils.isEmpty(str2)) {
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.n.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            bi5 bi5Var = (bi5) xf5.c0(gi5.v(), bArr);
            qo5[] qo5VarArrValues = qo5.values();
            int length = qo5VarArrValues.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    qo5Var = qo5.UNKNOWN;
                    break;
                }
                qo5Var = qo5VarArrValues[i4];
                if (qo5Var.a == i2) {
                    break;
                }
                i4++;
            }
            if (qo5Var != qo5.GOOGLE_SIGNAL && qo5Var != qo5.GOOGLE_SIGNAL_PENDING && i3 > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = Collections.unmodifiableList(((gi5) bi5Var.b).o()).iterator();
                while (it.hasNext()) {
                    hi5 hi5Var = (hi5) ((li5) it.next()).h();
                    hi5Var.c();
                    ((li5) hi5Var.b).S0(i3);
                    arrayList.add((li5) hi5Var.f());
                }
                bi5Var.c();
                ((gi5) bi5Var.b).A();
                bi5Var.c();
                ((gi5) bi5Var.b).z(arrayList);
            }
            HashMap map = new HashMap();
            if (str3 != null) {
                String[] strArrSplit = str3.split("\r\n");
                int length2 = strArrSplit.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length2) {
                        break;
                    }
                    String str4 = strArrSplit[i5];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] strArrSplit2 = str4.split("=", 2);
                    if (strArrSplit2.length != 2) {
                        if5 if5Var2 = ji5Var.f;
                        ji5.l(if5Var2);
                        if5Var2.g.c(str4, "Invalid upload header: ");
                        break;
                    }
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                    i5++;
                }
            }
            return new yt5(j2, (gi5) bi5Var.f(), str2, map, qo5Var, j3, j4, j5, i3);
        } catch (IOException e) {
            if5 if5Var3 = ji5Var.f;
            ji5.l(if5Var3);
            if5Var3.g.d(str, e, "Failed to queued MeasurementBatch from upload_queue. appId");
            return null;
        }
    }

    public final String R() {
        ((ji5) this.b).k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Locale locale = Locale.US;
        Long l2 = (Long) nd5.S.a(null);
        l2.getClass();
        String str = "(upload_type = 1 AND ABS(creation_timestamp - " + jCurrentTimeMillis + ") > " + l2 + ")";
        long jLongValue = ((Long) nd5.R.a(null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type != 1 AND ABS(creation_timestamp - ");
        sb.append(jCurrentTimeMillis);
        sb.append(") > ");
        String strO = pk4.o(sb, jLongValue, ")");
        StringBuilder sb2 = new StringBuilder(str.length() + 5 + strO.length() + 1);
        pk4.u(sb2, "(", str, " OR ", strO);
        sb2.append(")");
        return sb2.toString();
    }

    public final void T(String str, tk5 tk5Var) {
        n95.j(str);
        p();
        q();
        K(str, I(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", tk5Var.g());
        M(contentValues);
    }

    public final tk5 U(String str) {
        n95.j(str);
        p();
        q();
        return tk5.c(100, L("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final k55 V(String str, oh5 oh5Var, String str2) throws Throwable {
        k55 k55VarN = N("events", str, oh5Var.r());
        if (k55VarN != null) {
            long j2 = k55VarN.e + 1;
            long j3 = k55VarN.d + 1;
            return new k55(k55VarN.a, k55VarN.b, k55VarN.c + 1, j3, j2, k55VarN.f, k55VarN.g, k55VarN.h, k55VarN.i, k55VarN.j, k55VarN.k);
        }
        ji5 ji5Var = (ji5) this.b;
        if5 if5Var = ji5Var.f;
        ji5.l(if5Var);
        if5Var.j.d(if5.x(str), ji5Var.j.a(str2), "Event aggregate wasn't created during raw event logging. appId, event");
        return new k55(str, oh5Var.r(), 1L, 1L, 1L, oh5Var.t(), 0L, null, null, null, null);
    }

    public final boolean W() {
        return ((ji5) this.b).a.getDatabasePath("google_app_measurement.db").exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7 A[Catch: all -> 0x0079, SQLiteException -> 0x007b, TryCatch #5 {all -> 0x0079, blocks: (B:15:0x0065, B:18:0x006d, B:19:0x0071, B:45:0x00cf, B:47:0x00f7, B:48:0x0109, B:49:0x010d, B:50:0x011d, B:52:0x0123, B:53:0x0133, B:56:0x0146, B:68:0x016d, B:71:0x0175, B:77:0x0194, B:61:0x015c, B:75:0x0186, B:76:0x018f, B:98:0x0220, B:40:0x00bf, B:43:0x00c7), top: B:118:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109 A[Catch: all -> 0x0079, SQLiteException -> 0x007b, TRY_LEAVE, TryCatch #5 {all -> 0x0079, blocks: (B:15:0x0065, B:18:0x006d, B:19:0x0071, B:45:0x00cf, B:47:0x00f7, B:48:0x0109, B:49:0x010d, B:50:0x011d, B:52:0x0123, B:53:0x0133, B:56:0x0146, B:68:0x016d, B:71:0x0175, B:77:0x0194, B:61:0x015c, B:75:0x0186, B:76:0x018f, B:98:0x0220, B:40:0x00bf, B:43:0x00c7), top: B:118:0x0025 }] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(java.lang.String r21, long r22, long r24, defpackage.pg5 r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.X(java.lang.String, long, long, pg5):void");
    }

    public final long Z(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = e0().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.g.d(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long a0(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = e0().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    j2 = cursorRawQuery.getLong(0);
                }
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.g.d(str, e, "Database error");
                throw e;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    public final void b0() {
        q();
        e0().beginTransaction();
    }

    public final void c0() {
        q();
        e0().setTransactionSuccessful();
    }

    public final void d0() {
        q();
        e0().endTransaction();
    }

    public final SQLiteDatabase e0() {
        p();
        try {
            return this.e.getWritableDatabase();
        } catch (SQLiteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.j.c(e, "Error opening database");
            throw e;
        }
    }

    public final void f0(String str) {
        k55 k55VarN;
        P("events_snapshot", str);
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = e0().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    do {
                        String string = cursorQuery.getString(0);
                        if (string != null && (k55VarN = N("events", str, string)) != null) {
                            O("events_snapshot", k55VarN);
                        }
                    } while (cursorQuery.moveToNext());
                }
            } catch (SQLiteException e) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.g.d(if5.x(str), e, "Error creating snapshot. appId");
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g0(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.g0(java.lang.String):void");
    }

    public final void h0(String str, String str2) {
        n95.g(str);
        n95.g(str2);
        p();
        q();
        try {
            e0().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ji5 ji5Var = (ji5) this.b;
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.e("Error deleting user property. appId", if5.x(str), ji5Var.j.c(str2), e);
        }
    }

    public final boolean i0(du5 du5Var) {
        ji5 ji5Var = (ji5) this.b;
        String str = du5Var.b;
        p();
        q();
        String str2 = du5Var.a;
        String str3 = du5Var.c;
        if (j0(str2, str3) == null) {
            if (iu5.n0(str3)) {
                if (Z("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(ji5Var.d.x(str2, nd5.V), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3)) {
                long jZ = Z("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str});
                ji5Var.getClass();
                if (jZ >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put("origin", str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(du5Var.d));
        Y(contentValues, du5Var.e);
        try {
            if (e0().insertWithOnConflict("user_attributes", null, contentValues, 5) != -1) {
                return true;
            }
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.c(if5.x(str2), "Failed to insert/update user property (got -1). appId");
            return true;
        } catch (SQLiteException e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.d(if5.x(str2), e, "Error storing user property. appId");
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.du5 j0(java.lang.String r12, java.lang.String r13) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.Object r0 = r11.b
            r1 = r0
            ji5 r1 = (defpackage.ji5) r1
            defpackage.n95.g(r12)
            defpackage.n95.g(r13)
            r11.p()
            r11.q()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.e0()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r4 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r5 = "value"
            java.lang.String r6 = "origin"
            java.lang.String[] r5 = new java.lang.String[]{r0, r5, r6}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            java.lang.String r6 = "app_id=? and name=?"
            java.lang.String[] r7 = new java.lang.String[]{r12, r13}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r3 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L7a
            boolean r0 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L37
            goto L95
        L37:
            r0 = 0
            long r8 = r3.getLong(r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r0 = 1
            java.lang.Object r10 = r11.C(r3, r0)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            if (r10 != 0) goto L44
            goto L95
        L44:
            r11 = 2
            java.lang.String r6 = r3.getString(r11)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            du5 r4 = new du5     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L71
            r5 = r12
            r7 = r13
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            boolean r11 = r3.moveToNext()     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            if (r11 == 0) goto L6d
            if5 r11 = r1.f     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            defpackage.ji5.l(r11)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            sb0 r11 = r11.g     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            java.lang.String r12 = "Got multiple records for user property, expected one. appId"
            gf5 r13 = defpackage.if5.x(r5)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            r11.c(r13, r12)     // Catch: java.lang.Throwable -> L67 android.database.sqlite.SQLiteException -> L6a
            goto L6d
        L67:
            r0 = move-exception
            r11 = r0
            goto L75
        L6a:
            r0 = move-exception
        L6b:
            r11 = r0
            goto L7f
        L6d:
            r3.close()
            return r4
        L71:
            r0 = move-exception
            r5 = r12
            r7 = r13
            goto L6b
        L75:
            r2 = r3
            goto L9b
        L77:
            r0 = move-exception
            r11 = r0
            goto L9b
        L7a:
            r0 = move-exception
            r5 = r12
            r7 = r13
            r11 = r0
            r3 = r2
        L7f:
            if5 r12 = r1.f     // Catch: java.lang.Throwable -> L67
            defpackage.ji5.l(r12)     // Catch: java.lang.Throwable -> L67
            sb0 r12 = r12.g     // Catch: java.lang.Throwable -> L67
            java.lang.String r13 = "Error querying user property. appId"
            gf5 r0 = defpackage.if5.x(r5)     // Catch: java.lang.Throwable -> L67
            we5 r1 = r1.j     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = r1.c(r7)     // Catch: java.lang.Throwable -> L67
            r12.e(r13, r0, r1, r11)     // Catch: java.lang.Throwable -> L67
        L95:
            if (r3 == 0) goto L9a
            r3.close()
        L9a:
            return r2
        L9b:
            if (r2 == 0) goto La0
            r2.close()
        La0:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.j0(java.lang.String, java.lang.String):du5");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.List] */
    public final List k0(String str) {
        String str2;
        SQLiteException sQLiteException;
        ji5 ji5Var = (ji5) this.b;
        n95.g(str);
        p();
        q();
        ?? arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ji5Var.getClass();
                cursorQuery = e0().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    while (true) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (string2 == null) {
                            string2 = "";
                        }
                        String str3 = string2;
                        long j2 = cursorQuery.getLong(2);
                        Object objC = C(cursorQuery, 3);
                        if (objC == null) {
                            try {
                                if5 if5Var = ji5Var.f;
                                ji5.l(if5Var);
                                if5Var.g.c(if5.x(str), "Read invalid user property value, ignoring it. appId");
                                str2 = str;
                            } catch (SQLiteException e) {
                                sQLiteException = e;
                                str2 = str;
                                if5 if5Var2 = ji5Var.f;
                                ji5.l(if5Var2);
                                if5Var2.g.d(if5.x(str2), sQLiteException, "Error querying user properties. appId");
                                arrayList = Collections.EMPTY_LIST;
                            }
                        } else {
                            str2 = str;
                            try {
                                arrayList.add(new du5(str2, str3, string, j2, objC));
                            } catch (SQLiteException e2) {
                                e = e2;
                                sQLiteException = e;
                                if5 if5Var22 = ji5Var.f;
                                ji5.l(if5Var22);
                                if5Var22.g.d(if5.x(str2), sQLiteException, "Error querying user properties. appId");
                                arrayList = Collections.EMPTY_LIST;
                            }
                        }
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        str = str2;
                    }
                }
            } finally {
            }
        } catch (SQLiteException e3) {
            e = e3;
            str2 = str;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b1, code lost:
    
        defpackage.ji5.l(r13);
        r13.g.c(1000, "Read more than the max allowed user properties, ignoring excess");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List l0(java.lang.String r23, java.lang.String r24, java.lang.String r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.l0(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    public final boolean m0(n35 n35Var) {
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        String str = n35Var.f;
        n95.j(str);
        if (j0(str, n35Var.h.g) == null) {
            long jZ = Z("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            ji5Var.getClass();
            if (jZ >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", n35Var.g);
        contentValues.put("name", n35Var.h.g);
        Object objF = n35Var.h.f();
        n95.j(objF);
        Y(contentValues, objF);
        contentValues.put("active", Boolean.valueOf(n35Var.j));
        contentValues.put("trigger_event_name", n35Var.k);
        contentValues.put("trigger_timeout", Long.valueOf(n35Var.m));
        p55 p55Var = n35Var.l;
        iu5 iu5Var = ji5Var.i;
        if5 if5Var = ji5Var.f;
        ji5.j(iu5Var);
        contentValues.put("timed_out_event", iu5.T(p55Var));
        contentValues.put("creation_timestamp", Long.valueOf(n35Var.i));
        ji5.j(iu5Var);
        contentValues.put("triggered_event", iu5.T(n35Var.n));
        contentValues.put("triggered_timestamp", Long.valueOf(n35Var.h.h));
        contentValues.put("time_to_live", Long.valueOf(n35Var.o));
        contentValues.put("expired_event", iu5.T(n35Var.p));
        try {
            if (e0().insertWithOnConflict("conditional_properties", null, contentValues, 5) != -1) {
                return true;
            }
            ji5.l(if5Var);
            if5Var.g.c(if5.x(str), "Failed to insert/update conditional user property (got -1)");
            return true;
        } catch (SQLiteException e) {
            ji5.l(if5Var);
            if5Var.g.d(if5.x(str), e, "Error storing conditional user property");
            return true;
        }
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00f0: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:241), block:B:29:0x00f0 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.n35 n0(java.lang.String r25, java.lang.String r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.n0(java.lang.String, java.lang.String):n35");
    }

    public final void o0(String str, String str2) {
        n95.g(str);
        n95.g(str2);
        p();
        q();
        try {
            e0().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            ji5 ji5Var = (ji5) this.b;
            if5 if5Var = ji5Var.f;
            ji5.l(if5Var);
            if5Var.g.e("Error deleting conditional property", if5.x(str), ji5Var.j.c(str2), e);
        }
    }

    public final List p0(String str, String str2, String str3) {
        n95.g(str);
        p();
        q();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return q0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0055, code lost:
    
        r0 = r1.f;
        defpackage.ji5.l(r0);
        r0.g.c(1000, "Read more than the max allowed conditional properties, ignoring extra");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List q0(java.lang.String r29, java.lang.String[] r30) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.q0(java.lang.String, java.lang.String[]):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x03ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ag5 r0(java.lang.String r52) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1008
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.r0(java.lang.String):ag5");
    }

    @Override // defpackage.ys5
    public final void s() {
    }

    public final void s0(ag5 ag5Var, boolean z) {
        ji5 ji5Var = (ji5) this.b;
        ji5 ji5Var2 = ag5Var.a;
        p();
        q();
        String strD = ag5Var.D();
        n95.j(strD);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strD);
        sk5 sk5Var = sk5.c;
        ut5 ut5Var = this.c;
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (ut5Var.d(strD).i(sk5Var)) {
            contentValues.put("app_instance_id", ag5Var.E());
        }
        contentValues.put("gmp_app_id", ag5Var.G());
        if (ut5Var.d(strD).i(sk5.b)) {
            ci5 ci5Var = ji5Var2.g;
            ji5.l(ci5Var);
            ci5Var.p();
            contentValues.put("resettable_device_id_hash", ag5Var.e);
        }
        ci5 ci5Var2 = ji5Var2.g;
        ji5.l(ci5Var2);
        ci5Var2.p();
        contentValues.put("last_bundle_index", Long.valueOf(ag5Var.g));
        ci5 ci5Var3 = ji5Var2.g;
        ji5.l(ci5Var3);
        ci5Var3.p();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(ag5Var.h));
        ci5 ci5Var4 = ji5Var2.g;
        ji5.l(ci5Var4);
        ci5Var4.p();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(ag5Var.i));
        contentValues.put("app_version", ag5Var.N());
        ci5 ci5Var5 = ji5Var2.g;
        ji5.l(ci5Var5);
        ci5Var5.p();
        contentValues.put("app_store", ag5Var.l);
        ci5 ci5Var6 = ji5Var2.g;
        ji5.l(ci5Var6);
        ci5Var6.p();
        contentValues.put("gmp_version", Long.valueOf(ag5Var.m));
        ci5 ci5Var7 = ji5Var2.g;
        ji5.l(ci5Var7);
        ci5Var7.p();
        contentValues.put("dev_cert_hash", Long.valueOf(ag5Var.n));
        ci5 ci5Var8 = ji5Var2.g;
        ji5.l(ci5Var8);
        ci5Var8.p();
        contentValues.put("measurement_enabled", Boolean.valueOf(ag5Var.o));
        ci5 ci5Var9 = ji5Var2.g;
        ci5 ci5Var10 = ji5Var2.g;
        ji5.l(ci5Var9);
        ci5Var9.p();
        contentValues.put("day", Long.valueOf(ag5Var.J));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_public_events_count", Long.valueOf(ag5Var.K));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_events_count", Long.valueOf(ag5Var.L));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_conversions_count", Long.valueOf(ag5Var.M));
        ci5 ci5Var11 = ji5Var2.g;
        ji5.l(ci5Var11);
        ci5Var11.p();
        contentValues.put("config_fetched_time", Long.valueOf(ag5Var.R));
        ci5 ci5Var12 = ji5Var2.g;
        ji5.l(ci5Var12);
        ci5Var12.p();
        contentValues.put("failed_config_fetch_time", Long.valueOf(ag5Var.S));
        contentValues.put("app_version_int", Long.valueOf(ag5Var.P()));
        contentValues.put("firebase_instance_id", ag5Var.J());
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_error_events_count", Long.valueOf(ag5Var.N));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_realtime_events_count", Long.valueOf(ag5Var.O));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("health_monitor_sample", ag5Var.P);
        contentValues.put("android_id", (Long) 0L);
        ci5 ci5Var13 = ji5Var2.g;
        ji5.l(ci5Var13);
        ci5Var13.p();
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(ag5Var.p));
        contentValues.put("dynamite_version", Long.valueOf(ag5Var.b()));
        if (ut5Var.d(strD).i(sk5Var)) {
            ci5 ci5Var14 = ji5Var2.g;
            ji5.l(ci5Var14);
            ci5Var14.p();
            contentValues.put("session_stitching_token", ag5Var.t);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(ag5Var.y()));
        ci5 ci5Var15 = ji5Var2.g;
        ji5.l(ci5Var15);
        ci5Var15.p();
        contentValues.put("target_os_version", Long.valueOf(ag5Var.v));
        ci5 ci5Var16 = ji5Var2.g;
        ji5.l(ci5Var16);
        ci5Var16.p();
        contentValues.put("session_stitching_token_hash", Long.valueOf(ag5Var.w));
        ov5.a();
        u35 u35Var = ji5Var.d;
        if5 if5Var = ji5Var.f;
        if (u35Var.z(strD, nd5.P0)) {
            ci5 ci5Var17 = ji5Var2.g;
            ji5.l(ci5Var17);
            ci5Var17.p();
            contentValues.put("ad_services_version", Integer.valueOf(ag5Var.x));
            ci5 ci5Var18 = ji5Var2.g;
            ji5.l(ci5Var18);
            ci5Var18.p();
            contentValues.put("attribution_eligibility_status", Long.valueOf(ag5Var.B));
        }
        ci5 ci5Var19 = ji5Var2.g;
        ji5.l(ci5Var19);
        ci5Var19.p();
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(ag5Var.y));
        contentValues.put("npa_metadata_value", ag5Var.w());
        ci5 ci5Var20 = ji5Var2.g;
        ji5.l(ci5Var20);
        ci5Var20.p();
        contentValues.put("bundle_delivery_index", Long.valueOf(ag5Var.F));
        contentValues.put("sgtm_preview_key", ag5Var.C());
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("dma_consent_state", Integer.valueOf(ag5Var.D));
        ji5.l(ci5Var10);
        ci5Var10.p();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(ag5Var.E));
        contentValues.put("serialized_npa_metadata", ag5Var.s());
        contentValues.put("client_upload_eligibility", Integer.valueOf(ag5Var.t()));
        ci5 ci5Var21 = ji5Var2.g;
        ji5.l(ci5Var21);
        ci5Var21.p();
        ArrayList arrayList = ag5Var.s;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                ji5.l(if5Var);
                if5Var.j.c(strD, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (ji5Var.d.z(null, nd5.K0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        ci5 ci5Var22 = ji5Var2.g;
        ji5.l(ci5Var22);
        ci5Var22.p();
        contentValues.put("unmatched_pfo", ag5Var.z);
        ci5 ci5Var23 = ji5Var2.g;
        ji5.l(ci5Var23);
        ci5Var23.p();
        contentValues.put("unmatched_uwa", ag5Var.A);
        ci5 ci5Var24 = ji5Var2.g;
        ji5.l(ci5Var24);
        ci5Var24.p();
        contentValues.put("ad_campaign_info", ag5Var.H);
        try {
            SQLiteDatabase sQLiteDatabaseE0 = e0();
            if (sQLiteDatabaseE0.update("apps", contentValues, "app_id = ?", new String[]{strD}) == 0 && sQLiteDatabaseE0.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                ji5.l(if5Var);
                if5Var.g.c(if5.x(strD), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            ji5.l(if5Var);
            if5Var.g.d(if5.x(strD), e, "Error storing app. appId");
        }
    }

    public final long t(String str, gi5 gi5Var, String str2, Map map, qo5 qo5Var, Long l2) {
        int iDelete;
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        n95.j(gi5Var);
        n95.g(str);
        p();
        q();
        if (W()) {
            ut5 ut5Var = this.c;
            long jA = ut5Var.i.g.a();
            ke1 ke1Var = ji5Var.k;
            if5 if5Var = ji5Var.f;
            ke1Var.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) nd5.M.a(null)).longValue()) {
                ut5Var.i.g.b(jElapsedRealtime);
                p();
                q();
                if (W() && (iDelete = e0().delete("upload_queue", R(), new String[0])) > 0) {
                    ji5.l(if5Var);
                    if5Var.o.c(Integer.valueOf(iDelete), "Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted");
                }
                n95.g(str);
                p();
                q();
                try {
                    int iX = ji5Var.d.x(str, nd5.A);
                    if (iX > 0) {
                        e0().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(iX)});
                    }
                } catch (SQLiteException e) {
                    ji5.l(if5Var);
                    if5Var.g.d(if5.x(str), e, "Error deleting over the limit queued batches. appId");
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getKey();
            String str4 = (String) entry.getValue();
            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 1 + String.valueOf(str4).length());
            sb.append(str3);
            sb.append("=");
            sb.append(str4);
            arrayList.add(sb.toString());
        }
        byte[] bArrA = gi5Var.a();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("measurement_batch", bArrA);
        contentValues.put("upload_uri", str2);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            while (true) {
                sb2.append((CharSequence) it.next());
                if (!it.hasNext()) {
                    break;
                }
                sb2.append((CharSequence) "\r\n");
            }
        }
        contentValues.put("upload_headers", sb2.toString());
        contentValues.put("upload_type", Integer.valueOf(qo5Var.a));
        ke1 ke1Var2 = ji5Var.k;
        if5 if5Var2 = ji5Var.f;
        ke1Var2.getClass();
        contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("retry_count", (Integer) 0);
        if (l2 != null) {
            contentValues.put("associated_row_id", l2);
        }
        try {
            long jInsert = e0().insert("upload_queue", null, contentValues);
            if (jInsert != -1) {
                return jInsert;
            }
            ji5.l(if5Var2);
            if5Var2.g.c(str, "Failed to insert MeasurementBatch (got -1) to upload_queue. appId");
            return -1L;
        } catch (SQLiteException e2) {
            ji5.l(if5Var2);
            if5Var2.g.d(str, e2, "Error storing MeasurementBatch to upload_queue. appId");
            return -1L;
        }
    }

    public final k45 t0(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        return u0(j2, str, 1L, false, false, z, false, z2, z3, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.ArrayList] */
    public final List u(String str, ts5 ts5Var, int i2) {
        ?? arrayList;
        n95.g(str);
        p();
        q();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseE0 = e0();
                String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"};
                String strS = S(ts5Var.f);
                String strR = R();
                StringBuilder sb = new StringBuilder(strS.length() + 17 + strR.length());
                sb.append("app_id=?");
                sb.append(strS);
                sb.append(" AND NOT ");
                sb.append(strR);
                cursorQuery = sQLiteDatabaseE0.query("upload_queue", strArr, sb.toString(), new String[]{str}, null, null, "creation_timestamp ASC", i2 > 0 ? String.valueOf(i2) : null);
                arrayList = new ArrayList();
                while (cursorQuery.moveToNext()) {
                    yt5 yt5VarQ = Q(str, cursorQuery.getLong(0), cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                    if (yt5VarQ != null) {
                        arrayList.add(yt5VarQ);
                    }
                }
            } catch (SQLiteException e) {
                if5 if5Var = ((ji5) this.b).f;
                ji5.l(if5Var);
                if5Var.g.d(str, e, "Error to querying MeasurementBatch from upload_queue. appId");
                arrayList = Collections.EMPTY_LIST;
            }
            return arrayList;
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public final k45 u0(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        ji5 ji5Var = (ji5) this.b;
        n95.g(str);
        p();
        q();
        String[] strArr = {str};
        k45 k45Var = new k45();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseE0 = e0();
                cursorQuery = sQLiteDatabaseE0.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count", "daily_registered_triggers_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (cursorQuery.moveToFirst()) {
                    if (cursorQuery.getLong(0) == j2) {
                        k45Var.b = cursorQuery.getLong(1);
                        k45Var.a = cursorQuery.getLong(2);
                        k45Var.c = cursorQuery.getLong(3);
                        k45Var.d = cursorQuery.getLong(4);
                        k45Var.e = cursorQuery.getLong(5);
                        k45Var.f = cursorQuery.getLong(6);
                        k45Var.g = cursorQuery.getLong(7);
                    }
                    if (z) {
                        k45Var.b += j3;
                    }
                    if (z2) {
                        k45Var.a += j3;
                    }
                    if (z3) {
                        k45Var.c += j3;
                    }
                    if (z4) {
                        k45Var.d += j3;
                    }
                    if (z5) {
                        k45Var.e += j3;
                    }
                    if (z6) {
                        k45Var.f += j3;
                    }
                    if (z7) {
                        k45Var.g += j3;
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("day", Long.valueOf(j2));
                    contentValues.put("daily_public_events_count", Long.valueOf(k45Var.a));
                    contentValues.put("daily_events_count", Long.valueOf(k45Var.b));
                    contentValues.put("daily_conversions_count", Long.valueOf(k45Var.c));
                    contentValues.put("daily_error_events_count", Long.valueOf(k45Var.d));
                    contentValues.put("daily_realtime_events_count", Long.valueOf(k45Var.e));
                    contentValues.put("daily_realtime_dcu_count", Long.valueOf(k45Var.f));
                    contentValues.put("daily_registered_triggers_count", Long.valueOf(k45Var.g));
                    sQLiteDatabaseE0.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    if5 if5Var = ji5Var.f;
                    ji5.l(if5Var);
                    if5Var.j.c(if5.x(str), "Not updating daily counts, app is not known. appId");
                }
            } catch (SQLiteException e) {
                if5 if5Var2 = ji5Var.f;
                ji5.l(if5Var2);
                if5Var2.g.d(if5.x(str), e, "Error updating daily counts. appId");
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return k45Var;
        } finally {
        }
    }

    public final boolean v(String str) {
        qo5[] qo5VarArr = {qo5.GOOGLE_SIGNAL};
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(qo5VarArr[0].a));
        String strS = S(arrayList);
        String strR = R();
        StringBuilder sb = new StringBuilder(strS.length() + 61 + strR.length());
        sb.append("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
        sb.append(strS);
        sb.append(" AND NOT ");
        sb.append(strR);
        return Z(sb.toString(), new String[]{str}) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.x24 v0(java.lang.String r12) throws java.lang.Throwable {
        /*
            r11 = this;
            java.lang.Object r0 = r11.b
            r1 = r0
            ji5 r1 = (defpackage.ji5) r1
            defpackage.n95.g(r12)
            r11.p()
            r11.q()
            r2 = 0
            android.database.sqlite.SQLiteDatabase r3 = r11.e0()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            java.lang.String r4 = "apps"
            java.lang.String r11 = "remote_config"
            java.lang.String r0 = "config_last_modified_time"
            java.lang.String r5 = "e_tag"
            java.lang.String[] r5 = new java.lang.String[]{r11, r0, r5}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            java.lang.String r6 = "app_id=?"
            java.lang.String[] r7 = new java.lang.String[]{r12}     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r11 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L72
            boolean r0 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r0 != 0) goto L33
            goto L85
        L33:
            r0 = 0
            byte[] r0 = r11.getBlob(r0)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r3 = 1
            java.lang.String r3 = r11.getString(r3)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r4 = 2
            java.lang.String r4 = r11.getString(r4)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            boolean r5 = r11.moveToNext()     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            if (r5 == 0) goto L5e
            if5 r5 = r1.f     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            defpackage.ji5.l(r5)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            sb0 r5 = r5.g     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            gf5 r7 = defpackage.if5.x(r12)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r5.c(r7, r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            goto L5e
        L59:
            r0 = move-exception
            r12 = r0
            goto L6c
        L5c:
            r0 = move-exception
            goto L75
        L5e:
            if (r0 != 0) goto L61
            goto L85
        L61:
            x24 r5 = new x24     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r6 = 8
            r5.<init>(r0, r3, r4, r6)     // Catch: java.lang.Throwable -> L59 android.database.sqlite.SQLiteException -> L5c
            r11.close()
            return r5
        L6c:
            r2 = r11
            goto L8b
        L6e:
            r0 = move-exception
            r11 = r0
            r12 = r11
            goto L8b
        L72:
            r0 = move-exception
            r11 = r0
            r11 = r2
        L75:
            if5 r1 = r1.f     // Catch: java.lang.Throwable -> L59
            defpackage.ji5.l(r1)     // Catch: java.lang.Throwable -> L59
            sb0 r1 = r1.g     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "Error querying remote config. appId"
            gf5 r12 = defpackage.if5.x(r12)     // Catch: java.lang.Throwable -> L59
            r1.d(r12, r0, r3)     // Catch: java.lang.Throwable -> L59
        L85:
            if (r11 == 0) goto L8a
            r11.close()
        L8a:
            return r2
        L8b:
            if (r2 == 0) goto L90
            r2.close()
        L90:
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.v0(java.lang.String):x24");
    }

    public final void w(Long l2) {
        ji5 ji5Var = (ji5) this.b;
        p();
        q();
        try {
            if (e0().delete("upload_queue", "rowid=?", new String[]{l2.toString()}) != 1) {
                if5 if5Var = ji5Var.f;
                ji5.l(if5Var);
                if5Var.j.b("Deleted fewer rows from upload_queue than expected");
            }
        } catch (SQLiteException e) {
            if5 if5Var2 = ji5Var.f;
            ji5.l(if5Var2);
            if5Var2.g.c(e, "Failed to delete a MeasurementBatch in a upload_queue table");
            throw e;
        }
    }

    public final void w0(li5 li5Var, boolean z) {
        p();
        q();
        n95.g(li5Var.o());
        if (!li5Var.a2()) {
            ki4.i();
            return;
        }
        z();
        ji5 ji5Var = (ji5) this.b;
        ke1 ke1Var = ji5Var.k;
        if5 if5Var = ji5Var.f;
        ke1Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jB2 = li5Var.b2();
        ld5 ld5Var = nd5.R;
        if (jB2 < jCurrentTimeMillis - ((Long) ld5Var.a(null)).longValue() || li5Var.b2() > ((Long) ld5Var.a(null)).longValue() + jCurrentTimeMillis) {
            ji5.l(if5Var);
            if5Var.j.e("Storing bundle outside of the max uploading time span. appId, now, timestamp", if5.x(li5Var.o()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(li5Var.b2()));
        }
        byte[] bArrA = li5Var.a();
        try {
            xf5 xf5Var = this.c.g;
            ut5.T(xf5Var);
            byte[] bArrB0 = xf5Var.b0(bArrA);
            ji5.l(if5Var);
            if5Var.o.c(Integer.valueOf(bArrB0.length), "Saving bundle, size");
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", li5Var.o());
            contentValues.put("bundle_end_timestamp", Long.valueOf(li5Var.b2()));
            contentValues.put("data", bArrB0);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (li5Var.o0()) {
                contentValues.put("retry_count", Integer.valueOf(li5Var.p0()));
            }
            try {
                if (e0().insert("queue", null, contentValues) == -1) {
                    ji5.l(if5Var);
                    if5Var.g.c(if5.x(li5Var.o()), "Failed to insert bundle (got -1). appId");
                }
            } catch (SQLiteException e) {
                ji5.l(if5Var);
                if5Var.g.d(if5.x(li5Var.o()), e, "Error storing bundle. appId");
            }
        } catch (IOException e2) {
            ji5.l(if5Var);
            if5Var.g.d(if5.x(li5Var.o()), e2, "Data loss. Failed to serialize bundle. appId");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String x() throws java.lang.Throwable {
        /*
            r4 = this;
            android.database.sqlite.SQLiteDatabase r0 = r4.e0()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L22
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L35
            r2 = 0
            java.lang.String r4 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r4
        L1a:
            r4 = move-exception
            goto L1e
        L1c:
            r2 = move-exception
            goto L25
        L1e:
            r1 = r0
            goto L3b
        L20:
            r4 = move-exception
            goto L3b
        L22:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L25:
            java.lang.Object r4 = r4.b     // Catch: java.lang.Throwable -> L1a
            ji5 r4 = (defpackage.ji5) r4     // Catch: java.lang.Throwable -> L1a
            if5 r4 = r4.f     // Catch: java.lang.Throwable -> L1a
            defpackage.ji5.l(r4)     // Catch: java.lang.Throwable -> L1a
            sb0 r4 = r4.g     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = "Database error getting next bundle app id"
            r4.c(r2, r3)     // Catch: java.lang.Throwable -> L1a
        L35:
            if (r0 == 0) goto L3a
            r0.close()
        L3a:
            return r1
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s45.x():java.lang.String");
    }

    public final void y(long j2) {
        p();
        q();
        try {
            if (e0().delete("queue", "rowid=?", new String[]{String.valueOf(j2)}) == 1) {
            } else {
                throw new SQLiteException("Deleted fewer rows from queue than expected");
            }
        } catch (SQLiteException e) {
            if5 if5Var = ((ji5) this.b).f;
            ji5.l(if5Var);
            if5Var.g.c(e, "Failed to delete a bundle in a queue table");
            throw e;
        }
    }

    public final void z() {
        p();
        q();
        if (W()) {
            ut5 ut5Var = this.c;
            long jA = ut5Var.i.f.a();
            ji5 ji5Var = (ji5) this.b;
            ji5Var.k.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) nd5.M.a(null)).longValue()) {
                ut5Var.i.f.b(jElapsedRealtime);
                p();
                q();
                if (W()) {
                    SQLiteDatabase sQLiteDatabaseE0 = e0();
                    ji5Var.k.getClass();
                    int iDelete = sQLiteDatabaseE0.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) nd5.R.a(null)).longValue())});
                    if (iDelete > 0) {
                        if5 if5Var = ji5Var.f;
                        ji5.l(if5Var);
                        if5Var.o.c(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }
}
