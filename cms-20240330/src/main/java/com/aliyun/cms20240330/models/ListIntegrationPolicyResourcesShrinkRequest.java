// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIntegrationPolicyResourcesShrinkRequest extends TeaModel {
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
    public String labelSelectorsShrink;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>plugin-test-not-delete-default</p>
     */
    @NameInMap("namespace")
    public String namespace;

    public static ListIntegrationPolicyResourcesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIntegrationPolicyResourcesShrinkRequest self = new ListIntegrationPolicyResourcesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListIntegrationPolicyResourcesShrinkRequest setKind(String kind) {
        this.kind = kind;
        return this;
    }
    public String getKind() {
        return this.kind;
    }

    public ListIntegrationPolicyResourcesShrinkRequest setLabelSelectorsShrink(String labelSelectorsShrink) {
        this.labelSelectorsShrink = labelSelectorsShrink;
        return this;
    }
    public String getLabelSelectorsShrink() {
        return this.labelSelectorsShrink;
    }

    public ListIntegrationPolicyResourcesShrinkRequest setNamespace(String namespace) {
        this.namespace = namespace;
        return this;
    }
    public String getNamespace() {
        return this.namespace;
    }

}
