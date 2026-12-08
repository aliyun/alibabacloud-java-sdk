// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class ListModelOperatorApiKeysResponseBody extends TeaModel {
    /**
     * <p>The list of API keys for which no deletion request has been initiated. After a deletion request is accepted, the key no longer appears in this list.</p>
     */
    @NameInMap("ApiKeys")
    public java.util.List<ListModelOperatorApiKeysResponseBodyApiKeys> apiKeys;

    /**
     * <p>The current page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageRecordCount")
    public Integer pageRecordCount;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of entries.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("TotalRecordCount")
    public Integer totalRecordCount;

    public static ListModelOperatorApiKeysResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListModelOperatorApiKeysResponseBody self = new ListModelOperatorApiKeysResponseBody();
        return TeaModel.build(map, self);
    }

    public ListModelOperatorApiKeysResponseBody setApiKeys(java.util.List<ListModelOperatorApiKeysResponseBodyApiKeys> apiKeys) {
        this.apiKeys = apiKeys;
        return this;
    }
    public java.util.List<ListModelOperatorApiKeysResponseBodyApiKeys> getApiKeys() {
        return this.apiKeys;
    }

    public ListModelOperatorApiKeysResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListModelOperatorApiKeysResponseBody setPageRecordCount(Integer pageRecordCount) {
        this.pageRecordCount = pageRecordCount;
        return this;
    }
    public Integer getPageRecordCount() {
        return this.pageRecordCount;
    }

    public ListModelOperatorApiKeysResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListModelOperatorApiKeysResponseBody setTotalRecordCount(Integer totalRecordCount) {
        this.totalRecordCount = totalRecordCount;
        return this;
    }
    public Integer getTotalRecordCount() {
        return this.totalRecordCount;
    }

    public static class ListModelOperatorApiKeysResponseBodyApiKeys extends TeaModel {
        /**
         * <p>The API key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ApiKeyId")
        public Integer apiKeyId;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-06-01T00:00:00Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test-apikey</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The complete HTTP(S) endpoint for calling the model operator service. This field is returned only when Status is Running. This field is not returned for other statuses. The list operation does not return the plaintext API key. To obtain the plaintext API key, call DescribeModelOperatorApiKey.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://xxxx">https://xxxx</a></p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The status of the API key. The statuses returned in the list include:</p>
         * <ul>
         * <li>Creating: The API key is being created.</li>
         * <li>Running: The API key is running.</li>
         * <li>Locked: The API key is locked and cannot be used to call the model operator service. This status may also be displayed when the API key is being locked or unlocked.</li>
         * </ul>
         * <p>API keys for which a deletion request has been accepted no longer appear in the list. You can call DescribeModelOperatorApiKey to query the Deleting status. After the cleanup is complete, a detail query returns a resource not found error. The status indicates the processing result on the control plane. A short propagation delay may occur before the status takes effect on the data plane.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("Status")
        public String status;

        public static ListModelOperatorApiKeysResponseBodyApiKeys build(java.util.Map<String, ?> map) throws Exception {
            ListModelOperatorApiKeysResponseBodyApiKeys self = new ListModelOperatorApiKeysResponseBodyApiKeys();
            return TeaModel.build(map, self);
        }

        public ListModelOperatorApiKeysResponseBodyApiKeys setApiKeyId(Integer apiKeyId) {
            this.apiKeyId = apiKeyId;
            return this;
        }
        public Integer getApiKeyId() {
            return this.apiKeyId;
        }

        public ListModelOperatorApiKeysResponseBodyApiKeys setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListModelOperatorApiKeysResponseBodyApiKeys setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListModelOperatorApiKeysResponseBodyApiKeys setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public ListModelOperatorApiKeysResponseBodyApiKeys setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}
