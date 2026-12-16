// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestChangesResponseBody extends TeaModel {
    /**
     * <p>The paging information.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("PagingInfo")
    public ListGitMergeRequestChangesResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGitMergeRequestChangesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestChangesResponseBody self = new ListGitMergeRequestChangesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestChangesResponseBody setPagingInfo(ListGitMergeRequestChangesResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListGitMergeRequestChangesResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListGitMergeRequestChangesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGitMergeRequestChangesResponseBodyPagingInfoChanges extends TeaModel {
        /**
         * <p>The node command.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Command")
        public String command;

        /**
         * <p>The logical identifier of the object.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("LogicalName")
        public String logicalName;

        /**
         * <p>The object name after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The UUID of the object. This parameter may be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ObjectId")
        public String objectId;

        /**
         * <p>The operation type. Valid values: Add, Modify, Delete, and Rename.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("OpType")
        public String opType;

        /**
         * <p>The original object name.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("OriginalName")
        public String originalName;

        /**
         * <p>The original path.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("OriginalPath")
        public String originalPath;

        /**
         * <p>The path after the change.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The root directory of the scenario to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("RootDirectory")
        public String rootDirectory;

        public static ListGitMergeRequestChangesResponseBodyPagingInfoChanges build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestChangesResponseBodyPagingInfoChanges self = new ListGitMergeRequestChangesResponseBodyPagingInfoChanges();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setCommand(String command) {
            this.command = command;
            return this;
        }
        public String getCommand() {
            return this.command;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setLogicalName(String logicalName) {
            this.logicalName = logicalName;
            return this;
        }
        public String getLogicalName() {
            return this.logicalName;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setObjectId(String objectId) {
            this.objectId = objectId;
            return this;
        }
        public String getObjectId() {
            return this.objectId;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setOpType(String opType) {
            this.opType = opType;
            return this;
        }
        public String getOpType() {
            return this.opType;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setOriginalName(String originalName) {
            this.originalName = originalName;
            return this;
        }
        public String getOriginalName() {
            return this.originalName;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setOriginalPath(String originalPath) {
            this.originalPath = originalPath;
            return this;
        }
        public String getOriginalPath() {
            return this.originalPath;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfoChanges setRootDirectory(String rootDirectory) {
            this.rootDirectory = rootDirectory;
            return this;
        }
        public String getRootDirectory() {
            return this.rootDirectory;
        }

    }

    public static class ListGitMergeRequestChangesResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The list of resources on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Changes")
        public java.util.List<ListGitMergeRequestChangesResponseBodyPagingInfoChanges> changes;

        /**
         * <p>The page number.</p>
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
         * <p>1</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListGitMergeRequestChangesResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestChangesResponseBodyPagingInfo self = new ListGitMergeRequestChangesResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfo setChanges(java.util.List<ListGitMergeRequestChangesResponseBodyPagingInfoChanges> changes) {
            this.changes = changes;
            return this;
        }
        public java.util.List<ListGitMergeRequestChangesResponseBodyPagingInfoChanges> getChanges() {
            return this.changes;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGitMergeRequestChangesResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
