// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetPatrolConfigResponseBody extends TeaModel {
    /**
     * <p>The inspection configuration data.</p>
     */
    @NameInMap("data")
    public GetPatrolConfigResponseBodyData data;

    /**
     * <p>The error code. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This parameter is not empty when the success parameter is false, and is empty when the success parameter is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The HTTP status code. The value is fixed to 200. The success parameter indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetPatrolConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPatrolConfigResponseBody self = new GetPatrolConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPatrolConfigResponseBody setData(GetPatrolConfigResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetPatrolConfigResponseBodyData getData() {
        return this.data;
    }

    public GetPatrolConfigResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetPatrolConfigResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetPatrolConfigResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetPatrolConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPatrolConfigResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetPatrolConfigResponseBodyDataScopeConfig extends TeaModel {
        /**
         * <p>The list of deployment IDs. This parameter is valid only when the scopeType parameter is set to DEPLOYMENTS.</p>
         */
        @NameInMap("deploymentIds")
        public java.util.List<String> deploymentIds;

        /**
         * <p>The tag mapping. This parameter is valid only when the scopeType parameter is set to TAGS. The key is the tag name, and the value is a list of tag values.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;environment&quot;:[&quot;production&quot;]}</p>
         */
        @NameInMap("tags")
        public java.util.Map<String, java.util.List<String>> tags;

        public static GetPatrolConfigResponseBodyDataScopeConfig build(java.util.Map<String, ?> map) throws Exception {
            GetPatrolConfigResponseBodyDataScopeConfig self = new GetPatrolConfigResponseBodyDataScopeConfig();
            return TeaModel.build(map, self);
        }

        public GetPatrolConfigResponseBodyDataScopeConfig setDeploymentIds(java.util.List<String> deploymentIds) {
            this.deploymentIds = deploymentIds;
            return this;
        }
        public java.util.List<String> getDeploymentIds() {
            return this.deploymentIds;
        }

        public GetPatrolConfigResponseBodyDataScopeConfig setTags(java.util.Map<String, java.util.List<String>> tags) {
            this.tags = tags;
            return this;
        }
        public java.util.Map<String, java.util.List<String>> getTags() {
            return this.tags;
        }

    }

    public static class GetPatrolConfigResponseBodyData extends TeaModel {
        /**
         * <p>The time when the configuration was created. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1756200000000</p>
         */
        @NameInMap("configCreatedAt")
        public Long configCreatedAt;

        /**
         * <p>The time when the configuration was updated. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1756250000000</p>
         */
        @NameInMap("configUpdatedAt")
        public Long configUpdatedAt;

        /**
         * <p>The cron expression that defines the inspection schedule.</p>
         * 
         * <strong>example:</strong>
         * <p>0 2 * * *</p>
         */
        @NameInMap("cron")
        public String cron;

        /**
         * <p>Indicates whether the inspection is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The project name.</p>
         * 
         * <strong>example:</strong>
         * <p>default-namespace</p>
         */
        @NameInMap("namespace")
        public String namespace;

        /**
         * <p>The next inspection time. The value is a timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1756260000000</p>
         */
        @NameInMap("nextPatrolAt")
        public Long nextPatrolAt;

        /**
         * <p>The inspection scope configuration.</p>
         */
        @NameInMap("scopeConfig")
        public GetPatrolConfigResponseBodyDataScopeConfig scopeConfig;

        /**
         * <p>The inspection scope type. Valid values:</p>
         * <ul>
         * <li>ALL: Inspects all deployments.</li>
         * <li>TAGS: Filters deployments by tag.</li>
         * <li>DEPLOYMENTS: Inspects specified deployments.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("scopeType")
        public String scopeType;

        /**
         * <p>The time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>edcef******b4f</p>
         */
        @NameInMap("workspace")
        public String workspace;

        public static GetPatrolConfigResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetPatrolConfigResponseBodyData self = new GetPatrolConfigResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetPatrolConfigResponseBodyData setConfigCreatedAt(Long configCreatedAt) {
            this.configCreatedAt = configCreatedAt;
            return this;
        }
        public Long getConfigCreatedAt() {
            return this.configCreatedAt;
        }

        public GetPatrolConfigResponseBodyData setConfigUpdatedAt(Long configUpdatedAt) {
            this.configUpdatedAt = configUpdatedAt;
            return this;
        }
        public Long getConfigUpdatedAt() {
            return this.configUpdatedAt;
        }

        public GetPatrolConfigResponseBodyData setCron(String cron) {
            this.cron = cron;
            return this;
        }
        public String getCron() {
            return this.cron;
        }

        public GetPatrolConfigResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetPatrolConfigResponseBodyData setNamespace(String namespace) {
            this.namespace = namespace;
            return this;
        }
        public String getNamespace() {
            return this.namespace;
        }

        public GetPatrolConfigResponseBodyData setNextPatrolAt(Long nextPatrolAt) {
            this.nextPatrolAt = nextPatrolAt;
            return this;
        }
        public Long getNextPatrolAt() {
            return this.nextPatrolAt;
        }

        public GetPatrolConfigResponseBodyData setScopeConfig(GetPatrolConfigResponseBodyDataScopeConfig scopeConfig) {
            this.scopeConfig = scopeConfig;
            return this;
        }
        public GetPatrolConfigResponseBodyDataScopeConfig getScopeConfig() {
            return this.scopeConfig;
        }

        public GetPatrolConfigResponseBodyData setScopeType(String scopeType) {
            this.scopeType = scopeType;
            return this;
        }
        public String getScopeType() {
            return this.scopeType;
        }

        public GetPatrolConfigResponseBodyData setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public GetPatrolConfigResponseBodyData setWorkspace(String workspace) {
            this.workspace = workspace;
            return this;
        }
        public String getWorkspace() {
            return this.workspace;
        }

    }

}
