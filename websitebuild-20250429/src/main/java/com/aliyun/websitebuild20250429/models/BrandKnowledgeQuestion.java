// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeQuestion extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>企业软件如何选型？</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <strong>example:</strong>
     * <p>NORMAL</p>
     */
    @NameInMap("Purpose")
    public String purpose;

    /**
     * <strong>example:</strong>
     * <p>product_comparison</p>
     */
    @NameInMap("QuestionType")
    public String questionType;

    /**
     * <strong>example:</strong>
     * <p>产品选择</p>
     */
    @NameInMap("Topic")
    public String topic;

    public static BrandKnowledgeQuestion build(java.util.Map<String, ?> map) throws Exception {
        BrandKnowledgeQuestion self = new BrandKnowledgeQuestion();
        return TeaModel.build(map, self);
    }

    public BrandKnowledgeQuestion setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public BrandKnowledgeQuestion setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public BrandKnowledgeQuestion setQuestionType(String questionType) {
        this.questionType = questionType;
        return this;
    }
    public String getQuestionType() {
        return this.questionType;
    }

    public BrandKnowledgeQuestion setTopic(String topic) {
        this.topic = topic;
        return this;
    }
    public String getTopic() {
        return this.topic;
    }

}
