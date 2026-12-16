// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class GetImageGenerationTaskForPartnerRequest extends TeaModel {
    /**
     * <p>Required. The task UUID returned by the submit operation. Only tasks created by the current trusted Alibaba Cloud account can be queried. Tasks from other accounts are treated as non-existent. The original site or metering parameters cannot be overridden.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>95495b96-6b2c-4ab6-a0a9-0f318d8c7dd7</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetImageGenerationTaskForPartnerRequest build(java.util.Map<String, ?> map) throws Exception {
        GetImageGenerationTaskForPartnerRequest self = new GetImageGenerationTaskForPartnerRequest();
        return TeaModel.build(map, self);
    }

    public GetImageGenerationTaskForPartnerRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
