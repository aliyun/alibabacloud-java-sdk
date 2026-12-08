// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DescribeModelOperatorApiKeyResponseBody extends TeaModel {
    /**
     * <p>The plaintext API key. This field is returned only when Status is Running.</p>
     * 
     * <strong>example:</strong>
     * <p>QEDGOTAJOG</p>
     */
    @NameInMap("ApiKey")
    public String apiKey;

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
     * <p>The endpoint of the model operator service. This field is returned only when Status is Running.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://xxxx">https://xxxx</a></p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the API key. Valid values:</p>
     * <ul>
     * <li>Creating: The API key is being created.</li>
     * <li>Running: The API key is running.</li>
     * <li>Locked: The API key is locked and cannot be used to call the model operator service.</li>
     * <li>Deleting: The API key is being deleted. You can still query it by calling this operation, but it is no longer displayed in the results of ListModelOperatorApiKeys.</li>
     * </ul>
     * <p>The plaintext API key and endpoint are returned only when Status is Running. After the deletion is complete, this operation returns a resource not found error. The status indicates the processing result of the control plane. A short propagation delay may occur before the status takes effect on the data plane.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("Status")
    public String status;

    public static DescribeModelOperatorApiKeyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeModelOperatorApiKeyResponseBody self = new DescribeModelOperatorApiKeyResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeModelOperatorApiKeyResponseBody setApiKey(String apiKey) {
        this.apiKey = apiKey;
        return this;
    }
    public String getApiKey() {
        return this.apiKey;
    }

    public DescribeModelOperatorApiKeyResponseBody setApiKeyId(Integer apiKeyId) {
        this.apiKeyId = apiKeyId;
        return this;
    }
    public Integer getApiKeyId() {
        return this.apiKeyId;
    }

    public DescribeModelOperatorApiKeyResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeModelOperatorApiKeyResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeModelOperatorApiKeyResponseBody setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public DescribeModelOperatorApiKeyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeModelOperatorApiKeyResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
