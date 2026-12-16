// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetFeedbackInfoRequest extends TeaModel {
    /**
     * <p>The ID of the feedback ticket.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListFeedback~~">ListFeedback</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>818a1fa5-42d8-48d8-8a24-8d67ed9e****</p>
     */
    @NameInMap("FeedbackId")
    public String feedbackId;

    /**
     * <p>The language of the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    public static GetFeedbackInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFeedbackInfoRequest self = new GetFeedbackInfoRequest();
        return TeaModel.build(map, self);
    }

    public GetFeedbackInfoRequest setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
        return this;
    }
    public String getFeedbackId() {
        return this.feedbackId;
    }

    public GetFeedbackInfoRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

}
