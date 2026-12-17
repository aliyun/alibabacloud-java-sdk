// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SubmitFeedbackRequest extends TeaModel {
    /**
     * <p>The list of keys for the uploaded attachments.</p>
     */
    @NameInMap("UserAttachments")
    public java.util.List<String> userAttachments;

    /**
     * <p>The feedback content.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>The &quot;field&quot; field needs to be made accessible.</p>
     */
    @NameInMap("UserContent")
    public String userContent;

    public static SubmitFeedbackRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitFeedbackRequest self = new SubmitFeedbackRequest();
        return TeaModel.build(map, self);
    }

    public SubmitFeedbackRequest setUserAttachments(java.util.List<String> userAttachments) {
        this.userAttachments = userAttachments;
        return this;
    }
    public java.util.List<String> getUserAttachments() {
        return this.userAttachments;
    }

    public SubmitFeedbackRequest setUserContent(String userContent) {
        this.userContent = userContent;
        return this;
    }
    public String getUserContent() {
        return this.userContent;
    }

}
