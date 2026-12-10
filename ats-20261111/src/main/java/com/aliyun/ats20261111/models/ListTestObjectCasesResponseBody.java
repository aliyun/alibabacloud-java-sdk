// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCasesResponseBody extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("Data")
    public ListTestObjectCasesResponseBodyData data;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListTestObjectCasesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCasesResponseBody self = new ListTestObjectCasesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCasesResponseBody setData(ListTestObjectCasesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListTestObjectCasesResponseBodyData getData() {
        return this.data;
    }

    public ListTestObjectCasesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListTestObjectCasesResponseBodyDataItemsCaseRef extends TeaModel {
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

        public static ListTestObjectCasesResponseBodyDataItemsCaseRef build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCasesResponseBodyDataItemsCaseRef self = new ListTestObjectCasesResponseBodyDataItemsCaseRef();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setCaseId(Long caseId) {
            this.caseId = caseId;
            return this;
        }
        public Long getCaseId() {
            return this.caseId;
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setCaseVersion(Long caseVersion) {
            this.caseVersion = caseVersion;
            return this;
        }
        public Long getCaseVersion() {
            return this.caseVersion;
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setContentDigest(String contentDigest) {
            this.contentDigest = contentDigest;
            return this;
        }
        public String getContentDigest() {
            return this.contentDigest;
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setGitCommit(String gitCommit) {
            this.gitCommit = gitCommit;
            return this;
        }
        public String getGitCommit() {
            return this.gitCommit;
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setGitPath(String gitPath) {
            this.gitPath = gitPath;
            return this;
        }
        public String getGitPath() {
            return this.gitPath;
        }

        public ListTestObjectCasesResponseBodyDataItemsCaseRef setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class ListTestObjectCasesResponseBodyDataItems extends TeaModel {
        /**
         * <p>该固定用例版本的已验证引用。</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("CaseRef")
        public ListTestObjectCasesResponseBodyDataItemsCaseRef caseRef;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Enabled")
        public Boolean enabled;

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
         * <p>This parameter is required.</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListTestObjectCasesResponseBodyDataItems build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCasesResponseBodyDataItems self = new ListTestObjectCasesResponseBodyDataItems();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCasesResponseBodyDataItems setCaseRef(ListTestObjectCasesResponseBodyDataItemsCaseRef caseRef) {
            this.caseRef = caseRef;
            return this;
        }
        public ListTestObjectCasesResponseBodyDataItemsCaseRef getCaseRef() {
            return this.caseRef;
        }

        public ListTestObjectCasesResponseBodyDataItems setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListTestObjectCasesResponseBodyDataItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListTestObjectCasesResponseBodyDataItems setPriority(String priority) {
            this.priority = priority;
            return this;
        }
        public String getPriority() {
            return this.priority;
        }

        public ListTestObjectCasesResponseBodyDataItems setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListTestObjectCasesResponseBodyData extends TeaModel {
        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Items")
        public java.util.List<ListTestObjectCasesResponseBodyDataItems> items;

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

        public static ListTestObjectCasesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCasesResponseBodyData self = new ListTestObjectCasesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCasesResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ListTestObjectCasesResponseBodyData setItems(java.util.List<ListTestObjectCasesResponseBodyDataItems> items) {
            this.items = items;
            return this;
        }
        public java.util.List<ListTestObjectCasesResponseBodyDataItems> getItems() {
            return this.items;
        }

        public ListTestObjectCasesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public ListTestObjectCasesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

    }

}
