// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetSubtitleUploadCredentialRequest extends TeaModel {
    /**
     * <p>The API key that serves as the identity of member accounts. You can obtain it from the Ruiyibao console.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-2***s</p>
     */
    @NameInMap("APIKey")
    public String APIKey;

    /**
     * <p>The task ID.</p>
     * <ul>
     * <li>TaskId is returned after you submit a SubmitTranslationTask task.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>hNO356bunWkIigoz</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetSubtitleUploadCredentialRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSubtitleUploadCredentialRequest self = new GetSubtitleUploadCredentialRequest();
        return TeaModel.build(map, self);
    }

    public GetSubtitleUploadCredentialRequest setAPIKey(String APIKey) {
        this.APIKey = APIKey;
        return this;
    }
    public String getAPIKey() {
        return this.APIKey;
    }

    public GetSubtitleUploadCredentialRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
