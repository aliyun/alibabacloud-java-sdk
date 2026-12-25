// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class MountTableToCategoryResponseBody extends TeaModel {
    /**
     * <p>The mount result.</p>
     */
    @NameInMap("Data")
    public MountTableToCategoryResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>UnknownError</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>0C1CB646-1DE4-4AD0-B4A4-7D47DD52E931</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.</li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static MountTableToCategoryResponseBody build(java.util.Map<String, ?> map) throws Exception {
        MountTableToCategoryResponseBody self = new MountTableToCategoryResponseBody();
        return TeaModel.build(map, self);
    }

    public MountTableToCategoryResponseBody setData(MountTableToCategoryResponseBodyData data) {
        this.data = data;
        return this;
    }
    public MountTableToCategoryResponseBodyData getData() {
        return this.data;
    }

    public MountTableToCategoryResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public MountTableToCategoryResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public MountTableToCategoryResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public MountTableToCategoryResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class MountTableToCategoryResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the category to which the table is finally mounted. This parameter is empty if the table is only unmounted and no category parameters are specified.</p>
         * 
         * <strong>example:</strong>
         * <p>FC-0F46B2A2E4FA22AF</p>
         */
        @NameInMap("CategoryId")
        public Long categoryId;

        /**
         * <p>Indicates whether a new mount relationship is created. A value of false indicates that the relationship between the table and the target category already exists.</p>
         */
        @NameInMap("NewlyMounted")
        public Boolean newlyMounted;

        /**
         * <p>The IDs of the original categories from which the table is unmounted in this request. Under single-mount semantics, mounting the table to a new category automatically unmounts it from the old categories.</p>
         */
        @NameInMap("RemovedCategoryIds")
        public java.util.List<Long> removedCategoryIds;

        /**
         * <p>The table ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1760934XXX</p>
         */
        @NameInMap("TableId")
        public Long tableId;

        public static MountTableToCategoryResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            MountTableToCategoryResponseBodyData self = new MountTableToCategoryResponseBodyData();
            return TeaModel.build(map, self);
        }

        public MountTableToCategoryResponseBodyData setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }
        public Long getCategoryId() {
            return this.categoryId;
        }

        public MountTableToCategoryResponseBodyData setNewlyMounted(Boolean newlyMounted) {
            this.newlyMounted = newlyMounted;
            return this;
        }
        public Boolean getNewlyMounted() {
            return this.newlyMounted;
        }

        public MountTableToCategoryResponseBodyData setRemovedCategoryIds(java.util.List<Long> removedCategoryIds) {
            this.removedCategoryIds = removedCategoryIds;
            return this;
        }
        public java.util.List<Long> getRemovedCategoryIds() {
            return this.removedCategoryIds;
        }

        public MountTableToCategoryResponseBodyData setTableId(Long tableId) {
            this.tableId = tableId;
            return this;
        }
        public Long getTableId() {
            return this.tableId;
        }

    }

}
