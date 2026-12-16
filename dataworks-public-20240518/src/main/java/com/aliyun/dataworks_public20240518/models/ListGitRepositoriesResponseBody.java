// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitRepositoriesResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("PagingInfo")
    public ListGitRepositoriesResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGitRepositoriesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGitRepositoriesResponseBody self = new ListGitRepositoriesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGitRepositoriesResponseBody setPagingInfo(ListGitRepositoriesResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListGitRepositoriesResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListGitRepositoriesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches extends TeaModel {
        /**
         * <p>The name of the system branch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The role of the branch. Only SystemSave is supported in this batch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches build(java.util.Map<String, ?> map) throws Exception {
            ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches self = new ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches();
            return TeaModel.build(map, self);
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListGitRepositoriesResponseBodyPagingInfoGitRepositories extends TeaModel {
        /**
         * <p>The code synchronization status.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("CodeSyncStatus")
        public String codeSyncStatus;

        /**
         * <p>The connection configuration in JSON format. The private key is always masked as ******.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ConnectionProperties")
        public String connectionProperties;

        /**
         * <p>The connection and authentication mode.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ConnectionPropertiesMode")
        public String connectionPropertiesMode;

        /**
         * <p>The creation time. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The creator.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Creator")
        public String creator;

        /**
         * <p>The ID of the code repository configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The branches managed by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("ManagedBranches")
        public java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches> managedBranches;

        /**
         * <p>The reason why synchronization failed to start.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Modifier")
        public String modifier;

        /**
         * <p>The modification time. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ModifyTime")
        public Long modifyTime;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        public static ListGitRepositoriesResponseBodyPagingInfoGitRepositories build(java.util.Map<String, ?> map) throws Exception {
            ListGitRepositoriesResponseBodyPagingInfoGitRepositories self = new ListGitRepositoriesResponseBodyPagingInfoGitRepositories();
            return TeaModel.build(map, self);
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setCodeSyncStatus(String codeSyncStatus) {
            this.codeSyncStatus = codeSyncStatus;
            return this;
        }
        public String getCodeSyncStatus() {
            return this.codeSyncStatus;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setConnectionProperties(String connectionProperties) {
            this.connectionProperties = connectionProperties;
            return this;
        }
        public String getConnectionProperties() {
            return this.connectionProperties;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setConnectionPropertiesMode(String connectionPropertiesMode) {
            this.connectionPropertiesMode = connectionPropertiesMode;
            return this;
        }
        public String getConnectionPropertiesMode() {
            return this.connectionPropertiesMode;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setManagedBranches(java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches> managedBranches) {
            this.managedBranches = managedBranches;
            return this;
        }
        public java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositoriesManagedBranches> getManagedBranches() {
            return this.managedBranches;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setModifier(String modifier) {
            this.modifier = modifier;
            return this;
        }
        public String getModifier() {
            return this.modifier;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setModifyTime(Long modifyTime) {
            this.modifyTime = modifyTime;
            return this;
        }
        public Long getModifyTime() {
            return this.modifyTime;
        }

        public ListGitRepositoriesResponseBodyPagingInfoGitRepositories setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

    }

    public static class ListGitRepositoriesResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The list of resources on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("GitRepositories")
        public java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositories> gitRepositories;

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

        public static ListGitRepositoriesResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListGitRepositoriesResponseBodyPagingInfo self = new ListGitRepositoriesResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListGitRepositoriesResponseBodyPagingInfo setGitRepositories(java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositories> gitRepositories) {
            this.gitRepositories = gitRepositories;
            return this;
        }
        public java.util.List<ListGitRepositoriesResponseBodyPagingInfoGitRepositories> getGitRepositories() {
            return this.gitRepositories;
        }

        public ListGitRepositoriesResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGitRepositoriesResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGitRepositoriesResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
