// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListFeatureTestingReferencesRequest extends TeaModel {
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
     * <p>task_scope 读取已确认任务，execution 读取已持久化执行范围中的引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("ReferenceType")
    public String referenceType;

    /**
     * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public ListFeatureTestingReferencesRequestTestObjectRef testObjectRef;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListFeatureTestingReferencesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListFeatureTestingReferencesRequest self = new ListFeatureTestingReferencesRequest();
        return TeaModel.build(map, self);
    }

    public ListFeatureTestingReferencesRequest setFeatureId(String featureId) {
        this.featureId = featureId;
        return this;
    }
    public String getFeatureId() {
        return this.featureId;
    }

    public ListFeatureTestingReferencesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListFeatureTestingReferencesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListFeatureTestingReferencesRequest setReferenceType(String referenceType) {
        this.referenceType = referenceType;
        return this;
    }
    public String getReferenceType() {
        return this.referenceType;
    }

    public ListFeatureTestingReferencesRequest setTestObjectRef(ListFeatureTestingReferencesRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public ListFeatureTestingReferencesRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public ListFeatureTestingReferencesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class ListFeatureTestingReferencesRequestTestObjectRef extends TeaModel {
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

        public static ListFeatureTestingReferencesRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            ListFeatureTestingReferencesRequestTestObjectRef self = new ListFeatureTestingReferencesRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public ListFeatureTestingReferencesRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListFeatureTestingReferencesRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListFeatureTestingReferencesRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListFeatureTestingReferencesRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public ListFeatureTestingReferencesRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
