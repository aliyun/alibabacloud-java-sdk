// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateSessionRequest extends TeaModel {
    /**
     * <p>调用方为每次新建生成的幂等标识，1–128 个字符，禁止 U+0000–U+001F 和 U+007F。同一次创建重试须沿用。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>create-login-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>用户输入的非空白会话标题。创建时省略则采用默认标题。</p>
     * 
     * <strong>example:</strong>
     * <p>登录测试</p>
     */
    @NameInMap("Title")
    public String title;

    /**
     * <p>从授权工作空间配置或 ListWorkspaces 取得的 UUID。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10508330-906a-4b02-94e8-665fe94085a1</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionRequest self = new CreateSessionRequest();
        return TeaModel.build(map, self);
    }

    public CreateSessionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateSessionRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public CreateSessionRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}
