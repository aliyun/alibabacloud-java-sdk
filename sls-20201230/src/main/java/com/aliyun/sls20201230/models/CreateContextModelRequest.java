// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateContextModelRequest extends TeaModel {
    /**
     * <p>The model description, which is used for explanatory text. For short titles displayed in the UI, use <code>displayName</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>End-to-end coverage from order creation to payment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name, which serves as a short title for UI display. It can contain Chinese characters, spaces, and punctuation marks, with a maximum length of 256 characters (counted by characters, not bytes). If this parameter is not specified or is left empty, it indicates that the display name is not set. In this case, the API returns an empty string <code>&quot;&quot;</code> (it is not backfilled as <code>name</code>). For display purposes, it can fall back to <code>displayName || name</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis model</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The identifier of the context model. It supports only uppercase and lowercase letters, digits, underscores (_), and hyphens (-), and cannot exceed 64 characters in length. It must be unique within the same Alibaba Cloud account and cannot be modified after creation. All other context model API operations use this name to locate the resource.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The referenced sources. The key is the project name (so the same project does not appear repeatedly), and the value is an array of selected Logstore names under the project. <code>[&quot;*&quot;]</code> indicates all Logstores under the project. Otherwise, it is an exact list of Logstore names. Note: An empty array <code>[]</code> is rejected (400). To select all, you must explicitly specify <code>[&quot;*&quot;]</code> to prevent an accidentally passed empty set from being expanded to all Logstores. <code>[&quot;*&quot;]</code> cannot be mixed with specific Logstore names (400). Wildcard or prefix matching is not supported. Names containing <code>*</code> are rejected (400). If this field is not specified, no sources are referenced.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
     */
    @NameInMap("sources")
    public java.util.Map<String, java.util.List<String>> sources;

    public static CreateContextModelRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateContextModelRequest self = new CreateContextModelRequest();
        return TeaModel.build(map, self);
    }

    public CreateContextModelRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateContextModelRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public CreateContextModelRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateContextModelRequest setSources(java.util.Map<String, java.util.List<String>> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

}
