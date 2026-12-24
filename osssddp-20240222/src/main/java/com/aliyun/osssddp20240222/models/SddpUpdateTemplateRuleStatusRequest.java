// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTemplateRuleStatusRequest extends TeaModel {
    /**
     * <p>The ID of the recognition model. You can obtain the ID by calling SddpGetTemplate.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2601</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The language of the localizable text in the response. Common values are zh_cn (Simplified Chinese) and en_us (English).</p>
     * 
     * <strong>example:</strong>
     * <p>zh_cn</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The AI recognition switch. A value of <code>1</code> indicates that AI recognition is enabled for the model, and a value of <code>0</code> indicates that AI recognition is disabled. The model switch is managed separately by Status. If you only want to modify the model switch, you can omit this parameter to retain the existing setting.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("LlmStatus")
    public Integer llmStatus;

    /**
     * <p>The model switch. A value of <code>1</code> indicates that the model is enabled for recognition, and a value of <code>0</code> indicates that the model is disabled. This parameter can be used to adjust the data categories covered by the fixed recognition template for OSS. If you only want to modify the AI recognition switch, you can omit this parameter to retain the existing setting.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Status")
    public Integer status;

    public static SddpUpdateTemplateRuleStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTemplateRuleStatusRequest self = new SddpUpdateTemplateRuleStatusRequest();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTemplateRuleStatusRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public SddpUpdateTemplateRuleStatusRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SddpUpdateTemplateRuleStatusRequest setLlmStatus(Integer llmStatus) {
        this.llmStatus = llmStatus;
        return this;
    }
    public Integer getLlmStatus() {
        return this.llmStatus;
    }

    public SddpUpdateTemplateRuleStatusRequest setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

}
