// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDataPermissionGranularityRowsResponseBody extends TeaModel {
    /**
     * <p>The actual number of authorization rows deleted from the managed authorization table in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DeletedCount")
    public Integer deletedCount;

    /**
     * <p>The unique identifier of the permission granularity corresponding to this deletion.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>The unique identifier of the request, which is used to associate the request with server logs.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success. If the request fails, an error response is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of remaining authorization rows in the managed authorization table after this deletion.</p>
     * 
     * <strong>example:</strong>
     * <p>23</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static DeleteDataPermissionGranularityRowsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteDataPermissionGranularityRowsResponseBody self = new DeleteDataPermissionGranularityRowsResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteDataPermissionGranularityRowsResponseBody setDeletedCount(Integer deletedCount) {
        this.deletedCount = deletedCount;
        return this;
    }
    public Integer getDeletedCount() {
        return this.deletedCount;
    }

    public DeleteDataPermissionGranularityRowsResponseBody setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public DeleteDataPermissionGranularityRowsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteDataPermissionGranularityRowsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DeleteDataPermissionGranularityRowsResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

}
