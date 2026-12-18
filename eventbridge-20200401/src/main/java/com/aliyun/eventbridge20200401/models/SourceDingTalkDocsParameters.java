// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eventbridge20200401.models;

import com.aliyun.tea.*;

public class SourceDingTalkDocsParameters extends TeaModel {
    /**
     * <p>The AppKey (Client ID) of the DingTalk internal enterprise application, obtained after creating an application on the DingTalk Open Platform.</p>
     * 
     * <strong>example:</strong>
     * <p>dingxxxxxxxxxxxx</p>
     */
    @NameInMap("AppKey")
    public String appKey;

    /**
     * <p>The AppSecret (Client Secret) of the DingTalk internal enterprise application, obtained after creating an application on the DingTalk Open Platform.</p>
     * 
     * <strong>example:</strong>
     * <p>yO3hEYiSjkBVxxxx</p>
     */
    @NameInMap("AppSecret")
    public String appSecret;

    /**
     * <p>The document load mode. Valid values: block (split by first-level blocks, one event per document block, supports block-level resumption within the document) and single (one event per entire document). Default value: single.</p>
     * 
     * <strong>example:</strong>
     * <p>single</p>
     */
    @NameInMap("LoadMode")
    public String loadMode;

    /**
     * <p>The userId of the operator, which can be viewed in the address book of the DingTalk Admin Console and must be a member of the target knowledge base. The connector automatically exchanges it for a unionId.</p>
     * 
     * <strong>example:</strong>
     * <p>012345678901234567</p>
     */
    @NameInMap("UserId")
    public String userId;

    /**
     * <p>The name of the DingTalk knowledge base, which requires an exact match.</p>
     * 
     * <strong>example:</strong>
     * <p>Product Documentation Center</p>
     */
    @NameInMap("WorkspaceName")
    public String workspaceName;

    public static SourceDingTalkDocsParameters build(java.util.Map<String, ?> map) throws Exception {
        SourceDingTalkDocsParameters self = new SourceDingTalkDocsParameters();
        return TeaModel.build(map, self);
    }

    public SourceDingTalkDocsParameters setAppKey(String appKey) {
        this.appKey = appKey;
        return this;
    }
    public String getAppKey() {
        return this.appKey;
    }

    public SourceDingTalkDocsParameters setAppSecret(String appSecret) {
        this.appSecret = appSecret;
        return this;
    }
    public String getAppSecret() {
        return this.appSecret;
    }

    public SourceDingTalkDocsParameters setLoadMode(String loadMode) {
        this.loadMode = loadMode;
        return this;
    }
    public String getLoadMode() {
        return this.loadMode;
    }

    public SourceDingTalkDocsParameters setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public SourceDingTalkDocsParameters setWorkspaceName(String workspaceName) {
        this.workspaceName = workspaceName;
        return this;
    }
    public String getWorkspaceName() {
        return this.workspaceName;
    }

}
