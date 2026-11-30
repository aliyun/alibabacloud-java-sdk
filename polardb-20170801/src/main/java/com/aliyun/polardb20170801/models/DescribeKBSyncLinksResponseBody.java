// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class DescribeKBSyncLinksResponseBody extends TeaModel {
    /**
     * <p>The list of synchronization links.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("Items")
    public java.util.List<DescribeKBSyncLinksResponseBodyItems> items;

    /**
     * <p>The current page number of the returned results.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page in the current returned results.</p>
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
     * <p>EB07CFF0-D8A4-5C76-AED7-D00E26FC2***</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of synchronization links that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("TotalRecordCount")
    public Integer totalRecordCount;

    public static DescribeKBSyncLinksResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeKBSyncLinksResponseBody self = new DescribeKBSyncLinksResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeKBSyncLinksResponseBody setItems(java.util.List<DescribeKBSyncLinksResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<DescribeKBSyncLinksResponseBodyItems> getItems() {
        return this.items;
    }

    public DescribeKBSyncLinksResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeKBSyncLinksResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeKBSyncLinksResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeKBSyncLinksResponseBody setTotalRecordCount(Integer totalRecordCount) {
        this.totalRecordCount = totalRecordCount;
        return this;
    }
    public Integer getTotalRecordCount() {
        return this.totalRecordCount;
    }

    public static class DescribeKBSyncLinksResponseBodyItems extends TeaModel {
        /**
         * <p>The client identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>cli_xxxxxxbe8</p>
         */
        @NameInMap("ClientId")
        public String clientId;

        /**
         * <p>The creation time.</p>
         * <p>The time follows the ISO 8601 standard in UTC (format: YYYY-MM-DDTHH:mm:ssZ).</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-11T09:55:19Z</p>
         */
        @NameInMap("CreationTime")
        public String creationTime;

        /**
         * <p>The description of the synchronization link.</p>
         * 
         * <strong>example:</strong>
         * <p>testDesc</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The source channel of the synchronization link.</p>
         * 
         * <strong>example:</strong>
         * <p>FEISHU</p>
         */
        @NameInMap("ImPlatform")
        public String imPlatform;

        /**
         * <p>The ID of the synchronization link.</p>
         * 
         * <strong>example:</strong>
         * <p>pkbl-xxxxx</p>
         */
        @NameInMap("LinkId")
        public String linkId;

        /**
         * <p>The name of the synchronization link.</p>
         * 
         * <strong>example:</strong>
         * <p>testName</p>
         */
        @NameInMap("LinkName")
        public String linkName;

        /**
         * <p>The address of the synchronization source directory.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.feishu.cn/wiki/space/xxxxxx">https://example.feishu.cn/wiki/space/xxxxxx</a></p>
         */
        @NameInMap("SourceDir")
        public String sourceDir;

        /**
         * <p>The data source type. Valid values: OSS, DINGTALK, FEISHU, SHAREPOINT, and DINGTALK_MINUTES. DINGTALK_MINUTES indicates an independent source for DingTalk AI Minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>DINGTALK_MINUTES</p>
         */
        @NameInMap("SourceType")
        public String sourceType;

        /**
         * <p>The synchronization interval. Unit: minutes.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("SyncIntervalMinutes")
        public Integer syncIntervalMinutes;

        /**
         * <p>The synchronization status. Valid values:</p>
         * <ul>
         * <li>CREATING</li>
         * <li>RUNNING</li>
         * <li>PAUSED</li>
         * <li>DELETING</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("SyncStatus")
        public String syncStatus;

        public static DescribeKBSyncLinksResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            DescribeKBSyncLinksResponseBodyItems self = new DescribeKBSyncLinksResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public DescribeKBSyncLinksResponseBodyItems setClientId(String clientId) {
            this.clientId = clientId;
            return this;
        }
        public String getClientId() {
            return this.clientId;
        }

        public DescribeKBSyncLinksResponseBodyItems setCreationTime(String creationTime) {
            this.creationTime = creationTime;
            return this;
        }
        public String getCreationTime() {
            return this.creationTime;
        }

        public DescribeKBSyncLinksResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public DescribeKBSyncLinksResponseBodyItems setImPlatform(String imPlatform) {
            this.imPlatform = imPlatform;
            return this;
        }
        public String getImPlatform() {
            return this.imPlatform;
        }

        public DescribeKBSyncLinksResponseBodyItems setLinkId(String linkId) {
            this.linkId = linkId;
            return this;
        }
        public String getLinkId() {
            return this.linkId;
        }

        public DescribeKBSyncLinksResponseBodyItems setLinkName(String linkName) {
            this.linkName = linkName;
            return this;
        }
        public String getLinkName() {
            return this.linkName;
        }

        public DescribeKBSyncLinksResponseBodyItems setSourceDir(String sourceDir) {
            this.sourceDir = sourceDir;
            return this;
        }
        public String getSourceDir() {
            return this.sourceDir;
        }

        public DescribeKBSyncLinksResponseBodyItems setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public DescribeKBSyncLinksResponseBodyItems setSyncIntervalMinutes(Integer syncIntervalMinutes) {
            this.syncIntervalMinutes = syncIntervalMinutes;
            return this;
        }
        public Integer getSyncIntervalMinutes() {
            return this.syncIntervalMinutes;
        }

        public DescribeKBSyncLinksResponseBodyItems setSyncStatus(String syncStatus) {
            this.syncStatus = syncStatus;
            return this;
        }
        public String getSyncStatus() {
            return this.syncStatus;
        }

    }

}
