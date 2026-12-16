// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecPipelineRunStageRequest extends TeaModel {
    /**
     * <p>The code of the deployment pipeline stage. For more information, see the response of the GetPipelineRun operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DEV_CHECK</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The unique identifier of the deployment pipeline.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a7ef0634-20ec-4a7c-a214-54020f91XXXX</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The ID of the DataWorks workspace. You can log on to the <a href="https://workbench.data.aliyun.com/console">DataWorks console</a> and go to the Workspace Configuration page to obtain the workspace ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>Specifies whether to skip the DeleteNode stage. A value of true indicates that the deletion is skipped and the node is retained. A value of false or no value indicates that the original logic is executed. This parameter takes effect only for the DeleteNode stage.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Skip")
    public Boolean skip;

    public static ExecPipelineRunStageRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecPipelineRunStageRequest self = new ExecPipelineRunStageRequest();
        return TeaModel.build(map, self);
    }

    public ExecPipelineRunStageRequest setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ExecPipelineRunStageRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ExecPipelineRunStageRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public ExecPipelineRunStageRequest setSkip(Boolean skip) {
        this.skip = skip;
        return this;
    }
    public Boolean getSkip() {
        return this.skip;
    }

}
