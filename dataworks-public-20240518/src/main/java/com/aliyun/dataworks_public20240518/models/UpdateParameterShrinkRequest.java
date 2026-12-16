// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class UpdateParameterShrinkRequest extends TeaModel {
    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>This is a test parameter</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the parameter to be updated. You can obtain the ID from the <code>PagingInfo.Parameters[].Id</code> field in the response of the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListParameters">ListParameters</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The account ID of the owner.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789</p>
     */
    @NameInMap("Owner")
    public String owner;

    /**
     * <p>The property configurations of the parameter values to be updated. You can omit this parameter if you only update the owner or description. If you specify <code>Prod</code>, the value cannot be empty. If the same environment is specified multiple times, the last item is used.</p>
     */
    @NameInMap("Properties")
    public String propertiesShrink;

    public static UpdateParameterShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateParameterShrinkRequest self = new UpdateParameterShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateParameterShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateParameterShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateParameterShrinkRequest setOwner(String owner) {
        this.owner = owner;
        return this;
    }
    public String getOwner() {
        return this.owner;
    }

    public UpdateParameterShrinkRequest setPropertiesShrink(String propertiesShrink) {
        this.propertiesShrink = propertiesShrink;
        return this;
    }
    public String getPropertiesShrink() {
        return this.propertiesShrink;
    }

}
