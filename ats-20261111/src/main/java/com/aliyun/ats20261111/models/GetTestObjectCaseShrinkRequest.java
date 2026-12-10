// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetTestObjectCaseShrinkRequest extends TeaModel {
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
    public String testObjectRefShrink;

    /**
     * <p>已授权工作空间 UUID。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetTestObjectCaseShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTestObjectCaseShrinkRequest self = new GetTestObjectCaseShrinkRequest();
        return TeaModel.build(map, self);
    }

    public GetTestObjectCaseShrinkRequest setCaseId(Long caseId) {
        this.caseId = caseId;
        return this;
    }
    public Long getCaseId() {
        return this.caseId;
    }

    public GetTestObjectCaseShrinkRequest setCaseVersion(Long caseVersion) {
        this.caseVersion = caseVersion;
        return this;
    }
    public Long getCaseVersion() {
        return this.caseVersion;
    }

    public GetTestObjectCaseShrinkRequest setContentDigest(String contentDigest) {
        this.contentDigest = contentDigest;
        return this;
    }
    public String getContentDigest() {
        return this.contentDigest;
    }

    public GetTestObjectCaseShrinkRequest setTestObjectRefShrink(String testObjectRefShrink) {
        this.testObjectRefShrink = testObjectRefShrink;
        return this;
    }
    public String getTestObjectRefShrink() {
        return this.testObjectRefShrink;
    }

    public GetTestObjectCaseShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
