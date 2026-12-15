// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListClusterAgentInstallRecordsResponseBody extends TeaModel {
    /**
     * <p>The request ID, which can be used for end-to-end diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>B149FD9C-ED5C-5765-B3AD-05AA4A4D64D7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status code.</p>
     * <ul>
     * <li>If the value is <code>Success</code>, the authorization is successful.</li>
     * <li>Other status codes indicate that the authorization failed. If the authorization fails, check the <code>message</code> field for the detailed fault information.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The returned results.</p>
     */
    @NameInMap("data")
    public java.util.List<ListClusterAgentInstallRecordsResponseBodyData> data;

    /**
     * <p>The error message.</p>
     * <ul>
     * <li>If the value of <code>code</code> is <code>Success</code>, this field is empty.</li>
     * <li>Otherwise, this field contains the error message of the request.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The total number of queried entries.</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListClusterAgentInstallRecordsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListClusterAgentInstallRecordsResponseBody self = new ListClusterAgentInstallRecordsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListClusterAgentInstallRecordsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListClusterAgentInstallRecordsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListClusterAgentInstallRecordsResponseBody setData(java.util.List<ListClusterAgentInstallRecordsResponseBodyData> data) {
        this.data = data;
        return this;
    }
    public java.util.List<ListClusterAgentInstallRecordsResponseBodyData> getData() {
        return this.data;
    }

    public ListClusterAgentInstallRecordsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListClusterAgentInstallRecordsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

    public static class ListClusterAgentInstallRecordsResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the component configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>f0078fbb-4213-11f0-a19b-00163e4ae208</p>
         */
        @NameInMap("agent_config_id")
        public String agentConfigId;

        /**
         * <p>The name of the component configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("agent_config_name")
        public String agentConfigName;

        /**
         * <p>The cluster ID.</p>
         * <blockquote>
         * <p>This cluster ID is not the ACK cluster ID.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>cbf7a37bc905d4682a3338b3744810269</p>
         */
        @NameInMap("cluster_id")
        public String clusterId;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-12-25T15:08:19</p>
         */
        @NameInMap("created_at")
        public String createdAt;

        /**
         * <p>The grayscale configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("grayscale_config")
        public String grayscaleConfig;

        /**
         * <p>The plug-in ID.</p>
         * 
         * <strong>example:</strong>
         * <p>74a86327-3170-412c-8e67-da3389ec56a9</p>
         */
        @NameInMap("plugin_id")
        public String pluginId;

        /**
         * <p>The plug-in version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.4.0-1</p>
         */
        @NameInMap("plugin_version")
        public String pluginVersion;

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-12-25T15:08:19</p>
         */
        @NameInMap("updated_at")
        public String updatedAt;

        public static ListClusterAgentInstallRecordsResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListClusterAgentInstallRecordsResponseBodyData self = new ListClusterAgentInstallRecordsResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListClusterAgentInstallRecordsResponseBodyData setAgentConfigId(String agentConfigId) {
            this.agentConfigId = agentConfigId;
            return this;
        }
        public String getAgentConfigId() {
            return this.agentConfigId;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setAgentConfigName(String agentConfigName) {
            this.agentConfigName = agentConfigName;
            return this;
        }
        public String getAgentConfigName() {
            return this.agentConfigName;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setClusterId(String clusterId) {
            this.clusterId = clusterId;
            return this;
        }
        public String getClusterId() {
            return this.clusterId;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setGrayscaleConfig(String grayscaleConfig) {
            this.grayscaleConfig = grayscaleConfig;
            return this;
        }
        public String getGrayscaleConfig() {
            return this.grayscaleConfig;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setPluginId(String pluginId) {
            this.pluginId = pluginId;
            return this;
        }
        public String getPluginId() {
            return this.pluginId;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setPluginVersion(String pluginVersion) {
            this.pluginVersion = pluginVersion;
            return this;
        }
        public String getPluginVersion() {
            return this.pluginVersion;
        }

        public ListClusterAgentInstallRecordsResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}
