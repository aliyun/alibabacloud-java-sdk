// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.mhub20170825.models;

import com.aliyun.tea.*;

public class CreateProductRequest extends TeaModel {
    /**
     * <p>Briefly describes the purpose of the project.</p>
     * 
     * <strong>example:</strong>
     * <p>AAA</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>Sets the name of the project. The name must be 1 to 30 characters in length and can contain Chinese characters, uppercase and lowercase English letters, digits, and underscores (_).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>My project name</p>
     */
    @NameInMap("Name")
    public String name;

    public static CreateProductRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateProductRequest self = new CreateProductRequest();
        return TeaModel.build(map, self);
    }

    public CreateProductRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateProductRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
