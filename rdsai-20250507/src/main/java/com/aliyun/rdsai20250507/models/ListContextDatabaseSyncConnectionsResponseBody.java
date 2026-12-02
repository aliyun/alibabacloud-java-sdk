// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class ListContextDatabaseSyncConnectionsResponseBody extends TeaModel {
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
    public ListContextDatabaseSyncConnectionsResponseBodyData data;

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

    public static ListContextDatabaseSyncConnectionsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListContextDatabaseSyncConnectionsResponseBody self = new ListContextDatabaseSyncConnectionsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListContextDatabaseSyncConnectionsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListContextDatabaseSyncConnectionsResponseBody setData(ListContextDatabaseSyncConnectionsResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListContextDatabaseSyncConnectionsResponseBodyData getData() {
        return this.data;
    }

    public ListContextDatabaseSyncConnectionsResponseBody setHttpStatusCode(Long httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Long getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListContextDatabaseSyncConnectionsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListContextDatabaseSyncConnectionsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListContextDatabaseSyncConnectionsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListContextDatabaseSyncConnectionsResponseBodyDataConnections extends TeaModel {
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
         * <p>The outbound whitelist that takes effect for the connection. It includes the origin of SourceDomain. This value is null if it is not configured.</p>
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
         * <p>The time when the credential was updated.</p>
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

        public static ListContextDatabaseSyncConnectionsResponseBodyDataConnections build(java.util.Map<String, ?> map) throws Exception {
            ListContextDatabaseSyncConnectionsResponseBodyDataConnections self = new ListContextDatabaseSyncConnectionsResponseBodyDataConnections();
            return TeaModel.build(map, self);
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setAuthKind(String authKind) {
            this.authKind = authKind;
            return this;
        }
        public String getAuthKind() {
            return this.authKind;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setAuthState(String authState) {
            this.authState = authState;
            return this;
        }
        public String getAuthState() {
            return this.authState;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setEgressAllowlist(java.util.List<String> egressAllowlist) {
            this.egressAllowlist = egressAllowlist;
            return this;
        }
        public java.util.List<String> getEgressAllowlist() {
            return this.egressAllowlist;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setPluginId(String pluginId) {
            this.pluginId = pluginId;
            return this;
        }
        public String getPluginId() {
            return this.pluginId;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setRemediation(String remediation) {
            this.remediation = remediation;
            return this;
        }
        public String getRemediation() {
            return this.remediation;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setScopeReport(java.util.Map<String, ?> scopeReport) {
            this.scopeReport = scopeReport;
            return this;
        }
        public java.util.Map<String, ?> getScopeReport() {
            return this.scopeReport;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setSecretFingerprint(String secretFingerprint) {
            this.secretFingerprint = secretFingerprint;
            return this;
        }
        public String getSecretFingerprint() {
            return this.secretFingerprint;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setSecretUpdatedAt(String secretUpdatedAt) {
            this.secretUpdatedAt = secretUpdatedAt;
            return this;
        }
        public String getSecretUpdatedAt() {
            return this.secretUpdatedAt;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setSourceDomain(String sourceDomain) {
            this.sourceDomain = sourceDomain;
            return this;
        }
        public String getSourceDomain() {
            return this.sourceDomain;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyDataConnections setVerifiedAt(String verifiedAt) {
            this.verifiedAt = verifiedAt;
            return this;
        }
        public String getVerifiedAt() {
            return this.verifiedAt;
        }

    }

    public static class ListContextDatabaseSyncConnectionsResponseBodyData extends TeaModel {
        /**
         * <p>The list of data sources.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Id&quot;:&quot;conn-as1llqmkol****&quot;, &quot;PluginId&quot;:&quot;dingtalk&quot;, &quot;DisplayName&quot;:&quot;R&amp;D team DingTalk data source&quot;, &quot;AuthKind&quot;:&quot;app&quot;}]</p>
         */
        @NameInMap("Connections")
        public java.util.List<ListContextDatabaseSyncConnectionsResponseBodyDataConnections> connections;

        /**
         * <p>The page number, starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Page")
        public Integer page;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("Total")
        public Integer total;

        public static ListContextDatabaseSyncConnectionsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListContextDatabaseSyncConnectionsResponseBodyData self = new ListContextDatabaseSyncConnectionsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListContextDatabaseSyncConnectionsResponseBodyData setConnections(java.util.List<ListContextDatabaseSyncConnectionsResponseBodyDataConnections> connections) {
            this.connections = connections;
            return this;
        }
        public java.util.List<ListContextDatabaseSyncConnectionsResponseBodyDataConnections> getConnections() {
            return this.connections;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyData setPage(Integer page) {
            this.page = page;
            return this;
        }
        public Integer getPage() {
            return this.page;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyData setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListContextDatabaseSyncConnectionsResponseBodyData setTotal(Integer total) {
            this.total = total;
            return this;
        }
        public Integer getTotal() {
            return this.total;
        }

    }

}
