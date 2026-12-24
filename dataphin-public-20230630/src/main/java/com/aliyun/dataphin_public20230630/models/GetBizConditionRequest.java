// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class GetBizConditionRequest extends TeaModel {
    /**
     * <p>The query environment. For a dual-environment project, set this parameter to DEV to query the development environment or PROD to query the production environment. For a basic project, only PROD is supported. If this parameter is omitted, the default value is PROD.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV</p>
     */
    @NameInMap("Env")
    public String env;

    /**
     * <p>Required. The ID of the business filter. You can set this parameter to the value of Data.Data[].Id returned by ListBizCondition.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>223535</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The tenant ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpTenantId")
    public Long opTenantId;

    /**
     * <p>The ID of the operator.</p>
     * 
     * <strong>example:</strong>
     * <p>30001011</p>
     */
    @NameInMap("OpUserId")
    public String opUserId;

    /**
     * <p>Required. The ID of the project to which the target object belongs. Make sure that the project and environment are the same as those used when you obtained the object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>7308813864180736</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Specifies whether to query the draft. Set this parameter to true to query the current working version. Use this value for objects that are created but not submitted. If this parameter is omitted or set to false, the submitted version in the selected environment is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("QueryDraft")
    public Boolean queryDraft;

    public static GetBizConditionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetBizConditionRequest self = new GetBizConditionRequest();
        return TeaModel.build(map, self);
    }

    public GetBizConditionRequest setEnv(String env) {
        this.env = env;
        return this;
    }
    public String getEnv() {
        return this.env;
    }

    public GetBizConditionRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public GetBizConditionRequest setOpTenantId(Long opTenantId) {
        this.opTenantId = opTenantId;
        return this;
    }
    public Long getOpTenantId() {
        return this.opTenantId;
    }

    public GetBizConditionRequest setOpUserId(String opUserId) {
        this.opUserId = opUserId;
        return this;
    }
    public String getOpUserId() {
        return this.opUserId;
    }

    public GetBizConditionRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public GetBizConditionRequest setQueryDraft(Boolean queryDraft) {
        this.queryDraft = queryDraft;
        return this;
    }
    public Boolean getQueryDraft() {
        return this.queryDraft;
    }

}
