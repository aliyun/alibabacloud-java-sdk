// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfileFaq extends TeaModel {
    /**
     * <p>The answer to the FAQ question.</p>
     * 
     * <strong>example:</strong>
     * <p>Implementation services can be provided within the agreed scope</p>
     */
    @NameInMap("Answer")
    public String answer;

    /**
     * <p>The text of the FAQ question.</p>
     * 
     * <strong>example:</strong>
     * <p>Are implementation services provided?</p>
     */
    @NameInMap("Question")
    public String question;

    public static BrandKnowledgeProfileFaq build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeProfileFaq self = new BrandKnowledgeProfileFaq();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeProfileFaq setAnswer(String answer) {
        this.answer = answer;
        return this;
    }
    public String getAnswer() {
        return this.answer;
    }

    public BrandKnowledgeProfileFaq setQuestion(String question) {
        this.question = question;
        return this;
    }
    public String getQuestion() {
        return this.question;
    }

}
