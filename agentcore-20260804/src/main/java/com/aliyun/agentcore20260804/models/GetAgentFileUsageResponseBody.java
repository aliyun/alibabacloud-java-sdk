// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFileUsageResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of querying the file space usage of the agent.</p>
     */
    @NameInMap("data")
    public GetAgentFileUsageResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the call.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to locate the call record.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetAgentFileUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFileUsageResponseBody self = new GetAgentFileUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentFileUsageResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAgentFileUsageResponseBody setData(GetAgentFileUsageResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentFileUsageResponseBodyData getData() {
        return this.data;
    }

    public GetAgentFileUsageResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetAgentFileUsageResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAgentFileUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAgentFileUsageResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAgentFileUsageResponseBodyData extends TeaModel {
        /**
         * <p>The list of operations allowed under the current capacity and availability state.</p>
         */
        @NameInMap("allowedActions")
        public java.util.List<String> allowedActions;

        /**
         * <p>The number of available bytes for the current agent after deducting the total used and reserved bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>2000000000</p>
         */
        @NameInMap("availableBytes")
        public Long availableBytes;

        /**
         * <p>The time when the capacity was last successfully checked, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T01:00:00Z</p>
         */
        @NameInMap("lastCheckedAt")
        public String lastCheckedAt;

        /**
         * <p>The byte limit shared by the current agent.</p>
         * 
         * <strong>example:</strong>
         * <p>10000000000</p>
         */
        @NameInMap("limitBytes")
        public Long limitBytes;

        /**
         * <p>The URL of the storage management page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://console.example.invalid/storage">https://console.example.invalid/storage</a></p>
         */
        @NameInMap("manageUrl")
        public String manageUrl;

        /**
         * <p>The identifier of the capacity recheck, which can be used to match the recheck in subsequent usage queries.</p>
         * 
         * <strong>example:</strong>
         * <p>r1</p>
         */
        @NameInMap("refreshId")
        public String refreshId;

        /**
         * <p>The state of the latest capacity recheck.</p>
         * 
         * <strong>example:</strong>
         * <p>IDLE</p>
         */
        @NameInMap("refreshState")
        public String refreshState;

        /**
         * <p>The total number of reserved bytes across all file spaces of the current agent.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("reservedBytes")
        public Long reservedBytes;

        /**
         * <p>The number of bytes used in the currently selected space. This field is empty if the value is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("scopeUsedBytes")
        public Long scopeUsedBytes;

        /**
         * <p>The capacity availability state of the current agent.</p>
         * 
         * <strong>example:</strong>
         * <p>NEAR</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The storage mode of the file space.</p>
         * 
         * <strong>example:</strong>
         * <p>PLATFORM</p>
         */
        @NameInMap("storageMode")
        public String storageMode;

        /**
         * <p>The total number of bytes used across all file spaces of the current agent.</p>
         * 
         * <strong>example:</strong>
         * <p>8000000000</p>
         */
        @NameInMap("usedBytes")
        public Long usedBytes;

        public static GetAgentFileUsageResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentFileUsageResponseBodyData self = new GetAgentFileUsageResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentFileUsageResponseBodyData setAllowedActions(java.util.List<String> allowedActions) {
            this.allowedActions = allowedActions;
            return this;
        }
        public java.util.List<String> getAllowedActions() {
            return this.allowedActions;
        }

        public GetAgentFileUsageResponseBodyData setAvailableBytes(Long availableBytes) {
            this.availableBytes = availableBytes;
            return this;
        }
        public Long getAvailableBytes() {
            return this.availableBytes;
        }

        public GetAgentFileUsageResponseBodyData setLastCheckedAt(String lastCheckedAt) {
            this.lastCheckedAt = lastCheckedAt;
            return this;
        }
        public String getLastCheckedAt() {
            return this.lastCheckedAt;
        }

        public GetAgentFileUsageResponseBodyData setLimitBytes(Long limitBytes) {
            this.limitBytes = limitBytes;
            return this;
        }
        public Long getLimitBytes() {
            return this.limitBytes;
        }

        public GetAgentFileUsageResponseBodyData setManageUrl(String manageUrl) {
            this.manageUrl = manageUrl;
            return this;
        }
        public String getManageUrl() {
            return this.manageUrl;
        }

        public GetAgentFileUsageResponseBodyData setRefreshId(String refreshId) {
            this.refreshId = refreshId;
            return this;
        }
        public String getRefreshId() {
            return this.refreshId;
        }

        public GetAgentFileUsageResponseBodyData setRefreshState(String refreshState) {
            this.refreshState = refreshState;
            return this;
        }
        public String getRefreshState() {
            return this.refreshState;
        }

        public GetAgentFileUsageResponseBodyData setReservedBytes(Long reservedBytes) {
            this.reservedBytes = reservedBytes;
            return this;
        }
        public Long getReservedBytes() {
            return this.reservedBytes;
        }

        public GetAgentFileUsageResponseBodyData setScopeUsedBytes(Long scopeUsedBytes) {
            this.scopeUsedBytes = scopeUsedBytes;
            return this;
        }
        public Long getScopeUsedBytes() {
            return this.scopeUsedBytes;
        }

        public GetAgentFileUsageResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public GetAgentFileUsageResponseBodyData setStorageMode(String storageMode) {
            this.storageMode = storageMode;
            return this;
        }
        public String getStorageMode() {
            return this.storageMode;
        }

        public GetAgentFileUsageResponseBodyData setUsedBytes(Long usedBytes) {
            this.usedBytes = usedBytes;
            return this;
        }
        public Long getUsedBytes() {
            return this.usedBytes;
        }

    }

}
