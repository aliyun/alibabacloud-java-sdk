// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseRequest extends TeaModel {
    /**
     * <p>The idempotency token for the creation request. This parameter is optional. The maximum length is 64 characters, and it cannot be a blank string. Use the same value when the same caller retries the same creation request in the same region. If the same value is used but the request content is different, a conflict is returned. If you omit this parameter, duplicate requests are not guaranteed to create only one knowledge base.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-create-sales-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The description of the knowledge base. This parameter is optional. The server limits the length to a maximum of 1024 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales metrics and business policy knowledge</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the knowledge base. This parameter cannot be empty. The server limits the length to a maximum of 128 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales knowledge base</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The type of the knowledge base. Valid values: PERSONAL: personal knowledge base. ENTERPRISE: enterprise knowledge base. If you omit this parameter, the default value is PERSONAL. Creating an enterprise knowledge base requires the corresponding enterprise knowledge base capabilities.</p>
     * 
     * <strong>example:</strong>
     * <p>PERSONAL</p>
     */
    @NameInMap("Type")
    public String type;

    public static CreateKnowledgeBaseRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseRequest self = new CreateKnowledgeBaseRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateKnowledgeBaseRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateKnowledgeBaseRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateKnowledgeBaseRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}
