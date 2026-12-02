// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetContextDatabaseSyncConnectionResponseBody extends TeaModel {
    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned data.</p>
     */
    @NameInMap("Data")
    public GetContextDatabaseSyncConnectionResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("HttpStatusCode")
    public Long httpStatusCode;

    /**
     * <p>The message.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample value</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>id-001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static GetContextDatabaseSyncConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetContextDatabaseSyncConnectionResponseBody self = new GetContextDatabaseSyncConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetContextDatabaseSyncConnectionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetContextDatabaseSyncConnectionResponseBody setData(GetContextDatabaseSyncConnectionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetContextDatabaseSyncConnectionResponseBodyData getData() {
        return this.data;
    }

    public GetContextDatabaseSyncConnectionResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetContextDatabaseSyncConnectionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetContextDatabaseSyncConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetContextDatabaseSyncConnectionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetContextDatabaseSyncConnectionResponseBodyData extends TeaModel {
        /**
         * <p>The authorization method. Valid values: app, pasted-url, static-secret, and none.</p>
         * 
         * <strong>example:</strong>
         * <p>app</p>
         */
        @NameInMap("AuthKind")
        public String authKind;

        /**
         * <p>The authorization status.</p>
         * 
         * <strong>example:</strong>
         * <p>ready</p>
         */
        @NameInMap("AuthState")
        public String authState;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The display name.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D team DingTalk data source</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The outbound whitelist for the connection, which includes the origin of SourceDomain. This value is null if it is not configured.</p>
         */
        @NameInMap("EgressAllowlist")
        public java.util.List<String> egressAllowlist;

        /**
         * <p>The connection ID, which is a system-generated UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The plugin ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk</p>
         */
        @NameInMap("PluginId")
        public String pluginId;

        /**
         * <p>The remediation suggestion.</p>
         * 
         * <strong>example:</strong>
         * <p>Re-authorize the data source</p>
         */
        @NameInMap("Remediation")
        public String remediation;

        /**
         * <p>The authorization scope report.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("ScopeReport")
        public java.util.Map<String, ?> scopeReport;

        /**
         * <p>The credential fingerprint.</p>
         * 
         * <strong>example:</strong>
         * <p>sha256:4b3b7b2e5f6a1c9d8e0f1234567890abcdef1234567890abcdef1234567890ab</p>
         */
        @NameInMap("SecretFingerprint")
        public String secretFingerprint;

        /**
         * <p>The credential update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("SecretUpdatedAt")
        public String secretUpdatedAt;

        /**
         * <p>The base URL of the privately deployed instance. This value is null for cloud plugins or when it is not configured.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://kb.example.com/wiki">https://kb.example.com/wiki</a></p>
         */
        @NameInMap("SourceDomain")
        public String sourceDomain;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("UpdatedAt")
        public String updatedAt;

        /**
         * <p>The verification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00+08:00</p>
         */
        @NameInMap("VerifiedAt")
        public String verifiedAt;

        public static GetContextDatabaseSyncConnectionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetContextDatabaseSyncConnectionResponseBodyData self = new GetContextDatabaseSyncConnectionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setAuthKind(String authKind) {
            this.authKind = authKind;
            return this;
        }
        public String getAuthKind() {
            return this.authKind;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setAuthState(String authState) {
            this.authState = authState;
            return this;
        }
        public String getAuthState() {
            return this.authState;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setEgressAllowlist(java.util.List<String> egressAllowlist) {
            this.egressAllowlist = egressAllowlist;
            return this;
        }
        public java.util.List<String> getEgressAllowlist() {
            return this.egressAllowlist;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setPluginId(String pluginId) {
            this.pluginId = pluginId;
            return this;
        }
        public String getPluginId() {
            return this.pluginId;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setRemediation(String remediation) {
            this.remediation = remediation;
            return this;
        }
        public String getRemediation() {
            return this.remediation;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setScopeReport(java.util.Map<String, ?> scopeReport) {
            this.scopeReport = scopeReport;
            return this;
        }
        public java.util.Map<String, ?> getScopeReport() {
            return this.scopeReport;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setSecretFingerprint(String secretFingerprint) {
            this.secretFingerprint = secretFingerprint;
            return this;
        }
        public String getSecretFingerprint() {
            return this.secretFingerprint;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setSecretUpdatedAt(String secretUpdatedAt) {
            this.secretUpdatedAt = secretUpdatedAt;
            return this;
        }
        public String getSecretUpdatedAt() {
            return this.secretUpdatedAt;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setSourceDomain(String sourceDomain) {
            this.sourceDomain = sourceDomain;
            return this;
        }
        public String getSourceDomain() {
            return this.sourceDomain;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetContextDatabaseSyncConnectionResponseBodyData setVerifiedAt(String verifiedAt) {
            this.verifiedAt = verifiedAt;
            return this;
        }
        public String getVerifiedAt() {
            return this.verifiedAt;
        }

    }

}
