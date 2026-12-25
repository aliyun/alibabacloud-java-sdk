// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class CreateWorkFlowTemplateRequest extends TeaModel {
    /**
     * <p>The description of the approval template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>For test use</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The IDs of the approval nodes. Separate multiple node IDs with commas. You can call the ListWorkflowNode operation to obtain the node IDs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1,2</p>
     */
    @NameInMap("NodeIdList")
    public String nodeIdList;

    /**
     * <p>The name of the approval template.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>TestTemplate</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    public static CreateWorkFlowTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateWorkFlowTemplateRequest self = new CreateWorkFlowTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateWorkFlowTemplateRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public CreateWorkFlowTemplateRequest setNodeIdList(String nodeIdList) {
        this.nodeIdList = nodeIdList;
        return this;
    }
    public String getNodeIdList() {
        return this.nodeIdList;
    }

    public CreateWorkFlowTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}
