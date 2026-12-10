// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureDesignCasesResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListFeatureDesignCasesResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListFeatureDesignCasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureDesignCasesResponseBody self = new ListFeatureDesignCasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListFeatureDesignCasesResponseBody setData(ListFeatureDesignCasesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListFeatureDesignCasesResponseBodyData getData() {
        return this.data;
    }

    public ListFeatureDesignCasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListFeatureDesignCasesResponseBodyDataItemsCaseRef extends TeaModel {
        /**
         * <p>对象管理用例的数值 ID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseId")
        public Long caseId;

        /**
         * <p>不可变用例版本号。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseVersion")
        public Long caseVersion;

        /**
         * <p>该用例版本的 SHA-256 内容摘要。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("ContentDigest")
        public String contentDigest;

        /**
         * <p>保存用例正文的固定 Git 提交。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("GitCommit")
        public String gitCommit;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("GitPath")
        public String gitPath;

        /**
         * <p>已授权工作空间 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static ListFeatureDesignCasesResponseBodyDataItemsCaseRef build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureDesignCasesResponseBodyDataItemsCaseRef self = new ListFeatureDesignCasesResponseBodyDataItemsCaseRef();
            return TeaModel.build(map, self);
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setCaseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }
        public Long getCaseId() {
            return this.caseId;
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setCaseVersion(Long caseVersion) {
            this.caseVersion = caseVersion;
            return this;
        }
        public Long getCaseVersion() {
            return this.caseVersion;
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setContentDigest(String contentDigest) {
            this.contentDigest = contentDigest;
            return this;
        }
        public String getContentDigest() {
            return this.contentDigest;
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setGitCommit(String gitCommit) {
            this.gitCommit = gitCommit;
            return this;
        }
        public String getGitCommit() {
            return this.gitCommit;
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setGitPath(String gitPath) {
            this.gitPath = gitPath;
            return this;
        }
        public String getGitPath() {
            return this.gitPath;
        }

        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class ListFeatureDesignCasesResponseBodyDataItems extends TeaModel {
        /**
         * <p>该固定用例版本的已验证引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseRef")
        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef caseRef;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

        /**
         * <p>功能目录中的真实功能 UUID。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("FeatureId")
        public String featureId;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Priority")
        public String priority;

        /**
         * <p>用例版本与功能的显式关联来源。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("RelationSource")
        public String relationSource;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListFeatureDesignCasesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureDesignCasesResponseBodyDataItems self = new ListFeatureDesignCasesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListFeatureDesignCasesResponseBodyDataItems setCaseRef(ListFeatureDesignCasesResponseBodyDataItemsCaseRef caseRef) {
            this.caseRef = caseRef;
            return this;
        }
        public ListFeatureDesignCasesResponseBodyDataItemsCaseRef getCaseRef() {
            return this.caseRef;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setFeatureId(String featureId) {
            this.featureId = featureId;
            return this;
        }
        public String getFeatureId() {
            return this.featureId;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setPriority(String priority) {
            this.priority = priority;
            return this;
        }
        public String getPriority() {
            return this.priority;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setRelationSource(String relationSource) {
            this.relationSource = relationSource;
            return this;
        }
        public String getRelationSource() {
            return this.relationSource;
        }

        public ListFeatureDesignCasesResponseBodyDataItems setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListFeatureDesignCasesResponseBodyData extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListFeatureDesignCasesResponseBodyDataItems> items;

        /**
         * <p>本页最多返回的条数，默认 20。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("MaxResults")
        public Integer maxResults;

        /**
         * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
         */
        @NameInMap("NextToken")
        public String nextToken;

        public static ListFeatureDesignCasesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureDesignCasesResponseBodyData self = new ListFeatureDesignCasesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListFeatureDesignCasesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListFeatureDesignCasesResponseBodyData setItems(java.util.List<ListFeatureDesignCasesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListFeatureDesignCasesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListFeatureDesignCasesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListFeatureDesignCasesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
