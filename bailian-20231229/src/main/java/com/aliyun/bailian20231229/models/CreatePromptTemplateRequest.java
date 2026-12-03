// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bailian20231229.models;

import com.aliyun.tea.*;

public class CreatePromptTemplateRequest extends TeaModel {
    /**
     * <p>The prompt template content.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Write a Xiaohongshu product recommendation post, add rich emoji elements, summarize at the end, and add relevant tags. Theme: ${theme}</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The template name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Xiaohongshu Copywriting Assistant</p>
     */
    @NameInMap("name")
    public String name;

    public static CreatePromptTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreatePromptTemplateRequest self = new CreatePromptTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreatePromptTemplateRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public CreatePromptTemplateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
