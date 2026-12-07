// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateWorkspaceCrossAccountAcrConfigResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The saved cross-account ACR configuration for the workspace.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData data;

    /**
     * <p>The HTTP status code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The response message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-1234-1234-123456789012</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateWorkspaceCrossAccountAcrConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateWorkspaceCrossAccountAcrConfigResponseBody self = new UpdateWorkspaceCrossAccountAcrConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setData(UpdateWorkspaceCrossAccountAcrConfigResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData getData() {
        return this.data;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateWorkspaceCrossAccountAcrConfigResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateWorkspaceCrossAccountAcrConfigResponseBodyData extends TeaModel {
        /**
         * <p>The ACR Enterprise instance ID of the account that owns the image. The instance is in the same region as the current workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The ACR instance name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Production image instance</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The RAM pull role ARN of the account that owns the image. The role must trust agentcore.aliyuncs.com and have permissions to query the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        @NameInMap("pullRoleArn")
        public String pullRoleArn;

        /**
         * <p>The number of agents in the current workspace that use this instance in at least one running version. The count is deduplicated by agentId and includes agents with direct pulls and cache enabled.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("relatedAgentCount")
        public Long relatedAgentCount;

        public static UpdateWorkspaceCrossAccountAcrConfigResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateWorkspaceCrossAccountAcrConfigResponseBodyData self = new UpdateWorkspaceCrossAccountAcrConfigResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public UpdateWorkspaceCrossAccountAcrConfigResponseBodyData setRelatedAgentCount(Long relatedAgentCount) {
            this.relatedAgentCount = relatedAgentCount;
            return this;
        }
        public Long getRelatedAgentCount() {
            return this.relatedAgentCount;
        }

    }

}
