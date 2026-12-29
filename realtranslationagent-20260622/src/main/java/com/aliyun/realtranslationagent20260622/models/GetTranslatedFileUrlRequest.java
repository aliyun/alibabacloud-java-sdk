// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.realtranslationagent20260622.models;

import com.aliyun.tea.*;

public class GetTranslatedFileUrlRequest extends TeaModel {
    /**
     * <p>The API key that represents the identity of member accounts. You can obtain it from the Ruiyibao console.</p>
     * 
     * <strong>example:</strong>
     * <p>sk-1***s</p>
     */
    @NameInMap("APIKey")
    public String APIKey;

    /**
     * <p>The task ID.</p>
     * <ul>
     * <li>The TaskId is returned after the SubmitTranslationTask task is submitted.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f9c35b0453b</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    public static GetTranslatedFileUrlRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTranslatedFileUrlRequest self = new GetTranslatedFileUrlRequest();
        return TeaModel.build(map, self);
    }

    public GetTranslatedFileUrlRequest setAPIKey(String APIKey) {
        this.APIKey = APIKey;
        return this;
    }
    public String getAPIKey() {
        return this.APIKey;
    }

    public GetTranslatedFileUrlRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

}
