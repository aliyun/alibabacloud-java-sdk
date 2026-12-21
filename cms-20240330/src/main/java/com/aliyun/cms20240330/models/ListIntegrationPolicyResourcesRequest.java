// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyResourcesRequest extends TeaModel {
    /**
     * <p>The name of the addon release.</p>
     * 
     * <strong>example:</strong>
     * <p>Environment</p>
     */
    @NameInMap("kind")
    public String kind;

    /**
     * <p>The label selector.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;app&quot;:&quot;cms-exporter&quot;}</p>
     */
    @NameInMap("labelSelectors")
    public java.util.Map<String, String> labelSelectors;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>plugin-test-not-delete-default</p>
     */
    @NameInMap("namespace")
    public String namespace;

    public static ListIntegrationPolicyResourcesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyResourcesRequest self = new ListIntegrationPolicyResourcesRequest();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyResourcesRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public ListIntegrationPolicyResourcesRequest setLabelSelectors(java.util.Map<String, String> labelSelectors) {
        this.labelSelectors = labelSelectors;
        return this;
    }
    public java.util.Map<String, String> getLabelSelectors() {
        return this.labelSelectors;
    }

    public ListIntegrationPolicyResourcesRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

}
