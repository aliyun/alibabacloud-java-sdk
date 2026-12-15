// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateContextModelResponseBody extends TeaModel {
    /**
     * <p>The updated model description. The maximum length is 1,024 characters. If the description field is not passed in this request, the original value is returned. If the field is cleared, an empty string &quot;&quot; is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>End-to-end coverage from order creation to payment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The updated display name. If the displayName field is not passed in this request, the original value is returned. If the field is not set, an empty string &quot;&quot; is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis model</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The identifier of the context model, which is the same as the name in the request path. The identifier is unique under the same Alibaba Cloud account and cannot be modified after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The updated sources referenced by the model. The structure is the same as that in the request. If the sources field is not passed in this request, the original value is returned. If no sources are referenced, an empty object <code>{}</code> is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
     */
    @NameInMap("sources")
    public java.util.Map<String, java.util.List<String>> sources;

    /**
     * <p>The time when the model was last updated. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z. This field is updated after the display name, description, or sources are modified.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-09T05:33:37Z</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    public static UpdateContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateContextModelResponseBody self = new UpdateContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateContextModelResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateContextModelResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateContextModelResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateContextModelResponseBody setSources(java.util.Map<String, java.util.List<String>> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

    public UpdateContextModelResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

}
