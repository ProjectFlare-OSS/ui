package ads_mobile_sdk;

import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import defpackage.kn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum xa implements kn4 {
    /* JADX INFO: Fake field, exist only in values array */
    PSN_INVALID_ERROR_CODE(1),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_UNKNOWN(3),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_NO_SIGNALS(5),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(7),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_MEMORY(9),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_SERVICE(11),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_SERVICE(13),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_WEB64_FAIL(15),
    /* JADX INFO: Fake field, exist only in values array */
    ERROR_COLLECTION_TIMEOUT(17),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_MD5_CHECK_FAIL(19),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_WEB64_FAIL(2),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_DECRYPT_SIZE_FAIL(4),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_MD5_CHECK_FAIL(8),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_MD5_SIZE_FAIL(16),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(32),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_INVALID_ERROR_CODE(64),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(UserMetadata.MAX_ROLLOUT_ASSIGNMENTS),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_INVALID_ERROR_CODE(256),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(512),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_INVALID_ERROR_CODE(UserMetadata.MAX_ATTRIBUTE_SIZE),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(2048),
    PSN_ENCODE_SIZE_FAIL(4096),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_BLANK_VALUE(UserMetadata.MAX_INTERNAL_KEY_SIZE),
    PSN_INITIALIZATION_FAIL(16384),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_GASS_CLIENT_FAIL(32768),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_SIGNALS_TIMEOUT(65536),
    /* JADX INFO: Fake field, exist only in values array */
    PSN_TINK_FAIL(131072);

    public final int a;

    xa(int i) {
        this.a = i;
    }

    @Override // defpackage.kn4
    public final int getNumber() {
        return this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + xa.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.a + " name=" + name() + '>';
    }
}
