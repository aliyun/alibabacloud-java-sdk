// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ReplaceDataPermissionUserGranularityRowsResponseBody extends TeaModel {
    /**
     * <p>The number of authorization rows added in this overwrite operation compared to the original set.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AddedCount")
    public Integer addedCount;

    /**
     * <p>The number of authorization rows for the user at this granularity after the overwrite operation.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CurrentRowCount")
    public Integer currentRowCount;

    /**
     * <p>The ID of the business system user corresponding to this overwrite operation.</p>
     * 
     * <strong>example:</strong>
     * <p>emp_001</p>
     */
    @NameInMap("CustomerUserId")
    public String customerUserId;

    /**
     * <p>The unique identifier of the permission granularity corresponding to this overwrite operation.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>The number of authorization rows for the user at this granularity before the overwrite operation.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PreviousRowCount")
    public Integer previousRowCount;

    /**
     * <p>The number of authorization rows removed in this overwrite operation compared to the original set.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("RemovedCount")
    public Integer removedCount;

    /**
     * <p>The unique identifier of the request. It is used to associate the request with server logs.</p>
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

    public static ReplaceDataPermissionUserGranularityRowsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ReplaceDataPermissionUserGranularityRowsResponseBody self = new ReplaceDataPermissionUserGranularityRowsResponseBody();
        return TeaModel.build(map, self);
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setAddedCount(Integer addedCount) {
        this.addedCount = addedCount;
        return this;
    }
    public Integer getAddedCount() {
        return this.addedCount;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setCurrentRowCount(Integer currentRowCount) {
        this.currentRowCount = currentRowCount;
        return this;
    }
    public Integer getCurrentRowCount() {
        return this.currentRowCount;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setCustomerUserId(String customerUserId) {
        this.customerUserId = customerUserId;
        return this;
    }
    public String getCustomerUserId() {
        return this.customerUserId;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setPreviousRowCount(Integer previousRowCount) {
        this.previousRowCount = previousRowCount;
        return this;
    }
    public Integer getPreviousRowCount() {
        return this.previousRowCount;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setRemovedCount(Integer removedCount) {
        this.removedCount = removedCount;
        return this;
    }
    public Integer getRemovedCount() {
        return this.removedCount;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ReplaceDataPermissionUserGranularityRowsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
