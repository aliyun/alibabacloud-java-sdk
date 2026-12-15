// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateThreadRequest extends TeaModel {
    /**
     * <p>The updated custom attributes of the thread. Both keys and values are strings.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The updated status of the thread. The valid values are the same as those of the status response parameter. For example, you can set this parameter to archived to archive the thread.</p>
     * 
     * <strong>example:</strong>
     * <p>archived</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The updated title of the thread.</p>
     * 
     * <strong>example:</strong>
     * <p>Order exception cause analysis</p>
     */
    @NameInMap("title")
    public String title;

    public static UpdateThreadRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateThreadRequest self = new UpdateThreadRequest();
        return TeaModel.build(map, self);
    }

    public UpdateThreadRequest setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public UpdateThreadRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public UpdateThreadRequest setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

}
