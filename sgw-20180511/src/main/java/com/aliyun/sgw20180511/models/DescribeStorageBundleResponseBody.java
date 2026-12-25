// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeStorageBundleResponseBody extends TeaModel {
    /**
     * <p>The region where the gateway cluster is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("BackendBucketRegionId")
    public String backendBucketRegionId;

    /**
     * <p>The status code. A status code of 200 indicates that the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The UNIX timestamp when the gateway cluster was created. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1657706998</p>
     */
    @NameInMap("CreatedTime")
    public Long createdTime;

    /**
     * <p>The description of the gateway cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>Test cluster</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The message that is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The name of the gateway cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>sdfa***</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>736C7733-FCED-4AFB-8407-C325F210CE03</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the gateway cluster.</p>
     * 
     * <strong>example:</strong>
     * <p>sb-000dt67z4ijqfocpy***</p>
     */
    @NameInMap("StorageBundleId")
    public String storageBundleId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DescribeStorageBundleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeStorageBundleResponseBody self = new DescribeStorageBundleResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeStorageBundleResponseBody setBackendBucketRegionId(String backendBucketRegionId) {
        this.backendBucketRegionId = backendBucketRegionId;
        return this;
    }
    public String getBackendBucketRegionId() {
        return this.backendBucketRegionId;
    }

    public DescribeStorageBundleResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeStorageBundleResponseBody setCreatedTime(Long createdTime) {
        this.createdTime = createdTime;
        return this;
    }
    public Long getCreatedTime() {
        return this.createdTime;
    }

    public DescribeStorageBundleResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public DescribeStorageBundleResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeStorageBundleResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public DescribeStorageBundleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeStorageBundleResponseBody setStorageBundleId(String storageBundleId) {
        this.storageBundleId = storageBundleId;
        return this;
    }
    public String getStorageBundleId() {
        return this.storageBundleId;
    }

    public DescribeStorageBundleResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
