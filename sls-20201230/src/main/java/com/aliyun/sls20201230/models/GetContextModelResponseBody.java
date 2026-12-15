// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetContextModelResponseBody extends TeaModel {
    /**
     * <p>The time when the model was created. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-09T05:33:37Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The description of the model. The maximum length is 1,024 characters. If no description is provided during creation or update, an empty string &quot;&quot; is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>End-to-end coverage from order creation to payment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. If not set, an empty string &quot;&quot; is returned and the name field is not used as a fallback. When displaying the name, use the displayName || name fallback logic.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis model</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The identifier of the context model. It is the same as the name in the request path. It is unique under the same Alibaba Cloud account and cannot be modified after creation.</p>
     * 
     * <strong>example:</strong>
     * <p>orders</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The referenced sources. The keys are project names, and the values are lists of selected Logstores under each project, which is consistent with the structure submitted during creation. [&quot;*&quot;] indicates all Logstores under the project. Otherwise, it is a list of exact Logstore names. If no sources are referenced, an empty object {} is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
     */
    @NameInMap("sources")
    public java.util.Map<String, java.util.List<String>> sources;

    /**
     * <p>The time when the model was last updated. The time is in RFC 3339 UTC format, such as 2026-07-09T05:33:37Z. It is updated after the display name, description, or sources are modified.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-07-09T05:33:37Z</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    public static GetContextModelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetContextModelResponseBody self = new GetContextModelResponseBody();
        return TeaModel.build(map, self);
    }

    public GetContextModelResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public GetContextModelResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetContextModelResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetContextModelResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetContextModelResponseBody setSources(java.util.Map<String, java.util.List<String>> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

    public GetContextModelResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

}
