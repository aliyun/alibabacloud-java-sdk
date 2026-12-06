// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeFaq extends TeaModel {
    /**
     * <p>The answer to the FAQ.</p>
     * 
     * <strong>example:</strong>
     * <p>Implementation services can be provided within the agreed scope</p>
     */
    @NameInMap("Answer")
    public String answer;

    /**
     * <p>The FAQ text.</p>
     * 
     * <strong>example:</strong>
     * <p>Are implementation services provided?</p>
     */
    @NameInMap("Question")
    public String question;

    public static BrandKnowledgeFaq build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeFaq self = new BrandKnowledgeFaq();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeFaq setAnswer(String answer) {
        this.answer = answer;
        return this;
    }
    public String getAnswer() {
        return this.answer;
    }

    public BrandKnowledgeFaq setQuestion(String question) {
        this.question = question;
        return this;
    }
    public String getQuestion() {
        return this.question;
    }

}
