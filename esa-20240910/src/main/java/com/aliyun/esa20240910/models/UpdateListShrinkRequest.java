// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateListShrinkRequest extends TeaModel {
    /**
     * <p>The updated description of the list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a custom list</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the custom list. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850217.html">ListLists</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>40000001</p>
     */
    @NameInMap("Id")
    public Long id;

    /**
     * <p>The updated items in the list. The value is a JSON array string, such as <code>[&quot;1.1.1.1&quot;,&quot;2.2.2.2&quot;]</code>.</p>
     * <p><strong>Full overwrite semantics</strong>: The specified Items completely overwrite the existing list items instead of being appended to them.</p>
     * <blockquote>
     * <p>⚠️ <strong>If you do not specify this parameter or specify an empty value, the existing list items are cleared</strong>. To retain the existing items and append new ones, call the GetList operation to retrieve the existing Items, concatenate the new items, and then submit them all at once.</p>
     * </blockquote>
     * <p><strong>Item format</strong>: The format depends on the Kind specified when the list was created. The UpdateList operation does not support modifying the Kind.</p>
     * <ul>
     * <li>If Kind is set to ip: Each item must be a valid IP address or CIDR block. If an item is invalid, the WrongValueMatched error is returned.</li>
     * <li>For other Kind values: The item format follows the specified conventions. The number of items is limited by the tenant quota NumberItemsPerList. This limit does not apply to the ip kind.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>a custom list</p>
     */
    @NameInMap("Items")
    public String itemsShrink;

    /**
     * <p>The updated name of the custom list. This parameter is required if you want to update the name. If you do not specify this parameter, the original name is retained.</p>
     * <p><strong>Naming rules</strong>: The name can contain only letters, digits, and underscores (<code>^\w{1,64}$</code>) and must be 1 to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Name")
    public String name;

    public static UpdateListShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateListShrinkRequest self = new UpdateListShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateListShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateListShrinkRequest setId(Long id) {
        this.id = id;
        return this;
    }
    public Long getId() {
        return this.id;
    }

    public UpdateListShrinkRequest setItemsShrink(String itemsShrink) {
        this.itemsShrink = itemsShrink;
        return this;
    }
    public String getItemsShrink() {
        return this.itemsShrink;
    }

    public UpdateListShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}
