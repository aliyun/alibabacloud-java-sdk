// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectRequest extends TeaModel {
    /**
     * <p>请求 current_object 所选目标类型的功能覆盖与最近可见终态测试摘要。</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IncludeOverviewMetrics")
    public Boolean includeOverviewMetrics;

    /**
     * <p>测试对象引用。可从 ListTestObjects 获取。查询当前对象时使用类型和 ID，引用智能体快照时同时提供版本和摘要。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public GetTestObjectRequestTestObjectRef testObjectRef;

    /**
     * <p>工作空间 ID。使用目标工作空间的标识，可从 ListWorkspaces 的返回结果获取。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetTestObjectRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectRequest self = new GetTestObjectRequest();
        return TeaModel.build(map, self);
    }

    public GetTestObjectRequest setIncludeOverviewMetrics(Boolean includeOverviewMetrics) {
        this.includeOverviewMetrics = includeOverviewMetrics;
        return this;
    }
    public Boolean getIncludeOverviewMetrics() {
        return this.includeOverviewMetrics;
    }

    public GetTestObjectRequest setTestObjectRef(GetTestObjectRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public GetTestObjectRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public GetTestObjectRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class GetTestObjectRequestTestObjectRef extends TeaModel {
        /**
         * <p>固定智能体快照的 SHA-256 摘要，须与 Revision 匹配。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>目标对象的 ID，可从 ListTestObjects 返回的同一引用中取得。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>测试对象所属类型，用于区分 Web 应用、服务、智能体或技能。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>测试对象引用类型。current_object 表示当前对象，agent_snapshot 表示指定版本的智能体快照。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent_snapshot</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>固定智能体快照的版本号。引用当前对象时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static GetTestObjectRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectRequestTestObjectRef self = new GetTestObjectRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public GetTestObjectRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestObjectRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetTestObjectRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetTestObjectRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public GetTestObjectRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
