// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCasesRequest extends TeaModel {
    /**
     * <p>对象管理用例集的数值 ID。</p>
     */
    @NameInMap("CaseSetId")
    public Long caseSetId;

    /**
     * <p>本页最多返回的条数，默认 20。</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public ListTestObjectCasesRequestTestObjectRef testObjectRef;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListTestObjectCasesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCasesRequest self = new ListTestObjectCasesRequest();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCasesRequest setCaseSetId(Long caseSetId) {
        this.caseSetId = caseSetId;
        return this;
    }
    public Long getCaseSetId() {
        return this.caseSetId;
    }

    public ListTestObjectCasesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTestObjectCasesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTestObjectCasesRequest setTestObjectRef(ListTestObjectCasesRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public ListTestObjectCasesRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public ListTestObjectCasesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class ListTestObjectCasesRequestTestObjectRef extends TeaModel {
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>This parameter is required.</p>
         */
        @NameInMap("RefType")
        public String refType;

        @NameInMap("Revision")
        public Long revision;

        public static ListTestObjectCasesRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectCasesRequestTestObjectRef self = new ListTestObjectCasesRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public ListTestObjectCasesRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListTestObjectCasesRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectCasesRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListTestObjectCasesRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public ListTestObjectCasesRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
