// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetTranslationTaskRequest extends TeaModel {
    /**
     * <p>The API key that represents the identity of member accounts. You can obtain the API key from the Ruiyibao console.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-0123456789ab****0123456789abcdef</p>
     */
    @NameInMap("APIKey")
    public String APIKey;

    /**
     * <p>The ID of the translation task. This ID is returned by the UploadTranslationFile operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f9c35b0453b</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetTranslationTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTranslationTaskRequest self = new GetTranslationTaskRequest();
        return TeaModel.build(map, self);
    }

    public GetTranslationTaskRequest setAPIKey(String APIKey) {
        this.APIKey = APIKey;
        return this;
    }
    public String getAPIKey() {
        return this.APIKey;
    }

    public GetTranslationTaskRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
