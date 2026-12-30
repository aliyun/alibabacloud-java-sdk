// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.adb20211201.models;

import com.aliyun.tea.*;

public class ListLakeStoragesResponseBody extends TeaModel {
    /**
     * <p>The API status code or POP error code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The HTTP status code returned by the request. A status code of 200 indicates that the request was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("HttpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The array of returned example directories.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;Description&quot;:&quot;Sample lake storage&quot;}]</p>
     */
    @NameInMap("Items")
    public java.util.List<ListLakeStoragesResponseBodyItems> items;

    /**
     * <p>The additional information about the call result. Valid values:</p>
     * <ul>
     * <li><strong>Ok</strong>: The request was successful.                                </li>
     * <li>Specific error code: An exception occurred during the request.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The pagination token used when the total number of results exceeds MaxResults.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong>-964D-</strong></strong>-9D31-****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The precheck result. Valid values:</p>
     * <ul>
     * <li><strong>success</strong>: The check passed.</li>
     * <li><strong>false</strong>: The check failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("TotalCount")
    public Integer totalCount;

    public static ListLakeStoragesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListLakeStoragesResponseBody self = new ListLakeStoragesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListLakeStoragesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListLakeStoragesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListLakeStoragesResponseBody setItems(java.util.List<ListLakeStoragesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListLakeStoragesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListLakeStoragesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListLakeStoragesResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListLakeStoragesResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListLakeStoragesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListLakeStoragesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListLakeStoragesResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static class ListLakeStoragesResponseBodyItemsPermissions extends TeaModel {
        /**
         * <p>The account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        @NameInMap("Account")
        public String account;

        /**
         * <p>The read permission.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Read")
        public Boolean read;

        /**
         * <p>The account type.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOMER</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The write permission.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Write")
        public Boolean write;

        public static ListLakeStoragesResponseBodyItemsPermissions build(java.util.Map<String, ?> map) throws Exception {
            ListLakeStoragesResponseBodyItemsPermissions self = new ListLakeStoragesResponseBodyItemsPermissions();
            return TeaModel.build(map, self);
        }

        public ListLakeStoragesResponseBodyItemsPermissions setAccount(String account) {
            this.account = account;
            return this;
        }
        public String getAccount() {
            return this.account;
        }

        public ListLakeStoragesResponseBodyItemsPermissions setRead(Boolean read) {
            this.read = read;
            return this;
        }
        public Boolean getRead() {
            return this.read;
        }

        public ListLakeStoragesResponseBodyItemsPermissions setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListLakeStoragesResponseBodyItemsPermissions setWrite(Boolean write) {
            this.write = write;
            return this;
        }
        public Boolean getWrite() {
            return this.write;
        }

    }

    public static class ListLakeStoragesResponseBodyItems extends TeaModel {
        /**
         * <p>The creation time. The time is displayed in UTC in the ISO 8601 format (yyyy-MM-ddTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2021-04-01T09:50:18Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The creator UID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CreatorUid")
        public String creatorUid;

        /**
         * <p>The ADB instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-*******</p>
         */
        @NameInMap("DBClusterId")
        public String DBClusterId;

        /**
         * <p>The lake storage description.</p>
         * 
         * <strong>example:</strong>
         * <p>Create a role to run ROS StackGroups.</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The size of the data file.</p>
         * 
         * <strong>example:</strong>
         * <p>651</p>
         */
        @NameInMap("FileSize")
        public String fileSize;

        /**
         * <p>The unique identifier of the lake storage.</p>
         * 
         * <strong>example:</strong>
         * <p>adb-lake-cn-shanghai-11aa11a111</p>
         */
        @NameInMap("LakeStorageId")
        public String lakeStorageId;

        /**
         * <p>The operator UID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("OperatorUid")
        public String operatorUid;

        /**
         * <p>The owner UID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("OwnerUid")
        public String ownerUid;

        /**
         * <p>The lake storage permissions.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Account&quot;:&quot;1234567890123456&quot;,&quot;Read&quot;:true,&quot;Write&quot;:true}]</p>
         */
        @NameInMap("Permissions")
        public java.util.List<ListLakeStoragesResponseBodyItemsPermissions> permissions;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The number of databases and tables.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TableCount")
        public Integer tableCount;

        /**
         * <p>The total number of data rows.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TotalRows")
        public Long totalRows;

        /**
         * <p>The total storage capacity.</p>
         * 
         * <strong>example:</strong>
         * <p>111333</p>
         */
        @NameInMap("TotalStorage")
        public String totalStorage;

        /**
         * <p>The update time. The time is displayed in UTC in the ISO 8601 format (yyyy-MM-ddTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2024-03-15T02:24:32</p>
         */
        @NameInMap("UpdateTime")
        public String updateTime;

        public static ListLakeStoragesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListLakeStoragesResponseBodyItems self = new ListLakeStoragesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListLakeStoragesResponseBodyItems setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public ListLakeStoragesResponseBodyItems setCreatorUid(String creatorUid) {
            this.creatorUid = creatorUid;
            return this;
        }
        public String getCreatorUid() {
            return this.creatorUid;
        }

        public ListLakeStoragesResponseBodyItems setDBClusterId(String DBClusterId) {
            this.DBClusterId = DBClusterId;
            return this;
        }
        public String getDBClusterId() {
            return this.DBClusterId;
        }

        public ListLakeStoragesResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListLakeStoragesResponseBodyItems setFileSize(String fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public String getFileSize() {
            return this.fileSize;
        }

        public ListLakeStoragesResponseBodyItems setLakeStorageId(String lakeStorageId) {
            this.lakeStorageId = lakeStorageId;
            return this;
        }
        public String getLakeStorageId() {
            return this.lakeStorageId;
        }

        public ListLakeStoragesResponseBodyItems setOperatorUid(String operatorUid) {
            this.operatorUid = operatorUid;
            return this;
        }
        public String getOperatorUid() {
            return this.operatorUid;
        }

        public ListLakeStoragesResponseBodyItems setOwnerUid(String ownerUid) {
            this.ownerUid = ownerUid;
            return this;
        }
        public String getOwnerUid() {
            return this.ownerUid;
        }

        public ListLakeStoragesResponseBodyItems setPermissions(java.util.List<ListLakeStoragesResponseBodyItemsPermissions> permissions) {
            this.permissions = permissions;
            return this;
        }
        public java.util.List<ListLakeStoragesResponseBodyItemsPermissions> getPermissions() {
            return this.permissions;
        }

        public ListLakeStoragesResponseBodyItems setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListLakeStoragesResponseBodyItems setTableCount(Integer tableCount) {
            this.tableCount = tableCount;
            return this;
        }
        public Integer getTableCount() {
            return this.tableCount;
        }

        public ListLakeStoragesResponseBodyItems setTotalRows(Long totalRows) {
            this.totalRows = totalRows;
            return this;
        }
        public Long getTotalRows() {
            return this.totalRows;
        }

        public ListLakeStoragesResponseBodyItems setTotalStorage(String totalStorage) {
            this.totalStorage = totalStorage;
            return this;
        }
        public String getTotalStorage() {
            return this.totalStorage;
        }

        public ListLakeStoragesResponseBodyItems setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

    }

}
