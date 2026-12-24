// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class CreateAIStaffConversationRequest extends TeaModel {
    /**
     * <p>Optional. If you specify an independent brand knowledge base ID, an empty article session is created after ownership verification, and no site is created. If omitted, the original process applies.</p>
     * 
     * <strong>example:</strong>
     * <p>bkb_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The text of the user question. The first 100 characters are truncated and used as the session title.</p>
     * 
     * <strong>example:</strong>
     * <p>Bathroom hardware products, featuring a brushed stainless steel surface with a modern silver-gray color tone, presenting a minimalist and textured style. The products include showerheads, faucets, and towel racks, all of which are rust-proof and corrosion-resistant, making them suitable for humid environments. The connections between components are precisely designed with hidden screw structures to enhance overall aesthetics. The faucets and showerheads support multiple water flow modes, and the handles operate smoothly, conforming to ergonomic design. All hardware components have passed the national water-saving certification, support cold and hot water connections, and are wall-mounted</p>
     */
    @NameInMap("Text")
    public String text;

    public static CreateAIStaffConversationRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAIStaffConversationRequest self = new CreateAIStaffConversationRequest();
        return TeaModel.build(map, self);
    }

    public CreateAIStaffConversationRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public CreateAIStaffConversationRequest setText(String text) {
        this.text = text;
        return this;
    }
    public String getText() {
        return this.text;
    }

}
