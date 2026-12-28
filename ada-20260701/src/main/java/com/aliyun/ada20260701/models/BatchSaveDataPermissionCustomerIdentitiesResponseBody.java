// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class BatchSaveDataPermissionCustomerIdentitiesResponseBody extends TeaModel {
    /**
     * <p>The cleared count. The number of records for which the existing binding relationship was cleared in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ClearedCount")
    public Integer clearedCount;

    /**
     * <p>The request ID. The unique identifier of the request, used to correlate the request with server logs.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The database synchronization result. The execution receipt for synchronizing the data to the managed identity mapping table of the current database after writing.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Synced&quot;:true,&quot;EngineUser&quot;:&quot;ada_u_01j8example001&quot;,&quot;Error&quot;:&quot;&quot;}</p>
     */
    @NameInMap("SyncResult")
    public BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult syncResult;

    /**
     * <p>The unchanged count. The number of records that were skipped because the target value was the same as the original value in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("UnchangedCount")
    public Integer unchangedCount;

    /**
     * <p>The updated count. The number of records for which the business system user ID was added or updated in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("UpdatedCount")
    public Integer updatedCount;

    public static BatchSaveDataPermissionCustomerIdentitiesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchSaveDataPermissionCustomerIdentitiesResponseBody self = new BatchSaveDataPermissionCustomerIdentitiesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setClearedCount(Integer clearedCount) {
        this.clearedCount = clearedCount;
        return this;
    }
    public Integer getClearedCount() {
        return this.clearedCount;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setSyncResult(BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult syncResult) {
        this.syncResult = syncResult;
        return this;
    }
    public BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult getSyncResult() {
        return this.syncResult;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setUnchangedCount(Integer unchangedCount) {
        this.unchangedCount = unchangedCount;
        return this;
    }
    public Integer getUnchangedCount() {
        return this.unchangedCount;
    }

    public BatchSaveDataPermissionCustomerIdentitiesResponseBody setUpdatedCount(Integer updatedCount) {
        this.updatedCount = updatedCount;
        return this;
    }
    public Integer getUpdatedCount() {
        return this.updatedCount;
    }

    public static class BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult extends TeaModel {
        /**
         * <p>The database execution account. The name of the database execution account involved in this synchronization. This can be an empty string during batch synchronization.</p>
         * 
         * <strong>example:</strong>
         * <p>ada_u_01j8example001</p>
         */
        @NameInMap("EngineUser")
        public String engineUser;

        /**
         * <p>The synchronization failure summary. The desensitized diagnostic summary when synchronization fails. This is an empty string when synchronization is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>connection timeout</p>
         */
        @NameInMap("Error")
        public String error;

        /**
         * <p>Indicates whether the data was successfully synchronized to the managed identity mapping table of the current database.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Synced")
        public Boolean synced;

        public static BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult build(java.util.Map<String, ?> map) throws Exception {
            BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult self = new BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult();
            return TeaModel.build(map, self);
        }

        public BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult setEngineUser(String engineUser) {
            this.engineUser = engineUser;
            return this;
        }
        public String getEngineUser() {
            return this.engineUser;
        }

        public BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult setError(String error) {
            this.error = error;
            return this;
        }
        public String getError() {
            return this.error;
        }

        public BatchSaveDataPermissionCustomerIdentitiesResponseBodySyncResult setSynced(Boolean synced) {
            this.synced = synced;
            return this;
        }
        public Boolean getSynced() {
            return this.synced;
        }

    }

}
