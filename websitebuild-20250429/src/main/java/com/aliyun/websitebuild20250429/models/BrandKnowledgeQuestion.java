// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class BrandKnowledgeQuestion extends TeaModel {
    /**
     * <p>The full question used for monitoring.</p>
     * 
     * <strong>example:</strong>
     * <p>How to select enterprise software?</p>
     */
    @NameInMap("Prompt")
    public String prompt;

    /**
     * <p>The purpose of the monitoring issue.</p>
     * 
     * <strong>example:</strong>
     * <p>NORMAL</p>
     */
    @NameInMap("Purpose")
    public String purpose;

    /**
     * <p>The optional GEO question type. This field is empty if it is not recorded in history.</p>
     * 
     * <strong>example:</strong>
     * <p>product_comparison</p>
     */
    @NameInMap("QuestionType")
    public String questionType;

    /**
     * <p>The topic of the monitoring issue.</p>
     * 
     * <strong>example:</strong>
     * <p>Product selection</p>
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
