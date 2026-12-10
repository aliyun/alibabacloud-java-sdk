// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.appstream_center20210901.models;

import com.aliyun.tea.*;

public class DeleteLlmTemplateRequest extends TeaModel {
    /**
     * <p>The ID of the model to be deleted. You can call the <a href="~~ListLlmTemplates~~">ListLlmTemplates</a> operation to obtain the ID. Use the <code>LlmTemplateId</code> of the specific model, and do not use the model group ID or provider template ID.</p>
     * <p>The model must exist and be manageable by the current account. If the model has been deleted or does not exist, <code>LlmTemplate.NotFound</code> is returned. For the procedure to handle default models, see the operation description.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>llmt-xxxx</p>
     */
    @NameInMap("LlmTemplateId")
    public String llmTemplateId;

    /**
     * <p>The ID of the target business group. This parameter is required when you remove an intelligent gear, and optional when you remove a Wuying directory model or intelligent routing. If specified, only model templates in the current group are matched.</p>
     * 
     * <strong>example:</strong>
     * <p>mt-xxxxxxxx</p>
     */
    @NameInMap("ModelTemplateId")
    public String modelTemplateId;

    public static DeleteLlmTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteLlmTemplateRequest self = new DeleteLlmTemplateRequest();
        return TeaModel.build(map, self);
    }

    public DeleteLlmTemplateRequest setLlmTemplateId(String llmTemplateId) {
        this.llmTemplateId = llmTemplateId;
        return this;
    }
    public String getLlmTemplateId() {
        return this.llmTemplateId;
    }

    public DeleteLlmTemplateRequest setModelTemplateId(String modelTemplateId) {
        this.modelTemplateId = modelTemplateId;
        return this;
    }
    public String getModelTemplateId() {
        return this.modelTemplateId;
    }

}
