// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectFeaturesRequest extends TeaModel {
    /**
     * <p>本页最多返回的条数，默认 20。</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>功能目录中的模块 UUID。</p>
     */
    @NameInMap("ModuleId")
    public String moduleId;

    /**
     * <p>同一 Action 和筛选条件下上一页返回的游标。</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>对象下活动测试目标 UUID。</p>
     */
    @NameInMap("TargetId")
    public String targetId;

    /**
     * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public ListTestObjectFeaturesRequestTestObjectRef testObjectRef;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static ListTestObjectFeaturesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectFeaturesRequest self = new ListTestObjectFeaturesRequest();
        return TeaModel.build(map, self);
    }

    public ListTestObjectFeaturesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTestObjectFeaturesRequest setModuleId(String moduleId) {
        this.moduleId = moduleId;
        return this;
    }
    public String getModuleId() {
        return this.moduleId;
    }

    public ListTestObjectFeaturesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTestObjectFeaturesRequest setTargetId(String targetId) {
        this.targetId = targetId;
        return this;
    }
    public String getTargetId() {
        return this.targetId;
    }

    public ListTestObjectFeaturesRequest setTestObjectRef(ListTestObjectFeaturesRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public ListTestObjectFeaturesRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public ListTestObjectFeaturesRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class ListTestObjectFeaturesRequestTestObjectRef extends TeaModel {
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

        public static ListTestObjectFeaturesRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            ListTestObjectFeaturesRequestTestObjectRef self = new ListTestObjectFeaturesRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public ListTestObjectFeaturesRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public ListTestObjectFeaturesRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public ListTestObjectFeaturesRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public ListTestObjectFeaturesRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public ListTestObjectFeaturesRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
