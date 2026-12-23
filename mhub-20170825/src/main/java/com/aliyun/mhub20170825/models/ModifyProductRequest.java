// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class ModifyProductRequest extends TeaModel {
    /**
     * <p>The brief description of the project.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The project name. The name must be 1 to 30 characters in length and can contain Chinese characters, uppercase and lowercase letters, digits, and underscores (_).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>My Workspace</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The project ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("ProductId")
    public String productId;

    public static ModifyProductRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyProductRequest self = new ModifyProductRequest();
        return TeaModel.build(map, self);
    }

    public ModifyProductRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyProductRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyProductRequest setProductId(String productId) {
        this.productId = productId;
        return this;
    }
    public String getProductId() {
        return this.productId;
    }

}
