// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureDesignCasesRequest extends TeaModel {
    /**
     * <p>功能目录中的真实功能 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("FeatureId")
    public String featureId;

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
    public ListFeatureDesignCasesRequestTestObjectRef testObjectRef;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListFeatureDesignCasesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureDesignCasesRequest self = new ListFeatureDesignCasesRequest();
        return TeaModel.build(map, self);
    }

    public ListFeatureDesignCasesRequest setFeatureId(String featureId) {
        this.featureId = featureId;
        return this;
    }
    public String getFeatureId() {
        return this.featureId;
    }

    public ListFeatureDesignCasesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListFeatureDesignCasesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListFeatureDesignCasesRequest setTestObjectRef(ListFeatureDesignCasesRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public ListFeatureDesignCasesRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public ListFeatureDesignCasesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class ListFeatureDesignCasesRequestTestObjectRef extends TeaModel {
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

        public static ListFeatureDesignCasesRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureDesignCasesRequestTestObjectRef self = new ListFeatureDesignCasesRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public ListFeatureDesignCasesRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListFeatureDesignCasesRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListFeatureDesignCasesRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListFeatureDesignCasesRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public ListFeatureDesignCasesRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
