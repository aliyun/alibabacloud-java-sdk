// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeProfileFaq extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>可按约定范围提供实施服务。</p>
     */
    @NameInMap("Answer")
    public String answer;

    /**
     * <strong>example:</strong>
     * <p>是否提供实施服务？</p>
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
