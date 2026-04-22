package ads_mobile_sdk;

import defpackage.kn4;

/* JADX INFO: compiled from: r8-map-id-aac7fe1e18fbe6e7401f131ee32a7556f330ea2e966dec66d69adec84b94a114 */
/* JADX INFO: loaded from: classes.dex */
public enum dn implements kn4 {
    NO_ERROR(0),
    ADAPTER_CREATION_FAILURE(1),
    SIGNAL_COLLECTION_FAILURE(2),
    SIGNAL_COLLECTION_TIMEOUT(3),
    UNKNOWN_ERROR(4),
    ADAPTER_PROTOCOL_CONFORMANCE_FAILURE(5),
    COLLECTOR_FUNCTION_TIMEDOUT(100),
    COLLECTOR_NOT_REGISTERED(ib.T0),
    INVALID_COLLECTOR_ID(ib.U0),
    UNKNOWN_COLLECTOR(ib.K0),
    COLLECTOR_THROTTLED(ib.V0),
    INVALID_COLLECTOR_FUNCTION(ib.W0),
    COLLECTOR_FUNCTION_REJECTED(ib.g1),
    COLLECTOR_FUNCTION_FAILED(ib.h1),
    SIGNAL_EXCEEDS_MAX_LENGTH(108),
    COLLECTOR_SCRIPT_LOAD_FAILED(109),
    UNDEFINED_PROVIDER(110),
    INVALID_PROVIDER_TYPE(112),
    SIGNAL_NULL_OR_UNDEFINED(111),
    SIGNAL_INVALID_TYPE(113),
    COLLECTOR_ENDPOINT_LOAD_FAILED(114),
    URL_PARAM_SECURE_SIGNALS_PARSING_FAILED(200),
    URL_PARAM_SECURE_SIGNALS_JSON_PARSING_FAILED(ib.d1);

    public final int a;

    dn(int i) {
        this.a = i;
    }

    public static dn a(int i) {
        if (i == 200) {
            return URL_PARAM_SECURE_SIGNALS_PARSING_FAILED;
        }
        if (i == 201) {
            return URL_PARAM_SECURE_SIGNALS_JSON_PARSING_FAILED;
        }
        if (i == 0) {
            return NO_ERROR;
        }
        if (i == 1) {
            return ADAPTER_CREATION_FAILURE;
        }
        if (i == 2) {
            return SIGNAL_COLLECTION_FAILURE;
        }
        if (i == 3) {
            return SIGNAL_COLLECTION_TIMEOUT;
        }
        if (i == 4) {
            return UNKNOWN_ERROR;
        }
        if (i == 5) {
            return ADAPTER_PROTOCOL_CONFORMANCE_FAILURE;
        }
        switch (i) {
            case ib.S0 /* 100 */:
                return COLLECTOR_FUNCTION_TIMEDOUT;
            case ib.T0 /* 101 */:
                return COLLECTOR_NOT_REGISTERED;
            case ib.U0 /* 102 */:
                return INVALID_COLLECTOR_ID;
            case ib.K0 /* 103 */:
                return UNKNOWN_COLLECTOR;
            case ib.V0 /* 104 */:
                return COLLECTOR_THROTTLED;
            case ib.W0 /* 105 */:
                return INVALID_COLLECTOR_FUNCTION;
            case ib.g1 /* 106 */:
                return COLLECTOR_FUNCTION_REJECTED;
            case ib.h1 /* 107 */:
                return COLLECTOR_FUNCTION_FAILED;
            case 108:
                return SIGNAL_EXCEEDS_MAX_LENGTH;
            case 109:
                return COLLECTOR_SCRIPT_LOAD_FAILED;
            case 110:
                return UNDEFINED_PROVIDER;
            case 111:
                return SIGNAL_NULL_OR_UNDEFINED;
            case 112:
                return INVALID_PROVIDER_TYPE;
            case 113:
                return SIGNAL_INVALID_TYPE;
            case 114:
                return COLLECTOR_ENDPOINT_LOAD_FAILED;
            default:
                return null;
        }
    }

    @Override // defpackage.kn4
    public final int getNumber() {
        return this.a;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + dn.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.a + " name=" + name() + '>';
    }
}
