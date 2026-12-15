// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateContextModelRequest extends TeaModel {
    /**
     * <p>The model description. If this field is not passed, the original value is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>End-to-end coverage from order creation to payment</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name. The maximum length is 256 characters, and Chinese characters are supported. <strong>If this field is not passed, the original value is retained</strong>. If an empty string is explicitly passed, the field is cleared.</p>
     * 
     * <strong>example:</strong>
     * <p>Order analysis model</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The referenced sources. The keys are project names, so the same project does not appear repeatedly. The values are arrays of selected Logstore names under the project. The structure is exactly the same as that used during creation: <code>[&quot;*&quot;]</code> indicates all Logstores under the project. Otherwise, it is a list of exact Logstore names. Empty arrays <code>[]</code>, mixing <code>[&quot;*&quot;]</code> with specific names, and names containing <code>*</code> are all rejected with a 400 error. <strong>If this field is not passed, the original value is retained</strong> because this operation is a partial update and only modifies the passed fields. <strong>Unlike creation, passing an empty object <code>{}</code> is rejected with a 400 error</strong>. To unbind all sources, delete the model and recreate it. Effective time: After a project or Logstore is <strong>added</strong>, the content is usually updated within a few seconds. After a project or Logstore is <strong>removed</strong>, the previously synchronized elements are retained for a period of time and cleaned up by automatic periodic synchronization. During this period, they can still be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;cn-hangzhou-app-logs&quot;: [&quot;*&quot;], &quot;cn-hangzhou-order-logs&quot;: [&quot;accesslog&quot;, &quot;errorlog&quot;]}</p>
     */
    @NameInMap("sources")
    public java.util.Map<String, java.util.List<String>> sources;

    public static UpdateContextModelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateContextModelRequest self = new UpdateContextModelRequest();
        return TeaModel.build(map, self);
    }

    public UpdateContextModelRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateContextModelRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateContextModelRequest setSources(java.util.Map<String, java.util.List<String>> sources) {
        this.sources = sources;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getSources() {
        return this.sources;
    }

}
