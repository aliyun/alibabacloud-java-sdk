// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectCaseRequest extends TeaModel {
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
     */
    @NameInMap("ContentDigest")
    public String contentDigest;

    /**
     * <p>ListTestObjects 或 GetTestObject 返回的 current_object 引用。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("TestObjectRef")
    public GetTestObjectCaseRequestTestObjectRef testObjectRef;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetTestObjectCaseRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectCaseRequest self = new GetTestObjectCaseRequest();
        return TeaModel.build(map, self);
    }

    public GetTestObjectCaseRequest setCaseId(Long caseId) {
        this.caseId = caseId;
        return this;
    }
    public Long getCaseId() {
        return this.caseId;
    }

    public GetTestObjectCaseRequest setCaseVersion(Long caseVersion) {
        this.caseVersion = caseVersion;
        return this;
    }
    public Long getCaseVersion() {
        return this.caseVersion;
    }

    public GetTestObjectCaseRequest setContentDigest(String contentDigest) {
        this.contentDigest = contentDigest;
        return this;
    }
    public String getContentDigest() {
        return this.contentDigest;
    }

    public GetTestObjectCaseRequest setTestObjectRef(GetTestObjectCaseRequestTestObjectRef testObjectRef) {
        this.testObjectRef = testObjectRef;
        return this;
    }
    public GetTestObjectCaseRequestTestObjectRef getTestObjectRef() {
        return this.testObjectRef;
    }

    public GetTestObjectCaseRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class GetTestObjectCaseRequestTestObjectRef extends TeaModel {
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

        public static GetTestObjectCaseRequestTestObjectRef build(java.util.Map<String, ?> map) throws Exception {
            GetTestObjectCaseRequestTestObjectRef self = new GetTestObjectCaseRequestTestObjectRef();
            return TeaModel.build(map, self);
        }

        public GetTestObjectCaseRequestTestObjectRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public GetTestObjectCaseRequestTestObjectRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetTestObjectCaseRequestTestObjectRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public GetTestObjectCaseRequestTestObjectRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public GetTestObjectCaseRequestTestObjectRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
