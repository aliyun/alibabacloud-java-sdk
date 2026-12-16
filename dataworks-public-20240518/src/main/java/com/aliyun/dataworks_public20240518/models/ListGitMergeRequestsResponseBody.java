// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestsResponseBody extends TeaModel {
    /**
     * <p>The pagination information.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("PagingInfo")
    public ListGitMergeRequestsResponseBodyPagingInfo pagingInfo;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>request-id</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListGitMergeRequestsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestsResponseBody self = new ListGitMergeRequestsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestsResponseBody setPagingInfo(ListGitMergeRequestsResponseBodyPagingInfo pagingInfo) {
        this.pagingInfo = pagingInfo;
        return this;
    }
    public ListGitMergeRequestsResponseBodyPagingInfo getPagingInfo() {
        return this.pagingInfo;
    }

    public ListGitMergeRequestsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests extends TeaModel {
        /**
         * <p>The list of conflicting objects.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;daily_orders:a4df0dcc&quot;]</p>
         */
        @NameInMap("Conflicts")
        public java.util.List<String> conflicts;

        /**
         * <p>The time when the merge request was created. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The creator of the merge request.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Creator")
        public String creator;

        /**
         * <p>The time when the merge execution ended. The value is a UNIX timestamp in milliseconds. This field is empty if the end time is not recorded.</p>
         * 
         * <strong>example:</strong>
         * <p>1720000060000</p>
         */
        @NameInMap("FinishTime")
        public Long finishTime;

        /**
         * <p>The ID of the code repository configuration to which the merge request belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("GitRepositoryId")
        public String gitRepositoryId;

        /**
         * <p>The merge request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The reason for the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Message")
        public String message;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ProjectId")
        public Long projectId;

        /**
         * <p>The source commit anchored for preview.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceBranchCommitId")
        public String sourceBranchCommitId;

        /**
         * <p>The name of the source branch.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("SourceBranchName")
        public String sourceBranchName;

        /**
         * <p>The status of the merge request.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The target commit anchored for preview.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TargetBranchCommitId")
        public String targetBranchCommitId;

        /**
         * <p>The target branch name saved by the system.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("TargetBranchName")
        public String targetBranchName;

        public static ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests self = new ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setConflicts(java.util.List<String> conflicts) {
            this.conflicts = conflicts;
            return this;
        }
        public java.util.List<String> getConflicts() {
            return this.conflicts;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setCreator(String creator) {
            this.creator = creator;
            return this;
        }
        public String getCreator() {
            return this.creator;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setFinishTime(Long finishTime) {
            this.finishTime = finishTime;
            return this;
        }
        public Long getFinishTime() {
            return this.finishTime;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setGitRepositoryId(String gitRepositoryId) {
            this.gitRepositoryId = gitRepositoryId;
            return this;
        }
        public String getGitRepositoryId() {
            return this.gitRepositoryId;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setProjectId(Long projectId) {
            this.projectId = projectId;
            return this;
        }
        public Long getProjectId() {
            return this.projectId;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setSourceBranchCommitId(String sourceBranchCommitId) {
            this.sourceBranchCommitId = sourceBranchCommitId;
            return this;
        }
        public String getSourceBranchCommitId() {
            return this.sourceBranchCommitId;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setSourceBranchName(String sourceBranchName) {
            this.sourceBranchName = sourceBranchName;
            return this;
        }
        public String getSourceBranchName() {
            return this.sourceBranchName;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setTargetBranchCommitId(String targetBranchCommitId) {
            this.targetBranchCommitId = targetBranchCommitId;
            return this;
        }
        public String getTargetBranchCommitId() {
            return this.targetBranchCommitId;
        }

        public ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests setTargetBranchName(String targetBranchName) {
            this.targetBranchName = targetBranchName;
            return this;
        }
        public String getTargetBranchName() {
            return this.targetBranchName;
        }

    }

    public static class ListGitMergeRequestsResponseBodyPagingInfo extends TeaModel {
        /**
         * <p>The resources on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        @NameInMap("GitMergeRequests")
        public java.util.List<ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests> gitMergeRequests;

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

        public static ListGitMergeRequestsResponseBodyPagingInfo build(java.util.Map<String, ?> map) throws Exception {
            ListGitMergeRequestsResponseBodyPagingInfo self = new ListGitMergeRequestsResponseBodyPagingInfo();
            return TeaModel.build(map, self);
        }

        public ListGitMergeRequestsResponseBodyPagingInfo setGitMergeRequests(java.util.List<ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests> gitMergeRequests) {
            this.gitMergeRequests = gitMergeRequests;
            return this;
        }
        public java.util.List<ListGitMergeRequestsResponseBodyPagingInfoGitMergeRequests> getGitMergeRequests() {
            return this.gitMergeRequests;
        }

        public ListGitMergeRequestsResponseBodyPagingInfo setPageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Integer getPageNumber() {
            return this.pageNumber;
        }

        public ListGitMergeRequestsResponseBodyPagingInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListGitMergeRequestsResponseBodyPagingInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
