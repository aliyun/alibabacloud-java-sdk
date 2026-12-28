// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class UpsertDataPermissionGranularityRowsResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the permission granularity corresponding to this write operation.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>The unique identifier of the request. It is used to associate the request with server logs.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates a successful response. If the request fails, an error response is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of authorization data rows in the managed authorization table after this write operation is completed.</p>
     * 
     * <strong>example:</strong>
     * <p>25</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    /**
     * <p>The number of authorization data rows that are successfully inserted or updated in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("UpsertedCount")
    public Integer upsertedCount;

    public static UpsertDataPermissionGranularityRowsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpsertDataPermissionGranularityRowsResponseBody self = new UpsertDataPermissionGranularityRowsResponseBody();
        return TeaModel.build(map, self);
    }

    public UpsertDataPermissionGranularityRowsResponseBody setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public UpsertDataPermissionGranularityRowsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpsertDataPermissionGranularityRowsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public UpsertDataPermissionGranularityRowsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public UpsertDataPermissionGranularityRowsResponseBody setUpsertedCount(Integer upsertedCount) {
        this.upsertedCount = upsertedCount;
        return this;
    }
    public Integer getUpsertedCount() {
        return this.upsertedCount;
    }

}
