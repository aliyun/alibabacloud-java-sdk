// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ClearCategoryMountedTablesResponseBody extends TeaModel {
    /**
     * <p>The clearing results.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ClearCategoryMountedTablesResponseBodyData data;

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

    public static ClearCategoryMountedTablesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ClearCategoryMountedTablesResponseBody self = new ClearCategoryMountedTablesResponseBody();
        return TeaModel.build(map, self);
    }

    public ClearCategoryMountedTablesResponseBody setData(ClearCategoryMountedTablesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ClearCategoryMountedTablesResponseBodyData getData() {
        return this.data;
    }

    public ClearCategoryMountedTablesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ClearCategoryMountedTablesResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ClearCategoryMountedTablesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ClearCategoryMountedTablesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ClearCategoryMountedTablesResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the cleared category.</p>
         * 
         * <strong>example:</strong>
         * <p>FC-0F46B2A2E4FA22AF</p>
         */
        @NameInMap("CategoryId")
        public Long categoryId;

        /**
         * <p>The name of the cleared category.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample category</p>
         */
        @NameInMap("CategoryName")
        public String categoryName;

        /**
         * <p>The number of mount relationships cleared. If DryRun is set to true, this value indicates the number of mount relationships that will be cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ClearedRelationCount")
        public Integer clearedRelationCount;

        /**
         * <p>The number of affected tables after deduplication.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ClearedTableCount")
        public Integer clearedTableCount;

        /**
         * <p>The sample IDs of the affected tables. A maximum of 200 IDs are returned.</p>
         */
        @NameInMap("ClearedTableIds")
        public java.util.List<Long> clearedTableIds;

        /**
         * <p>Indicates whether the dry run mode is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        @NameInMap("DryRun")
        public Boolean dryRun;

        /**
         * <p>The number of categories scanned in this operation, including the specified category and all its descendant categories.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ScannedCategoryCount")
        public Integer scannedCategoryCount;

        public static ClearCategoryMountedTablesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ClearCategoryMountedTablesResponseBodyData self = new ClearCategoryMountedTablesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ClearCategoryMountedTablesResponseBodyData setCategoryId(Long categoryId) {
            this.categoryId = categoryId;
            return this;
        }
        public Long getCategoryId() {
            return this.categoryId;
        }

        public ClearCategoryMountedTablesResponseBodyData setCategoryName(String categoryName) {
            this.categoryName = categoryName;
            return this;
        }
        public String getCategoryName() {
            return this.categoryName;
        }

        public ClearCategoryMountedTablesResponseBodyData setClearedRelationCount(Integer clearedRelationCount) {
            this.clearedRelationCount = clearedRelationCount;
            return this;
        }
        public Integer getClearedRelationCount() {
            return this.clearedRelationCount;
        }

        public ClearCategoryMountedTablesResponseBodyData setClearedTableCount(Integer clearedTableCount) {
            this.clearedTableCount = clearedTableCount;
            return this;
        }
        public Integer getClearedTableCount() {
            return this.clearedTableCount;
        }

        public ClearCategoryMountedTablesResponseBodyData setClearedTableIds(java.util.List<Long> clearedTableIds) {
            this.clearedTableIds = clearedTableIds;
            return this;
        }
        public java.util.List<Long> getClearedTableIds() {
            return this.clearedTableIds;
        }

        public ClearCategoryMountedTablesResponseBodyData setDryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }
        public Boolean getDryRun() {
            return this.dryRun;
        }

        public ClearCategoryMountedTablesResponseBodyData setScannedCategoryCount(Integer scannedCategoryCount) {
            this.scannedCategoryCount = scannedCategoryCount;
            return this;
        }
        public Integer getScannedCategoryCount() {
            return this.scannedCategoryCount;
        }

    }

}
